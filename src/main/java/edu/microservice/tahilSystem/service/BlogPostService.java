package edu.microservice.tahilSystem.service;

import edu.microservice.tahilSystem.dto.BlogPostDTO;
import java.util.List;

public interface BlogPostService {
    List<BlogPostDTO> getAllBlogPosts();
    BlogPostDTO getBlogPostById(Long id);
    BlogPostDTO createBlogPost(BlogPostDTO blogPostDTO);
    BlogPostDTO updateBlogPost(Long id, BlogPostDTO blogPostDTO);
    void deleteBlogPost(Long id);
}
