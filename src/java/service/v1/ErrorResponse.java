/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.v1;
import jakarta.xml.bind.annotation.XmlRootElement;
/**
 *
 * @author guillermo
 */
@XmlRootElement
public class ErrorResponse {
    
    String message;
    
    public ErrorResponse(){}
    public ErrorResponse(String msg){
        this.message = msg;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }  
}
