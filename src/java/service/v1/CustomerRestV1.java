/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.v1;

import authn.Secured;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import model.entities.customer.Customer;
import service.entitiesServices.CustomerService;
import service.v1.dto.EntityDTOMapper;
import service.v1.dto.EntityDTOMapperWithLinks;
import service.v1.dto.customer.CustomerDTO;
import service.v1.dto.customer.CustomerDTOWithLinks;

/**
 *
 * @author guillermo
 */
@Stateless
@Path("v1/customer")
public class CustomerRestV1 {
    
    @PersistenceContext(unitName = "homework1")
    private EntityManager em;    
    
    @GET
    @Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    public Response find() {
        EntityDTOMapper mapper = new EntityDTOMapper();
        CustomerService cs = new CustomerService(em);
        
        List<CustomerDTO> custs = cs.findAll().stream().map(c -> mapper.map(c)).toList();
        return Response.ok().entity(custs).build();
    }
    
    @GET
    @Path("{id}")
    @Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    public Response find(@PathParam("id") int id) {

        EntityDTOMapperWithLinks mapper = new EntityDTOMapperWithLinks();   
        
        CustomerService cs = new CustomerService(em);
        Customer cust = cs.findById(id);
        if(cust == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok().entity(mapper.map(cust)).build();
    }
}
