<template>
  <div class="order-container">
    <van-nav-bar title="我的订单" fixed placeholder />

    <van-tabs v-model:active="activeTab" sticky @change="onTabChange">
      <van-tab title="全部" name="all" />
      <van-tab title="待付款" name="1" />
      <van-tab title="待接单" name="2" />
      <van-tab title="已接单" name="3" />
      <van-tab title="派送中" name="4" />
      <van-tab title="已完成" name="5" />
    </van-tabs>

    <div class="order-list" v-if="orders.length > 0">
      <div class="order-item" v-for="item in orders" :key="item.id" @click="goDetail(item.id)">
        <div class="order-header">
          <div class="order-number">订单号：{{ item.number }}</div>
          <div class="status">{{ getStatusText(item.status) }}</div>
        </div>
        <div class="dish-item" v-for="dish in item.orderDetailList" :key="dish.id">
          <van-image width="50" height="50" :src="dish.image" radius="4" />
          <div class="name">{{ dish.name }}</div>
          <div class="num">x{{ dish.number }}</div>
        </div>
        <div class="total">
          共 {{ item.orderDetailList.length }} 件商品，实付
          <span class="price">￥{{ item.amount }}</span>
        </div>
      </div>
    </div>

    <div v-else class="empty-state">
      <van-empty description="暂无订单记录" />
    </div>

    <!-- 底部导航 -->
    <van-tabbar route>
      <van-tabbar-item replace to="/home" icon="shop-o">点餐</van-tabbar-item>
      <van-tabbar-item replace to="/cart" icon="cart-o">购物车</van-tabbar-item>
      <van-tabbar-item replace to="/order" icon="orders-o">订单</van-tabbar-item>
      <van-tabbar-item replace to="/address" icon="location-o">地址簿</van-tabbar-item>
      <van-tabbar-item replace to="/account" icon="user-o">账号</van-tabbar-item>
    </van-tabbar>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import request from '../utils/request';

const router = useRouter();
const activeTab = ref('all');
const orders = ref<any[]>([]);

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

const fetchOrders = async () => {
  try {
    const params: Record<string, any> = { page: 1, pagesize: 100 };
    if (activeTab.value !== 'all') {
      params.status = activeTab.value;
    }
    const res: any = await request.get('/user/order/historyOrders', { params });
    orders.value = res.records || [];
  } catch (error) {
    console.error(error);
  }
};

const onTabChange = () => {
  fetchOrders();
};

const goDetail = (id: number) => {
  router.push(`/order-detail/${id}`);
};

onMounted(() => {
  fetchOrders();
});
</script>

<style scoped>
.order-container {
  height: 100%;
  background: #f0f2f5;
  padding-bottom: 50px;
  overflow-y: auto;
}

.order-item {
  margin: 10px;
  background: #ffffff;
  border-radius: 12px;
  padding: 15px;
  border: 1px solid #e5e7eb;
}

.order-header {
  display: flex;
  justify-content: space-between;
  font-size: 13px;
  color: #9ca3af;
  margin-bottom: 10px;
  padding-bottom: 10px;
  border-bottom: 1px solid #f3f4f6;
}

.status {
  color: #f59e0b;
  font-weight: 500;
}

.dish-item {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.dish-item .name {
  flex: 1;
  margin-left: 10px;
  font-size: 14px;
  color: #1f2937;
  font-weight: 500;
}

.dish-item .num {
  font-size: 13px;
  color: #9ca3af;
}

.total {
  text-align: right;
  font-size: 13px;
  color: #9ca3af;
  margin-top: 10px;
}

.total .price {
  font-size: 16px;
  font-weight: bold;
  color: #2563eb;
}

.order-footer {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  margin-top: 15px;
  padding-top: 15px;
  border-top: 1px solid #f3f4f6;
}
</style>
