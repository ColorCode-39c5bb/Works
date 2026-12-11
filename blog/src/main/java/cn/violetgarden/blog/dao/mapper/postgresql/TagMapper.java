package cn.violetgarden.blog.dao.mapper.postgresql;

import java.util.List;

import org.apache.ibatis.annotations.Select;

import cn.violetgarden.blog.entity.postgresql.Tag;

public interface TagMapper {

@Select("""
SELECT * FROM public."Tag"
""")
List<Tag> select_all();
}
