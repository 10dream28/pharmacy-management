package com.pharmacy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pharmacy.common.PageResult;
import com.pharmacy.entity.Drug;
import com.pharmacy.entity.Stock;
import com.pharmacy.mapper.DrugMapper;
import com.pharmacy.mapper.StockMapper;
import com.pharmacy.service.DrugService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * 药品服务实现类
 */
@Service
public class DrugServiceImpl extends ServiceImpl<DrugMapper, Drug> implements DrugService {

    @Autowired
    private DrugMapper drugMapper;

    @Autowired
    private StockMapper stockMapper;

    @Override
    public PageResult<Drug> pageWithStock(int pageNum, int pageSize, String keyword) {
        Page<Drug> page = new Page<>(pageNum, pageSize);
        IPage<Drug> result = drugMapper.selectPageWithStock(page, keyword);
        return new PageResult<>(pageNum, pageSize, result.getTotal(), result.getRecords());
    }

    @Override
    public List<Drug> findByCategory(String category) {
        return drugMapper.selectByCategory(category);
    }

    @Override
    public List<Drug> findAllWithStock() {
        return drugMapper.selectAllWithStock();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addDrug(Drug drug) {
        // 保存药品
        int rows = drugMapper.insert(drug);
        if (rows > 0) {
            // 同时创建库存记录
            Stock stock = new Stock();
            stock.setDrugId(drug.getId());
            stock.setCurrentQuantity(0);
            stock.setMinThreshold(10);
            stock.setMaxThreshold(1000);
            stockMapper.insert(stock);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateDrug(Drug drug) {
        return drugMapper.updateById(drug) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteDrug(Integer id) {
        // 1. 检查药品是否存在
        Drug drug = drugMapper.selectById(id);
        if (drug == null) {
            throw new RuntimeException("药品不存在（ID：" + id + "）");
        }

        // 2. 删除库存记录（物理删除）
        LambdaQueryWrapper<Stock> stockWrapper = new LambdaQueryWrapper<>();
        stockWrapper.eq(Stock::getDrugId, id);
        stockMapper.delete(stockWrapper);

        // 3. 逻辑删除药品（历史销售/采购记录保留，仍可查看关联的药品名称）
        return drugMapper.deleteById(id) > 0;
    }
}
