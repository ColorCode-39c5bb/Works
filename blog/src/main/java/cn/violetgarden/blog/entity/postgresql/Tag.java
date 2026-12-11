package cn.violetgarden.blog.entity.postgresql;

import java.util.List;

import cn.violetgarden.blog.entity.postgresql.annotation.PrimaryKey;
@PrimaryKey("name")
public class Tag {
    public String name;
	private List<Article> articles;

	public List<Article> getArticles() {
		return articles;
	}



	public void setArticles(List<Article> articles) {
		this.articles = articles;
	}



	@Override
	public String toString(){ return String.format(
"""
Tag{
	name='%s',
	articles=%s
}
""", name, articles);}



	public Tag() {}



	public Tag(String name) {
		this.name = name;
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}



}
