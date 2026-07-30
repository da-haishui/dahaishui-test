package edu.hut.zh.mapper;

import edu.hut.zh.dto.BookDetailDTO;
import edu.hut.zh.entity.Book;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BookMapper {

    /** 新增图书,返回影响行数 */
    int insert(Book book);

    /** 根据图书ID删除,返回影响行数 */
    int deleteById(Integer id);

    /** 根据ID修改图书信息,返回影响行数 */
    int updateById(Book book);

    /** 根据ID查询单本图书,查不到返回 null */
    Book selectById(Integer id);

    /** 查询所有图书 */
    List<Book> selectAll();

    /**
     * 按条件动态模糊查询图书(书名、作者任意组合)
     * XML 里用 <where>/<if> 判断哪个参数不为空就拼哪个条件
     * @param bookName 书名关键字(可为 null)
     * @param author   作者关键字(可为 null)
     * @return 符合条件的图书列表
     */
    // 业务用
    List<Book> selectByCondition(@Param("bookName") String bookName,
                                 @Param("author") String author);  // 动态模糊查询

    /**
     * 查询图书详情:联表 book_category,把分类名称一起查出来
     * @param id 图书ID
     * @return 图书详情DTO(含 categoryName)
     */
    BookDetailDTO selectBookDetail(Integer id);   // 联表分类,查图书详情

    /**
     * 增减图书的可借数量(库存)
     * 借书时 delta 传 -1(可借-1);还书时 delta 传 +1(可借+1)
     * @param bookId 图书ID
     * @param delta  变化量(+1 或 -1)
     * @return 影响行数
     */
    int updateAvailableCount(@Param("bookId") Integer bookId,
                             @Param("delta") Integer delta);  // 借-1/还+1 库存
}
