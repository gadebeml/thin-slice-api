/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.co.csir.tenant;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;


/**
 *
 * @author MosesGadebe
 */

@ApplicationScoped
@Transactional
public class TenantRepository implements PanacheRepository<Tenant>
{

    public TenantRepository() {
    }
    
   
}
