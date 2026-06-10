package com.nttdata.apps.apidemo.resources;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

@Path("/api/customers")
public class CustomerResource {

    @GET
    public Response hello() {
        return Response
                .ok("Holi")
                .build();
    }
}
