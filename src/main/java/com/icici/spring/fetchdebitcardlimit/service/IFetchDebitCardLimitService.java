package com.icici.spring.fetchdebitcardlimit.service;

import com.icici.spring.fetchdebitcardlimit.dto.FetchDebitCardLimitRequest;
import com.icici.spring.fetchdebitcardlimit.dto.FetchDebitCardLimitResponse;

public interface IFetchDebitCardLimitService {

    FetchDebitCardLimitResponse getDebitCardLimits(FetchDebitCardLimitRequest request, String apikey, String authorization) throws Exception;
}
