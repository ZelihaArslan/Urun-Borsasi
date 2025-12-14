package edu.microservice.tahilSystem.mapper;

import edu.microservice.tahilSystem.dto.BlogPostDTO;
import edu.microservice.tahilSystem.model.BlogPost;
import org.springframework.stereotype.Component;

@Component
public class BlogPostMapper {

    public BlogPostDTO toDTO(BlogPost blogPost) {
        if (blogPost == null) {
            return null;
        }
        BlogPostDTO dto = new BlogPostDTO();
        dto.setId(blogPost.getId());
        dto.setTitle(blogPost.getTitle());
        dto.setContent(blogPost.getContent());
        dto.setFirstName(blogPost.getFirstName());
        dto.setLastName(blogPost.getLastName());
        dto.setEmail(blogPost.getEmail());
        dto.setGender(blogPost.getGender());
        dto.setPublishDate(blogPost.getPublishDate());
        dto.setImagePath(blogPost.getImagePath());
        dto.setSummary(blogPost.getSummary());
        return dto;
    }

    public BlogPost toEntity(BlogPostDTO dto) {
        if (dto == null) {
            return null;
        }
        BlogPost blogPost = new BlogPost();
        blogPost.setId(dto.getId());
        blogPost.setTitle(dto.getTitle());
        blogPost.setContent(dto.getContent());
        blogPost.setFirstName(dto.getFirstName());
        blogPost.setLastName(dto.getLastName());
        blogPost.setEmail(dto.getEmail());
        blogPost.setGender(dto.getGender());
        blogPost.setPublishDate(dto.getPublishDate());
        blogPost.setImagePath(dto.getImagePath());
        blogPost.setSummary(dto.getSummary());
        return blogPost;
    }
}
