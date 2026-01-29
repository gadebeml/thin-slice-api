/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.co.csir.geo;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.concurrent.TimeUnit;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Form;
import org.jboss.logging.Logger;



@ApplicationScoped
public class AuthService {
    private final String ID_SERVER_URL = "http://localhost/api/v1/auth/tokens";// "http://locahost:8080/api/v1/auth/tokens";

    private final TokenStorage tokenStorage;

    @Inject
    public AuthService(TokenStorage tokenStorage) {
        this.tokenStorage = tokenStorage;
    }

    public Response authenticate(UserCredentials credentials) {
        Client client = ClientBuilder.newBuilder()
            .connectTimeout(5, TimeUnit.SECONDS)
            .readTimeout(5, TimeUnit.SECONDS)
            .build();

        try {
             Form form = new Form();
            form.param("grant_type", "password");  // Important: password grant type
            form.param("username", credentials.getUserName());
            form.param("password", credentials.getPassword());
            Response response = client.target(ID_SERVER_URL)
                .request(MediaType.APPLICATION_JSON)
                .post(Entity.entity(form, MediaType.APPLICATION_FORM_URLENCODED_TYPE));

            // Log response status
            System.out.println("Response status: " + response.getStatus());
            Logger.getLogger(ID_SERVER_URL + "Host");
            String responseBody = null;

            // Log and store the response entity if present
            if (response.hasEntity()) {
                responseBody = response.readEntity(String.class);
                System.out.println("Response entity: " + responseBody);

                // Store the token if authentication is successful
                if (response.getStatus() == Response.Status.OK.getStatusCode()) {
                    tokenStorage.setToken(responseBody); // Adjust this if token needs extraction
                    System.out.println("Token stored: " + responseBody);
                }
            } else {
                System.out.println("No entity in response");
            }

            // Return a new response with the original response body if successful
            return responseBody != null ?
                Response.ok(responseBody, MediaType.APPLICATION_JSON).build() :
                Response.status(response.getStatus()).build();

        } catch (Exception e) {
            System.err.println("Error during authentication: " + e.getMessage());
            e.printStackTrace();
            return Response.serverError().entity("Internal server error").build();
        } finally {
            client.close();
        }
    }

    public String getStoredToken() {
        return tokenStorage.getToken();
    }
}
