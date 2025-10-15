package org.example.domaci5.repository;

import org.example.domaci5.entities.Komentar;
import org.example.domaci5.entities.Post;

import java.util.List;

public interface PostRepository {
    public Post addPost(Post post);
    public List<Post> allPosts();
    public Post findPost(int id);
    void addCommentToPost(int postId, Komentar komentar);
    List<Komentar> getCommentsForPost(int postId);
}
