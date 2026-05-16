package com.xd.mapper;

import com.xd.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
    //查询所有部门数据，起别名
    //@Select("select id, name, create_time createTime, update_time updateTime from dept")
    // ... existing code ...
    //查询所有部门数据，起别名
    //@Select("select id, name, create_time createTime, update_time updateTime from dept")
    @Select("select id, name,  create_Time,  update_Time from dept ORDER BY id DESC")
    public List<Dept> findAll();
// ... existing code ...


    //根据id删除部门,#{}表示预编译
    @Delete("delete from dept where id =#{id}")
    void deleteById(Integer id);
    //属性名是驼峰命名
    @Insert("insert into dept(name, create_time, update_time) values(#{name}, #{createTime}, #{updateTime})")
    void insert(Dept dept);
    //根据id查询部门
    @Select("select id, name, create_time, update_time from dept where id = #{id}")
    Dept getById(Integer id);

    @Update("update dept set name=#{name}, update_time=#{updateTime} where id =#{id}")
    void update(Dept dept);
}
