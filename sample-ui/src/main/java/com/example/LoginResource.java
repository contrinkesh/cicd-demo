package com.example;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/login")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class LoginResource {

	@POST
	public Response login(LoginRequest request) {

		if ("admin".equals(request.getUsername()) && "admin123".equals(request.getPassword())) {

			return Response.ok(new LoginResponse("SUCCESS", "Login Successful")).build();
		}

		return Response.status(Response.Status.UNAUTHORIZED).entity(new LoginResponse("FAILED", "Invalid Credentials"))
				.build();
	}
}