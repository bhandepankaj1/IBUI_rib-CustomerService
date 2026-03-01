package com.icici.spring.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UpdateCardLimitRequest {

	private static final Logger log = LoggerFactory.getLogger(UpdateCardLimitRequest.class);

	@NotBlank(message = "User ID is mandatory")
	@JsonProperty("userId")
	private String userId;

	@NotBlank(message = "Bank ID is mandatory")
	@JsonProperty("bankId")
	private String bankId;

	@NotBlank(message = "Account Number is mandatory")
	@JsonProperty("accountNumber")
	private String accountNumber;

	@NotBlank(message = "Debit Card Number is mandatory")
	@JsonProperty("debitCardNumber")
	private String debitCardNumber;

	@JsonProperty("emailID")
	private String emailID;

	@NotBlank(message = "Limit Change type is mandatory (Temporary/Permanent)")
	@JsonProperty("limitChange")
	private String limitChange;

	@NotBlank(message = "Type of limit is mandatory (Domestic/International/Both)")
	@JsonProperty("typeOflimit")
	private String typeOflimit;

	@JsonProperty("limitForCW")
	private String limitForCW;

	@JsonProperty("limitForRT")
	private String limitForRT;

	@JsonProperty("limitForET")
	private String limitForET;

	@JsonProperty("limitForCP")
	private String limitForCP;

	@JsonProperty("ilimitForCW")
	private String ilimitForCW;

	@JsonProperty("ilimitForRT")
	private String ilimitForRT;

	@JsonProperty("ilimitForET")
	private String ilimitForET;

	@JsonProperty("ilimitForCP")
	private String ilimitForCP;

	@JsonProperty("activatedForInternationalLimit")
	private String activatedForInternationalLimit;

	@JsonProperty("atmDomesticFlag")
	private String atmDomesticFlag;

	@JsonProperty("posDomesticFlag")
	private String posDomesticFlag;

	@JsonProperty("ecomDomesticFlag")
	private String ecomDomesticFlag;

	@JsonProperty("nfcDomesticFlag")
	private String nfcDomesticFlag;

	@JsonProperty("atmInternationalFlag")
	private String atmInternationalFlag;

	@JsonProperty("posInternationalFlag")
	private String posInternationalFlag;

	@JsonProperty("ecomInternationalFlag")
	private String ecomInternationalFlag;

	@JsonProperty("nfcInternationalFlag")
	private String nfcInternationalFlag;

	public String getUserId() { return userId; }
	public void setUserId(String userId) { this.userId = userId; }

	public String getBankId() { return bankId; }
	public void setBankId(String bankId) { this.bankId = bankId; }

	public String getAccountNumber() { return accountNumber; }
	public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

	public String getDebitCardNumber() { return debitCardNumber; }
	public void setDebitCardNumber(String debitCardNumber) { this.debitCardNumber = debitCardNumber; }

	public String getEmailID() { return emailID; }
	public void setEmailID(String emailID) { this.emailID = emailID; }

	public String getLimitChange() { return limitChange; }
	public void setLimitChange(String limitChange) { this.limitChange = limitChange; }

	public String getTypeOflimit() { return typeOflimit; }
	public void setTypeOflimit(String typeOflimit) { this.typeOflimit = typeOflimit; }

	public String getLimitForCW() { return limitForCW; }
	public void setLimitForCW(String limitForCW) { this.limitForCW = limitForCW; }

	public String getLimitForRT() { return limitForRT; }
	public void setLimitForRT(String limitForRT) { this.limitForRT = limitForRT; }

	public String getLimitForET() { return limitForET; }
	public void setLimitForET(String limitForET) { this.limitForET = limitForET; }

	public String getLimitForCP() { return limitForCP; }
	public void setLimitForCP(String limitForCP) { this.limitForCP = limitForCP; }

	public String getIlimitForCW() { return ilimitForCW; }
	public void setIlimitForCW(String ilimitForCW) { this.ilimitForCW = ilimitForCW; }

	public String getIlimitForRT() { return ilimitForRT; }
	public void setIlimitForRT(String ilimitForRT) { this.ilimitForRT = ilimitForRT; }

	public String getIlimitForET() { return ilimitForET; }
	public void setIlimitForET(String ilimitForET) { this.ilimitForET = ilimitForET; }

	public String getIlimitForCP() { return ilimitForCP; }
	public void setIlimitForCP(String ilimitForCP) { this.ilimitForCP = ilimitForCP; }

	public String getActivatedForInternationalLimit() { return activatedForInternationalLimit; }
	public void setActivatedForInternationalLimit(String activatedForInternationalLimit) { this.activatedForInternationalLimit = activatedForInternationalLimit; }

	public String getAtmDomesticFlag() { return atmDomesticFlag; }
	public void setAtmDomesticFlag(String atmDomesticFlag) { this.atmDomesticFlag = atmDomesticFlag; }

	public String getPosDomesticFlag() { return posDomesticFlag; }
	public void setPosDomesticFlag(String posDomesticFlag) { this.posDomesticFlag = posDomesticFlag; }

	public String getEcomDomesticFlag() { return ecomDomesticFlag; }
	public void setEcomDomesticFlag(String ecomDomesticFlag) { this.ecomDomesticFlag = ecomDomesticFlag; }

	public String getNfcDomesticFlag() { return nfcDomesticFlag; }
	public void setNfcDomesticFlag(String nfcDomesticFlag) { this.nfcDomesticFlag = nfcDomesticFlag; }

	public String getAtmInternationalFlag() { return atmInternationalFlag; }
	public void setAtmInternationalFlag(String atmInternationalFlag) { this.atmInternationalFlag = atmInternationalFlag; }

	public String getPosInternationalFlag() { return posInternationalFlag; }
	public void setPosInternationalFlag(String posInternationalFlag) { this.posInternationalFlag = posInternationalFlag; }

	public String getEcomInternationalFlag() { return ecomInternationalFlag; }
	public void setEcomInternationalFlag(String ecomInternationalFlag) { this.ecomInternationalFlag = ecomInternationalFlag; }

	public String getNfcInternationalFlag() { return nfcInternationalFlag; }
	public void setNfcInternationalFlag(String nfcInternationalFlag) { this.nfcInternationalFlag = nfcInternationalFlag; }
}
