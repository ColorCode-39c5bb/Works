package cn.violetgarden.blog.entity.postgresql.association;

import cn.violetgarden.blog.entity.postgresql.Article;
import cn.violetgarden.blog.entity.postgresql.Tag;
import cn.violetgarden.blog.entity.postgresql.annotation.AssociationKey;

public class Article_Tag {
	@AssociationKey(Article.class) public Long article_id;
	@AssociationKey(Tag.class) public String tag_name;
	public Long id;

	@Override
	public String toString() {
		return "Article_Tag [article_id=" + article_id + ", tag_name=" + tag_name + ", id=" + id + "]";
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getArticle_id() {
		return article_id;
	}
	public void setArticle_id(Long article_id) {
		this.article_id = article_id;
	}
	public String getTag_name() {
		return tag_name;
	}
	public void setTag_name(String tag_name) {
		this.tag_name = tag_name;
	}


}
