package com.xd.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.xd.exception.BusinessExceptionHandler;
import com.xd.mapper.ClazzMapper;
import com.xd.mapper.StudentMapper;
import com.xd.pojo.Clazz;
import com.xd.pojo.ClazzQueryParam;
import com.xd.pojo.PageResult;
import com.xd.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;
    
    @Autowired
    private StudentMapper studentMapper;

    
    @Override
    public PageResult page(ClazzQueryParam clazzQueryParam){
       //1. 设置分页参数
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());
        //2. 执行查询
        List<Clazz> empList = clazzMapper.list(clazzQueryParam);
        //3. 获取分页结果
        Page p =(Page)empList;
        return new PageResult(p.getTotal(),p.getResult());
    }
    @Override
    public  void deleteById(Integer id){

        Integer count=studentMapper.countByClazzId(id);

        if(count>0){
            throw new BusinessExceptionHandler("该班级下有学生，不能删除");
        }

        clazzMapper.deleteById(id);
    }
    @Override
    public void save(Clazz clazz){
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.insert(clazz);
    }
    @Override
    public Clazz getInfo(Integer id) {
        return clazzMapper.getInfo(id);
    }
    @Override
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.update(clazz);
    }
    @Override
    public List<Clazz> findAll() {
        return clazzMapper.findAll();
    }
}
