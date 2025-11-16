/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.v1.dto;

import java.util.Collection;
import model.entities.customer.Customer;
import model.entities.customer.CustomerLinks;
import model.entities.model.Capability;
import model.entities.model.License;
import model.entities.model.Model;
import model.entities.model.Provider;
import service.v1.dto.customer.CustomerDTO;
import service.v1.dto.customer.CustomerDTOWithLinks;
import service.v1.dto.customer.CustomerLinksDTO;
import service.v1.dto.model.CapabilityDTO;
import service.v1.dto.model.LicenseDTO;
import service.v1.dto.model.ModelDTO;
import service.v1.dto.model.ProviderDTO;

/**
 *
 * @author guillermo
 */
public class EntityDTOMapper {
    
    public ModelDTO map(Model m){
        Collection<CapabilityDTO> caps = m.getCapabilities()
                                         .stream().map(c -> this.map(c)).toList();
        Provider prov = m.getProvider();
        License lic = m.getLicense();

        return new ModelDTO(m.getId(), m.getName(), m.getDescription(), m.getContextLenght(),
                                    m.getQualityIndex(), m.isPriv(), m.getTrainingDate(), m.getLastUpdateDate(),
                                    m.getVersion(), m.getNumLanguages(), this.map(prov), this.map(lic),
                                    caps);
    }
    
    public CapabilityDTO map(Capability c){
        return new CapabilityDTO(c.getId(), c.getName());
    }
    
    public LicenseDTO map(License l){
        return new LicenseDTO(l.getId(), l.getName());
    }
    
    public ProviderDTO map(Provider p){
        return new ProviderDTO(p.getId(), p.getName());
    }
    
    public CustomerDTO map(Customer c){
        return new CustomerDTO(c.getId(), c.getUser());
    }

    
    public CustomerLinksDTO map(CustomerLinks c){
        return new CustomerLinksDTO(c.getModel());
    }
    
}
