package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.enumeration.OperationType;
import com.sky.dto.NoticePageQueryDTO;
import com.sky.entity.Notice;
import org.apache.ibatis.annotations.*;

@Mapper
public interface NoticeMapper {
    @AutoFill(OperationType.INSERT)
    @Insert("insert into notice(type, title, content, status, priority, publish_time, create_time, update_time, create_user, update_user) " +
            "values(#{type}, #{title}, #{content}, #{status}, #{priority}, #{publishTime}, #{createTime}, #{updateTime}, #{createUser}, #{updateUser})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Notice notice);

    Page<Notice> pageQuery(NoticePageQueryDTO dto);

    @Select("select * from notice where id = #{id}")
    Notice getById(Long id);

    @AutoFill(OperationType.UPDATE)
    void update(Notice notice);

    @Delete("delete from notice where id = #{id}")
    void deleteById(Long id);

    @Select("select * from notice where status = 1 order by priority desc, publish_time desc")
    java.util.List<Notice> listActive();
}
