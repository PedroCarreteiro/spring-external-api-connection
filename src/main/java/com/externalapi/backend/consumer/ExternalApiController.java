package com.externalapi.backend.consumer;

import com.externalapi.backend.client.ExternalApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/external-api/")
@RequiredArgsConstructor
public class ExternalApiController {

    private final ExternalApiService externalApiService;

    @GetMapping("/public")
    public ExternalApiResponse retrievePublicApi() {

        return externalApiService.consumePublicApi();

    }

    @GetMapping("/protected")
    public ExternalApiResponse retrieveProtectedApi(){
        return externalApiService.consumeProtectedApi();
    }

}
