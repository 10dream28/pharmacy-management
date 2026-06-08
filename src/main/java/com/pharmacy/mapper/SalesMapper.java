package com.pharmacy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pharmacy.entity.Sales;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 销售 Mapper 接口（核心日常事件管理）
 */
public interface SalesMapper extends BaseMapper<Sales> {

    /**
     * 分页查询销售单（含药品信息）
     */
    @Select("<script>" +
            "SELECT s.*, d.drug_name AS drugName, d.drug_code AS drugCode, d.specification AS specification, d.manufacturer AS manufacturer " +
            "FROM sales s LEFT JOIN drug d ON s.drug_id = d.id " +
            "WHERE 1=1 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "   AND (d.drug_name LIKE CONCAT('%', #{keyword}, '%') " +
            "   OR s.sales_no LIKE CONCAT('%', #{keyword}, '%') " +
            "   OR s.customer_name LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "<if test='startDate != null'>" +
            "   AND s.sales_date &gt;= #{startDate} " +
            "</if>" +
            "<if test='endDate != null'>" +
            "   AND s.sales_date &lt;= #{endDate} " +
            "</if>" +
            "ORDER BY s.create_time DESC" +
            "</script>")
    IPage<Sales> selectPageWithDrug(Page<Sales> page,
                                     @Param("keyword") String keyword,
                                     @Param("startDate") LocalDate startDate,
                                     @Param("endDate") LocalDate endDate);

    /**
     * 生成销售单号
     */
    @Select("SELECT CONCAT('XS', DATE_FORMAT(NOW(), '%Y%m%d'), " +
            "LPAD(IFNULL(MAX(SUBSTRING(sales_no, 11, 3)) + 1, 1), 3, '0')) " +
            "FROM sales WHERE sales_no LIKE CONCAT('XS', DATE_FORMAT(NOW(), '%Y%m%d'), '%')")
    String generateSalesNo();

    /**
     * 今日销售统计
     */
    @Select("SELECT COUNT(*) AS order_count, IFNULL(SUM(total_amount), 0) AS total_amount " +
            "FROM sales WHERE sales_date = #{today}")
    Map<String, Object> getTodayStats(@Param("today") LocalDate today);

    /**
     * 获取近7天销售趋势
     */
    @Select("SELECT sales_date AS date, SUM(total_amount) AS amount " +
            "FROM sales WHERE sales_date >= #{startDate} " +
            "GROUP BY sales_date ORDER BY sales_date")
    List<Map<String, Object>> getWeeklyTrend(@Param("startDate") LocalDate startDate);

    /**
     * 根据ID查询销售单（含药品信息）
     */
    @Select("SELECT s.*, d.drug_name AS drugName, d.drug_code AS drugCode, d.specification AS specification, d.manufacturer AS manufacturer " +
            "FROM sales s LEFT JOIN drug d ON s.drug_id = d.id " +
            "WHERE s.id = #{id}")
    Sales selectByIdWithDrug(@Param("id") Integer id);
}
