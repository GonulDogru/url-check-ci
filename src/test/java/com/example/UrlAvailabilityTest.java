
package com.example;

import org.junit.jupiter.api.Test;
import java.net.HttpURLConnection;
import java.net.URL;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UrlAvailabilityTest {

    @Test
    void exampleComShouldBeReachable() throws Exception {

        URL url = new URL("https://example.com");
        HttpURLConnection connection =
                (HttpURLConnection) url.openConnection();

        connection.setRequestMethod("GET");
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);

        int responseCode = connection.getResponseCode();

        assertTrue(
                responseCode >= 200 && responseCode < 400,
                "URL erişilemez! HTTP Kod: " + responseCode
        );
    }
}
