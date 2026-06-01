package com.pharmacy.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pharmacy.common.PageResult;
import com.pharmacy.entity.Supplier;
import com.pharmacy.mapper.SupplierMapper;
import com.pharmacy.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SupplierServiceImpl extends ServiceImpl<SupplierMapper, Supplier> implements SupplierService {

    @Autowired
    private SupplierMapper supplierMapper;

    @Override
    public PageResult<Supplier> page(int pageNum, int pageSize, String keyword) {
        Page<Supplier> page = new Page<>(pageNum, pageSize);
        var result = supplierMapper.selectPageWithKeyword(page, keyword);
        return new PageResult<>(pageNum, pageSize, result.getTotal(), result.getRecords());
    }

    @Override
    public List<Supplier> findAll() {
        return supplierMapper.selectList(null);
    }

    @Override
    public boolean addSupplier(Supplier supplier) {
        return supplierMapper.insert(supplier) > 0;
    }

    @Override
    public boolean updateSupplier(Supplier supplier) {
        return supplierMapper.updateById(supplier) > 0;
    }

    @Override
    public boolean deleteSupplier(Integer id) {
        return supplierMapper.deleteById(id) > 0;
    }
}
