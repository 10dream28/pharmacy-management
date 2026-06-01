package com.pharmacy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.pharmacy.common.PageResult;
import com.pharmacy.entity.Drug;
import java.util.List;

/**
 * 药品服务接口
 */
public interface DrugService extends IService<Drug> {

    /**
     * 分页查询药品（含库存）
     */
    PageResult<Drug> pageWithStock(int pageNum, int pageSize, String keyword);

    /**
     * 根据分类查询药品
     */
    List<Drug> findByCategory(String category);

    /**
     * 查询所有药品（含库存，用于下拉选择）
     */
    List<Drug> findAllWithStock();

    /**
     * 新增药品（同时创建库存记录）
     */
    boolean addDrug(Drug drug);

    /**
     * 更新药品信息
     */
    boolean updateDrug(Drug drug);

    /**
     * 删除药品
     */
    boolean deleteDrug(Integer id);
}
