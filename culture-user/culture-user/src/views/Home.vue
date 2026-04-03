<template>
  <div class="home-container">
    <van-nav-bar fixed placeholder :border="false" class="custom-nav-bar">
      <template #title>
        <div class="nav-title">蛤蟆小区社区餐馆</div>
      </template>
      <template #right>
        <van-icon name="user-circle-o" size="24" @click="handleLogout" class="user-icon" />
      </template>
    </van-nav-bar>

    <div class="shop-status" v-if="shopStatus !== null">
      <van-notice-bar
        v-if="shopStatus !== null && notifications.length === 0"
        :text="shopStatus === 1 ? '🎉 营业中，欢迎下单~' : '💤 店铺休息中，暂停接单'"
        :color="shopStatus === 1 ? '#10b981' : '#f59e0b'"
        :background="shopStatus === 1 ? 'rgba(16,185,129,0.1)' : 'rgba(245,158,11,0.1)'"
        left-icon="volume-o"
      />
      <van-notice-bar
        v-for="item in notifications"
        :key="item.id"
        :text="item.title"
        color="#2563eb"
        background="rgba(37,99,235,0.08)"
        left-icon="megaphone-o"
        class="notice-bar"
      />
    </div>

    <!-- 顶部欢迎卡片 -->
    <div class="welcome-card" v-if="shopStatus !== null">
      <div class="welcome-info">
        <h3>欢迎光临</h3>
        <p>为您提供最新鲜的社区美食</p>
      </div>
      <van-image width="80" height="80" :src="frogImg" round />
    </div>

    <div class="main-content" :class="{ 'with-welcome': shopStatus !== null }">
      <!-- 左侧分类 -->
      <div class="category-sidebar">
        <van-sidebar v-model="activeCategory" @change="onCategoryChange">
          <van-sidebar-item v-for="item in categories" :key="item.id" :title="item.name" />
        </van-sidebar>
      </div>

      <!-- 右侧商品列表 -->
      <div class="goods-list" ref="goodsListRef">
        <div v-if="goods.length === 0" class="empty-state">
          <van-empty image="search" description="暂无商品" />
        </div>
        <div v-else class="goods-item" v-for="item in goods" :key="item.id">
          <van-image
            width="85"
            height="85"
            fit="cover"
            :src="item.image"
            radius="8"
            class="goods-img"
          />
          <div class="goods-info">
            <div class="goods-name">{{ item.name }}</div>
            <div class="goods-desc">{{ item.description || '暂无描述' }}</div>
            <div class="goods-sales">月售 {{ item.sales || 0 }} 份</div>
            <div class="goods-bottom">
              <span class="price"><span class="price-symbol">￥</span>{{ item.price }}</span>
              <van-icon
                name="add"
                color="#2563eb"
                size="26px"
                @click="addToCart(item)"
                v-if="shopStatus === 1"
                class="add-btn"
              />
              <van-icon
                name="add"
                color="#d1d5db"
                size="26px"
                v-else
              />
            </div>
          </div>
        </div>
      </div>
    </div>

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
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import request from '../utils/request';
import { showSuccessToast, showConfirmDialog } from 'vant';
import frogImg from '../assets/frog.jpg';

const router = useRouter();
const shopStatus = ref<number | null>(null);
const categories = ref<any[]>([]);
const activeCategory = ref(0);
const goods = ref<any[]>([]);
const notifications = ref<any[]>([]);
const cartCount = ref(0);

const fetchShopStatus = async () => {
  try {
    const res: any = await request.get('/user/shop/status');
    shopStatus.value = res;
  } catch (error) {
    console.error(error);
  }
};

const fetchCategories = async () => {
  try {
    const res: any = await request.get('/user/category/list');
    categories.value = res;
    if (categories.value.length > 0) {
      fetchGoods(categories.value[0]);
    }
  } catch (error) {
    console.error(error);
  }
};

const fetchGoods = async (category: any) => {
  try {
    let url = '';
    if (category.type === 1) {
      url = `/user/dish/list?categoryId=${category.id}`;
    } else {
      url = `/user/setmeal/list?categoryId=${category.id}`;
    }
    const res: any = await request.get(url);
    goods.value = res;
  } catch (error) {
    console.error(error);
  }
};

const fetchNotifications = async () => {
  try {
    const res: any = await request.get('/user/notice/list');
    notifications.value = res || [];
  } catch (error) {}
};

