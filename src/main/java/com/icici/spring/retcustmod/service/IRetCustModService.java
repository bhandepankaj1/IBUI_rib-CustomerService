package com.icici.spring.retcustmod.service;

import com.icici.spring.retcustmod.dto.RetCustModRequest;
import com.icici.spring.retcustmod.dto.RetCustModResponse;

public interface IRetCustModService {

    RetCustModResponse retCustMod(RetCustModRequest request, String apikey, String authorization) throws Exception;
}
