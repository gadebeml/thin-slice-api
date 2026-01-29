/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.co.csir.tenant;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.io.Serializable;
import java.util.List;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;



/**
 *
 * @author MosesGadebe
 */
@Entity
@Table(name="c_location")
public class Address implements Serializable{
         
    @JsonIgnore
    @Id  
    @Column(name="c_location_id", columnDefinition="numeric")
    private long id;
    //Either residential, business, plot, street, postal, government
    @Column(name="address4", columnDefinition="character varying")
    private String typeOfAddress;
    @Column(name="address1", columnDefinition="character varying")
    private String streetAddress;
    @Column(name="city", columnDefinition="character varying")
    private String addressRegion;  
    @Column(name="postal", columnDefinition="character varying")
    private String areaCode;       
    @Column(name="ad_client_id", columnDefinition="numeric", length = 11,insertable=false, updatable=false)
    private long idClient;
    @Transient
    private String type = "geo:json";
   /* @OneToOne(cascade = CascadeType.ALL, fetch=FetchType.EAGER)
    @JoinColumn(name="c_location_id", referencedColumnName="c_location_id")
    private Location location;
    */
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public String getAddressRegion() {
        return addressRegion;
    }

    public void setAddressRegion(String addressRegion) {
        this.addressRegion = addressRegion;
    }

    public String getAreaCode() {
        return areaCode;
    }

    public void setAreaCode(String areaCode) {
        this.areaCode = areaCode;
    }


    public long getIdClient() {
        return idClient;
    }

    public void setIdClient(long idClient) {
        this.idClient = idClient;
    }

   /* public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
*/
    public String getTypeOfAddress() {
        return typeOfAddress;
    }

    public void setTypeOfAddress(String typeOfAddress) {
        this.typeOfAddress = typeOfAddress;
    }

   

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    

}
