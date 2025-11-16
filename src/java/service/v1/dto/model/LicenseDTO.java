/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.v1.dto.model;

import jakarta.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author guillermo
 */
@XmlRootElement
public class LicenseDTO {
    private int id;
    private String name;
    
    public LicenseDTO(){}
    public LicenseDTO(int id, String name){
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}
