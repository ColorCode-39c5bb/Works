package cn.violetgarden.blog.dao.mapper.postgresql.association;

import cn.violetgarden.blog.entity.postgresql.Account;
import cn.violetgarden.blog.entity.postgresql.Article;
import cn.violetgarden.blog.entity.postgresql.association.Account_Article;

public interface Account_Article_Mapper extends AssociationMapper<Account, Article, Account_Article>{

}
