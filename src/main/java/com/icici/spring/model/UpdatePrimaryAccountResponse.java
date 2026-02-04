package com.icici.spring.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdatePrimaryAccountResponse {

    private CodeReferenceDetails calendarType;
    private CodeReferenceDetails dateFormat;
    private CodeReferenceDetails amountFormat;
    private CodeReferenceDetails language;
    private CodeReferenceDetails favoriteLinks;
    private CodeReferenceDetails accountListScreenView;
    private CodeReferenceDetails primaryAccountNumber;
    private CodeReferenceDetails outOfOfficePreference;
    private CodeReferenceDetails doNotDisturbTimeForAlertsStartTime;
    private CodeReferenceDetails doNotDisturbTimeForAlertsEndTime;
    private CodeReferenceDetails userAlertRegistrationFlag;
    private CodeReferenceDetails accountFormat;
    private CodeReferenceDetails accountMaskingRequired;
    private CodeReferenceDetails preferredTimeZone;
    private String nickName;
    private List<ResultList> resultList;

    public CodeReferenceDetails getCalendarType() {
        return calendarType;
    }

    public void setCalendarType(CodeReferenceDetails calendarType) {
        this.calendarType = calendarType;
    }

    public CodeReferenceDetails getDateFormat() {
        return dateFormat;
    }

    public void setDateFormat(CodeReferenceDetails dateFormat) {
        this.dateFormat = dateFormat;
    }

    public CodeReferenceDetails getAmountFormat() {
        return amountFormat;
    }

    public void setAmountFormat(CodeReferenceDetails amountFormat) {
        this.amountFormat = amountFormat;
    }

    public CodeReferenceDetails getLanguage() {
        return language;
    }

    public void setLanguage(CodeReferenceDetails language) {
        this.language = language;
    }

    public CodeReferenceDetails getFavoriteLinks() {
        return favoriteLinks;
    }

    public void setFavoriteLinks(CodeReferenceDetails favoriteLinks) {
        this.favoriteLinks = favoriteLinks;
    }

    public CodeReferenceDetails getAccountListScreenView() {
        return accountListScreenView;
    }

    public void setAccountListScreenView(CodeReferenceDetails accountListScreenView) {
        this.accountListScreenView = accountListScreenView;
    }

    public CodeReferenceDetails getPrimaryAccountNumber() {
        return primaryAccountNumber;
    }

    public void setPrimaryAccountNumber(CodeReferenceDetails primaryAccountNumber) {
        this.primaryAccountNumber = primaryAccountNumber;
    }

    public CodeReferenceDetails getOutOfOfficePreference() {
        return outOfOfficePreference;
    }

    public void setOutOfOfficePreference(CodeReferenceDetails outOfOfficePreference) {
        this.outOfOfficePreference = outOfOfficePreference;
    }

    public CodeReferenceDetails getDoNotDisturbTimeForAlertsStartTime() {
        return doNotDisturbTimeForAlertsStartTime;
    }

    public void setDoNotDisturbTimeForAlertsStartTime(
            CodeReferenceDetails doNotDisturbTimeForAlertsStartTime) {
        this.doNotDisturbTimeForAlertsStartTime = doNotDisturbTimeForAlertsStartTime;
    }

    public CodeReferenceDetails getDoNotDisturbTimeForAlertsEndTime() {
        return doNotDisturbTimeForAlertsEndTime;
    }

    public void setDoNotDisturbTimeForAlertsEndTime(
            CodeReferenceDetails doNotDisturbTimeForAlertsEndTime) {
        this.doNotDisturbTimeForAlertsEndTime = doNotDisturbTimeForAlertsEndTime;
    }

    public CodeReferenceDetails getUserAlertRegistrationFlag() {
        return userAlertRegistrationFlag;
    }

    public void setUserAlertRegistrationFlag(CodeReferenceDetails userAlertRegistrationFlag) {
        this.userAlertRegistrationFlag = userAlertRegistrationFlag;
    }

    public CodeReferenceDetails getAccountFormat() {
        return accountFormat;
    }

    public void setAccountFormat(CodeReferenceDetails accountFormat) {
        this.accountFormat = accountFormat;
    }

    public CodeReferenceDetails getAccountMaskingRequired() {
        return accountMaskingRequired;
    }

    public void setAccountMaskingRequired(CodeReferenceDetails accountMaskingRequired) {
        this.accountMaskingRequired = accountMaskingRequired;
    }

    public CodeReferenceDetails getPreferredTimeZone() {
        return preferredTimeZone;
    }

    public void setPreferredTimeZone(CodeReferenceDetails preferredTimeZone) {
        this.preferredTimeZone = preferredTimeZone;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public List<ResultList> getResultList() {
        return resultList;
    }

    public void setResultList(List<ResultList> resultList) {
        this.resultList = resultList;
    }
}
