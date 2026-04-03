<template>
  <div class="order-detail-container">
    <van-nav-bar
      title="订单详情"
      left-arrow
      @click-left="router.back()"
      fixed
      placeholder
    />

    <div v-if="orderDetail" class="detail-content">
      <!-- 订单状态头部 -->
      <div class="status-header">
        <div class="status-text">{{ getStatusText(orderDetail.status) }}</div>
        <div class="status-desc" v-if="orderDetail.status === 1">请尽快完成支付，超时订单将自动取消</div>
        <div class="status-desc" v-if="orderDetail.status === 5">感谢您的信任，期待再次光临</div>
      </div>

      <!-- 订单商品列表 -->
      <div class="goods-card">
        <div class="shop-name">社区外卖</div>
        <div class="goods-list">
          <div class="goods-item" v-for="item in orderDetail.orderDetailList" :key="item.id">
            <van-image width="60" height="60" :src="item.image" radius="4" />
            <div class="goods-info">
              <div class="name">{{ item.name }}</div>
              <div class="flavor" v-if="item.dishFlavor">{{ item.dishFlavor }}</div>
            </div>
            <div class="price-num">
              <div class="price">￥{{ item.amount }}</div>
              <div class="num">x{{ item.number }}</div>
            </div>
          </div>
        </div>

        <div class="fee-row">
          <span>打包费</span>
          <span class="price">￥{{ orderDetail.packAmount || 0 }}</span>
        </div>

        <div class="total-row">
          实付 <span>￥{{ orderDetail.amount }}</span>
        </div>
      </div>

      <!-- 评价按钮 -->
      <div class="review-btn-section" v-if="orderDetail.status === 5">
        <van-button type="primary" block round color="#2563eb" @click="goReview">
          立即评价
        </van-button>
      </div>

      <!-- 订单信息信息 -->
      <div class="info-card">
        <div class="card-title">配送信息</div>
        <van-cell-group :border="false">
          <van-cell title="期望时间" :value="formatTime(orderDetail.estimatedDeliveryTime)" />
          <van-cell title="配送地址">
            <template #label>
              <div style="color: #94a3b8;">{{ orderDetail.address }}</div>
              <div style="color: #94a3b8;">{{ orderDetail.consignee }} {{ orderDetail.phone }}</div>
            </template>
          </van-cell>
          <van-cell title="配送服务" value="由商家提供配送服务" />
        </van-cell-group>
      </div>

      <div class="info-card">
        <div class="card-title">订单信息</div>
        <van-cell-group :border="false">
          <van-cell title="订单号码" :value="orderDetail.number" />
          <van-cell title="下单时间" :value="orderDetail.orderTime" />
          <van-cell title="支付方式" :value="orderDetail.payMethod === 1 ? '微信支付' : '支付宝支付'" />
          <van-cell title="订单备注" :value="orderDetail.remark || '无'" />
          <van-cell title="餐具数量" :value="orderDetail.tablewareStatus === 1 ? '按餐量提供' : `${orderDetail.tablewareNumber} 份`" />
        </van-cell-group>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import request from '../utils/request';
import dayjs from 'dayjs';

const route = useRoute();
const router = useRouter();
const orderDetail = ref<any>(null);

const formatTime = (timeStr: string) => {
  if (!timeStr) return '';
  return dayjs(timeStr).format('YYYY-MM-DD HH:mm');
};

const goReview = () => {
  router.push({ path: '/review', query: { orderId: orderDetail.value.id, orderNumber: orderDetail.value.number } });
};

const getStatusText = (status: number) => {
  const map: Record<number, string> = {
    1: '待付款',
    2: '待接单',
    3: '已接单',
    4: '派送中',
    5: '已完成',
    6: '已取消'
  };
  return map[status] || '未知状态';
};

const fetchOrderDetail = async () => {
  const orderId = route.params.id;
  try {
    const res: any = await request.get(`/user/order/orderDetail/${orderId}`);
    orderDetail.value = res;
  } catch (error) {
    console.error(error);
  }
};

onMounted(() => {
  fetchOrderDetail();
});
</script>

<style scoped>
.order-detail-container {
  height: 100%;
  background: #f0f2f5;
  padding-bottom: 20px;
  overflow-y: auto;
}

.status-header {
  padding: 30px 20px;
  background: linear-gradient(135deg, #2563eb, #3b82f6);
  color: #ffffff;
  border-radius: 0 0 16px 16px;
  margin-bottom: 15px;
}

.status-text {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 8px;
  color: #ffffff;
}

.status-desc {
  font-size: 13px;
  color: rgba(255,255,255,0.75);
}

.goods-card, .info-card {
  margin: 15px;
  background: #ffffff;
  border-radius: 12px;
  padding: 15px;
  border: 1px solid #e5e7eb;
}

.shop-name {
  font-size: 15px;
  font-weight: bold;
  padding-bottom: 15px;
  border-bottom: 1px solid #f3f4f6;
  color: #1f2937;
}

.goods-list {
  margin-top: 15px;
}

.goods-item {
  display: flex;
  margin-bottom: 15px;
}

.goods-info {
  flex: 1;
  margin-left: 12px;
}

.name {
  font-size: 14px;
  color: #1f2937;
  font-weight: bold;
}

.flavor {
  font-size: 12px;
  color: #9ca3af;
  margin-top: 4px;
}

.price-num {
  text-align: right;
}

.price {
  font-size: 14px;
  font-weight: bold;
  color: #1f2937;
}

.num {
  font-size: 12px;
  color: #9ca3af;
  margin-top: 4px;
}

.fee-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 15px;
  font-size: 14px;
  color: #6b7280;
}

.total-row {
  text-align: right;
  padding-top: 15px;
  border-top: 1px dashed #e5e7eb;
  font-size: 14px;
  color: #6b7280;
  margin-top: 10px;
}

.review-btn-section { margin: 15px; }

.total-row span {
  font-size: 20px;
  font-weight: bold;
  color: #2563eb;
}

.card-title {
  font-size: 15px;
  font-weight: bold;
  color: #1f2937;
  margin-bottom: 10px;
  padding-left: 5px;
  border-left: 3px solid #2563eb;
}

/* 覆盖van-cell背景使其透明 */
:deep(.van-cell) {
  background-color: transparent !important;
  padding: 10px 0;
  color: #9ca3af;
}

:deep(.van-cell__title) {
  color: #6b7280 !important;
}

:deep(.van-cell__value) {
  color: #1f2937 !important;
}

:deep(.van-cell::after) {
  display: none;
}
</style>
