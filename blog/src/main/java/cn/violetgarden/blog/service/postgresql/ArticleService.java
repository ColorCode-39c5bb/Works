package cn.violetgarden.blog.service.postgresql;

import java.util.List;

import cn.violetgarden.blog.controller.postgresql.requestbody.ArticleRequestBody;
import cn.violetgarden.blog.entity.postgresql.Article;

public interface ArticleService {
	Article get_article(Long id);

	List<Article> get_articles(ArticleRequestBody arb) throws NoSuchFieldException, IllegalAccessException;

}
