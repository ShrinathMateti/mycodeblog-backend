package com.main.services;

import java.util.List;
import java.util.Optional;

import com.main.entities.Blog;

public interface BlogService {

	 public Blog createBlog(Blog blog);
	 
	 public List<Blog> getAllBlogs();
	 
	 public Optional<Blog> getBlogById(int blogId);
	 
	 public Blog updateBlog(int blogId,Blog blog);
	 
	 public void deleteBlog(int blogId);
	
}
