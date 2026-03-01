package com.icici.spring.service;

import com.icici.spring.model.CardLimitRequest;
import com.icici.spring.model.CardLimitResponse;
import com.icici.spring.model.FetchDebitCardLimitRequest;
import com.icici.spring.model.FetchDebitCardLimitResponse;
import com.icici.spring.model.UpdateCardLimitRequest;
import com.icici.spring.model.UpdateCardLimitResponse;
import com.icici.spring.model.UpdateDebitCardLimitRequest;
import com.icici.spring.model.UpdateDebitCardLimitResponse;
import com.icici.spring.model.UpgradeAtmDebitCardRequest;
import com.icici.spring.model.UpgradeAtmDebitCardResponse;
import com.icici.spring.model.UpgradeCardRequest;
import com.icici.spring.model.UpgradeCardResponse;

public interface ICardLimitService {

    CardLimitResponse getCardLimits(CardLimitRequest req, String apikey, String auth) throws Exception;

    UpdateCardLimitResponse updateCardLimits(UpdateCardLimitRequest req, String apikey, String auth) throws Exception;

    UpgradeCardResponse upgradeCard(UpgradeCardRequest req, String apikey, String auth) throws Exception;

    FetchDebitCardLimitResponse getDebitCardLimits(FetchDebitCardLimitRequest request, String apikey, String authorization) throws Exception;

    UpdateDebitCardLimitResponse updateDebitCardLimits(UpdateDebitCardLimitRequest request, String apikey, String authorization) throws Exception;

    UpgradeAtmDebitCardResponse upgradeAtmDebitCard(UpgradeAtmDebitCardRequest request, String apikey, String authorization) throws Exception;
}
