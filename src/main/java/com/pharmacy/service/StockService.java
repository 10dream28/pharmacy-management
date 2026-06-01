package com.pharmacy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.pharmacy.common.PageResult;
import com.pharmacy.entity.Stock;
import java.util.List;

/**
 * 库存服务接口
 */
public interface StockService extends IService<Stock> {

    PageResult<Stock> page(int pageNum, int pageSize, String keyword, boolean lowStockOnly);

    List<Stock> findLowStockList();

    int countLowStock();

    boolean updateThreshold(Integer drugId, Integer minThreshold, Integer maxThreshold);

    boolean checkStock(Integer drugId, Integer actualQuantity);
}
