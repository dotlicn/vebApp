package org.example.projekatvebserver.resources;


import org.example.projekatvebserver.entities.Comment;
import org.example.projekatvebserver.service.CommentService;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/comments")
public class CommentResource {
    @Inject
    private CommentService commentService;

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Comment addComment(Comment comment ) {return this.commentService.addComment(comment);}

    @GET
    @Path("/event/{eventId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Comment> getComments(@PathParam("eventId") int eventId, @QueryParam("page") int page) {
        return this.commentService.find10Comments(eventId, page);
    }

    @DELETE
    @Path("/{commentId}")
    public void deleteComment(@PathParam("commentId") int commentId) {
        this.commentService.deleteComment(commentId);
    }

    @POST
    @Path("/{commentId}/like")
    public void likeComment(@PathParam("commentId") int commentId) {
        this.commentService.likeComment(commentId);
    }

    @POST
    @Path("/{commentId}/dislike")
    public void dislikeComment(@PathParam("commentId") int commentId) {
        this.commentService.dislikeComment(commentId);
    }

}
