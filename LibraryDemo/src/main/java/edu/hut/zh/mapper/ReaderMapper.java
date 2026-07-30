package edu.hut.zh.mapper;

import edu.hut.zh.dto.ReaderBorrowDTO;
import edu.hut.zh.entity.Reader;

import java.util.List;

public interface ReaderMapper {

    /** 新增读者,返回影响行数 */
    int insert(Reader reader);

    /** 根据读者ID删除,返回影响行数 */
    int deleteById(Integer id);

    /** 根据ID修改读者信息,返回影响行数 */
    int updateById(Reader reader);

    /** 根据ID查询单个读者,查不到返回 null */
    Reader selectById(Integer id);

    /** 查询所有读者 */
    List<Reader> selectAll();

    /**
     * 根据读者证号查询读者(证号是业务上的唯一标识)
     * @param readerNo 读者证号,如 "R2024001"
     * @return 读者对象,查不到返回 null
     */
    Reader selectByReaderNo(String readerNo);       // 按读者证号查

    /**
     * 查询某读者 + 他名下所有借阅记录(一对多联表)
     * XML 里用 <collection> 把多条 borrow_record 映射成 List
     * @param readerId 读者ID
     * @return 读者借阅DTO(含 borrowRecords 列表)
     */
    ReaderBorrowDTO selectReaderBorrow(Integer readerId);  // 读者+他的借阅记录
}
