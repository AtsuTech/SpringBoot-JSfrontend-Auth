package com.project.backend.web;

import org.springframework.web.bind.annotation.GetMapping; // Adress for Get request
import org.springframework.web.bind.annotation.RestController; // Marks this class as a RESTful web service controlle
import com.project.backend.domain.Post; // Call Post DB Model
import com.project.backend.domain.PostRepository;

@RestController
public class PostController {

    //inject(DI) PostRepository
    private final PostRepository repository; // to be able to return posts from DB

    //constructor
    public PostController(PostRepository repository){
        this.repository = repository;
    }

    //[end point URL] return all posts
    @GetMapping("/posts")
    public Iterable<Post> getPosts(){
        return repository.findAll();
    }

    
}
