import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './App.css';

interface Question {
  id: string;
  text: string;
  type: string;
  options?: string[];
}

interface Recommendation {
  itrType: string;
  confidenceScore: number;
  summary: string;
  reasons: string[];
}

function App() {
  const [sessionId, setSessionId] = useState('');
  const [currentQuestion, setCurrentQuestion] = useState<Question | null>(null);
  const [loading, setLoading] = useState(false);
  const [isComplete, setIsComplete] = useState(false);
  const [recommendations, setRecommendations] = useState<Recommendation[]>([]);
  const [progress, setProgress] = useState({ answered: 0, total: 16, percentage: 0 });

  useEffect(() => {
    startQuestionnaire();
  }, []);

  const startQuestionnaire = async () => {
    setLoading(true);
    try {
      const response = await axios.post('http://localhost:8080/api/questionnaire/start');
      setSessionId(response.data.sessionId);
      setCurrentQuestion(response.data.question);
      setProgress(response.data.progress || { answered: 0, total: 16, percentage: 0 });
    } catch (error) {
      console.error('Error:', error);
      alert('Could not connect to backend. Make sure it is running on port 8080');
    } finally {
      setLoading(false);
    }
  };

  const submitAnswer = async (value: any) => {
    if (!currentQuestion) return;
    setLoading(true);
    try {
      const response = await axios.post('http://localhost:8080/api/questionnaire/answer', {
        sessionId,
        questionId: currentQuestion.id,
        value
      });
      setProgress(response.data.progress);
      if (response.data.isComplete) {
        setIsComplete(true);
        setRecommendations(response.data.recommendations || []);
      } else if (response.data.question) {
        setCurrentQuestion(response.data.question);
      }
    } catch (error) {
      console.error('Error:', error);
    } finally {
      setLoading(false);
    }
  };

  const renderQuestion = () => {
    if (!currentQuestion) return null;

    if (currentQuestion.type === 'SELECT') {
      return (
        <div className="options-container">
          {currentQuestion.options?.map((option, idx) => (
            <button
              key={idx}
              onClick={() => submitAnswer(option)}
              className="option-btn"
            >
              {option}
            </button>
          ))}
        </div>
      );
    }

    if (currentQuestion.type === 'BOOLEAN') {
      return (
        <div className="boolean-container">
          <button onClick={() => submitAnswer(true)} className="yes-btn">✓ Yes</button>
          <button onClick={() => submitAnswer(false)} className="no-btn">✗ No</button>
        </div>
      );
    }

    if (currentQuestion.type === 'NUMBER') {
      return (
        <div className="number-container">
          <input
            type="number"
            placeholder="Enter amount in ₹"
            className="number-input"
            onKeyPress={(e) => {
              if (e.key === 'Enter') {
                const value = (e.target as HTMLInputElement).value;
                if (value) submitAnswer(parseFloat(value));
              }
            }}
          />
          <button onClick={() => {
            const input = document.querySelector('.number-input') as HTMLInputElement;
            if (input.value) submitAnswer(parseFloat(input.value));
          }} className="submit-btn">
            Continue →
          </button>
        </div>
      );
    }

    return null;
  };

  if (isComplete) {
    const best = recommendations[0];
    return (
      <div className="container">
        <div className="header">
          <h1>🧾 ITR Recommendation System</h1>
          <p>Powered by Drools Rule Engine</p>
        </div>
        <div className="results-card">
          <div className="best-match">
            <div className="best-match-header">
              <span className="best-match-title">🎯 Best Match: {best?.itrType}</span>
              <span className="best-match-score">{best?.confidenceScore}%</span>
            </div>
            <p className="best-match-summary">{best?.summary}</p>
            <div className="reasons">
              <strong>Why this ITR form?</strong>
              <ul>
                {best?.reasons.map((reason, i) => (
                  <li key={i}>{reason}</li>
                ))}
              </ul>
            </div>
          </div>
          <button onClick={() => window.location.reload()} className="restart-btn">
            🔄 Start New Assessment
          </button>
        </div>
      </div>
    );
  }

  return (
    <div className="container">
      <div className="header">
        <h1>🧾 ITR Recommendation System</h1>
        <p>Answer a few questions to find the right ITR form</p>
      </div>
      <div className="question-card">
        <div className="progress-bar">
          <div className="progress-fill" style={{ width: `${progress.percentage}%` }}></div>
          <span className="progress-text">{progress.answered} of {progress.total} questions answered</span>
        </div>
        <h2 className="question-text">{currentQuestion?.text}</h2>
        {loading ? (
          <div className="loader">
            <div className="spinner"></div>
            <p>Processing...</p>
          </div>
        ) : (
          renderQuestion()
        )}
      </div>
    </div>
  );
}

export default App;
