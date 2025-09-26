package com.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.main.entities.Blog;
import com.main.services.BlogService;

@RestController
public class MyCodeBlogController {

	@Autowired
	private BlogService blogService;
	
	@GetMapping("/")
	public String home() {
		return "<h1>MyCodeBlog Blog RestAPI</h1>";
	}
	
	@PostMapping("/blog")
	public Blog createBlog(@RequestBody Blog blog){
		return blogService.createBlog(blog);
	}
	
	@GetMapping("/blogs")
	public List<Blog> getBlogs() {
		return blogService.getAllBlogs();
	}
	
	@GetMapping("/blog/{blogId}")
	public ResponseEntity<Blog> getBlog(@PathVariable int blogId){
		Blog blog = blogService.getBlogById(blogId).orElse(null);
		if(blog !=null) {
			return ResponseEntity.ok().body(blog);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PutMapping("/blog/{blogId}")
	public ResponseEntity<Blog> updateBlog(@PathVariable int blogId,@RequestBody Blog blog ){
		Blog updateBlog = blogService.updateBlog(blogId,blog);
		if(updateBlog!=null) {
			return ResponseEntity.ok().body(updateBlog);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/blog/{blogId}")
	public ResponseEntity<Void> deleteBlog(@PathVariable int blogId){
		blogService.deleteBlog(blogId);
		return ResponseEntity.noContent().build();
	}
}
