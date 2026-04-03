<template>
  <div class="cart-container">
    <van-nav-bar title="购物车" fixed placeholder />

    <div v-if="cartList.length === 0" class="empty-cart">
      <van-empty description="购物车空空如也" />
    </div>

    <div v-else class="cart-content">
      <div class="cart-header">
        <span>已选商品</span>
        <span class="clear-btn" @click="clearCart">
          <van-icon name="delete-o" /> 清空
        </span>
      </div>

      <div class="cart-list">
        <div class="cart-item" v-for="item in cartList" :key="item.id">
          <van-image width="60" height="60" fit="cover" :src="item.image" radius="4" />
          <div class="item-info">
            <div class="item-name">{{ item.name }}</div>
            <div class="item-flavor" v-if="item.dishFlavor">{{ item.dishFlavor }}</div>
            <div class="item-bottom">
              <span class="price">￥{{ item.amount }}</span>
              <span class="number">x {{ item.number }}</span>
            </div>
          </div>
        </div>
      </div>
    </div>

    <van-submit-bar :price="totalPrice * 100" button-text="去结算" @submit="onSubmit" v-if="cartList.length > 0" style="bottom: 50px;" />

    <!-- 底部导航 -->
    <van-tabbar route>
      <van-tabbar-item replace to="/home" icon="shop-o">点餐</van-tabbar-item>
      <van-tabbar-item replace to="/cart" icon="cart-o" :badge="cartCount > 0 ? cartCount : ''">购物车</van-tabbar-item>
      <van-tabbar-item replace to="/order" icon="orders-o">订单</van-tabbar-item>
      <van-tabbar-item replace to="/address" icon="location-o">地址簿</van-tabbar-item>
      <van-tabbar-item replace to="/account" icon="user-o">账号</van-tabbar-item>
    </van-tabbar>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import request from '../utils/request';
import { showConfirmDialog, showToast } from 'vant';

const router = useRouter();
const cartList = ref<any[]>([]);

const fetchCartList = async () => {
  try {
    const res: any = await request.get('/user/shoppingCart/list');
    cartList.value = res;
  } catch (error) {
    console.error(error);
  }
};

const cartCount = computed(() => {
  let count = 0;
  cartList.value.forEach(item => {
    count += item.number;
  });
  return count;
});

const totalPrice = computed(() => {
  let total = 0;
  cartList.value.forEach(item => {
    total += item.amount * item.number;
  });
  return total;
});

const clearCart = () => {
  showConfirmDialog({
    title: '提示',
    message: '确认清空购物车吗？',
  }).then(async () => {
    try {
      await request.delete('/user/shoppingCart/clean');
      cartList.value = [];
      showToast('已清空');
    } catch (error) {
      console.error(error);
    }
  }).catch(() => {
    // on cancel
  });
};

const onSubmit = () => {
  router.push('/submit-order');
};

onMounted(() => {
  fetchCartList();
});
</script>

<style scoped>
.cart-container {
  height: 100%;
  background: #f0f2f5;
  padding-bottom: 100px;
  overflow-y: auto;
}

.cart-content {
  background: #ffffff;
  margin: 10px;
  border-radius: 12px;
  padding: 15px;
  border: 1px solid #e5e7eb;
}

.cart-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-bottom: 10px;
  border-bottom: 1px solid #f3f4f6;
  font-size: 14px;
  color: #6b7280;
}

.clear-btn {
  color: #9ca3af;
  display: flex;
  align-items: center;
  gap: 4px;
}

.cart-list {
  margin-top: 15px;
}

.cart-item {
  display: flex;
  margin-bottom: 15px;
}

.item-info {
  flex: 1;
  margin-left: 10px;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

.item-name {
  font-size: 15px;
  font-weight: bold;
  color: #1f2937;
}

.item-flavor {
  font-size: 12px;
  color: #9ca3af;
  margin-top: 4px;
}

.item-bottom {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.price {
  color: #2563eb;
  font-size: 16px;
  font-weight: bold;
}

.number {
  color: #9ca3af;
  font-size: 14px;
}
</style>
