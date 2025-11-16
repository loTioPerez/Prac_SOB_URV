/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.v1.dto.model;

import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author guillermo
 */
@XmlRootElement
public class ModelDTO {
    private int id;
    private String name;
    private String description;
    private int contextLenght;
    private float qualityIndex;
    private boolean priv;       
    private Date trainingDate;  
    private Date lastUpdateDate ;      
    private String version;
    private int numLanguages;
    private ProviderDTO provider;    
    private LicenseDTO license;  
    private Collection<CapabilityDTO> capabilities;
    

    public ModelDTO(){}
    public ModelDTO(int id, String name, String description, int contextLenght, float qualityIndex, 
                     boolean priv, Date trainingDate, Date lastUpdateDate, String version, int numLanguages, 
                     ProviderDTO provider, LicenseDTO license, Collection<CapabilityDTO> capabilities) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.contextLenght = contextLenght;
        this.qualityIndex = qualityIndex;
        this.priv = priv;
        this.trainingDate = trainingDate;
        this.lastUpdateDate = lastUpdateDate;
        this.version = version;
        this.numLanguages = numLanguages;
        this.provider = provider;
        this.license = license;
        this.capabilities = capabilities;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getContextLenght() {
        return contextLenght;
    }

    public float getQualityIndex() {
        return qualityIndex;
    }

    public boolean isPriv() {
        return priv;
    }

    public Date getTrainingDate() {
        return trainingDate;
    }

    public Date getLastUpdateDate() {
        return lastUpdateDate;
    }

    public String getVersion() {
        return version;
    }

    public int getNumLanguages() {
        return numLanguages;
    }

    public ProviderDTO getProvider() {
        return provider;
    }

    public LicenseDTO getLicense() {
        return license;
    }

    public Collection<CapabilityDTO> getCapabilities() {
        return capabilities;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setContextLenght(int contextLenght) {
        this.contextLenght = contextLenght;
    }

    public void setQualityIndex(float qualityIndex) {
        this.qualityIndex = qualityIndex;
    }

    public void setPriv(boolean priv) {
        this.priv = priv;
    }

    public void setTrainingDate(Date trainingDate) {
        this.trainingDate = trainingDate;
    }

    public void setLastUpdateDate(Date lastUpdateDate) {
        this.lastUpdateDate = lastUpdateDate;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public void setNumLanguages(int numLanguages) {
        this.numLanguages = numLanguages;
    }

    public void setProvider(ProviderDTO provider) {
        this.provider = provider;
    }

    public void setLicense(LicenseDTO license) {
        this.license = license;
    }

    public void setCapabilities(Collection<CapabilityDTO> capabilities) {
        this.capabilities = capabilities;
    }
    
    
}
