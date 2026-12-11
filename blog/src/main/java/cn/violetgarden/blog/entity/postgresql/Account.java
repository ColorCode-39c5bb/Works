package cn.violetgarden.blog.entity.postgresql;

import java.util.List;

import cn.violetgarden.blog.entity.postgresql.annotation.PrimaryKey;

@PrimaryKey("number")
public class Account {
	private String nick;
	public String number;
	private Object profile;

	private List<Article> articles;
	@Override
	public String toString(){ return String.format(
"""
Account{
	nick='%s',
	number='%s',
	profile=%s,
}
""", nick, number, profile);}



	public Account() {}



	public Account(String nick, String number, Object profile) {
		this.nick = nick;
		this.number = number;
		this.profile = profile;
	}



	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public Object getProfile() {
		return profile;
	}

	public void setProfile(Object profile) {
		this.profile = profile;
	}

	public String getNick() {
		return nick;
	}

	public void setNick(String nick) {
		this.nick = nick;
	}



	public List<Article> getArticles() {
		return articles;
	}



	public void setArticles(List<Article> articles) {
		this.articles = articles;
	}


}
