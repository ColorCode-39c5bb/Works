package cn.violetgarden.blog.service.postgresql;

import java.util.List;

import cn.violetgarden.blog.entity.postgresql.Account;
import cn.violetgarden.blog.entity.postgresql.Tag;

public interface TagService {
	List<Tag> get_tags(Account[] accounts);
}
