package za.co.csir.geo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author MosesGadebe
 */
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;

public class UserCredentials implements Serializable{

    @JsonProperty("userName") // Use JsonProperty to specify JSON field name
    private String userName = "SuperUser";

    @JsonProperty("password")
    private String password="System";

    // Constructors
    public UserCredentials() {}

    public UserCredentials(String userName, String password) {
        this.userName = userName;
        this.password = password;
    }

    // Getters and Setters
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
