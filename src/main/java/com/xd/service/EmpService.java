package com.xd.service;

import com.xd.pojo.Emp;
import com.xd.pojo.EmpQueryParam;
import com.xd.pojo.LoginInfo;
import com.xd.pojo.PageResult;

import java.util.List;

public interface EmpService {
    /**
     * 分页查询
     * @param page 页码
     * @param pageSize 每页记录数
     */
   /* PageResult page(Integer page, Integer pageSize, String name , Integer gender,
                   LocalDate begin, LocalDate end);*/

    PageResult page(EmpQueryParam empQueryParam);
    void save(Emp emp);

    void deleteByIds(List<Integer> ids);

    Emp getInfo(Integer id);

    void update(Emp emp);

    LoginInfo login(Emp emp);
}