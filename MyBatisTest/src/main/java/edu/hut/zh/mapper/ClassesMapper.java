package edu.hut.zh.mapper;

import edu.hut.zh.entity.Classes;

public interface ClassesMapper {
    //通过id获取班级
    Classes getClassById(int id);

    //添加班级
    void addClasses(Classes classes);

    //删除班级
    void deleteClasses(int id);

    void updateClasses(Classes classes);
}
