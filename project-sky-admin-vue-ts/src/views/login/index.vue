<template>
  <div class="login-page">
    <!-- 装饰性几何图形背景 -->
    <div class="bg-decoration">
      <div class="shape shape-1"></div>
      <div class="shape shape-2"></div>
      <div class="shape shape-3"></div>
      <div class="shape shape-4"></div>
      <div class="grid-overlay"></div>
    </div>

    <!-- 登录卡片 -->
    <div class="login-card">
      <!-- 左侧品牌区 -->
      <div class="brand-section">
        <div class="brand-icon">
          <svg width="56" height="56" viewBox="0 0 56 56" fill="none">
            <rect width="56" height="56" rx="14" fill="#38bdf8"/>
            <path d="M14 20h28M14 28h20M14 36h28" stroke="#0f172a" stroke-width="3.5" stroke-linecap="round"/>
          </svg>
        </div>
        <h1 class="brand-title">外卖管理系统</h1>
        <p class="brand-subtitle">Smart Delivery Platform</p>
        <div class="brand-features">
          <div class="feature-item">
            <i class="el-icon-data-line"></i>
            <span>数据驱动决策</span>
          </div>
          <div class="feature-item">
            <i class="el-icon-s-order"></i>
            <span>高效订单管理</span>
          </div>
          <div class="feature-item">
            <i class="el-icon-s-platform"></i>
            <span>全链路可视化</span>
          </div>
        </div>
      </div>

      <!-- 右侧表单区 -->
      <div class="form-section">
        <div class="form-header">
          <h2>用户登录</h2>
          <p>欢迎回来，请输入您的账号信息</p>
        </div>

        <el-form ref="loginForm" :model="loginForm" :rules="loginRules" class="login-form">
          <el-form-item prop="username">
            <div class="input-wrapper">
              <i class="el-icon-user input-icon"></i>
              <el-input
                v-model="loginForm.username"
                placeholder="请输入用户名"
                size="medium"
              />
            </div>
          </el-form-item>

          <el-form-item prop="password">
            <div class="input-wrapper">
              <i class="el-icon-lock input-icon"></i>
              <el-input
                v-model="loginForm.password"
                type="password"
                placeholder="请输入密码"
                size="medium"
                @keyup.enter.native="handleLogin"
              />
            </div>
          </el-form-item>

          <el-form-item>
            <el-button
              :loading="loading"
              class="login-btn"
              size="medium"
              type="primary"
              @click.native.prevent="handleLogin"
            >
              <span v-if="!loading">登 录</span>
              <span v-else>登录中...</span>
            </el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script lang="ts">
import { Component, Vue, Watch } from 'vue-property-decorator'
import { Route } from 'vue-router'
import { Form as ElForm } from 'element-ui'
import { UserModule } from '@/store/modules/user'

@Component({ name: 'Login' })
export default class extends Vue {
  private validateUsername = (_rule: any, _value: string, callback: Function) => {
    if (!this.loginForm.username) {
      callback(new Error('请输入用户名'))
    } else {
      callback()
    }
  }

  private validatePassword = (_rule: any, value: string, callback: Function) => {
    if (value.length < 6) {
      callback(new Error('密码必须在6位以上'))
    } else {
      callback()
    }
  }

  private loginForm = {
    username: 'admin',
    password: '123456',
  }

  private loginRules = {
    username: [{ validator: this.validateUsername, trigger: 'blur' }],
    password: [{ validator: this.validatePassword, trigger: 'blur' }],
  }

  private loading = false

  @Watch('$route', { immediate: true })
  private onRouteChange(_route: Route) {}

  private async handleLogin() {
    ;(this.$refs.loginForm as ElForm).validate(async (valid: boolean) => {
      if (valid) {
        this.loading = true
        try {
          const res: any = await UserModule.Login(this.loginForm as any)
          if (String(res.code) === '1') {
            this.$router.push('/')
          }
        } catch {
          // error handled by store
        } finally {
          this.loading = false
        }
      }
    })
  }
}
</script>

