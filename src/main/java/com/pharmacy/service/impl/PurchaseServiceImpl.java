package com.pharmacy.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pharmacy.common.PageResult;
import com.pharmacy.entity.Purchase;
import com.pharmacy.mapper.PurchaseMapper;
import com.pharmacy.mapper.StockMapper;
import com.pharmacy.service.PurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 采购服务实现类
 */
@Service
public class PurchaseServiceImpl extends ServiceImpl<PurchaseMapper, Purchase> implements PurchaseService {

    @Autowired
    private PurchaseMapper purchaseMapper;

    @Autowired
    private StockMapper stockMapper;

    @Override
    public PageResult<Purchase> page(int pageNum, int pageSize, String keyword) {
        Page<Purchase> page = new Page<>(pageNum, pageSize);
        var result = purchaseMapper.selectPageWithRelations(page, keyword);
        return new PageResult<>(pageNum, pageSize, result.getTotal(), result.getRecords());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addPurchase(Purchase purchase) {
        // 生成采购单号
        String purchaseNo = purchaseMapper.generatePurchaseNo();
        purchase.setPurchaseNo(purchaseNo);
        // 计算总金额
        purchase.setTotalAmount(
            purchase.getPurchasePrice().multiply(new java.math.BigDecimal(purchase.getQuantity()))
        );
        purchase.setStatus("待入库");
        return purchaseMapper.insert(purchase) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deletePurchase(Integer id) {
        Purchase purchase = purchaseMapper.selectById(id);
        if (purchase != null && "已入库".equals(purchase.getStatus())) {
            // 已入库的采购单，删除时需要扣减库存
            stockMapper.decreaseStock(purchase.getDrugId(), purchase.getQuantity());
        }
        return purchaseMapper.deleteById(id) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean confirmStockIn(Integer id) {
        Purchase purchase = purchaseMapper.selectById(id);
        if (purchase == null || !"待入库".equals(purchase.getStatus())) {
            return false;
        }
        // 增加库存
        stockMapper.increaseStock(purchase.getDrugId(), purchase.getQuantity());
        // 更新采购单状态
        purchase.setStatus("已入库");
        return purchaseMapper.updateById(purchase) > 0;
    }
}
