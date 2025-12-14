package edu.microservice.tahilSystem.service.impl;

import edu.microservice.tahilSystem.dto.BlogPostDTO;
import edu.microservice.tahilSystem.mapper.BlogPostMapper;
import edu.microservice.tahilSystem.model.BlogPost;
import edu.microservice.tahilSystem.repository.BlogPostRepository;
import edu.microservice.tahilSystem.service.BlogPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BlogPostServiceImpl implements BlogPostService {

    private final BlogPostRepository blogPostRepository;
    private final BlogPostMapper blogPostMapper;

    @Autowired
    public BlogPostServiceImpl(BlogPostRepository blogPostRepository, BlogPostMapper blogPostMapper) {
        this.blogPostRepository = blogPostRepository;
        this.blogPostMapper = blogPostMapper;
    }

    @Override
    public List<BlogPostDTO> getAllBlogPosts() {
        return blogPostRepository.findAll().stream()
                .map(blogPostMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public BlogPostDTO getBlogPostById(Long id) {
        return blogPostRepository.findById(id)
                .map(blogPostMapper::toDTO)
                .orElse(null);
    }

    @Override
    public BlogPostDTO createBlogPost(BlogPostDTO blogPostDTO) {
        BlogPost blogPost = blogPostMapper.toEntity(blogPostDTO);
        blogPost.setPublishDate(LocalDate.now());
        // Özet oluşturma (içeriğin ilk 150 karakteri)
        if (blogPost.getContent() != null && blogPost.getContent().length() > 150) {
            blogPost.setSummary(blogPost.getContent().substring(0, 150) + "...");
        } else {
            blogPost.setSummary(blogPost.getContent());
        }
        BlogPost savedPost = blogPostRepository.save(blogPost);
        return blogPostMapper.toDTO(savedPost);
    }

    @Override
    public BlogPostDTO updateBlogPost(Long id, BlogPostDTO blogPostDTO) {
        BlogPost existingPost = blogPostRepository.findById(id).orElse(null);
        if (existingPost != null) {
            BlogPost updatedPost = blogPostMapper.toEntity(blogPostDTO);
            updatedPost.setId(id); // ID'yi koru
            updatedPost.setPublishDate(existingPost.getPublishDate()); // Orijinal yayın tarihini koru
            if (updatedPost.getContent() != null && updatedPost.getContent().length() > 150) {
                updatedPost.setSummary(updatedPost.getContent().substring(0, 150) + "...");
            } else {
                updatedPost.setSummary(updatedPost.getContent());
            }
            return blogPostMapper.toDTO(blogPostRepository.save(updatedPost));
        }
        return null;
    }

    @Override
    public void deleteBlogPost(Long id) {
        blogPostRepository.deleteById(id);
    }
}
