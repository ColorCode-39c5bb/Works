package cn.violetgarden.blog.controller.postgresql;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import cn.violetgarden.blog.controller.postgresql.requestbody.ArticleRequestBody;
import cn.violetgarden.blog.entity.postgresql.Account;
import cn.violetgarden.blog.entity.postgresql.Article;
import cn.violetgarden.blog.entity.postgresql.Tag;
import cn.violetgarden.blog.service.postgresql.AccountService;
import cn.violetgarden.blog.service.postgresql.ArticleService;
import cn.violetgarden.blog.service.postgresql.TagService;

@RestController//已封装了@Controller
public class ControllerView {
	@Autowired
	private ArticleService articleService;
	@Autowired
	private AccountService accountService;
	@Autowired
	private TagService tagService;

	@GetMapping("/article")
	public Article get_article(Long id){
		return articleService.get_article(id);
	}

	@PutMapping("/articles")
	public List<Article> put_articles(@RequestBody ArticleRequestBody arb) throws NoSuchFieldException, IllegalAccessException, InterruptedException{
		Thread.sleep(2000);
		return articleService.get_articles(arb);
	}

	@PutMapping("/tags")
	public List<Tag> get_tags(@RequestBody Account[] accounts) throws InterruptedException{
		//延迟3秒
		Thread.sleep(2000);
		return tagService.get_tags(accounts);
	}
}
