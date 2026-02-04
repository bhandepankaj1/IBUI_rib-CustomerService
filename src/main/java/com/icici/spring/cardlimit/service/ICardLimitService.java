package com.icici.spring.cardlimit.service;

import com.icici.spring.cardlimit.dto.CardLimitRequest;
import com.icici.spring.cardlimit.dto.CardLimitResponse;
import com.icici.spring.cardlimit.dto.UpdateCardLimitRequest;
import com.icici.spring.cardlimit.dto.UpdateCardLimitResponse;
import com.icici.spring.cardlimit.dto.UpgradeCardRequest;
import com.icici.spring.cardlimit.dto.UpgradeCardResponse;

public interface ICardLimitService {

    CardLimitResponse getCardLimits(CardLimitRequest req, String apikey, String auth) throws Exception;

    UpdateCardLimitResponse updateCardLimits(UpdateCardLimitRequest req, String apikey, String auth) throws Exception;

    UpgradeCardResponse upgradeCard(UpgradeCardRequest req, String apikey, String auth) throws Exception;
}
