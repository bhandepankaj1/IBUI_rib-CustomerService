Write-Host "=========================================="
Write-Host "  Testing v2 APIs with correct UAT API Key"
Write-Host "=========================================="

$apiKey = "11d9fSFdkAzxfgQTCrQGOU6Fym7gp6Cwbt08tIIHATw2wjk"
$authToken = "Bearer test-auth-token"

Write-Host "`n--- 1. v2 Fetch Debit Card Limits ---"
Write-Host "POST /v2/.../cardDetails/getLimits"
try {
    $r = Invoke-WebRequest -Uri 'http://localhost:8081/v2/servicerequest/banks/users/servicerequests/cardDetails/getLimits' -Method POST -Body 'test-encrypted-payload' -ContentType 'text/plain' -Headers @{Authorization=$authToken; apikey=$apiKey} -UseBasicParsing
    Write-Host "Status: $($r.StatusCode)"
    Write-Host "Body: $([System.Text.Encoding]::UTF8.GetString($r.Content))"
} catch {
    $status = $_.Exception.Response.StatusCode.value__
    try {
        $stream = $_.Exception.Response.GetResponseStream()
        $reader = New-Object System.IO.StreamReader($stream)
        $body = $reader.ReadToEnd()
        Write-Host "Status: $status"
        Write-Host "Body: $body"
    } catch {
        Write-Host "Status: $status | Error: $($_.Exception.Message)"
    }
}

Write-Host "`n--- 2. v2 Update Debit Card Limits ---"
Write-Host "POST /v2/.../cardUpdateDetails/updateLimits"
try {
    $r = Invoke-WebRequest -Uri 'http://localhost:8081/v2/servicerequest/banks/users/servicerequests/cardUpdateDetails/updateLimits' -Method POST -Body 'test-encrypted-payload' -ContentType 'text/plain' -Headers @{Authorization=$authToken; apikey=$apiKey} -UseBasicParsing
    Write-Host "Status: $($r.StatusCode)"
    Write-Host "Body: $([System.Text.Encoding]::UTF8.GetString($r.Content))"
} catch {
    $status = $_.Exception.Response.StatusCode.value__
    try {
        $stream = $_.Exception.Response.GetResponseStream()
        $reader = New-Object System.IO.StreamReader($stream)
        $body = $reader.ReadToEnd()
        Write-Host "Status: $status"
        Write-Host "Body: $body"
    } catch {
        Write-Host "Status: $status | Error: $($_.Exception.Message)"
    }
}

Write-Host "`n--- 3. v2 Upgrade ATM Debit Card ---"
Write-Host "POST /v2/.../corpcustomdebitcards/upgraderequest"
try {
    $r = Invoke-WebRequest -Uri 'http://localhost:8081/v2/servicerequest/banks/users/corpservicerequests/corpcustomdebitcards/upgraderequest' -Method POST -Body 'test-encrypted-payload' -ContentType 'text/plain' -Headers @{Authorization=$authToken; apikey=$apiKey} -UseBasicParsing
    Write-Host "Status: $($r.StatusCode)"
    Write-Host "Body: $([System.Text.Encoding]::UTF8.GetString($r.Content))"
} catch {
    $status = $_.Exception.Response.StatusCode.value__
    try {
        $stream = $_.Exception.Response.GetResponseStream()
        $reader = New-Object System.IO.StreamReader($stream)
        $body = $reader.ReadToEnd()
        Write-Host "Status: $status"
        Write-Host "Body: $body"
    } catch {
        Write-Host "Status: $status | Error: $($_.Exception.Message)"
    }
}

Write-Host "`n=========================================="
Write-Host "  v2 API Testing Complete"
Write-Host "=========================================="
Write-Host ""
Write-Host "EXPECTED RESULTS:"
Write-Host "  - Filter PASSED (correct apikey used)"
Write-Host "  - 500 with decryption error = Controller reached, encryption flow working"
Write-Host "  - With real RSA-encrypted payload, full flow would complete"
