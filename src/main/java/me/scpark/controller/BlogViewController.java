package me.scpark.controller;

import lombok.RequiredArgsConstructor;
import me.scpark.domain.Article;
import me.scpark.dto.ArticleResponse;
import me.scpark.service.BlogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RequiredArgsConstructor
@Controller
public class BlogViewController {
    private final BlogService blogService;

    @GetMapping("/articles")
    public String getArticles(Model model){
        List<Article> articles=blogService.getAll();
        model.addAttribute("articles",articles);
        return "articles";
    }
    @GetMapping("/articles/{id}")
    public String gatArticle(@PathVariable Long id,Model model){
        Article article=blogService.getById(id);
        model.addAttribute("result",article);
        return "article";
    }
    //http://localhost:8080//new-article <= 블로그 글 등록 페이지 요청
    //http://localhost:8080//new-article?id=3 <= 블로그 글 수정 페이지 요청
    @GetMapping("/new-article")
    public String newArticles(@RequestParam(required = false) Long id,Model model){
        if(id==null){//등록 요청
            model.addAttribute("article",new ArticleResponse());
        }else{//수정 페이지 요청
            Article article=blogService.getById(id);
            model.addAttribute("article",new ArticleResponse(article));
        }
        return "newArticle";
    }

}
