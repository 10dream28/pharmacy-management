package com.pharmacy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.pharmacy.common.PageResult;
import com.pharmacy.entity.Purchase;

/**
 * 采购服务接口
 */
public interface PurchaseService extends IService<Purchase> {

    PageResult<Purchase> page(int pageNum, int pageSize, String keyword);

    /**
     * 新增采购单并入库
     */
    boolean addPurchase(Purchase purchase);

    boolean deletePurchase(Integer id);

    /**
     * 确认入库（状态改为已入库 + 增加库存）
     */
    boolean confirmStockIn(Integer id);
}
