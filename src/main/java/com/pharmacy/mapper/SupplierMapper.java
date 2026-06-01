package com.pharmacy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pharmacy.entity.Supplier;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 供应商 Mapper 接口
 */
public interface SupplierMapper extends BaseMapper<Supplier> {

    @Select("SELECT * FROM supplier " +
            "WHERE supplier_name LIKE CONCAT('%', #{keyword}, '%') " +
            "   OR contact_person LIKE CONCAT('%', #{keyword}, '%') " +
            "ORDER BY create_time DESC")
    IPage<Supplier> selectPageWithKeyword(Page<Supplier> page, @Param("keyword") String keyword);
}
