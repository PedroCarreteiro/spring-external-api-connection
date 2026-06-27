package com.externalapi.backend.externalApi;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mock/protected-api")
public class MockProtectedApiController {

    @GetMapping(produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> retrieveProtectedData() {

        return ResponseEntity.ok("""
                CODIGO=200
                STATUS=SUCESSO
                PRODUTO=Private Product
                """);

        /*
        return ResponseEntity.ok(
            new ProtectedApiResponse(
                200,
                "SUCESSO",
                "Private Product"
            )
        );
        */
    }

}
