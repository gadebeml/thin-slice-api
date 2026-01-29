/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.co.csir;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import za.co.csir.asset.Asset;
import za.co.csir.tenant.Address;
import za.co.csir.tenant.AddressRepository;
import za.co.csir.tenant.Tenant;
import za.co.csir.tenant.TenantRepository;

/**
 *
 * @author MosesGadebe
 */
@Path("/tenant")
public class TenantResource {
    
     @Inject 
   TenantRepository tenantService;
     @Inject 
   AddressRepository adddres;
     
     
      @GET
    @Path("/get/{tenantID}")
    @Produces(MediaType.APPLICATION_JSON)
    public Tenant getTenant(@PathParam("tenantID")long id)
    {
        return tenantService.findById(id);
    }
    @GET
    @Path("/get/all")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Tenant> getAll()
    {
        List<Tenant> tenants = tenantService.listAll();
        
       
        return tenants;
        //return tenantService.listAll();
    }
    
    @GET
    @Path("/get/all/address")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Address> getAllAdds()
    {
        return adddres.listAll();
    }
    
    
}