const fetchCartCount = async () => {
  try {
    const res: any = await request.get('/user/shoppingCart/list');
    let count = 0;
    res.forEach((item: any) => {
      count += item.number;
    });
    cartCount.value = count;
  } catch (error) {
    console.error(error);
  }
};

const onCategoryChange = (index: number) => {
  fetchGoods(categories.value[index]);
};

const addToCart = async (item: any) => {
  try {
    const payload: any = {};
    const category = categories.value[activeCategory.value];
    if (category.type === 1) {
      payload.dishId = item.id;
    } else {
      payload.setmealId = item.id;
    }

    await request.post('/user/shoppingCart/add', payload);
    showSuccessToast('添加成功');
    fetchCartCount();
  fetchNotifications();
  } catch (error) {
    console.error(error);
  }
};

const handleLogout = () => {
  showConfirmDialog({
    title: '提示',
    message: '确认退出登录吗？',
  }).then(async () => {
    try {
      await request.post('/user/user/logout');
      localStorage.removeItem('token');
      localStorage.removeItem('userId');
      localStorage.removeItem('openid');
      router.push('/login');
    } catch (error) {
      console.error(error);
    }
  }).catch(() => {
    // on cancel
  });
};

onMounted(() => {
  fetchShopStatus();
  fetchCategories();
  fetchCartCount();
  fetchNotifications();
});
</script>

<style scoped>
.home-container {
  height: 100%;
  display: flex;
  flex-direction: column;
  background: #f0f2f5;
  overflow: hidden;
}

.custom-nav-bar {
  background: #ffffff !important;
  border-bottom: 1px solid #e5e7eb !important;
}

.custom-nav-bar :deep(.van-nav-bar__title) {
  max-width: 70%;
}

.nav-title {
  color: #1f2937;
  font-weight: bold;
  font-size: 18px;
  letter-spacing: 1px;
}

.user-icon {
  color: #9ca3af;
}

.welcome-card {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 15px 20px;
  background: #ffffff;
  margin: 10px;
  border-radius: 12px;
  border: 1px solid #e5e7eb;
  box-shadow: 0 2px 8px rgba(0,0,0,0.06);
}

.welcome-info h3 {
  margin: 0 0 5px;
  font-size: 18px;
  color: #1f2937;
}

.welcome-info p {
  margin: 0;
  font-size: 12px;
  color: #9ca3af;
}

.main-content {
  flex: 1;
  display: flex;
  overflow: hidden;
  margin-bottom: 50px;
  background: #f0f2f5;
}

.main-content.with-welcome {
  border-top-left-radius: 16px;
  border-top-right-radius: 16px;
}

.category-sidebar {
  width: 90px;
  background-color: #ffffff;
  overflow-y: auto;
  border-right: 1px solid #f3f4f6;
}

.category-sidebar :deep(.van-sidebar-item) {
  background-color: transparent;
  padding: 16px 12px;
  font-size: 14px;
  color: #6b7280;
}

.category-sidebar :deep(.van-sidebar-item--select) {
  background-color: rgba(37, 99, 235, 0.08);
  font-weight: 600;
  color: #2563eb;
  border-radius: 0 8px 8px 0;
}

.category-sidebar :deep(.van-sidebar-item--select::before) {
  width: 4px;
  height: 20px;
  background-color: #2563eb;
  border-radius: 0 4px 4px 0;
}

.goods-list {
  flex: 1;
  background-color: #ffffff;
  border-radius: 12px;
  margin: 0 10px 10px 0;
  overflow-y: auto;
  padding: 12px;
  scroll-behavior: smooth;
}

.empty-state {
  margin-top: 40px;
}

.goods-item {
  display: flex;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #f3f4f6;
}

.goods-img {
  box-shadow: 0 2px 8px rgba(0,0,0,0.08);
}

.goods-info {
  flex: 1;
  margin-left: 12px;
  display: flex;
  flex-direction: column;
}

.goods-name {
  font-size: 16px;
  font-weight: bold;
  color: #1f2937;
  margin-bottom: 4px;
}

.goods-desc {
  font-size: 12px;
  color: #9ca3af;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 2;
  overflow: hidden;
  line-height: 1.4;
  flex: 1;
}

.goods-sales {
  font-size: 11px;
  color: #9ca3af;
  margin-top: 4px;
}

.goods-bottom {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 8px;
}

.price {
  color: #2563eb;
  font-size: 18px;
  font-weight: bold;
}

.price-symbol {
  font-size: 12px;
  margin-right: 2px;
}

.add-btn {
  cursor: pointer;
  transition: transform 0.1s;
}

.add-btn:active {
  transform: scale(0.9);
}
</style>
