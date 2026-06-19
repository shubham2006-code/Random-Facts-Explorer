import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;


public class ApiService {

    private static final String CAT_FACT_ENDPOINT = "https://catfact.ninja/fact";
    private static final Duration REQUEST_TIMEOUT = Duration.ofSeconds(10);

    private final HttpClient httpClient;
    private final Gson gson;


    public ApiService() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(REQUEST_TIMEOUT)
                .version(HttpClient.Version.HTTP_2)
                .build();
        this.gson = new Gson();
    }

  
    public CatFact fetchRandomFact() throws ApiServiceException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(CAT_FACT_ENDPOINT))
                .timeout(REQUEST_TIMEOUT)
                .header("Accept", "application/json")
                .GET()
                .build();

        try {
            HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new ApiServiceException(
                        "API returned an unexpected status code: " + response.statusCode());
            }

            return parseResponse(response.body());

        } catch (IOException e) {
            throw new ApiServiceException(
                    "Could not reach the CatFact API. Check your internet connection.", e);
        } catch (InterruptedException e) {
            // Restore the interrupt flag so calling code / the JVM
            // can react to it correctly, then surface a clear error.
            Thread.currentThread().interrupt();
            throw new ApiServiceException("The request was interrupted before it finished.", e);
        }
    }

   
    private CatFact parseResponse(String jsonBody) throws ApiServiceException {
        try {
            CatFact fact = gson.fromJson(jsonBody, CatFact.class);

            if (fact == null || fact.getFact() == null || fact.getFact().isBlank()) {
                throw new ApiServiceException("API response did not contain a usable fact.");
            }

            return fact;

        } catch (JsonSyntaxException e) {
            throw new ApiServiceException("Received malformed JSON from the API.", e);
        }
    }

   
    public static class ApiServiceException extends Exception {
        public ApiServiceException(String message) {
            super(message);
        }

        public ApiServiceException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}