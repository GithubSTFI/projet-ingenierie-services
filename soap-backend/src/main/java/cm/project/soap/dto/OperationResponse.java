package cm.project.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

// d:/Bureau/Dev-ing-service/soap-backend/src/main/java/cm/project/soap/dto/OperationResponse.java

@XmlRootElement(name = "OperationResponse")
@XmlAccessorType(XmlAccessType.FIELD)
public class OperationResponse {
    private boolean success;
    private String message;

    public OperationResponse() {}

    public OperationResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
