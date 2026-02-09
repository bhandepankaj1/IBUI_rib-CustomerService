package com.icici.spring.model;

public class AssetWiseSummary {

    private String assetClassName;
    private String assetClassCode;
    private String currentInvestmentTotal;
    private String currentFundValueTotal;

    public String getAssetClassName() {
        return assetClassName;
    }

    public void setAssetClassName(String assetClassName) {
        this.assetClassName = assetClassName;
    }

    public String getAssetClassCode() {
        return assetClassCode;
    }

    public void setAssetClassCode(String assetClassCode) {
        this.assetClassCode = assetClassCode;
    }

    public String getCurrentInvestmentTotal() {
        return currentInvestmentTotal;
    }

    public void setCurrentInvestmentTotal(String currentInvestmentTotal) {
        this.currentInvestmentTotal = currentInvestmentTotal;
    }

    public String getCurrentFundValueTotal() {
        return currentFundValueTotal;
    }

    public void setCurrentFundValueTotal(String currentFundValueTotal) {
        this.currentFundValueTotal = currentFundValueTotal;
    }
}
