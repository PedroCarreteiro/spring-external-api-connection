package com.externalapi.backend.parser;

import com.externalapi.backend.client.ExternalApiResponse;
import org.springframework.stereotype.Component;

@Component
public class ProtectedApiResponseParser {

    public ExternalApiResponse converter(String text) {
        String name = "";

        for (String line : text.split("\\R")) {
            String[] parts = line.split("=", 2);

            if (parts.length != 2) {
                continue;
            }

            String key = parts[0].trim();
            String value = parts[1].trim();

            switch (key) {
                case "PRODUTO" -> name = value;
            }
        }

        return new ExternalApiResponse(name);

    }

}
