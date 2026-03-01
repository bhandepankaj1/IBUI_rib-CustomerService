$dir = "D:\Company_Code_ICICI\++++BankAccount_Microservice++++\src\main\java\com\icici\spring\model"
$classes = @(
    'LoanAccountExcelRequest',
    'ModifyAcquaintancesRequest',
    'ModifyAcquaintancesResponse',
    'NpsFormRequest',
    'ODRDisputeFraudRequest',
    'ODRDisputeFraudResponse',
    'ODRDisputeFraudSRRequest',
    'ODRDisputeFraudSRResponse',
    'ODRDisputeRequest',
    'ODRDisputeResponse',
    'Pagination',
    'PayDirectTaxRequest',
    'PayDirectTaxResponse',
    'PromotionDetails',
    'PurposeDetail',
    'RateReloadRequest',
    'RateReloadResponse',
    'RefundConfirmationRequest',
    'RefundConfirmationResponse',
    'ShareSelfAndBenificiaryDetailsRequest',
    'ShareSelfAndBenificiaryDetailsResponse',
    'SignOnPasswordDetails',
    'Status',
    'SubmitReloadRequest',
    'SubmitReloadResponse',
    'TaxCenterRequest',
    'TaxCenterResponse',
    'TermsConditionsRequest',
    'TermsConditionsResponse',
    'Transaction',
    'TransactionRemarksDetails',
    'Transactions',
    'UpdateCsipAuthModesRequest',
    'UpdateCsipAuthModesResponse',
    'ViewStatementOfTransactionRequest',
    'ViewStatementOfTransactionResponse',
    'ViewXIRRRequest',
    'ViewXIRRResponse'
)

foreach ($c in $classes) {
    $filePath = Join-Path $dir "$c.java"
    if (-not (Test-Path $filePath)) {
        $content = @"
package com.icici.spring.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class $c {

}
"@
        Set-Content -Path $filePath -Value $content -Encoding UTF8
        Write-Host "Created $c.java"
    } else {
        Write-Host "Skipped $c.java (already exists)"
    }
}
