package com.pharmacy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pharmacy.entity.Stock;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;

/**
 * 库存 Mapper 接口
 */
public interface StockMapper extends BaseMapper<Stock> {

    /**
     * 分页查询库存（含药品信息）
     */
    @Select("<script>" +
            "SELECT s.*, d.drug_name AS drugName, d.drug_code AS drugCode, d.category AS category, d.specification AS specification, d.manufacturer AS manufacturer " +
            "FROM stock s LEFT JOIN drug d ON s.drug_id = d.id " +
            "WHERE 1=1 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "   AND (d.drug_name LIKE CONCAT('%', #{keyword}, '%') " +
            "   OR d.drug_code LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "<if test='lowStockOnly'>" +
            "   AND s.current_quantity &lt;= s.min_threshold " +
            "</if>" +
            "ORDER BY s.current_quantity ASC" +
            "</script>")
    IPage<Stock> selectPageWithDrug(Page<Stock> page,
                                     @Param("keyword") String keyword,
                                     @Param("lowStockOnly") boolean lowStockOnly);

    /**
     * 扣减库存（销售时使用）
     */
    @Update("UPDATE stock SET current_quantity = current_quantity - #{quantity}, " +
            "update_time = NOW() WHERE drug_id = #{drugId} AND current_quantity >= #{quantity}")
    int decreaseStock(@Param("drugId") Integer drugId, @Param("quantity") Integer quantity);

    /**
     * 增加库存（采购入库时使用）
     */
    @Update("UPDATE stock SET current_quantity = current_quantity + #{quantity}, " +
            "update_time = NOW() WHERE drug_id = #{drugId}")
    int increaseStock(@Param("drugId") Integer drugId, @Param("quantity") Integer quantity);

    /**
     * 获取低库存药品列表
     */
    @Select("SELECT s.*, d.drug_name AS drugName, d.drug_code AS drugCode, d.category AS category, d.specification AS specification, d.manufacturer AS manufacturer " +
            "FROM stock s LEFT JOIN drug d ON s.drug_id = d.id " +
            "WHERE s.current_quantity <= s.min_threshold " +
            "ORDER BY s.current_quantity ASC")
    List<Stock> selectLowStockList();

    /**
     * 低库存药品数量
     */
    @Select("SELECT COUNT(*) FROM stock WHERE current_quantity <= min_threshold")
    int countLowStock();
}
