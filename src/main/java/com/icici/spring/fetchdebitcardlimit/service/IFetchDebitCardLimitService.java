package com.icici.spring.fetchdebitcardlimit.service;

import com.icici.spring.fetchdebitcardlimit.dto.FetchDebitCardLimitResponse;

public interface IFetchDebitCardLimitService {

    FetchDebitCardLimitResponse getDebitCardLimits(String encryptedRequest, String apikey, String authorization) throws Exception;
}
