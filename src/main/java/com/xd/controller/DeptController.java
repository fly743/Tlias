package com.xd.controller;

import com.xd.pojo.Dept;
import com.xd.pojo.Emp;
import com.xd.pojo.Result;
import com.xd.service.DeptService;
import com.xd.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Iterator;
import java.util.List;
@RequestMapping("/depts")
//相当于加了两个注解@Controller @ResponseBody
@RestController
@Slf4j
public class DeptController {
    //private static final Logger log = LoggerFactory.getLogger(DeptController.class);//固定代码
    @Autowired//依赖注入
    private DeptService deptService;
    @RequestMapping//接口文档的请求路径
    public Result list() {
        log.info("查询全部部门数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);//result里的方法（有参构造函数）
    }

    @DeleteMapping
    public Result delete(Integer id){
        log.info("根据ID删除部门: {}" ,id);//避免字符串拼接
        deptService.deleteById(id);
        return Result.success();
    }
    @PostMapping
    public Result add(@RequestBody Dept dept){
        //System.out.println("新增部门: " + dept);
        log.info("新增部门:{} " , dept);
        deptService.add(dept);
        return Result.success();

    }
    @GetMapping("/{id}")
    public  Result getInfo(@PathVariable Integer id){
        //System.out.println("根据id查询部门："+ id);
        log.info("根据id查询部门：{}" , id);
        Dept dept=deptService.getById(id);
        return Result.success(dept);

    }
    @PutMapping
    public  Result update(@RequestBody Dept dept){
        //System.out.println("修改部门："+ dept);
        log.info ("修改部门：{}" , dept);
        deptService.update(dept);
        return Result.success();

    }

}
