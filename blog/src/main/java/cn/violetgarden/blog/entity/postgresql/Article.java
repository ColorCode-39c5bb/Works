package cn.violetgarden.blog.entity.postgresql;

import java.sql.Date;

import cn.violetgarden.blog.entity.postgresql.annotation.AssociationKey;
import cn.violetgarden.blog.entity.postgresql.annotation.PrimaryKey;

@PrimaryKey("id")
public class Article {
    public Long id;
    private String title;
    private String content;
    private String cover;
    private Long read;
    private Long like;
    private Date date_create;
    private Date date_update;

	@AssociationKey(Tag.class) private Tag[] tags;
	@AssociationKey(Account.class) private Account[] accounts;
	@Override
	public String toString(){ return String.format(
"""
Article{
	id=%d,
	title='%s',
	content='%s',
	cover='%s',
	read=%d,
	like=%d,
	create_date='%s',
	update_date='%s',
	accounts=%s,
	tags=%s
}
""", id, title, content, cover, read, like, date_create, date_update, accounts, tags);}


	public Article() {}


	public Article(Long id, String title, String content, String cover, Long read, Long like, Date date_create, Date date_update) {
		this.id = id;
		this.title = title;
		this.content = content;
		this.cover = cover;
		this.read = read;
		this.like = like;
		this.date_create = date_create;
		this.date_update = date_update;
	}

	public Date getDate_create() {
		return date_create;
	}

	public void setDate_create(Date date_create) {
		this.date_create = date_create;
	}

	public Date getDate_update() {
		return date_update;
	}

	public void setDate_update(Date date_update) {
		this.date_update = date_update;
	}

	public Tag[] getTags() {
		return tags;
	}

	public void setTags(Tag[] tags) {
		this.tags = tags;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getCover() {
		return cover;
	}

	public void setCover(String cover) {
		this.cover = cover;
	}

	public Long getRead() {
		return read;
	}

	public void setRead(Long read) {
		this.read = read;
	}

	public Long getLike() {
		return like;
	}

	public void setLike(Long like) {
		this.like = like;
	}


	public Account[] getAccounts() {
		return accounts;
	}


	public void setAccounts(Account[] accounts) {
		this.accounts = accounts;
	}

}
