package com.externalapi.backend.client;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class PublicApiClient {

    @Value("${external.public-api.url}")
    private String url;

    private final RestClient restClient;

    public ExternalApiResponse retrieveData() {

        return restClient.get()

                .uri(url)

                .retrieve()

                .body(ExternalApiResponse.class);
    }

}
