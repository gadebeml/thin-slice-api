/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.co.csir;

import io.quarkus.logging.Log;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import za.co.csir.asset.Asset;
import za.co.csir.asset.AssetService;


/**
 *
 * @author MosesGadebe
 */
@Path("/asset")

public class AssetResource 
{
    @Inject
    AssetService assetService;
    
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello from Quarkus REST";
    }
    @GET
    @Path("/get/{assetID}")
    @Produces(MediaType.APPLICATION_JSON)
    public Asset getAsset(@PathParam("assetID")long id)
    {
        return assetService.findById(id);
    }
    
    @POST
    @Path("/store")
    @Produces(MediaType.TEXT_PLAIN)
    @Consumes(MediaType.APPLICATION_JSON)
    public String storeAsset(Asset asset)
    {
        assetService.persist(asset);
        return "Record is inserted";
    }
    
    @GET
    @Path("/get/all")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Asset> getAll()
    {
        
        List<Asset> list = assetService.listAll();
        Log.info("Asset list " + list.size());
        return list;
    }    
    
}
