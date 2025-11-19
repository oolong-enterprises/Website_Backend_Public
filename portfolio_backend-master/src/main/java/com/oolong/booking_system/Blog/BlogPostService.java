package com.oolong.booking_system.Blog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BlogPostService {

    @Autowired
    private BlogPostRepository repo;

    public List<BlogPost> getAllPosts() {
        return repo.findAll();
    }

    public BlogPost getPostById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public BlogPost createPost(BlogPost post) {
        post.setCreatedAt(LocalDateTime.now());
        post.setUpdatedAt(LocalDateTime.now());
        return repo.save(post);
    }

    public BlogPost updatePost(Long id, BlogPost post) {
        BlogPost existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setTitle(post.getTitle());
            existing.setContent(post.getContent());
            existing.setUpdatedAt(LocalDateTime.now());
            return repo.save(existing);
        }
        return null;
    }

    public void deletePost(Long id) {
        repo.deleteById(id);
    }
}
