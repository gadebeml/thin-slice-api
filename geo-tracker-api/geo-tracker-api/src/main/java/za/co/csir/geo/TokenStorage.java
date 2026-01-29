/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.co.csir.geo;


import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TokenStorage {
    private String token;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public boolean isTokenPresent() {
        return token != null && !token.isEmpty();
    }
}
