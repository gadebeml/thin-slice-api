/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.co.csir.asset;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author MosesGadebe
 */
@Entity
@Table(name="a_asset")
public class Asset implements Serializable 
{
   //@JsonIgnore
    @Id
    //@GeneratedValue(strategy=GenerationType.AUTO)
    @Column(name="a_asset_id", columnDefinition="numeric")
    private Long id;
    @Transient
    private String device_id;
    @Column(name="name", columnDefinition="character varying")
    private String entity_name;      
    @Transient
    private String entity_type = "asset";
    @Column(name="serno", columnDefinition="character varying")
     private String serialNumber;
    @Transient    
    private List<Relationship> static_attributes;
    @JsonIgnore
    @Column(name="ad_client_id", columnDefinition="numeric")
    private long ad_client_id;
    @JsonIgnore
    @Column(name="c_bpartner_id", columnDefinition="numeric")
    private long c_bpartner_id;    
    @OneToMany(fetch = FetchType.EAGER, cascade=CascadeType.ALL)
    @JoinColumn(name="a_asset_id", referencedColumnName="a_asset_id")
    private List<Attribute> attributes;
    @OneToMany(fetch = FetchType.EAGER, cascade=CascadeType.ALL)
    @JoinColumn(name="a_asset_id", referencedColumnName="a_asset_id")
    private List<Command> commands;

    
    public Asset() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDevice_id() {
        String name = entity_name;
        name = name.replaceAll(" ", "");
        this.device_id = name.toLowerCase() + "-" +String.valueOf(id);
        return device_id;
    }

    public void setDevice_id(String device_id) {
        String name = entity_name;
        name = name.replaceAll(" ", "");
        this.device_id = name.toLowerCase() + String.valueOf(id);
    }

    public String getEntity_name() {
        return entity_name;
    }

    public void setEntity_name(String entity_name) {
       
        this.entity_name = entity_name;
    }

    public String getEntity_type() {
        return entity_type;
    }

    public void setEntity_type(String entity_type) {
        this.entity_type = entity_type;
    }
    
    public List<Attribute> getAttributes() {
        return attributes;
    }

    public void setAttributes(List<Attribute> attributes) {
        this.attributes = attributes;
    }

    public List<Command> getCommands() {
        return commands;
    }

    public void setCommands(List<Command> commands) {
        this.commands = commands;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public List<Relationship> getStatic_attributes() {
       
         static_attributes = new ArrayList();
        
        if ( this.ad_client_id >= 0)
        {
           Relationship relation = new Relationship();
           relation.setId(this.ad_client_id);
           relation.setName("Tenant");
           relation.setRelationShipType("Asset_Owner");
           relation.setValue(relation.getValue()+""+relation.getName()+":"+relation.getId());
           static_attributes.add(relation);
        
        }
         if ( this.c_bpartner_id >= 0)
        {
           Relationship relation = new Relationship();
           relation.setId(this.ad_client_id);
           relation.setName("Busines_Partner");
           relation.setRelationShipType("Asset_leased_to");
           relation.setValue(relation.getValue()+""+relation.getName()+":"+relation.getId());
           static_attributes.add(relation);        
        }
        return static_attributes;
    }

    public void setStatic_attributes()
    {
        
            
    }

    public long getAd_client_id() {
        return ad_client_id;
    }

    public void setAd_client_id(long ad_client_id) {
        this.ad_client_id = ad_client_id;
    }

    public long getC_bpartner_id() {
        return c_bpartner_id;
    }

    public void setC_bpartner_id(long c_bpartner_id) {
        this.c_bpartner_id = c_bpartner_id;
    }

   
    
}
