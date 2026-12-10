package cn.violetgarden.blog.dao.mapper.postgresql.association;

import cn.violetgarden.blog.entity.postgresql.Account;
import cn.violetgarden.blog.entity.postgresql.Tag;
import cn.violetgarden.blog.entity.postgresql.association.Account_Tag;

public interface Account_Tag_Mapper extends AssociationMapper<Account, Tag, Account_Tag>{

}
