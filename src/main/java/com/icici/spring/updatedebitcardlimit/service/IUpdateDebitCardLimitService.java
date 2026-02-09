package com.icici.spring.updatedebitcardlimit.service;

import com.icici.spring.updatedebitcardlimit.dto.UpdateDebitCardLimitResponse;

public interface IUpdateDebitCardLimitService {

    UpdateDebitCardLimitResponse updateDebitCardLimits(String encryptedRequest, String apikey, String authorization) throws Exception;
}
