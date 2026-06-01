/**
 * 药房管理系统 - 公共JavaScript
 */

// 确认删除
function confirmDelete(url) {
    if (confirm('确定要删除这条记录吗？此操作不可撤销！')) {
        window.location.href = url;
    }
}

// 确认入库
function confirmInstock(url) {
    if (confirm('确认入库该采购单吗？入库后将增加对应药品的库存数量。')) {
        window.location.href = url;
    }
}

// 返回上一页
function goBack() {
    window.history.back();
}

// 自动计算总金额
function calcTotalAmount(priceField, quantityField, totalField) {
    var price = parseFloat(document.getElementById(priceField).value) || 0;
    var quantity = parseInt(document.getElementById(quantityField).value) || 0;
    document.getElementById(totalField).value = (price * quantity).toFixed(2);
}

// 初始化提示消息自动消失
$(document).ready(function() {
    setTimeout(function() {
        $('.alert').fadeOut('slow');
    }, 3000);
});
