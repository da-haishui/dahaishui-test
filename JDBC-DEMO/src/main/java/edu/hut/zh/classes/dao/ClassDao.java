package edu.hut.zh.classes.dao;

import edu.hut.zh.Dao.BaseDao;
import edu.hut.zh.entity.Class;

import java.util.List;

public interface ClassDao {

    public List<Class> getClassAll();

    public Class getClassById(int id);

    public int updateClassById(Class clazz);

    public int addClass(Class clazz);

    public int deleteClassById(int id);
}
