<template>
  <div class="account-container">
    <van-nav-bar title="账号管理" fixed placeholder />

    <div class="user-info-card">
      <van-image
        v-if="userInfo.avatar"
        round
        width="80"
        height="80"
        :src="userInfo.avatar"
        class="avatar"
      />
      <div class="info-details">
        <div class="name">{{ userInfo.name || '未设置姓名' }}</div>
        <div class="username">用户名：{{ userInfo.username }}</div>
        <div class="phone">手机号：{{ userInfo.phone || '未设置' }}</div>
      </div>
    </div>

    <van-cell-group inset class="action-group">
      <van-cell title="修改密码" is-link @click="showPasswordPopup = true" />
      <van-cell title="修改个人信息" is-link @click="showInfoPopup = true" />
      <van-cell title="我的评价" is-link @click="router.push('/my-reviews')" />
      <van-cell title="实名认证信息" is-link @click="showIdPopup = true" />
    </van-cell-group>

    <div class="logout-btn">
      <van-button round block type="danger" @click="handleLogout">退出登录</van-button>
    </div>

    <!-- 修改密码弹窗 -->
    <van-popup v-model:show="showPasswordPopup" position="bottom" round :style="{ height: '40%' }">
      <div class="popup-title">修改密码</div>
      <van-form @submit="updatePassword">
        <van-cell-group inset>
          <van-field
            v-model="passwordForm.newPassword"
            type="password"
            label="新密码"
            placeholder="请输入新密码"
            :rules="[{ required: true, message: '请填写新密码' }]"
          />
          <van-field
            v-model="passwordForm.confirmPassword"
            type="password"
            label="确认密码"
            placeholder="请再次输入新密码"
            :rules="[
              { required: true, message: '请填写确认密码' },
              { validator: validateConfirmPassword, message: '两次密码不一致' }
            ]"
          />
        </van-cell-group>
        <div style="margin: 16px;">
          <van-button round block type="primary" native-type="submit" :loading="loading">
            确认修改
          </van-button>
        </div>
      </van-form>
    </van-popup>

    <!-- 修改信息弹窗 -->
    <van-popup v-model:show="showInfoPopup" position="bottom" round :style="{ height: '60%' }">
      <div class="popup-title">修改个人信息</div>
      <van-form @submit="updateInfo">
        <van-cell-group inset>
          <van-field
            v-model="infoForm.username"
            label="用户名"
            placeholder="请输入用户名"
            :rules="[{ required: true, message: '请填写用户名' }]"
          />
          <van-field
            v-model="infoForm.name"
            label="姓名"
            placeholder="请输入姓名"
            :rules="[{ required: true, message: '请填写姓名' }]"
          />
          <van-field
            v-model="infoForm.phone"
            type="tel"
            label="手机号"
            placeholder="请输入手机号"
            :rules="[
              { required: true, message: '请填写手机号' },
              { pattern: /^1[3-9]\d{9}$/, message: '手机号格式错误' }
            ]"
          />
          <van-field name="sex" label="性别">
            <template #input>
              <van-radio-group v-model="infoForm.sex" direction="horizontal">
                <van-radio name="男">男</van-radio>
                <van-radio name="女">女</van-radio>
              </van-radio-group>
            </template>
          </van-field>
        </van-cell-group>
        <div style="margin: 16px;">
          <van-button round block type="primary" native-type="submit" :loading="loading">
            保存修改
          </van-button>
        </div>
      </van-form>
    </van-popup>

    <!-- 身份证信息弹窗 -->
    <van-popup v-model:show="showIdPopup" round :style="{ padding: '30px', width: '80%' }">
      <div style="text-align: center; margin-bottom: 20px; font-size: 18px; font-weight: bold; color: #f8fafc;">实名认证信息</div>
      <div style="line-height: 2; font-size: 14px; color: #94a3b8;">
        <div><strong style="color: #f8fafc;">姓名：</strong>{{ userInfo.name }}</div>
        <div><strong style="color: #f8fafc;">性别：</strong>{{ userInfo.sex }}</div>
        <div><strong style="color: #f8fafc;">身份证号：</strong>{{ userInfo.idNumber }}</div>
      </div>
      <div style="margin-top: 30px;">
        <van-button round block type="primary" @click="showIdPopup = false">关闭</van-button>
      </div>
    </van-popup>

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
import { showSuccessToast, showConfirmDialog } from 'vant';

const router = useRouter();
const userInfo = ref<any>({});

const showPasswordPopup = ref(false);
const showInfoPopup = ref(false);
const showIdPopup = ref(false);
const loading = ref(false);

const passwordForm = ref({
  newPassword: '',
  confirmPassword: ''
});

const infoForm = ref({
  username: '',
  name: '',
  phone: '',
  sex: '男'
});

const validateConfirmPassword = (val: string) => val === passwordForm.value.newPassword;

const fetchUserInfo = async () => {
  try {
    const res: any = await request.get('/user/user/info');
    userInfo.value = res;
    // 初始化修改信息表单
    infoForm.value.username = res.username;
    infoForm.value.name = res.name;
    infoForm.value.phone = res.phone;
    infoForm.value.sex = res.sex || '男';
  } catch (error) {
    console.error(error);
  }
};

const updatePassword = async () => {
  loading.value = true;
  try {
    await request.put('/user/user/update', {
      password: passwordForm.value.newPassword
    });
    showSuccessToast('密码修改成功，请重新登录');
    showPasswordPopup.value = false;

    // 清除登录状态并跳转
    localStorage.removeItem('token');
    localStorage.removeItem('userId');
    router.replace('/login');
  } catch (error) {
    console.error(error);
  } finally {
    loading.value = false;
  }
};

const updateInfo = async () => {
  loading.value = true;
  try {
    await request.put('/user/user/update', infoForm.value);
    showSuccessToast('信息修改成功');
    showInfoPopup.value = false;
    fetchUserInfo(); // 刷新数据
  } catch (error) {
    console.error(error);
  } finally {
    loading.value = false;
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
      router.push('/login');
    } catch (error) {
      console.error(error);
    }
  }).catch(() => {});
};

onMounted(() => {
  fetchUserInfo();
});
</script>

<style scoped>
.account-container {
  height: 100%;
  background: #f0f2f5;
  padding-bottom: 60px;
  overflow-y: auto;
}

.user-info-card {
  background: linear-gradient(135deg, #2563eb, #3b82f6);
  margin: 15px;
  border-radius: 12px;
  padding: 20px;
  display: flex;
  align-items: center;
  color: #ffffff;
  border: none;
  box-shadow: 0 4px 16px rgba(37, 99, 235, 0.25);
}

.avatar {
  border: 2px solid rgba(255,255,255,0.3);
}

.info-details {
  margin-left: 20px;
  flex: 1;
}

.info-details .name {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 8px;
  color: #ffffff;
}

.info-details .username,
.info-details .phone {
  font-size: 13px;
  color: rgba(255,255,255,0.75);
  margin-bottom: 4px;
}

.action-group {
  margin-top: 20px;
}

.logout-btn {
  margin: 30px 15px;
}

.popup-title {
  text-align: center;
  font-size: 16px;
  font-weight: bold;
  padding: 15px 0;
  border-bottom: 1px solid #f3f4f6;
  margin-bottom: 15px;
  color: #1f2937;
}
</style>
