/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.co.csir;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import java.io.IOException;
import za.co.csir.tenant.Address;
import za.co.csir.tenant.Tenant;

/**
 *
 * @author MosesGadebe
 */
public class TenantDeserilizer  extends StdDeserializer<Tenant> {

    public TenantDeserilizer() {
        this(null);
    }

    public TenantDeserilizer(Class<?> vc) {
        super(vc);
    }

    @Override
    public Tenant deserialize(JsonParser jp, DeserializationContext ctxt) 
      throws IOException, JsonProcessingException {
 
        JsonNode productNode = jp.getCodec().readTree(jp);
        Tenant tenant = new Tenant();
       // tenant.setAddress(productNode.get("address").);
        tenant.setId(productNode.get("id").asLong());
        tenant.setName(productNode.get("name").asText());
        tenant.setType(productNode.get("type").asText());
        Address ad = new Address();
      
        tenant.setUrnID(productNode.get("urnID").asText());
        		
        return tenant;
    }
}