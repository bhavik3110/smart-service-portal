package src.model;
public class ServiceRequest{
    private String description;
    private String status;

    
    public ServiceRequest(String description) {
        this.description = description;
        this.status = "Open";
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "ServiceRequest [description=" + description + ", status=" + status + "]";
    }

    

    

}