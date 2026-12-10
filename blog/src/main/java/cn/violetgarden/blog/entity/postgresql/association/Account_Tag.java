package cn.violetgarden.blog.entity.postgresql.association;

import cn.violetgarden.blog.entity.postgresql.Account;
import cn.violetgarden.blog.entity.postgresql.Tag;
import cn.violetgarden.blog.entity.postgresql.annotation.AssociationKey;

public class Account_Tag {
	@AssociationKey(Account.class) public String account_number;
	@AssociationKey(Tag.class) public Long tag_name;

	public Long id;

	public String getAccount_number() {
		return account_number;
	}

	public void setAccount_number(String account_number) {
		this.account_number = account_number;
	}

	public Long getTag_name() {
		return tag_name;
	}

	public void setTag_name(Long tag_name) {
		this.tag_name = tag_name;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

}
