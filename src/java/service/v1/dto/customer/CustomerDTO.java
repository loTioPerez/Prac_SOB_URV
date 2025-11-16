/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.v1.dto.customer;

/**
 *
 * @author guillermo
 */
public class CustomerDTO{
     
    private int id;
    private String user;
    
    public CustomerDTO(){}
    public CustomerDTO(int id, String user){
        this.id = id;
        this.user = user;
    }

    public int getId() {
        return id;
    }

    public String getUser() {
        return user;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setUser(String user) {
        this.user = user;
    }
    
    
    
}