<style lang="scss">
.login-page {
  height: 100vh;
  width: 100vw;
  background: linear-gradient(135deg, #f0f2f5 0%, #e8ecf0 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
  position: relative;
}

// ========== 装饰性几何图形 ==========
.bg-decoration {
  position: absolute;
  inset: 0;
  pointer-events: none;
  overflow: hidden;

  .grid-overlay {
    position: absolute;
    inset: 0;
    background-image:
      linear-gradient(rgba(37, 99, 235, 0.04) 1px, transparent 1px),
      linear-gradient(90deg, rgba(37, 99, 235, 0.04) 1px, transparent 1px);
    background-size: 60px 60px;
  }

  .shape {
    position: absolute;
    border-radius: 50%;
    border: 1px solid rgba(37, 99, 235, 0.08);
  }

  .shape-1 {
    width: 500px;
    height: 500px;
    top: -150px;
    right: -50px;
    background: radial-gradient(circle, rgba(37, 99, 235, 0.06) 0%, transparent 70%);
  }

  .shape-2 {
    width: 350px;
    height: 350px;
    bottom: -100px;
    left: -30px;
    background: radial-gradient(circle, rgba(37, 99, 235, 0.05) 0%, transparent 70%);
  }

  .shape-3 {
    width: 180px;
    height: 180px;
    top: 25%;
    left: 8%;
    border-radius: 30px;
    transform: rotate(15deg);
    background: rgba(37, 99, 235, 0.04);
    border: 1px solid rgba(37, 99, 235, 0.1);
  }

  .shape-4 {
    width: 100px;
    height: 100px;
    bottom: 18%;
    right: 12%;
    border-radius: 20px;
    transform: rotate(-20deg);
    background: rgba(37, 99, 235, 0.05);
    border: 1px solid rgba(37, 99, 235, 0.1);
  }
}

// ========== 登录卡片 ==========
.login-card {
  width: 880px;
  display: flex;
  border-radius: 20px;
  overflow: hidden;
  border: 1px solid #e5e7eb;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.1);
  position: relative;
  z-index: 1;
  background: #ffffff;
}

// ========== 左侧品牌区 ==========
.brand-section {
  width: 360px;
  background: linear-gradient(160deg, #2563eb 0%, #1d4ed8 100%);
  padding: 50px 40px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  border-right: 1px solid rgba(255,255,255,0.1);
  position: relative;
  overflow: hidden;

  &::after {
    content: '';
    position: absolute;
    bottom: -50px;
    right: -50px;
    width: 180px;
    height: 180px;
    background: radial-gradient(circle, rgba(255, 255, 255, 0.15) 0%, transparent 70%);
    border-radius: 50%;
  }

  .brand-icon {
    margin-bottom: 20px;
    filter: drop-shadow(0 4px 12px rgba(0, 0, 0, 0.2));
  }

  .brand-title {
    font-size: 26px;
    font-weight: 700;
    color: #ffffff;
    margin: 0 0 8px;
    letter-spacing: 2px;
  }

  .brand-subtitle {
    font-size: 12px;
    color: rgba(255, 255, 255, 0.7);
    letter-spacing: 3px;
    text-transform: uppercase;
    margin: 0 0 40px;
  }

  .brand-features {
    display: flex;
    flex-direction: column;
    gap: 14px;
    width: 100%;
  }

  .feature-item {
    display: flex;
    align-items: center;
    gap: 12px;
    font-size: 14px;
    color: rgba(255, 255, 255, 0.85);
    padding: 12px 16px;
    background: rgba(255, 255, 255, 0.1);
    border: 1px solid rgba(255, 255, 255, 0.15);
    border-radius: 10px;

    i {
      font-size: 18px;
      color: rgba(255, 255, 255, 0.9);
    }
  }
}

// ========== 右侧表单区 ==========
.form-section {
  flex: 1;
  padding: 50px 50px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  background: #ffffff;

  .form-header {
    margin-bottom: 36px;

    h2 {
      font-size: 26px;
      font-weight: 700;
      color: #1f2937;
      margin: 0 0 10px;
    }

    p {
      font-size: 14px;
      color: #9ca3af;
      margin: 0;
    }
  }
}

.login-form {
  .el-form-item {
    margin-bottom: 24px;
  }

  .el-form-item__error {
    font-size: 12px;
    padding-top: 4px;
  }
}

.input-wrapper {
  display: flex;
  align-items: center;
  background: #f9fafb;
  border: 1px solid #e5e7eb;
  border-radius: 10px;
  padding: 0 16px;
  transition: all 0.2s;

  &:focus-within {
    border-color: #2563eb;
    box-shadow: 0 0 0 3px rgba(37, 99, 235, 0.1);
  }

  .input-icon {
    color: #9ca3af;
    font-size: 16px;
    margin-right: 12px;
    flex-shrink: 0;
  }

  .el-input {
    flex: 1;

    .el-input__inner {
      background: transparent;
      border: none;
      color: #1f2937;
      font-size: 15px;
      padding: 12px 0;

      &::-webkit-input-placeholder { color: #9ca3af; }
      &:focus { outline: none; box-shadow: none; }
    }

    .el-input__prefix { display: none; }
  }
}

.login-btn {
  width: 100%;
  height: 48px;
  border-radius: 10px;
  font-size: 16px;
  font-weight: 600;
  letter-spacing: 4px;
  background: linear-gradient(135deg, #2563eb, #1d4ed8) !important;
  border: none !important;
  color: #ffffff !important;
  box-shadow: 0 4px 16px rgba(37, 99, 235, 0.3);
  transition: all 0.3s;
  cursor: pointer;

  &:hover {
    background: linear-gradient(135deg, #3b82f6, #2563eb) !important;
    box-shadow: 0 6px 24px rgba(37, 99, 235, 0.4);
    transform: translateY(-1px);
  }

  &:active {
    transform: translateY(0);
    box-shadow: 0 2px 10px rgba(37, 99, 235, 0.3);
  }
}
</style>
