/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.co.csir.tenant;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.hibernate.annotations.Type;
import za.co.csir.TenantDeserilizer;


/**
 *
 * @author MosesGadebe
 */
@Entity
@Table(name="ad_client")
@JsonDeserialize(using = TenantDeserilizer.class)
public class Tenant implements Serializable
{       
    
    @JsonIgnore
    @Id                  
    @Column(name="ad_client_id", columnDefinition="numeric", length = 11)
    //@JdbcTypeCode(java.sql.Types.NUMERIC)
    private Long id;
    @Transient
    private String urnID;
    @Transient
    private String type="Tenant";
    @Column(columnDefinition="character varying", name="name")
    private String name;
    @Column(columnDefinition="character varying", name="requestemail")
    private String email;
    @Column(columnDefinition="character varying", name="ad_client_uu")
    private String tenant_client_id;
    
    //@OneToMany(cascade = CascadeType.ALL, fetch=FetchType.EAGER)
    @OneToOne(cascade = CascadeType.ALL, fetch=FetchType.EAGER)
    @JoinColumn(name="ad_client_id", referencedColumnName="ad_client_id")       
    private Address address;
        
    public Long getId() {
        return id ;
    }

    public void setId(Long id) {
        this.id = id;
    }
            
          

    public String getUrnID() {
        return urnID = "urn:ngsi-ld:"+type + ":" + type + "-"+ id ;
    }

    public void setUrnID(String urnID) {
        this.urnID = urnID;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

   /* public List<Address> getAddress() {
       
        int i = 0;
        for(Address addre: address)
        {
            if (addre.getLocation().getCoordinates() == null)
            {
              //address.;
               // address.add(i, new Address());
            }
            i++;
        }
        
        return address;
    }

    public void setAddress(List<Address> address) {
        this.address = address;
    }
  */    

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTenant_client_id() {
        return tenant_client_id;
    }

    public void setTenant_client_id(String tenant_client_id) {
        this.tenant_client_id = tenant_client_id;
    }
        
}
