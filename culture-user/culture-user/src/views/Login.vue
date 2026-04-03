<template>
  <div class="login-container">
    <div class="header">
      <div class="logo-box">
        <van-icon name="shop-o" size="40" color="#ffffff" />
      </div>
      <h2>蛤蟆小区社区餐馆</h2>
      <p>用心服务，美味到家</p>
    </div>

    <div class="form-container">
      <div class="form-card">
        <van-form @submit="onSubmit">
          <van-cell-group inset>
            <van-field
              v-model="username"
              name="username"
              label="账号"
              placeholder="请输入账号"
              left-icon="user-o"
              :rules="[{ required: true, message: '请填写账号' }]"
              clearable
            />
            <van-field
              v-model="password"
              type="password"
              name="password"
              label="密码"
              placeholder="请输入密码"
              left-icon="lock"
              :rules="[{ required: true, message: '请填写密码' }]"
              clearable
            />
          </van-cell-group>
          <div class="btn-group">
            <van-button
              class="login-btn"
              round
              block
              type="primary"
              native-type="submit"
              :loading="loading"
            >
              登 录
            </van-button>
            <van-button
              class="register-btn"
              round
              block
              plain
              type="primary"
              :loading="loading"
              @click.prevent="goToRegister"
            >
              注 册
            </van-button>
          </div>
        </van-form>
      </div>
    </div>
    <div class="footer-text">
      <p>登录/注册即代表同意《用户服务协议》</p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import request from '../utils/request';
import { showSuccessToast } from 'vant';

const router = useRouter();
const username = ref('');
const password = ref('');
const loading = ref(false);

const onSubmit = async () => {
  loading.value = true;
  try {
    const res: any = await request.post('/user/user/login', {
      username: username.value,
      password: password.value
    });

    localStorage.setItem('token', res.token);
    localStorage.setItem('userId', res.id);

    showSuccessToast('登录成功');
    router.push('/home');
  } catch (error) {
    console.error('Login error', error);
  } finally {
    loading.value = false;
  }
};

const goToRegister = () => {
  router.push('/register');
};
</script>

<style scoped>
.login-container {
  height: 100%;
  background: linear-gradient(135deg, #f0f2f5 0%, #e5e7eb 100%);
  display: flex;
  flex-direction: column;
  position: relative;
  overflow: hidden;
}

.header {
  padding: 80px 20px 50px;
  text-align: center;
}

.logo-box {
  width: 80px;
  height: 80px;
  background: linear-gradient(135deg, #2563eb, #3b82f6);
  border-radius: 20px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 20px;
  box-shadow: 0 8px 24px rgba(37, 99, 235, 0.25);
}

.header h2 {
  margin: 0;
  font-size: 26px;
  font-weight: bold;
  letter-spacing: 1px;
  color: #1f2937;
}

.header p {
  margin-top: 10px;
  font-size: 14px;
  color: #6b7280;
}

.form-container {
  padding: 0 20px;
  margin-top: 10px;
}

.form-card {
  background: #ffffff;
  border: 1px solid #e5e7eb;
  border-radius: 16px;
  padding: 30px 10px 20px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.08);
}

.btn-group {
  margin: 30px 16px 10px;
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.login-btn {
  height: 44px;
  font-size: 16px;
  font-weight: bold;
  background: linear-gradient(135deg, #2563eb, #3b82f6) !important;
  border: none !important;
  box-shadow: 0 4px 14px rgba(37, 99, 235, 0.3);
}

.register-btn {
  height: 44px;
  font-size: 16px;
  font-weight: bold;
  border: 1px solid #2563eb !important;
  color: #2563eb !important;
  background: transparent !important;
}

.footer-text {
  position: absolute;
  bottom: 30px;
  width: 100%;
  text-align: center;
  color: #9ca3af;
  font-size: 12px;
}
</style>
