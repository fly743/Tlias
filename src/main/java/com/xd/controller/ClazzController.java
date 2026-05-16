package com.xd.controller;

import com.xd.pojo.Clazz;
import com.xd.pojo.ClazzQueryParam;
import com.xd.pojo.PageResult;
import com.xd.pojo.Result;
import com.xd.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClazzController {
    
    @Autowired
    private ClazzService clazzService;
    
    /**
     * 分页查询班级列表
     */
    @GetMapping
    public Result page(ClazzQueryParam clazzQueryParam){
        log.info("分页查询:{}", clazzQueryParam);
        PageResult pageResult = clazzService.page(clazzQueryParam);
        return Result.success(pageResult);
    }
    
    /**
     * 查询全部班级
     */
    @GetMapping("/list")
    public Result findAll(){
        List<Clazz> clazzList = clazzService.findAll();
        return Result.success(clazzList);
    }
    
    /**
     * 根据 ID 查询班级详情
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("查询班级详情，id:{}", id);
        Clazz clazz = clazzService.getInfo(id);
        return Result.success(clazz);
    }
    
    /**
     * 新增班级
     */
    @PostMapping
    public Result save(@RequestBody Clazz clazz){
        log.info("新增班级:{}", clazz);
        clazzService.save(clazz);
        return Result.success();
    }
    
    /**
     * 更新班级信息
     */
    @PutMapping
    public Result update(@RequestBody Clazz clazz){
        log.info("更新班级:{}", clazz);
        clazzService.update(clazz);
        return Result.success();
    }
    
    /**
     * 根据 ID 删除班级
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){
        log.info("删除班级:{}", id);
        clazzService.deleteById(id);
        return Result.success();
    }


}
