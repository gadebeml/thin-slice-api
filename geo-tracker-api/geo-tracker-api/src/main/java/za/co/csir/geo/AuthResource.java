/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.co.csir.geo;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/auth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AuthResource {

    @Inject
    AuthService authService;
   
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Path("helloToken")
    public String hello() {
        return "Hello tokens";
    }
    
    @POST
    @Path("/tokens")
    public Response authenticate(UserCredentials credentials) {
        return authService.authenticate(credentials);
    }
    
    @GET
    @Path("/token")
    public Response getToken() {
        String token = authService.getStoredToken();
        return Response.ok(token).build();
    }
}
