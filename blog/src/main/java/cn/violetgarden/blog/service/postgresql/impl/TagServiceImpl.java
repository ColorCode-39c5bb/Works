package cn.violetgarden.blog.service.postgresql.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cn.violetgarden.blog.dao.mapper.postgresql.TagMapper;
import cn.violetgarden.blog.dao.mapper.postgresql.association.Account_Tag_Mapper;
import cn.violetgarden.blog.entity.postgresql.Account;
import cn.violetgarden.blog.entity.postgresql.Tag;
import cn.violetgarden.blog.service.postgresql.TagService;

@Service
public class TagServiceImpl implements TagService {
	//@Autowired
	//private Article_Tag_Mapper article_tag_mapper;
	@Autowired
	private TagMapper mapper_tag;
	@Autowired
	private Account_Tag_Mapper mapper_account_tag;
	@Override
	public List<Tag> get_tags(Account[] accounts) {
		if(accounts[0].number==null) return mapper_tag.select_all();
		else return mapper_account_tag.<Account,Tag>select_entity_by(accounts).get(null);
	}


}
