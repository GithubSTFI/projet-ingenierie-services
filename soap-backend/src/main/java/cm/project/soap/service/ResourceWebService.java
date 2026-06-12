package cm.project.soap.service;

import cm.project.soap.dto.OperationResponse;
import cm.project.soap.dto.ResourceDto;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.List;

// d:/Bureau/Dev-ing-service/soap-backend/src/main/java/cm/project/soap/service/ResourceWebService.java

@WebService(targetNamespace = "http://soap.project.cm/resource")
public interface ResourceWebService {

    @WebMethod
    ResourceDto createResource(
            @WebParam(name = "title") String title,
            @WebParam(name = "description") String description);

    @WebMethod
    List<ResourceDto> getAllResources();

    @WebMethod
    ResourceDto getResource(@WebParam(name = "id") String id);

    @WebMethod
    ResourceDto updateResource(
            @WebParam(name = "id") String id,
            @WebParam(name = "title") String title,
            @WebParam(name = "description") String description);

    @WebMethod
    OperationResponse deleteResource(@WebParam(name = "id") String id);

    @WebMethod
    ResourceDto uploadFile(
            @WebParam(name = "id") String id,
            @WebParam(name = "fileName") String fileName,
            @WebParam(name = "fileData") byte[] fileData);
}
