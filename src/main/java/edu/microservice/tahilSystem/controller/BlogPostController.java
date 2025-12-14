package edu.microservice.tahilSystem.controller;

import edu.microservice.tahilSystem.config.AppConfig;
import edu.microservice.tahilSystem.dto.BlogPostDTO;
import edu.microservice.tahilSystem.service.BlogPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
@RequestMapping("/blog")
public class BlogPostController {

    private final BlogPostService blogPostService;

    @Autowired
    public BlogPostController(BlogPostService blogPostService) {
        this.blogPostService = blogPostService;
    }

    @GetMapping
    public String getBlogList(Model model) {
        model.addAttribute("posts", blogPostService.getAllBlogPosts());
        return "blog";
    }

    @GetMapping("/{id}")
    public String getBlogPostDetail(@PathVariable Long id, Model model) {
        BlogPostDTO post = blogPostService.getBlogPostById(id);
        if (post != null) {
            model.addAttribute("post", post);
            return "blog-detail";
        }
        return "redirect:/blog";
    }

    @GetMapping("/new")
    public String showNewPostForm(Model model) {
        model.addAttribute("post", new BlogPostDTO());
        return "blog-form";
    }

    @PostMapping("/save")
    public String savePost(@ModelAttribute("post") BlogPostDTO postDTO, 
                           @RequestParam("imageFile") MultipartFile file) throws IOException {
        
        if (!file.isEmpty()) {
            String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            
            // Dış klasör yolunu kullan
            Path uploadPath = Paths.get(AppConfig.UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            
            Path fileNameAndPath = Paths.get(AppConfig.UPLOAD_DIR, fileName);
            Files.write(fileNameAndPath, file.getBytes());
            
            postDTO.setImagePath("/images/" + fileName);
        } else {
            if (postDTO.getId() != null) {
                BlogPostDTO existingPost = blogPostService.getBlogPostById(postDTO.getId());
                if (existingPost != null) {
                    postDTO.setImagePath(existingPost.getImagePath());
                }
            }
        }

        if (postDTO.getId() == null) {
            blogPostService.createBlogPost(postDTO);
        } else {
            blogPostService.updateBlogPost(postDTO.getId(), postDTO);
        }
        return "redirect:/blog";
    }

    @GetMapping("/edit/{id}")
    public String showEditPostForm(@PathVariable Long id, Model model) {
        BlogPostDTO post = blogPostService.getBlogPostById(id);
        if (post != null) {
            model.addAttribute("post", post);
            return "blog-form";
        }
        return "redirect:/blog";
    }

    @GetMapping("/delete/{id}")
    public String deletePost(@PathVariable Long id) {
        blogPostService.deleteBlogPost(id);
        return "redirect:/blog";
    }
}
