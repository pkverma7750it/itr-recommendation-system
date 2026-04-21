package com.itr.model;

public class TaxPayerProfile {
    // Individual fields
    private boolean isIndividual;
    private boolean isHUF;
    private boolean isCompany;
    private boolean isFirm;
    private boolean isLLP;
    private boolean isAOP;  // Association of Persons
    private boolean isTrust;  // Charitable/Religious Trust
    private boolean isPoliticalParty;
    
    // Common fields
    private String residentialStatus;
    private double totalIncome;
    private boolean hasBusinessIncome;
    private boolean hasProfessionalIncome;
    private boolean hasCapitalGains;
    private boolean hasForeignIncome;
    private boolean hasForeignAssets;
    private int housePropertyCount;
    private double agriculturalIncome;
    private boolean isDirector;
    private boolean hasUnlistedShares;
    private double bankCurrentDeposit;
    private double foreignTravelExpenditure;
    private double electricityExpenditure;
    private boolean tdsDeducted;
    private boolean claimsSection11;  // For trusts claiming exemption
    
    // Default constructor
    public TaxPayerProfile() {}
    
    // Getters
    public boolean isIndividual() { return isIndividual; }
    public boolean isHUF() { return isHUF; }
    public boolean isCompany() { return isCompany; }
    public boolean isFirm() { return isFirm; }
    public boolean isLLP() { return isLLP; }
    public boolean isAOP() { return isAOP; }
    public boolean isTrust() { return isTrust; }
    public boolean isPoliticalParty() { return isPoliticalParty; }
    public String getResidentialStatus() { return residentialStatus; }
    public double getTotalIncome() { return totalIncome; }
    public boolean hasBusinessIncome() { return hasBusinessIncome; }
    public boolean hasProfessionalIncome() { return hasProfessionalIncome; }
    public boolean hasCapitalGains() { return hasCapitalGains; }
    public boolean hasForeignIncome() { return hasForeignIncome; }
    public boolean hasForeignAssets() { return hasForeignAssets; }
    public int getHousePropertyCount() { return housePropertyCount; }
    public double getAgriculturalIncome() { return agriculturalIncome; }
    public boolean isDirector() { return isDirector; }
    public boolean hasUnlistedShares() { return hasUnlistedShares; }
    public double getBankCurrentDeposit() { return bankCurrentDeposit; }
    public double getForeignTravelExpenditure() { return foreignTravelExpenditure; }
    public double getElectricityExpenditure() { return electricityExpenditure; }
    public boolean isTdsDeducted() { return tdsDeducted; }
    public boolean isClaimsSection11() { return claimsSection11; }
    
    // Setters
    public void setIndividual(boolean individual) { isIndividual = individual; }
    public void setHUF(boolean HUF) { isHUF = HUF; }
    public void setCompany(boolean company) { isCompany = company; }
    public void setFirm(boolean firm) { isFirm = firm; }
    public void setLLP(boolean LLP) { isLLP = LLP; }
    public void setAOP(boolean AOP) { isAOP = AOP; }
    public void setTrust(boolean trust) { isTrust = trust; }
    public void setPoliticalParty(boolean politicalParty) { isPoliticalParty = politicalParty; }
    public void setResidentialStatus(String residentialStatus) { this.residentialStatus = residentialStatus; }
    public void setTotalIncome(double totalIncome) { this.totalIncome = totalIncome; }
    public void setHasBusinessIncome(boolean hasBusinessIncome) { this.hasBusinessIncome = hasBusinessIncome; }
    public void setHasProfessionalIncome(boolean hasProfessionalIncome) { this.hasProfessionalIncome = hasProfessionalIncome; }
    public void setHasCapitalGains(boolean hasCapitalGains) { this.hasCapitalGains = hasCapitalGains; }
    public void setHasForeignIncome(boolean hasForeignIncome) { this.hasForeignIncome = hasForeignIncome; }
    public void setHasForeignAssets(boolean hasForeignAssets) { this.hasForeignAssets = hasForeignAssets; }
    public void setHousePropertyCount(int housePropertyCount) { this.housePropertyCount = housePropertyCount; }
    public void setAgriculturalIncome(double agriculturalIncome) { this.agriculturalIncome = agriculturalIncome; }
    public void setDirector(boolean director) { isDirector = director; }
    public void setHasUnlistedShares(boolean hasUnlistedShares) { this.hasUnlistedShares = hasUnlistedShares; }
    public void setBankCurrentDeposit(double bankCurrentDeposit) { this.bankCurrentDeposit = bankCurrentDeposit; }
    public void setForeignTravelExpenditure(double foreignTravelExpenditure) { this.foreignTravelExpenditure = foreignTravelExpenditure; }
    public void setElectricityExpenditure(double electricityExpenditure) { this.electricityExpenditure = electricityExpenditure; }
    public void setTdsDeducted(boolean tdsDeducted) { this.tdsDeducted = tdsDeducted; }
    public void setClaimsSection11(boolean claimsSection11) { this.claimsSection11 = claimsSection11; }
}
