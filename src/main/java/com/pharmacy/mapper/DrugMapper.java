package com.pharmacy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pharmacy.entity.Drug;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
 * 药品 Mapper 接口
 */
public interface DrugMapper extends BaseMapper<Drug> {

    /**
     * 分页查询药品（含库存信息）
     */
    @Select("SELECT d.*, COALESCE(s.current_quantity, 0) AS stockQuantity " +
            "FROM drug d LEFT JOIN stock s ON d.id = s.drug_id " +
            "WHERE d.deleted = 0 " +
            "  AND (d.drug_name LIKE CONCAT('%', #{keyword}, '%') " +
            "   OR d.drug_code LIKE CONCAT('%', #{keyword}, '%')) " +
            "ORDER BY d.create_time DESC")
    IPage<Drug> selectPageWithStock(Page<Drug> page, @Param("keyword") String keyword);

    /**
     * 根据分类查询药品
     */
    @Select("SELECT d.*, COALESCE(s.current_quantity, 0) AS stockQuantity " +
            "FROM drug d LEFT JOIN stock s ON d.id = s.drug_id " +
            "WHERE d.deleted = 0 AND d.category = #{category} " +
            "ORDER BY d.drug_name")
    List<Drug> selectByCategory(@Param("category") String category);

    /**
     * 查询所有药品（用于下拉选择）
     */
    @Select("SELECT d.*, COALESCE(s.current_quantity, 0) AS stockQuantity " +
            "FROM drug d LEFT JOIN stock s ON d.id = s.drug_id " +
            "WHERE d.deleted = 0 " +
            "ORDER BY d.drug_name")
    List<Drug> selectAllWithStock();
}
