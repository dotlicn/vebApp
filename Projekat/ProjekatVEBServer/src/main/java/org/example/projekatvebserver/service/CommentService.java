package org.example.projekatvebserver.service;

import org.example.projekatvebserver.entities.Comment;
import org.example.projekatvebserver.repository.comment.CommentRepository;

import javax.inject.Inject;
import java.util.List;

public class CommentService {
    @Inject
    private CommentRepository commentRepository;



    public Comment addComment(Comment comment) {
        return commentRepository.addComment(comment);
    }

    public List<Comment> getComments(int id_event) {
        return commentRepository.getComments(id_event);
    }
    public void deleteComment(int id_comment) {
        commentRepository.deleteComment(id_comment);
    }
    public void likeComment(int id_comment) {
        this.commentRepository.likeComment(id_comment);
    }
    public void dislikeComment(int id_comment) {
        this.commentRepository.dislikeComment(id_comment);
    }
    public List<Comment> find10Comments(int id_event,int page) {
        return commentRepository.find10Comments(id_event,page);
    }



}
