package com.pharmacy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pharmacy.common.PageResult;
import com.pharmacy.entity.Stock;
import com.pharmacy.mapper.StockMapper;
import com.pharmacy.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class StockServiceImpl extends ServiceImpl<StockMapper, Stock> implements StockService {

    @Autowired
    private StockMapper stockMapper;

    @Override
    public PageResult<Stock> page(int pageNum, int pageSize, String keyword, boolean lowStockOnly) {
        Page<Stock> page = new Page<>(pageNum, pageSize);
        var result = stockMapper.selectPageWithDrug(page, keyword, lowStockOnly);
        return new PageResult<>(pageNum, pageSize, result.getTotal(), result.getRecords());
    }

    @Override
    public List<Stock> findLowStockList() {
        return stockMapper.selectLowStockList();
    }

    @Override
    public int countLowStock() {
        return stockMapper.countLowStock();
    }

    @Override
    public boolean updateThreshold(Integer drugId, Integer minThreshold, Integer maxThreshold) {
        LambdaQueryWrapper<Stock> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Stock::getDrugId, drugId);
        Stock stock = stockMapper.selectOne(wrapper);
        if (stock != null) {
            stock.setMinThreshold(minThreshold);
            stock.setMaxThreshold(maxThreshold);
            return stockMapper.updateById(stock) > 0;
        }
        return false;
    }

    @Override
    public boolean checkStock(Integer drugId, Integer actualQuantity) {
        LambdaQueryWrapper<Stock> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Stock::getDrugId, drugId);
        Stock stock = stockMapper.selectOne(wrapper);
        if (stock != null) {
            stock.setCurrentQuantity(actualQuantity);
            stock.setLastCheckTime(LocalDateTime.now());
            return stockMapper.updateById(stock) > 0;
        }
        return false;
    }
}
