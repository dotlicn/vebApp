package org.example.projekatvebserver.repository.comment;

import org.example.projekatvebserver.entities.Comment;

import java.util.List;

public interface CommentRepository {
     Comment addComment (Comment comment);
     void deleteComment (int id_comment);
     List<Comment> getComments(int id_event);
     void likeComment (int id_comment);
     void dislikeComment (int id_comment);
     List<Comment> find10Comments(int id_event, int page);
}
