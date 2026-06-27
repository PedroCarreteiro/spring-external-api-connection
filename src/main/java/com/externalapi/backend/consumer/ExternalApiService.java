package com.externalapi.backend.consumer;

import com.externalapi.backend.client.ExternalApiResponse;
import com.externalapi.backend.client.ProtectedApiClient;
import com.externalapi.backend.client.PublicApiClient;
import com.externalapi.backend.parser.ProtectedApiResponseParser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExternalApiService {

    private final PublicApiClient publicApiClient;
    private final ProtectedApiClient protectedApiClient;
    private final ProtectedApiResponseParser parser;

    public ExternalApiResponse consumePublicApi() {

        return publicApiClient.retrieveData();

    }

    public ExternalApiResponse consumeProtectedApi(){
        String protectedApi = protectedApiClient.retrieveData();

        return parser.converter(protectedApi);
    }

}
