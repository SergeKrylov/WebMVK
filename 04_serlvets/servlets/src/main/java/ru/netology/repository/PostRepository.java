package ru.netology.repository;

import org.springframework.stereotype.Repository;
import ru.netology.exception.NotFoundException;
import ru.netology.model.Post;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

// Stub
@Repository
public class PostRepository {

    private final ConcurrentMap<Long, Post> posts = new ConcurrentHashMap<>();

    private final AtomicLong idCounter = new AtomicLong(0);

    public List<Post> all() {

        return new ArrayList<>(posts.values());
    }

    public Optional<Post> getById(long id) {

        return Optional.ofNullable(posts.get(id));
    }

    public Post save(Post post) {

        if (post.getId() == 0) {
            long newId = idCounter.incrementAndGet();
            post.setId(newId);
            posts.put(newId, post);
            return post;
        }

        Post updatedPost = posts.computeIfPresent(post.getId(), (id, oldPost) -> {
            oldPost.setContent(post.getContent());
            return oldPost;
        });
        if (updatedPost == null) {
            throw new NotFoundException("Post with id " + post.getId() + " not found");
        }

        return updatedPost;
    }

    public void removeById(long id) {
        if (posts.remove(id) == null) {
            throw new Error("Not found");
        }
    }
}
