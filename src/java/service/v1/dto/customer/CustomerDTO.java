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
public class CustomerDTO {
  
    private int id;
    private String user;
    private CustomerLinksDTO links;
    
    public CustomerDTO(){}
    public CustomerDTO(int id, String user, CustomerLinksDTO links){
        this.id = id;
        this.user = user;
        this.links = links;
    }

    public int getId() {
        return id;
    }

    public String getUser() {
        return user;
    }

    public CustomerLinksDTO getLinks() {
        return links;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public void setLinks(CustomerLinksDTO links) {
        this.links = links;
    }
    
    
}
