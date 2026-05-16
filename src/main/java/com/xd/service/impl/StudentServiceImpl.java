package com.xd.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.xd.mapper.StudentMapper;
import com.xd.pojo.PageResult;
import com.xd.pojo.Student;
import com.xd.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    /**
     * 条件分页查询
     */
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public PageResult page(String name, Integer degree, Integer clazzId, Integer page, Integer pageSize) {
        PageHelper.startPage(page, pageSize);

        List<Student> studentList = studentMapper.list(name,degree,clazzId);
        Page<Student> p = (Page<Student>) studentList;

        return new PageResult(p.getTotal(), p.getResult());
    }
    @Override
    public void delete(List<Integer> ids) {
        studentMapper.delete(ids);
    }
    /**
     * 添加学生信息
     */
    @Override
    public void save(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.insert(student);
    }
    /**
     * 根据ID查询学生信息
     */
    @Override
    public Student getInfo(Integer id) {
        return studentMapper.getById(id);
    }
    @Override
    public void update(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.update(student);
    }
    /**
     * 违纪处理
     */
    @Override
    public void violationHandle(Integer id, Integer score) {
        studentMapper.updateViolation(id, score);
    }


}
