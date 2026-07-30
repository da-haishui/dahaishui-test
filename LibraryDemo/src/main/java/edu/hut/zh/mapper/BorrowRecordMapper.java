package edu.hut.zh.mapper;

import edu.hut.zh.dto.OverdueBookDTO;
import edu.hut.zh.entity.BorrowRecord;

import java.util.List;

public interface BorrowRecordMapper {

    /**
     * 借书:新增一条借阅记录
     * @param record 借阅记录(读者ID、图书ID、借书日期、应还日期、状态=1借出等)
     * @return 影响行数
     */
    int insert(BorrowRecord record);                // 借书,生成记录

    /**
     * 还书:更新借阅记录(设置实际归还日期、状态改为2已归还、写入罚款金额)
     * @param record 携带 id 和归还相关字段的记录
     * @return 影响行数
     */
    int updateReturn(BorrowRecord record);          // 还书,更新归还日期/状态/罚款

    /** 根据记录ID查询单条借阅记录,查不到返回 null */
    BorrowRecord selectById(Integer id);

    /**
     * 查询某读者的所有借阅记录
     * @param readerId 读者ID
     * @return 借阅记录列表
     */
    List<BorrowRecord> selectByReaderId(Integer readerId);

    /**
     * 查询所有逾期未还的记录(联表读者+图书,并计算逾期天数)
     * 条件通常是:状态=借出 且 应还日期 < 今天
     * @return 逾期清单DTO列表
     */
    // 业务查询(联表)
    List<OverdueBookDTO> selectOverdue();           // 查所有逾期未还

    /**
     * 统计某读者当前"借出未还"的数量(用于校验是否超过借阅上限)
     * @param readerId 读者ID
     * @return 当前借出未还的本数
     */
    int countBorrowingByReader(Integer readerId);   // 某读者当前借出几本(限借阅上限)

    /**
     * 查询完整借阅记录列表(联表读者+图书,把 reader、book 对象一起填充)
     * 对应 BorrowRecord 里的 reader / book 扩展字段
     * @return 带读者和图书信息的完整记录列表
     */
    List<BorrowRecord> selectDetailList();          // 联表读者+图书的完整记录
}
