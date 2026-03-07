package org.testing;

import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.SecurityContext;

@Path("/api")
public class DemoResource {

    @GET
    @Path("/public")
    @PermitAll
    public String publicEndpoint() {
        return "Public endpoint, all users can access it";
    }

    @GET
    @Path("/private")
    @RolesAllowed("APP_USER")
    @Produces(MediaType.TEXT_PLAIN)
    public String privateEndpoint(@Context SecurityContext securityContext) {
        return "Private endpoint, only authenticated users can access it: "+ securityContext.getUserPrincipal().getName();
    }
}
