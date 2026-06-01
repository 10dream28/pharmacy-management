package com.pharmacy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.pharmacy.common.PageResult;
import com.pharmacy.entity.Supplier;
import java.util.List;

/**
 * 供应商服务接口
 */
public interface SupplierService extends IService<Supplier> {

    PageResult<Supplier> page(int pageNum, int pageSize, String keyword);

    List<Supplier> findAll();

    boolean addSupplier(Supplier supplier);

    boolean updateSupplier(Supplier supplier);

    boolean deleteSupplier(Integer id);
}
