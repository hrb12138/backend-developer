package me.scpark.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import me.scpark.domain.Article;

@Getter
@NoArgsConstructor
public class ArticleResponse {
    private String title;
    private String content;
    private Long id;

public ArticleResponse(Article entity){
    this.title=entity.getTitle();
    this.content=entity.getContent();
    this.id=entity.getId();
}

}
