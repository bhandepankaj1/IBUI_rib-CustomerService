package com.icici.spring.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UpdateCardLimitResponse {

	private static final Logger log = LoggerFactory.getLogger(UpdateCardLimitResponse.class);

	@JsonProperty("requestId")
	private RequestId requestId;

	@JsonProperty("requestStatus")
	private RequestStatus requestStatus;

	@JsonProperty("accountNumber")
	private String accountNumber;

	@JsonProperty("debitCardNumber")
	private String debitCardNumber;

	@JsonProperty("emailID")
	private String emailID;

	@JsonProperty("mobileNumber")
	private String mobileNumber;

	@JsonProperty("contDomLimit")
	private String contDomLimit;

	@JsonProperty("atmlimit")
	private String atmlimit;

	@JsonProperty("poslimit")
	private String poslimit;

	@JsonProperty("ecomlimit")
	private String ecomlimit;

	@JsonProperty("atmIntLimit")
	private String atmIntLimit;

	@JsonProperty("posIntLimit")
	private String posIntLimit;

	@JsonProperty("ecomIntLimit")
	private String ecomIntLimit;

	@JsonProperty("contIntLimit")
	private String contIntLimit;

	@JsonProperty("activatedForInternationalLimit")
	private String activatedForInternationalLimit;

	public UpdateCardLimitResponse() {
	}

	private UpdateCardLimitResponse(Builder builder) {
		this.requestId = builder.requestId;
		this.requestStatus = builder.requestStatus;
		this.accountNumber = builder.accountNumber;
		this.debitCardNumber = builder.debitCardNumber;
		this.emailID = builder.emailID;
		this.mobileNumber = builder.mobileNumber;
		this.contDomLimit = builder.contDomLimit;
		this.atmlimit = builder.atmlimit;
		this.poslimit = builder.poslimit;
		this.ecomlimit = builder.ecomlimit;
		this.atmIntLimit = builder.atmIntLimit;
		this.posIntLimit = builder.posIntLimit;
		this.ecomIntLimit = builder.ecomIntLimit;
		this.contIntLimit = builder.contIntLimit;
		this.activatedForInternationalLimit = builder.activatedForInternationalLimit;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private RequestId requestId;
		private RequestStatus requestStatus;
		private String accountNumber;
		private String debitCardNumber;
		private String emailID;
		private String mobileNumber;
		private String contDomLimit;
		private String atmlimit;
		private String poslimit;
		private String ecomlimit;
		private String atmIntLimit;
		private String posIntLimit;
		private String ecomIntLimit;
		private String contIntLimit;
		private String activatedForInternationalLimit;

		public Builder requestId(RequestId requestId) { this.requestId = requestId; return this; }
		public Builder requestStatus(RequestStatus requestStatus) { this.requestStatus = requestStatus; return this; }
		public Builder accountNumber(String accountNumber) { this.accountNumber = accountNumber; return this; }
		public Builder debitCardNumber(String debitCardNumber) { this.debitCardNumber = debitCardNumber; return this; }
		public Builder emailID(String emailID) { this.emailID = emailID; return this; }
		public Builder mobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; return this; }
		public Builder contDomLimit(String contDomLimit) { this.contDomLimit = contDomLimit; return this; }
		public Builder atmlimit(String atmlimit) { this.atmlimit = atmlimit; return this; }
		public Builder poslimit(String poslimit) { this.poslimit = poslimit; return this; }
		public Builder ecomlimit(String ecomlimit) { this.ecomlimit = ecomlimit; return this; }
		public Builder atmIntLimit(String atmIntLimit) { this.atmIntLimit = atmIntLimit; return this; }
		public Builder posIntLimit(String posIntLimit) { this.posIntLimit = posIntLimit; return this; }
		public Builder ecomIntLimit(String ecomIntLimit) { this.ecomIntLimit = ecomIntLimit; return this; }
		public Builder contIntLimit(String contIntLimit) { this.contIntLimit = contIntLimit; return this; }
		public Builder activatedForInternationalLimit(String v) { this.activatedForInternationalLimit = v; return this; }

		public UpdateCardLimitResponse build() {
			return new UpdateCardLimitResponse(this);
		}
	}

	public RequestId getRequestId() { return requestId; }
	public void setRequestId(RequestId requestId) { this.requestId = requestId; }

	public RequestStatus getRequestStatus() { return requestStatus; }
	public void setRequestStatus(RequestStatus requestStatus) { this.requestStatus = requestStatus; }

	public String getAccountNumber() { return accountNumber; }
	public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

	public String getDebitCardNumber() { return debitCardNumber; }
	public void setDebitCardNumber(String debitCardNumber) { this.debitCardNumber = debitCardNumber; }

	public String getEmailID() { return emailID; }
	public void setEmailID(String emailID) { this.emailID = emailID; }

	public String getMobileNumber() { return mobileNumber; }
	public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }

	public String getContDomLimit() { return contDomLimit; }
	public void setContDomLimit(String contDomLimit) { this.contDomLimit = contDomLimit; }

	public String getAtmlimit() { return atmlimit; }
	public void setAtmlimit(String atmlimit) { this.atmlimit = atmlimit; }

	public String getPoslimit() { return poslimit; }
	public void setPoslimit(String poslimit) { this.poslimit = poslimit; }

	public String getEcomlimit() { return ecomlimit; }
	public void setEcomlimit(String ecomlimit) { this.ecomlimit = ecomlimit; }

	public String getAtmIntLimit() { return atmIntLimit; }
	public void setAtmIntLimit(String atmIntLimit) { this.atmIntLimit = atmIntLimit; }

	public String getPosIntLimit() { return posIntLimit; }
	public void setPosIntLimit(String posIntLimit) { this.posIntLimit = posIntLimit; }

	public String getEcomIntLimit() { return ecomIntLimit; }
	public void setEcomIntLimit(String ecomIntLimit) { this.ecomIntLimit = ecomIntLimit; }

	public String getContIntLimit() { return contIntLimit; }
	public void setContIntLimit(String contIntLimit) { this.contIntLimit = contIntLimit; }

	public String getActivatedForInternationalLimit() { return activatedForInternationalLimit; }
	public void setActivatedForInternationalLimit(String v) { this.activatedForInternationalLimit = v; }

	public static class RequestId {
		@JsonProperty("codeType") private String codeType;
		@JsonProperty("cmCode") private String cmCode;
		@JsonProperty("codeDescription") private String codeDescription;

		public RequestId() {}
		private RequestId(Builder builder) { this.codeType = builder.codeType; this.cmCode = builder.cmCode; this.codeDescription = builder.codeDescription; }
		public static Builder builder() { return new Builder(); }

		public static class Builder {
			private String codeType; private String cmCode; private String codeDescription;
			public Builder codeType(String v) { this.codeType = v; return this; }
			public Builder cmCode(String v) { this.cmCode = v; return this; }
			public Builder codeDescription(String v) { this.codeDescription = v; return this; }
			public RequestId build() { return new RequestId(this); }
		}

		public String getCodeType() { return codeType; }
		public void setCodeType(String codeType) { this.codeType = codeType; }
		public String getCmCode() { return cmCode; }
		public void setCmCode(String cmCode) { this.cmCode = cmCode; }
		public String getCodeDescription() { return codeDescription; }
		public void setCodeDescription(String codeDescription) { this.codeDescription = codeDescription; }
	}

	public static class RequestStatus {
		@JsonProperty("codeType") private String codeType;
		@JsonProperty("cmCode") private String cmCode;
		@JsonProperty("codeDescription") private String codeDescription;

		public RequestStatus() {}
		private RequestStatus(Builder builder) { this.codeType = builder.codeType; this.cmCode = builder.cmCode; this.codeDescription = builder.codeDescription; }
		public static Builder builder() { return new Builder(); }

		public static class Builder {
			private String codeType; private String cmCode; private String codeDescription;
			public Builder codeType(String v) { this.codeType = v; return this; }
			public Builder cmCode(String v) { this.cmCode = v; return this; }
			public Builder codeDescription(String v) { this.codeDescription = v; return this; }
			public RequestStatus build() { return new RequestStatus(this); }
		}

		public String getCodeType() { return codeType; }
		public void setCodeType(String codeType) { this.codeType = codeType; }
		public String getCmCode() { return cmCode; }
		public void setCmCode(String cmCode) { this.cmCode = cmCode; }
		public String getCodeDescription() { return codeDescription; }
		public void setCodeDescription(String codeDescription) { this.codeDescription = codeDescription; }
	}
}
