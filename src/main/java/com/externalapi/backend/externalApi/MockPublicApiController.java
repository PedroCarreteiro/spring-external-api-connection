package com.externalapi.backend.externalApi;

import com.externalapi.backend.client.ExternalApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mock/public-api")
public class MockPublicApiController {

    @GetMapping
    public ResponseEntity<ExternalApiResponse> retrieveData(){

        return ResponseEntity.ok(
                new ExternalApiResponse(
                        "Public Product"
                )
        );

    }

}
