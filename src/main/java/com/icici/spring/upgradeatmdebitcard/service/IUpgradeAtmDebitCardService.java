package com.icici.spring.upgradeatmdebitcard.service;

import com.icici.spring.upgradeatmdebitcard.dto.UpgradeAtmDebitCardResponse;

public interface IUpgradeAtmDebitCardService {

    UpgradeAtmDebitCardResponse upgradeAtmDebitCard(String encryptedRequest, String apikey, String authorization) throws Exception;
}
