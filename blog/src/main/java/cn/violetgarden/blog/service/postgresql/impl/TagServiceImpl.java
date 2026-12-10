package cn.violetgarden.blog.service.postgresql.impl;

import java.util.Map;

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
	private TagMapper tagMapper;
	@Autowired
	private Account_Tag_Mapper account_tag_mapper;
	@Override
	public Tag[] get_tags() {
		return tagMapper.select_all();
	}
	@Override
	public Object[] get_tags(Account[] accounts) {
		if(accounts[0].number==null) return tagMapper.select_all();
		else return account_tag_mapper.select_entity_by(accounts).toArray(new Map[0]);
	}


}
