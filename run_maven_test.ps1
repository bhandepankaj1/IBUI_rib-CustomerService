$mvn = 'C:\maven\apache-maven-3.9.6\bin\mvn.cmd'
$projDir = 'D:\Company_Code_ICICI\Pank\Fetch_Update'
$outFile = "$projDir\run_test.log"
$errFile = "$projDir\run_error.log"

$p = Start-Process -FilePath $mvn `
    -ArgumentList "-f `"$projDir\pom.xml`" test -Dtest=RetCustModServiceTest,RetCustModControllerTest" `
    -RedirectStandardOutput $outFile `
    -RedirectStandardError $errFile `
    -NoNewWindow `
    -Wait `
    -PassThru

Write-Host "Exit code: $($p.ExitCode)"
