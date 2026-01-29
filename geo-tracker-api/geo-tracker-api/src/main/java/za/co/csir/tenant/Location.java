/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.co.csir.tenant;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;


/**
 *
 * @author MosesGadebe
 */
@Entity
@Table(name="c_location")
public class Location 
{
    @JsonIgnore
    @Id
    @Column(name="c_location_id", columnDefinition="numeric")
    private long id;
    @Transient
    private String type="Point"; 
    @Column(name="address3", columnDefinition="character varying")
    private String coordinates;
    

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCoordinates() {
        
        if (coordinates != null)
            coordinates = "["+coordinates+"]";
        return coordinates;
    }

    public void setCoordinates(String coordinates) {
        this.coordinates = coordinates;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }     
     
}
