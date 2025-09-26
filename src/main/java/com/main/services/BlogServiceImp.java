package com.main.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.main.entities.Blog;
import com.main.repositories.BlogRepository;

@Service
public class BlogServiceImp implements BlogService {
	
	@Autowired
	private BlogRepository blogRepository;

	@Override
	public Blog createBlog(Blog blog) {
		return blogRepository.save(blog);
	}
	
	@Override
    public List<Blog> getAllBlogs() {
        return blogRepository.findAll(Sort.by("pid"));
    }

	@Override
	public Optional<Blog> getBlogById(int id) {
		return blogRepository.findById(id);
	}

	@Override
	public Blog updateBlog(int id, Blog blog) {
		Blog existingBlog = blogRepository.findById(id).orElse(null);
		if(existingBlog!=null) {
			blog.setPid(id);
			return blogRepository.save(blog);
		}else {
			throw new RuntimeException("Blog not found with ID: "+id);
		}
	      
	}

	@Override
	public void deleteBlog(int id) {
		blogRepository.deleteById(id);
	}
	
	

}
