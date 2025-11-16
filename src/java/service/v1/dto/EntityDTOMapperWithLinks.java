/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.v1.dto;

import model.entities.customer.Customer;
import service.v1.dto.customer.CustomerDTOWithLinks;

/**
 *
 * @author guillermo
 */
public class EntityDTOMapperWithLinks extends EntityDTOMapper{
        
    @Override
    public CustomerDTOWithLinks map(Customer c){
        return new CustomerDTOWithLinks(c.getId(), c.getUser(), this.map(c.getLinks()));
    }
}
