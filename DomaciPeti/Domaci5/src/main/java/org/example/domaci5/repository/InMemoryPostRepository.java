package org.example.domaci5.repository;

import org.example.domaci5.entities.Komentar;
import org.example.domaci5.entities.Post;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;


public class InMemoryPostRepository implements PostRepository {
    private final List<Post> postovi = new CopyOnWriteArrayList<>();



    @Override
    public synchronized Post addPost(Post post) {
        Integer id = postovi.size();
        post.setId(id);
        postovi.add(Math.toIntExact(id), post);
        return post;
    }
    @Override
    public List<Post> allPosts() {
        return new ArrayList<>(postovi);
    }

    @Override
    public Post findPost(int id) {
        return postovi.get(id);
    }
    @Override
    public void addCommentToPost(int postId, Komentar komentar) {
        Post post = findPost(postId);
        if (post != null) {
            post.addKomentar(komentar);
        }
    }

    @Override
    public List<Komentar> getCommentsForPost(int postId) {
       for(Post post : postovi) {
           if (post.getId() == postId) {
               return post.getKomentari();
           }
       }
        return new ArrayList<>();
    }
}
