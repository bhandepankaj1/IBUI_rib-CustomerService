package com.icici.spring.logging;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonGenerator;

import ch.qos.logback.classic.spi.ILoggingEvent;
import net.logstash.logback.composite.JsonWritingUtils;
import net.logstash.logback.composite.loggingevent.MessageJsonProvider;

@Component
public class MaskingMessageJsonProvider extends MessageJsonProvider {

    @Override
    public void writeTo(JsonGenerator generator, ILoggingEvent event) throws IOException {
        String originalMessage = event.getFormattedMessage();
        String maskedMessage = maskSensitiveData(originalMessage);
        JsonWritingUtils.writeStringField(generator, "message", maskedMessage);
    }

    public String maskSensitiveData(String message) {
        Pattern SENSITIVE_DATA_PATTERN = getCombinedPattern();
        if (message == null) {
            return null;
        }

        Matcher matcher = SENSITIVE_DATA_PATTERN.matcher(message);
        StringBuffer sb = new StringBuffer();

        while (matcher.find()) {
            String replacement = getMaskedReplacement(matcher);
            matcher.appendReplacement(sb, Matcher.quoteReplacement(replacement));
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    private String getMaskedReplacement(Matcher matcher) {
        if (matcher.group("account") != null) {
            return "XXXX" + matcher.group(2);
        }
        if (matcher.group("email") != null) {
            return "******@gmail.com";
        }
        if (matcher.group("cc") != null) {
            return "XXXX" + matcher.group(6);
        }
        if (matcher.group("aadhaar") != null) {
            return "************";
        }
        if (matcher.group("pan") != null) {
            return matcher.group(9) + "********" + matcher.group(10);
        }
        if (matcher.group("mobile") != null || matcher.group("landline") != null || matcher.group("dob") != null
                || matcher.group("pin") != null || matcher.group("passport") != null || matcher.group("dl") != null
                || matcher.group("voterid") != null) {
            return "******";
        }
        if (matcher.group("cvv") != null) {
            return "***";
        }
        if (matcher.group("tin") != null) {
            return "XXXX" + matcher.group(21);
        }
        if (matcher.group("apiKey") != null) {
            return "'apiKey' = [XXXXXXXXXXXXXXXXXXXXXXXX]";
        }
        if (matcher.group("accessToken") != null) {
            return "accessToken = xxxxxxxxxxxxxxxxxxxxxxxxxxxxx";
        }
        if (matcher.group("loanAcctNum") != null) {
            return "\\\"loanAccountNumber\\\":\\\"***************\\\"";
        }
        if (matcher.group("clientsecret") != null) {
            return "\\\"client_secret\\\":\\\"********************\\\"";
        }
        if (matcher.group("clientid") != null) {
            return "\\\"client_id\\\":\\\"********************\\\"";
        }
        return matcher.group(0);
    }

    // method for combined pattern
    public Pattern getCombinedPattern() {
        String combinedRegex = Stream.of(
                // account
                "(?<account>\\b\\d{8}(\\d{4})\\b)",

                // email
                "(?<email>\\b([\\w.%+-]+)@gmail\\.com\\b)",

                // credit card numbers: keep last 4 digits
                "(?<cc>\\b(?:\\d{4}[- ]?){3}(\\d{4})\\b)",

                // Mask Aadhaar numbers (12-digit)
                "(?<aadhaar>\\b\\d{4}[- ]?\\d{4}[- ]?\\d{4}\\b)",

                // Redact PAN (show only 1st and 10th character)
                "(?<pan>\\b([A-Z])[A-Z]{4}[0-9]{4}([A-Z])\\b)",

                // Mask Mobile Numbers
                "(?<mobile>\\b[6-9]\\d{9}\\b)",

                // Mask Landline Numbers
                "(?<landline>\\b0\\d{2,4}[- ]?\\d{6,8}\\b)",

                // Mask DOB
                "(?<dob>\\b(\\d{2}[-/]\\d{2}[-/]\\d{4}|\\d{4}-\\d{2}-\\d{2})\\b)",

                // Mask PIN Code (6-digit)
                "(?<pin>\\b\\d{6}\\b)",

                // Mask Passwords
                "(?<password>(?i)password\\s*[:=]\\s*[^\\s]+)",

                // Mask CVV (3-digit)
                "(?<cvv>\\b\\d{3}\\b)",

                // Mask Passport Number
                "(?<passport>\\b[A-Z]{1}[0-9]{7}\\b)",

                // Mask Driving Licence
                "(?<dl>\\b[A-Z]{2}\\d{2}[- ]?\\d{11,13}\\b)",

                // Mask Voter ID
                "(?<voterid>\\b[A-Z]{3}[0-9]{7}\\b)",
                "(?<apiKey>'apikey'\\s*=\\s*\\[([A-Za-z0-9$_]{40,})\\])",
                "(?<accessToken>(accessToken|accesstoken|access_token)\\s*([A-Za-z0-9$_]{40,}))",
                "(?<loanAcctNum>\\\"loanAccountNumber\\\"\\s*:\\s*\\\"([A-Za-z0-9]{5,})\\\")",
                "(?<clientsecret>\\\"client_secret\\\"\\s*:\\s*\\\"([A-Za-z0-9]{40,})\\\")",
                "(?<clientid>\\\"client_id\\\"\\s*:\\s*\\\"([A-Za-z0-9]{18,})\\\")",
                "(?<tin>\\b\\d{7}(\\d{4})\\b)").collect(Collectors.joining("|"));
        return Pattern.compile(combinedRegex, Pattern.CASE_INSENSITIVE);
    }
}