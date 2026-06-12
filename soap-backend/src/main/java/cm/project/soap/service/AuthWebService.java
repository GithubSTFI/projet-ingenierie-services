package cm.project.soap.service;

import cm.project.soap.dto.LoginResponseDto;
import cm.project.soap.dto.OperationResponse;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

// d:/Bureau/Dev-ing-service/soap-backend/src/main/java/cm/project/soap/service/AuthWebService.java

@WebService(targetNamespace = "http://soap.project.cm/auth")
public interface AuthWebService {

    @WebMethod
    OperationResponse register(
            @WebParam(name = "username") String username,
            @WebParam(name = "email") String email,
            @WebParam(name = "password") String password);

    @WebMethod
    LoginResponseDto login(
            @WebParam(name = "username") String username,
            @WebParam(name = "password") String password);
}
