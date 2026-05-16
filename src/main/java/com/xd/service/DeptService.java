package com.xd.service;

import com.xd.pojo.Dept;

import java.util.List;
//查询所有部门数据
public interface DeptService {
    List<Dept> findAll();

    void deleteById(Integer id);

    void add(Dept dept);

    //根据id查询部门
    Dept getById(Integer id);

    void update(Dept dept);
}
