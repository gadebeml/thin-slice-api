/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.co.csir.asset;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 *
 * @author MosesGadebe
 */
public class Relationship 
{
    @JsonIgnore
    private long id;
    private String name;
    private String type = "Relationship";
    private String value="urn:ngsi-ld:";
    private String relationShipType;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }  

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getValue() {
        
        return value;
    }

    public void setValue(String value) {
        this.value = value ;
    }

    public String getRelationShipType() {
         
        return relationShipType;
    }

    public void setRelationShipType(String relationShipType) {
        this.relationShipType = relationShipType;
    }
   
    
    
}
