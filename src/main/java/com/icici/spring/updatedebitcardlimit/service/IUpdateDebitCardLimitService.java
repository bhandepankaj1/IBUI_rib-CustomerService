package com.icici.spring.updatedebitcardlimit.service;

import com.icici.spring.updatedebitcardlimit.dto.UpdateDebitCardLimitRequest;
import com.icici.spring.updatedebitcardlimit.dto.UpdateDebitCardLimitResponse;

public interface IUpdateDebitCardLimitService {

    UpdateDebitCardLimitResponse updateDebitCardLimits(UpdateDebitCardLimitRequest request, String apikey, String authorization) throws Exception;
}
