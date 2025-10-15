package org.example.projekatvebserver.repository.comment;


import org.example.projekatvebserver.entities.Comment;
import org.example.projekatvebserver.repository.MySqlAbstractRepository;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MySqlCommentRepository extends MySqlAbstractRepository implements CommentRepository {
    @Override
    public Comment addComment(Comment comment) {

        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        comment.setDate(LocalDateTime.now());
        try {
            connection = this.newConnection();
            String[] generatedColumns = {"id"};
            preparedStatement = connection.prepareStatement("INSERT INTO comments(ime_autora, tekst, datum_kreiranja, event_id, like_count, dislike_count) values (?,?,?,?,?,?)", generatedColumns);
            preparedStatement.setString(1, comment.getImeAutora());
            preparedStatement.setString(2,comment.getTekst());
            preparedStatement.setTimestamp(3, Timestamp.valueOf(comment.getDate()));
            preparedStatement.setInt(4, comment.getEventId());
            preparedStatement.setInt(5, 0);
            preparedStatement.setInt(6, 0);
            preparedStatement.executeUpdate();
            resultSet = preparedStatement.getGeneratedKeys();

            if (resultSet.next()) {
                comment.setId(resultSet.getInt(1));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeResultSet(resultSet);
            this.closeConnection(connection);
        }
        return comment;
    }

    @Override
    public void deleteComment(int id_comment) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement("DELETE FROM comments WHERE id_comment = ?");
            preparedStatement.setInt(1, id_comment);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeConnection(connection);
        }
    }

    @Override
    public List<Comment> getComments(int id_event) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Comment> comments = new ArrayList<>();
        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement(
                    "SELECT id, ime_autora, tekst, datum_kreiranja, like_count, dislike_count, event_id " +
                            "FROM comments WHERE event_id = ?"
            );
            preparedStatement.setInt(1, id_event);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Comment comment = new Comment();
                comment.setId(resultSet.getInt("id"));
                comment.setImeAutora(resultSet.getString("ime_autora"));
                comment.setTekst(resultSet.getString("tekst"));
                comment.setDate(resultSet.getTimestamp("datum_kreiranja").toLocalDateTime());
                comment.setEventId(resultSet.getInt("event_id"));
                comment.setLikeCount(resultSet.getInt("like_count"));
                comment.setDislikeCount(resultSet.getInt("dislike_count"));
                comments.add(comment);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            this.closeStatement(preparedStatement);
            this.closeResultSet(resultSet);
            this.closeConnection(connection);
        }
        return comments;
    }


    @Override
    public void likeComment(int id_comment) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement(
                    "UPDATE comments SET like_count = like_count + 1 WHERE id_comment = ?"
            );
            preparedStatement.setInt(1, id_comment);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeConnection(connection);
        }
    }

    @Override
    public void dislikeComment(int id_comment) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement(
                    "UPDATE comments SET dislike_count = dislike_count + 1 WHERE id_comment = ?"
            );
            preparedStatement.setInt(1, id_comment);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeConnection(connection);
        }
    }

    @Override
    public List<Comment> find10Comments(int id_event, int page) {
       Connection connection = null;
       PreparedStatement preparedStatement = null;
       ResultSet resultSet = null;
       List<Comment> comments = new ArrayList<>();
       int limit = 10;
       int offset = (page - 1) * limit;
       try {
           connection = this.newConnection();
           preparedStatement = connection.prepareStatement("SELECT id, ime_autora, tekst, datum_kreiranja, like_count, dislike_count, event_id " +
                   "FROM comments WHERE event_id = ? " +
                   "ORDER BY datum_kreiranja DESC " +
                   "LIMIT ? OFFSET ?");
           preparedStatement.setInt(1,id_event);
           preparedStatement.setInt(2,limit);
           preparedStatement.setInt(3,offset);
           resultSet = preparedStatement.executeQuery();

           while (resultSet.next()) {
               Comment comment = new Comment();
               comment.setId(resultSet.getInt("id"));
               comment.setImeAutora(resultSet.getString("ime_autora"));
               comment.setTekst(resultSet.getString("tekst"));
               comment.setDate(resultSet.getTimestamp("datum_kreiranja").toLocalDateTime());
               comment.setEventId(resultSet.getInt("event_id"));
               comment.setLikeCount(resultSet.getInt("like_count"));
               comment.setDislikeCount(resultSet.getInt("dislike_count"));
               comments.add(comment);
           }
       }
       catch (SQLException e) {
           e.printStackTrace();
       }
       finally {
           this.closeStatement(preparedStatement);
           this.closeResultSet(resultSet);
           this.closeConnection(connection);
       }
       return comments;
    }

}
