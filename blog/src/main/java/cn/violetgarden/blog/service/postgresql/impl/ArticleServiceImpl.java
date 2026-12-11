package cn.violetgarden.blog.service.postgresql.impl;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cn.violetgarden.blog.controller.postgresql.requestbody.ArticleRequestBody;
import cn.violetgarden.blog.dao.mapper.postgresql.ArticleMapper;
import cn.violetgarden.blog.dao.mapper.postgresql.association.Account_Article_Mapper;
import cn.violetgarden.blog.dao.mapper.postgresql.association.Article_Tag_Mapper;
import cn.violetgarden.blog.entity.postgresql.Account;
import cn.violetgarden.blog.entity.postgresql.Article;
import cn.violetgarden.blog.entity.postgresql.Tag;
import cn.violetgarden.blog.service.postgresql.ArticleService;

@Service
public class ArticleServiceImpl implements ArticleService{
	@Autowired
	private ArticleMapper mapper_article;
	@Autowired
	private Article_Tag_Mapper mapper_article_tag;
	@Autowired
	private Account_Article_Mapper mapper_account_article;

	@Override
	public Article get_article(Long id) {
		return mapper_article.select_by_id(id);
	}

	@Override
	public List<Article> get_articles(ArticleRequestBody arb) throws NoSuchFieldException, IllegalAccessException {
		List<Article> articles = mapper_article.select_all(arb);
		if(articles.size()==0) return articles;
		Map<Article,List<Tag>> map_tags = mapper_article_tag.<Article,Tag>select_entity_by(articles.toArray(new Article[0])); map_tags.remove(null);
		Map<Article,List<Account>> map_accouts = mapper_account_article.<Article,Account>select_entity_by(articles.toArray(new Article[0])); map_accouts.remove(null);
		map_tags.forEach((article, tags) -> article.setTags(tags));
		map_accouts.forEach((article, accounts) -> article.setAccounts(accounts));
		return articles;
	}
}
