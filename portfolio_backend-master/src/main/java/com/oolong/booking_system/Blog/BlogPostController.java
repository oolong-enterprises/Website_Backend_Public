package com.oolong.booking_system.Blog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blog")
public class BlogPostController {

    @Autowired
    private BlogPostService service;

    @GetMapping
    public List<BlogPost> getAll() {
        return service.getAllPosts();
    }

    @GetMapping("/{id}")
    public BlogPost getOne(@PathVariable Long id) {
        return service.getPostById(id);
    }

    @PostMapping
    public BlogPost create(@RequestBody BlogPost post) {
        return service.createPost(post);
    }

    @PutMapping("/{id}")
    public BlogPost update(@PathVariable Long id, @RequestBody BlogPost post) {
        return service.updatePost(id, post);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deletePost(id);
    }
}

