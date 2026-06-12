package cm.project.soap.service;

import cm.project.soap.dto.OperationResponse;
import cm.project.soap.dto.UserDto;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.List;

// d:/Bureau/Dev-ing-service/soap-backend/src/main/java/cm/project/soap/service/AdminWebService.java

@WebService(targetNamespace = "http://soap.project.cm/admin")
public interface AdminWebService {

    @WebMethod
    List<UserDto> getAllUsers();

    @WebMethod
    UserDto getUser(@WebParam(name = "id") String id);

    @WebMethod
    OperationResponse updateUserRole(
            @WebParam(name = "id") String id,
            @WebParam(name = "role") String role);

    @WebMethod
    OperationResponse deleteUser(@WebParam(name = "id") String id);
}
