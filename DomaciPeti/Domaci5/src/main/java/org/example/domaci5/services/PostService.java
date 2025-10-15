package org.example.domaci5.services;

import org.example.domaci5.entities.Komentar;
import org.example.domaci5.entities.Post;
import org.example.domaci5.repository.PostRepository;

import javax.inject.Inject;
import java.util.List;

public class PostService {

    public PostService() {
        System.out.println(this);
    }

    @Inject
    private PostRepository postrepository;
    public Post addPost(Post post) {
        return this.postrepository.addPost(post);
    }
    public List<Post> allPosts() {
        return this.postrepository.allPosts();
    }
    public Post findPost(int id) {
        return this.postrepository.findPost(id);
    }
    public void addCommentToPost(int postId, Komentar komentar) {
        this.postrepository.addCommentToPost(postId, komentar);
    }
    public List<Komentar> getCommentsForPost(int postId) {
        return this.postrepository.getCommentsForPost(postId);

    }
}
