package com.pharmacy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pharmacy.entity.Purchase;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 采购 Mapper 接口
 */
public interface PurchaseMapper extends BaseMapper<Purchase> {

    /**
     * 分页查询采购单（含供应商和药品名称）
     */
    @Select("SELECT p.*, s.supplier_name AS supplierName, d.drug_name AS drugName " +
            "FROM purchase p " +
            "LEFT JOIN supplier s ON p.supplier_id = s.id " +
            "LEFT JOIN drug d ON p.drug_id = d.id " +
            "WHERE (d.drug_name LIKE CONCAT('%', #{keyword}, '%') " +
            "   OR s.supplier_name LIKE CONCAT('%', #{keyword}, '%') " +
            "   OR p.purchase_no LIKE CONCAT('%', #{keyword}, '%')) " +
            "ORDER BY p.create_time DESC")
    IPage<Purchase> selectPageWithRelations(Page<Purchase> page, @Param("keyword") String keyword);

    /**
     * 生成采购单号
     */
    @Select("SELECT CONCAT('CG', DATE_FORMAT(NOW(), '%Y%m%d'), " +
            "LPAD(IFNULL(MAX(SUBSTRING(purchase_no, 11, 3)) + 1, 1), 3, '0')) " +
            "FROM purchase WHERE purchase_no LIKE CONCAT('CG', DATE_FORMAT(NOW(), '%Y%m%d'), '%')")
    String generatePurchaseNo();
}
