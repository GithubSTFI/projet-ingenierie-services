package cm.project.soap.config;

import cm.project.soap.service.AdminWebService;
import cm.project.soap.service.AuthWebService;
import cm.project.soap.service.ResourceWebService;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// d:/Bureau/Dev-ing-service/soap-backend/src/main/java/cm/project/soap/config/CxfConfig.java

@Configuration
public class CxfConfig {

    private final Bus bus;
    private final AuthWebService authWebService;
    private final ResourceWebService resourceWebService;
    private final AdminWebService adminWebService;

    public CxfConfig(Bus bus, AuthWebService authWebService, ResourceWebService resourceWebService, AdminWebService adminWebService) {
        this.bus = bus;
        this.authWebService = authWebService;
        this.resourceWebService = resourceWebService;
        this.adminWebService = adminWebService;
    }

    @Bean
    public Endpoint authEndpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, authWebService);
        endpoint.publish("/auth"); // L'URL finale sera http://localhost:8081/ws/auth
        return endpoint;
    }

    @Bean
    public Endpoint resourceEndpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, resourceWebService);
        endpoint.publish("/resource"); // L'URL finale sera http://localhost:8081/ws/resource
        return endpoint;
    }

    @Bean
    public Endpoint adminEndpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, adminWebService);
        endpoint.publish("/admin"); // L'URL finale sera http://localhost:8081/ws/admin
        return endpoint;
    }
}
