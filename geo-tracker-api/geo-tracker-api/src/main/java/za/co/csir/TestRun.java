/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package za.co.csir;

import java.util.List;
import za.co.csir.tenant.Tenant;
import za.co.csir.tenant.TenantRepository;

/**
 *
 * @author MosesGadebe
 */
public class TestRun {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        TenantRepository tent = new TenantRepository();
        List<Tenant> tenants = (List<Tenant>)tent.listAll();
        
    }
    
}
