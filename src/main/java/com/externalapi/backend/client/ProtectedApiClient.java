package com.externalapi.backend.client;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class ProtectedApiClient {

    @Value("${external.protected-api.url}")
    private String url;

    @Value("${external.protected-api.username}")
    private String user;

    @Value("${external.protected-api.password}")
    private String password;

    private final RestClient restClient;

    public String retrieveData() {

        return restClient.get()
                .uri(url)
                .headers(h -> h.setBasicAuth(user, password))
                .retrieve()
                .body(String.class);

        /*
        return restClient.get()
                .uri(url)
                .headers(h -> h.setBasicAuth(user, password))
                .retrieve()
                .body(ProdutoResponse.class);
        */

    }

}
