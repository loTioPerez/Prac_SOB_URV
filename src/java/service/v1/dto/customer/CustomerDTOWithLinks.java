/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.v1.dto.customer;

import jakarta.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author guillermo
 */
@XmlRootElement
public class CustomerDTOWithLinks extends CustomerDTO{
    private CustomerLinksDTO links;
    
    public CustomerDTOWithLinks(){}
    public CustomerDTOWithLinks(int id, String user, CustomerLinksDTO links){
        super(id, user);
        this.links = links;
    }

    public CustomerLinksDTO getLinks() {
        return links;
    }

    public void setLinks(CustomerLinksDTO links) {
        this.links = links;
    }
    
    
}
