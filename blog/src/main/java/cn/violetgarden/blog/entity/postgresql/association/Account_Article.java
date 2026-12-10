package cn.violetgarden.blog.entity.postgresql.association;

import cn.violetgarden.blog.entity.postgresql.Account;
import cn.violetgarden.blog.entity.postgresql.Article;
import cn.violetgarden.blog.entity.postgresql.annotation.AssociationKey;

public class Account_Article {
	@AssociationKey(Account.class) public String account_number;
	@AssociationKey(Article.class) public Long article_id;

	public Long id;

	@Override
	public String toString() {
		return "Account_Article [account_number=" + account_number + ", article_id=" + article_id + ", id=" + id + "]";
	}

	public String getAccount_number() {
		return account_number;
	}

	public void setAccount_number(String account_number) {
		this.account_number = account_number;
	}

	public Long getArticle_id() {
		return article_id;
	}

	public void setArticle_id(Long article_id) {
		this.article_id = article_id;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}


}
