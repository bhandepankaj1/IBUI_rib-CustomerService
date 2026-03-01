Write-Host "=========================================="
Write-Host "  Testing All APIs on port 8081"
Write-Host "=========================================="

# 1. Health Check
Write-Host "`n--- 1. Health Check ---"
try {
    $r = Invoke-WebRequest -Uri 'http://localhost:8081/actuator/health' -UseBasicParsing
    Write-Host "Status: $($r.StatusCode) | Body: $([System.Text.Encoding]::UTF8.GetString($r.Content))"
} catch {
    Write-Host "FAILED: $($_.Exception.Message)"
}

# 2. v1 - Get Limits
Write-Host "`n--- 2. v1 Get Limits ---"
try {
    $body = '{"userId":"testUser","bankId":"ICICI","accountNumber":"1234567890","debitCardNumber":"4111111111111111"}'
    $r = Invoke-WebRequest -Uri 'http://localhost:8081/v1/servicerequest/banks/users/servicerequests/cardDetails/getLimits' -Method POST -Body $body -ContentType 'application/json' -Headers @{Authorization='test-token'} -UseBasicParsing
    Write-Host "Status: $($r.StatusCode) | Body: $([System.Text.Encoding]::UTF8.GetString($r.Content))"
} catch {
    $status = $_.Exception.Response.StatusCode.value__
    Write-Host "Status: $status | Error: $($_.Exception.Message)"
}

# 3. v1 - Update Limits
Write-Host "`n--- 3. v1 Update Limits ---"
try {
    $body = '{"userId":"testUser","bankId":"ICICI","accountNumber":"1234567890","debitCardNumber":"4111111111111111","limitChange":"50000","typeOflimit":"ATM"}'
    $r = Invoke-WebRequest -Uri 'http://localhost:8081/v1/servicerequest/banks/users/servicerequests/cardUpdateDetails/updateLimits' -Method POST -Body $body -ContentType 'application/json' -Headers @{Authorization='test-token'} -UseBasicParsing
    Write-Host "Status: $($r.StatusCode) | Body: $([System.Text.Encoding]::UTF8.GetString($r.Content))"
} catch {
    $status = $_.Exception.Response.StatusCode.value__
    Write-Host "Status: $status | Error: $($_.Exception.Message)"
}

# 4. v1 - Upgrade Card
Write-Host "`n--- 4. v1 Upgrade Card ---"
try {
    $body = '{"userId":"testUser","bankId":"ICICI","savingsAccNumber":"1234567890","debitCardNumber":"4111111111111111","debitCardType":"Platinum","mobileNumber":"9876543210","emailId":"test@test.com","panCardDetails":"ABCDE1234F","CardTypeRadio":"upgrade","nameOnCard":"Test User","expDebitCardType":"Gold","minorAct":"N","edcType":"chip","mode":"online","typeOfAddress":"registered"}'
    $r = Invoke-WebRequest -Uri 'http://localhost:8081/v1/servicerequest/banks/users/corpservicerequests/corpcustomdebitcards/upgraderequest' -Method POST -Body $body -ContentType 'application/json' -Headers @{Authorization='test-token'} -UseBasicParsing
    Write-Host "Status: $($r.StatusCode) | Body: $([System.Text.Encoding]::UTF8.GetString($r.Content))"
} catch {
    $status = $_.Exception.Response.StatusCode.value__
    Write-Host "Status: $status | Error: $($_.Exception.Message)"
}

# 5. v2 - Fetch Debit Card Limits (encrypted - will fail without valid encryption, but should reach controller)
Write-Host "`n--- 5. v2 Fetch Debit Card Limits ---"
try {
    $body = 'test-encrypted-payload'
    $r = Invoke-WebRequest -Uri 'http://localhost:8081/v2/servicerequest/banks/users/servicerequests/cardDetails/getLimits' -Method POST -Body $body -ContentType 'text/plain' -Headers @{Authorization='test-token'; apikey='test-key'} -UseBasicParsing
    Write-Host "Status: $($r.StatusCode) | Body: $([System.Text.Encoding]::UTF8.GetString($r.Content))"
} catch {
    $status = $_.Exception.Response.StatusCode.value__
    Write-Host "Status: $status | Reached v2 controller (encryption error expected)"
}

# 6. v2 - Update Debit Card Limits
Write-Host "`n--- 6. v2 Update Debit Card Limits ---"
try {
    $body = 'test-encrypted-payload'
    $r = Invoke-WebRequest -Uri 'http://localhost:8081/v2/servicerequest/banks/users/servicerequests/cardUpdateDetails/updateLimits' -Method POST -Body $body -ContentType 'text/plain' -Headers @{Authorization='test-token'; apikey='test-key'} -UseBasicParsing
    Write-Host "Status: $($r.StatusCode) | Body: $([System.Text.Encoding]::UTF8.GetString($r.Content))"
} catch {
    $status = $_.Exception.Response.StatusCode.value__
    Write-Host "Status: $status | Reached v2 controller (encryption error expected)"
}

# 7. v2 - Upgrade ATM Debit Card
Write-Host "`n--- 7. v2 Upgrade ATM Debit Card ---"
try {
    $body = 'test-encrypted-payload'
    $r = Invoke-WebRequest -Uri 'http://localhost:8081/v2/servicerequest/banks/users/corpservicerequests/corpcustomdebitcards/upgraderequest' -Method POST -Body $body -ContentType 'text/plain' -Headers @{Authorization='test-token'; apikey='test-key'} -UseBasicParsing
    Write-Host "Status: $($r.StatusCode) | Body: $([System.Text.Encoding]::UTF8.GetString($r.Content))"
} catch {
    $status = $_.Exception.Response.StatusCode.value__
    Write-Host "Status: $status | Reached v2 controller (encryption error expected)"
}

# 8. BankAccount - bankAccountList
Write-Host "`n--- 8. BankAccount List ---"
try {
    $body = '{"userId":"testUser","bankId":"ICICI"}'
    $r = Invoke-WebRequest -Uri 'http://localhost:8081/bankaccount/bankAccountList' -Method POST -Body $body -ContentType 'application/json' -Headers @{Authorization='test-token'} -UseBasicParsing
    Write-Host "Status: $($r.StatusCode) | Body: $([System.Text.Encoding]::UTF8.GetString($r.Content))"
} catch {
    $status = $_.Exception.Response.StatusCode.value__
    Write-Host "Status: $status | Error: $($_.Exception.Message)"
}

Write-Host "`n=========================================="
Write-Host "  API Testing Complete"
Write-Host "=========================================="
