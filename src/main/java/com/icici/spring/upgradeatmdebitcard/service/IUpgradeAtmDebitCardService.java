package com.icici.spring.upgradeatmdebitcard.service;

import com.icici.spring.upgradeatmdebitcard.dto.UpgradeAtmDebitCardRequest;
import com.icici.spring.upgradeatmdebitcard.dto.UpgradeAtmDebitCardResponse;

public interface IUpgradeAtmDebitCardService {

    UpgradeAtmDebitCardResponse upgradeAtmDebitCard(UpgradeAtmDebitCardRequest request, String apikey, String authorization) throws Exception;
}
