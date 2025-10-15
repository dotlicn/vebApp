package org.example.projekatvebserver.filters;




import org.example.projekatvebserver.service.UserService;

import javax.inject.Inject;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.Provider;
import java.io.IOException;


@Provider
public class AuthFilter implements ContainerRequestFilter {

    @Inject
    UserService userService;

    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        if(requestContext.getMethod().equals("OPTIONS")){
            return;
        }
        if (!this.isAuthRequired(requestContext)) {
            return;
        }
        String path = requestContext.getUriInfo().getPath();
        String authHeader = requestContext.getHeaderString("Authorization");
        if(authHeader == null || !authHeader.startsWith("Bearer ")) {
            requestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED).build());
            return;
        }
        String token = authHeader.replace("Bearer ", "").trim();
        try {
            if (!this.userService.isAuthorized(token)) {
                requestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED).build());
                return;
            }
            if(path.startsWith("users") && !path.equals("users/login")) {
                if(!userService.isAdmin(token)) {
                    requestContext.abortWith(Response.status(Response.Status.FORBIDDEN).build());
                    return;
                }
            }

            if(path.startsWith("events") && !requestContext.getMethod().equals("GET")) {
                if(!userService.isAuthorized(token)) {
                    requestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED).build());
                    return;
                }
            }
            if(path.startsWith("categories") && !requestContext.getMethod().equals("GET")) {
                if(!userService.isAuthorized(token)) {
                    requestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED).build());
                    return;
                }
            }



        }catch (Exception e) {
            requestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED).build());
        }
    }

    private boolean isAuthRequired(ContainerRequestContext req) {
        String path = req.getUriInfo().getPath();


        if (path.equals("users/login")) {
            return false;
        }
        if (path.startsWith("categories") && req.getMethod().equals("GET")) {
            return false;
        }
        if(path.startsWith("events") && req.getMethod().equals("GET")){
            return false;
        }


        if (path.startsWith("comments")) {
            return false;
        }
        if(path.startsWith("rsvp/events/") && req.getMethod().equals("POST")) {
            return false;
        }





        return true;
    }
}
