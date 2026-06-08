-- ============================================================
-- 药房管理系统(Pharmacy Management System)数据库初始化脚本
-- ============================================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS pharmacy DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pharmacy;

-- ============================================================
-- 1. 药品表 (drug)
-- ============================================================
DROP TABLE IF EXISTS `drug`;
CREATE TABLE `drug` (
    `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '药品ID',
    `drug_code` VARCHAR(50) NOT NULL UNIQUE COMMENT '药品编码',
    `drug_name` VARCHAR(100) NOT NULL COMMENT '药品名称',
    `category` VARCHAR(50) NOT NULL COMMENT '药品分类(处方药/非处方药/中药/西药/保健品)',
    `specification` VARCHAR(100) DEFAULT NULL COMMENT '规格',
    `unit` VARCHAR(20) DEFAULT '盒' COMMENT '单位(盒/瓶/袋/支)',
    `manufacturer` VARCHAR(200) DEFAULT NULL COMMENT '生产厂家',
    `purchase_price` DECIMAL(10,2) DEFAULT 0.00 COMMENT '进货价',
    `retail_price` DECIMAL(10,2) NOT NULL COMMENT '零售价',
    `description` TEXT DEFAULT NULL COMMENT '药品描述',
    `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除（0-未删除, 1-已删除）',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='药品表';

-- ============================================================
-- 2. 供应商表 (supplier)
-- ============================================================
DROP TABLE IF EXISTS `supplier`;
CREATE TABLE `supplier` (
    `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '供应商ID',
    `supplier_name` VARCHAR(100) NOT NULL COMMENT '供应商名称',
    `contact_person` VARCHAR(50) DEFAULT NULL COMMENT '联系人',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `address` VARCHAR(200) DEFAULT NULL COMMENT '地址',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='供应商表';

-- ============================================================
-- 3. 采购表 (purchase)
-- ============================================================
DROP TABLE IF EXISTS `purchase`;
CREATE TABLE `purchase` (
    `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '采购ID',
    `purchase_no` VARCHAR(50) NOT NULL UNIQUE COMMENT '采购单号',
    `supplier_id` INT NOT NULL COMMENT '供应商ID',
    `drug_id` INT NOT NULL COMMENT '药品ID',
    `quantity` INT NOT NULL COMMENT '采购数量',
    `purchase_price` DECIMAL(10,2) NOT NULL COMMENT '采购单价',
    `total_amount` DECIMAL(12,2) NOT NULL COMMENT '总金额',
    `purchase_date` DATE NOT NULL COMMENT '采购日期',
    `status` VARCHAR(20) DEFAULT '待入库' COMMENT '状态(待入库/已入库)',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='采购表';

-- ============================================================
-- 4. 销售表 (sales)
-- ============================================================
DROP TABLE IF EXISTS `sales`;
CREATE TABLE `sales` (
    `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '销售ID',
    `sales_no` VARCHAR(50) NOT NULL UNIQUE COMMENT '销售单号',
    `drug_id` INT NOT NULL COMMENT '药品ID',
    `quantity` INT NOT NULL COMMENT '销售数量',
    `retail_price` DECIMAL(10,2) NOT NULL COMMENT '销售单价',
    `total_amount` DECIMAL(12,2) NOT NULL COMMENT '总金额',
    `customer_name` VARCHAR(50) DEFAULT NULL COMMENT '顾客姓名',
    `sales_date` DATE NOT NULL COMMENT '销售日期',
    `operator` VARCHAR(50) DEFAULT NULL COMMENT '操作员',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='销售表';

-- ============================================================
-- 5. 库存表 (stock)
-- ============================================================
DROP TABLE IF EXISTS `stock`;
CREATE TABLE `stock` (
    `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '库存ID',
    `drug_id` INT NOT NULL UNIQUE COMMENT '药品ID',
    `current_quantity` INT DEFAULT 0 COMMENT '当前库存数量',
    `min_threshold` INT DEFAULT 10 COMMENT '最低库存阈值',
    `max_threshold` INT DEFAULT 1000 COMMENT '最高库存阈值',
    `last_check_time` DATETIME DEFAULT NULL COMMENT '最后盘点时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='库存表';

-- ============================================================
-- 6. 用户表 (user)
-- ============================================================
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码(BCrypt加密)',
    `real_name` VARCHAR(50) DEFAULT NULL COMMENT '真实姓名',
    `role` VARCHAR(20) DEFAULT 'operator' COMMENT '角色(admin/operator)',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '电话',
    `status` TINYINT DEFAULT 1 COMMENT '状态(1启用/0禁用)',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ============================================================
-- 初始测试数据
-- ============================================================

-- 用户数据 (密码: admin123 和 user123 的BCrypt加密值)
INSERT INTO `user` (`username`, `password`, `real_name`, `role`, `phone`, `status`) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '系统管理员', 'admin', '13800000001', 1),
('zhangsan', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '张三', 'operator', '13800000002', 1);

-- 药品数据
INSERT INTO `drug` (`drug_code`, `drug_name`, `category`, `specification`, `unit`, `manufacturer`, `purchase_price`, `retail_price`, `description`) VALUES
('YPO00001', '阿莫西林胶囊', '处方药', '0.5g*24粒', '盒', '华北制药股份有限公司', 8.50, 12.80, '用于敏感菌所致各种感染'),
('YPO00002', '布洛芬缓释胶囊', '非处方药', '0.3g*20粒', '盒', '中美天津史克制药有限公司', 15.00, 22.50, '用于缓解轻至中度疼痛'),
('YPO00003', '复方板蓝根颗粒', '中药', '15g*20袋', '袋', '广州白云山和记黄埔中药有限公司', 6.80, 10.00, '清热解毒，凉血利咽'),
('YPO00004', '维生素C片', '保健品', '100mg*100片', '瓶', '汤臣倍健股份有限公司', 25.00, 38.00, '补充维生素C'),
('YPO00005', '氯雷他定片', '非处方药', '10mg*6片', '盒', '西安杨森制药有限公司', 12.00, 18.50, '用于缓解过敏性鼻炎症状'),
('YPO00006', '头孢克肟分散片', '处方药', '0.1g*12片', '盒', '广州白云山制药股份有限公司', 28.00, 42.00, '用于敏感菌株引起的感染'),
('YPO00007', '连花清瘟胶囊', '中成药', '0.35g*48粒', '盒', '以岭药业股份有限公司', 18.50, 27.80, '清瘟解毒，宣肺泄热'),
('YPO00008', '藿香正气口服液', '中成药', '10ml*10支', '盒', '太极集团重庆涪陵制药厂有限公司', 9.00, 13.50, '解表化湿，理气和中'),
('YPO00009', '复方甘草片', '处方药', '100片', '瓶', '东北制药集团股份有限公司', 4.50, 7.00, '用于镇咳祛痰'),
('YPO00010', '创可贴', '医疗器械', '100片装', '盒', '云南白药集团股份有限公司', 6.00, 9.00, '用于小创伤止血和保护'),
('YPO00011', '板蓝根颗粒', '中药', '10g*20袋', '袋', '北京同仁堂科技发展股份有限公司', 5.50, 8.50, '清热解毒'),
('YPO00012', '奥美拉唑肠溶胶囊', '处方药', '20mg*14粒', '盒', '阿斯利康制药有限公司', 35.00, 52.00, '用于胃酸过多引起的烧心和反酸');

-- 供应商数据
INSERT INTO `supplier` (`supplier_name`, `contact_person`, `phone`, `email`, `address`) VALUES
('华润医药商业集团有限公司', '李明', '010-88886666', 'liming@huarun.com', '北京市朝阳区建国路88号'),
('九州通医药集团', '王强', '027-88887777', 'wangqiang@jzt.com', '湖北省武汉市汉阳区龙阳大道特8号'),
('广州白云山医药集团', '赵丽', '020-88885555', 'zhaoli@gzbys.com', '广州市荔湾区沙面北街45号'),
('华东医药股份有限公司', '陈伟', '0571-88884444', 'chenwei@eastchinapharm.com', '杭州市拱墅区莫干山路866号');

-- 库存数据
INSERT INTO `stock` (`drug_id`, `current_quantity`, `min_threshold`, `max_threshold`, `last_check_time`) VALUES
(1, 200, 20, 500, '2026-05-25 09:00:00'),
(2, 150, 15, 400, '2026-05-25 09:00:00'),
(3, 300, 30, 600, '2026-05-25 09:00:00'),
(4, 80, 10, 300, '2026-05-25 09:00:00'),
(5, 5, 10, 200, '2026-05-25 09:00:00'),
(6, 60, 15, 300, '2026-05-25 09:00:00'),
(7, 120, 20, 400, '2026-05-25 09:00:00'),
(8, 90, 20, 400, '2026-05-25 09:00:00'),
(9, 45, 10, 200, '2026-05-25 09:00:00'),
(10, 500, 50, 1000, '2026-05-25 09:00:00'),
(11, 8, 20, 500, '2026-05-25 09:00:00'),
(12, 35, 10, 200, '2026-05-25 09:00:00');

-- 销售数据 (近期测试数据)
INSERT INTO `sales` (`sales_no`, `drug_id`, `quantity`, `retail_price`, `total_amount`, `customer_name`, `sales_date`, `operator`, `remark`) VALUES
('XS20260530001', 1, 2, 12.80, 25.60, '刘先生', '2026-05-30', '张三', '感冒开药'),
('XS20260530002', 3, 5, 10.00, 50.00, '陈女士', '2026-05-30', '张三', '预防感冒'),
('XS20260531001', 2, 1, 22.50, 22.50, '黄先生', '2026-05-31', '张三', '头疼'),
('XS20260531002', 7, 3, 27.80, 83.40, '周女士', '2026-05-31', '张三', '流感治疗'),
('XS20260601001', 10, 2, 9.00, 18.00, '林先生', '2026-06-01', '张三', '伤口处理'),
('XS20260601002', 4, 1, 38.00, 38.00, '孙女士', '2026-06-01', '张三', '补充维C');

-- 采购数据
INSERT INTO `purchase` (`purchase_no`, `supplier_id`, `drug_id`, `quantity`, `purchase_price`, `total_amount`, `purchase_date`, `status`, `remark`) VALUES
('CG20260525001', 1, 1, 100, 8.50, 850.00, '2026-05-25', '已入库', '常规采购'),
('CG20260525002', 2, 4, 50, 25.00, 1250.00, '2026-05-25', '已入库', '补充库存'),
('CG20260528001', 3, 7, 80, 18.50, 1480.00, '2026-05-28', '已入库', '季节性备货'),
('CG20260528002', 1, 8, 60, 9.00, 540.00, '2026-05-28', '待入库', '待验收');
