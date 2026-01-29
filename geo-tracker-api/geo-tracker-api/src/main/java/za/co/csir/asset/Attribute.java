/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.co.csir.asset;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.io.Serializable;

/**
 *
 * @author MosesGadebe
 */
@Entity
@Table(name="a_registration")
public class Attribute implements Serializable
{
    @JsonIgnore
    @Id                  
    @Column(name="a_registration_id", columnDefinition="numeric", length = 11)
    private Integer id;
    @Column(columnDefinition="character varying", name="name")
    private String name;
    @Transient
    private String type = "TEXT";
    @Column(columnDefinition="character varying", name="description")
    private String description;
   
    public String getName() {
        return name;
    }
    public void setName(String name) {
        if(description.contains("attribute")) 
        {
          this.name = name;
        }
        else
        {
            this.name = null;           
            id = null;
            type = null;
            description = null;
        }  
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }    
}
