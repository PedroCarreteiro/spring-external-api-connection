package com.externalapi.backend.product;

import java.util.UUID;

public record ProductResponse(

        UUID id,

        String name

) {
}
