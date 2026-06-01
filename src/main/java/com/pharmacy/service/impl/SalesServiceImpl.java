package com.pharmacy.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pharmacy.common.PageResult;
import com.pharmacy.entity.Sales;
import com.pharmacy.mapper.SalesMapper;
import com.pharmacy.mapper.StockMapper;
import com.pharmacy.service.SalesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 销售服务实现类（核心：日常事件管理）
 * 实现完整的"开药→扣库存→记录"闭环
 */
@Service
public class SalesServiceImpl extends ServiceImpl<SalesMapper, Sales> implements SalesService {

    @Autowired
    private SalesMapper salesMapper;

    @Autowired
    private StockMapper stockMapper;

    @Override
    public PageResult<Sales> page(int pageNum, int pageSize, String keyword,
                                   LocalDate startDate, LocalDate endDate) {
        Page<Sales> page = new Page<>(pageNum, pageSize);
        var result = salesMapper.selectPageWithDrug(page, keyword, startDate, endDate);
        return new PageResult<>(pageNum, pageSize, result.getTotal(), result.getRecords());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addSales(Sales sales, String operator) {
        // 1. 校验库存是否充足
        int decreased = stockMapper.decreaseStock(sales.getDrugId(), sales.getQuantity());
        if (decreased <= 0) {
            throw new RuntimeException("库存不足，无法完成销售！");
        }

        // 2. 生成销售单号
        String salesNo = salesMapper.generateSalesNo();
        sales.setSalesNo(salesNo);

        // 3. 设置操作员和日期
        sales.setOperator(operator);
        sales.setSalesDate(LocalDate.now());

        // 4. 计算总金额
        sales.setTotalAmount(
            sales.getRetailPrice().multiply(new java.math.BigDecimal(sales.getQuantity()))
        );

        // 5. 保存销售记录
        return salesMapper.insert(sales) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteSales(Integer id) {
        Sales sales = salesMapper.selectById(id);
        if (sales == null) {
            return false;
        }
        // 库存回滚：恢复已扣减的库存
        stockMapper.increaseStock(sales.getDrugId(), sales.getQuantity());
        // 删除销售记录
        return salesMapper.deleteById(id) > 0;
    }

    @Override
    public Sales getDetail(Integer id) {
        return salesMapper.selectByIdWithDrug(id);
    }

    @Override
    public Map<String, Object> getTodayStats() {
        return salesMapper.getTodayStats(LocalDate.now());
    }

    @Override
    public List<Map<String, Object>> getWeeklyTrend() {
        return salesMapper.getWeeklyTrend(LocalDate.now().minusDays(7));
    }
}
