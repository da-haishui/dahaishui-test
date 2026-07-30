package edu.hut.zh.mapper;


import edu.hut.zh.entity.BookCategory;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BookCategoryMapper {

    /**
     * 新增一个图书分类
     * @param category 分类对象(id 由数据库自增,无需传)
     * @return 影响的行数(成功返回 1)
     */
    int insert(BookCategory category);

    /**
     * 根据分类ID删除分类
     * @param id 分类ID
     * @return 影响的行数(成功返回 1,没删到返回 0)
     */
    int deleteById(Integer id);

    /**
     * 根据ID修改分类信息
     * @param category 携带 id 和要修改字段的分类对象
     * @return 影响的行数
     */
    int updateById(BookCategory category);

    /**
     * 根据ID查询单个分类
     * @param id 分类ID
     * @return 查到返回分类对象,查不到返回 null
     */
    BookCategory selectById(Integer id);

    /**
     * 查询所有分类(通常按 sortOrder 排序)
     * @return 分类列表,无数据时返回空集合
     */
    List<BookCategory> selectAll();          // 按 sortOrder 排序
}
