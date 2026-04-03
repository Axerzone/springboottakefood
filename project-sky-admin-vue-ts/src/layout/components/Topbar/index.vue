<template>
  <div class="topbar">
    <!-- 左侧：Logo + 系统名称 -->
    <div class="topbar-left">
      <div class="logo-area">
        <div class="logo-icon">
          <svg width="28" height="28" viewBox="0 0 28 28" fill="none">
            <rect width="28" height="28" rx="6" fill="#2563eb"/>
            <path d="M7 10h14M7 14h10M7 18h14" stroke="#ffffff" stroke-width="2.5" stroke-linecap="round"/>
          </svg>
        </div>
        <span class="system-name">外卖管理系统</span>
      </div>
    </div>

    <!-- 中间：横向菜单 -->
    <div class="topbar-menu">
      <div
        v-for="item in menuList"
        :key="item.path"
        class="menu-item"
        :class="{ active: isActive(item.path) }"
        @click="goTo(item.path)"
      >
        {{ item.meta.title }}
        <div v-if="isActive(item.path)" class="active-indicator"></div>
      </div>
    </div>

    <!-- 右侧：营业状态 + 用户 -->
    <div class="topbar-right">
      <!-- 营业状态 -->
      <div class="status-badge" :class="status === 1 ? 'open' : 'closed'" @click="handleStatus">
        <span class="status-dot"></span>
        {{ status === 1 ? '营业中' : '已打烊' }}
      </div>

      <!-- 用户下拉 -->
      <div class="user-area" @click="toggleUserMenu">
        <div class="user-avatar">{{ nameChar }}</div>
        <span class="user-name">{{ displayName }}</span>
        <i class="el-icon-arrow-down" :class="{ rotated: showUserMenu }"></i>

        <div v-show="showUserMenu" class="user-dropdown" @click.stop>
          <div class="dropdown-item" @click="handlePwd">
            <i class="el-icon-lock"></i> 修改密码
          </div>
          <div class="dropdown-divider"></div>
          <div class="dropdown-item danger" @click="logout">
            <i class="el-icon-switch-button"></i> 退出登录
          </div>
        </div>
      </div>
    </div>

    <!-- 营业状态弹层 -->
    <el-dialog title="营业状态设置" :visible.sync="dialogVisible" width="420px" :show-close="false">
      <el-radio-group v-model="setStatus" class="status-radio-group">
        <el-radio :label="1" class="status-radio-item">
          <div class="radio-content">
            <span class="radio-title">营业中</span>
            <span class="radio-desc">自动接收任何订单，可点击打烊进入店铺打烊状态</span>
          </div>
        </el-radio>
        <el-radio :label="0" class="status-radio-item">
          <div class="radio-content">
            <span class="radio-title">打烊中</span>
            <span class="radio-desc">仅接受营业时间内的预定订单</span>
          </div>
        </el-radio>
      </el-radio-group>
      <span slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">确定</el-button>
      </span>
    </el-dialog>

    <!-- 修改密码弹层 -->
    <Password :dialog-form-visible="dialogFormVisible" @handleclose="handlePwdClose" />
  </div>
</template>

<script lang="ts">
import { Component, Vue } from 'vue-property-decorator'
import { UserModule } from '@/store/modules/user'
import { getStatus, setStatus as setShopStatus } from '@/api/users'
import Cookies from 'js-cookie'
import Password from '../components/password.vue'

interface MenuItem {
  path: string
  meta: { title: string }
}

@Component({
  name: 'Topbar',
  components: { Password },
})
export default class extends Vue {
  private status = 1
  private setStatus = 1
  private dialogVisible = false
  private dialogFormVisible = false
  private showUserMenu = false

  private menuList: MenuItem[] = []

  get displayName() {
    const info = UserModule.userInfo as any
    if (info && info.name) return info.name
    if (info && info.storeManagerName) return info.storeManagerName
    try { return JSON.parse(Cookies.get('user_info') as string).name } catch { return '管理员' }
  }

  get nameChar() {
    const name = this.displayName
    return name ? name.charAt(0).toUpperCase() : 'A'
  }

  get allRoutes(): any[] {
    return JSON.parse(JSON.stringify([...(this.$router as any).options.routes]))
  }

  created() {
    this.buildMenu()
    this.getStatus()
    document.addEventListener('click', this.closeUserMenu)
  }

  beforeDestroy() {
    document.removeEventListener('click', this.closeUserMenu)
  }

  private buildMenu() {
    const layout = this.allRoutes.find((r: any) => r.path === '/')
    if (layout && layout.children) {
      this.menuList = layout.children
        .filter((c: any) => !(c.meta && c.meta.hidden))
        .map((c: any) => ({ path: '/' + c.path, meta: c.meta || { title: '' } }))
    }
  }

  private isActive(path: string) {
    return this.$route.path.startsWith(path)
  }

  private goTo(path: string) {
    this.$router.push(path)
  }

  private toggleUserMenu() {
    this.showUserMenu = !this.showUserMenu
  }

  private closeUserMenu = () => {
    this.showUserMenu = false
  }

  private async getStatus() {
    try {
      const { data } = await getStatus()
      this.status = data.data
      this.setStatus = this.status
    } catch (e) { /* ignore */ }
  }

  private handleStatus() {
    this.dialogVisible = true
  }

  private async handleSave() {
    try {
      const { data } = await setShopStatus(this.setStatus)
      if (data.code === 1) {
        this.status = this.setStatus
        this.dialogVisible = false
      }
    } catch (e) { /* ignore */ }
  }

  private handlePwd() {
    this.showUserMenu = false
    this.dialogFormVisible = true
  }

  private handlePwdClose() {
    this.dialogFormVisible = false
  }

  private async logout() {
    this.showUserMenu = false
    await this.$store.dispatch('LogOut')
    this.$router.replace({ path: '/login' })
  }
}
</script>

<style lang="scss" scoped>
.topbar {
  height: 64px;
  background: #ffffff;
  border-bottom: 1px solid #e5e7eb;
  display: flex;
  align-items: center;
  position: sticky;
  top: 0;
  z-index: 100;
  padding: 0 24px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

// ========== 左侧 Logo ==========
.topbar-left {
  flex-shrink: 0;
  .logo-area {
    display: flex;
    align-items: center;
    gap: 10px;
    cursor: pointer;
  }
  .logo-icon {
    display: flex;
    align-items: center;
  }
  .system-name {
    font-size: 16px;
    font-weight: 700;
    color: #1f2937;
    letter-spacing: 1px;
  }
}

// ========== 中间菜单 ==========
.topbar-menu {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 0 40px;

  .menu-item {
    position: relative;
    padding: 8px 20px;
    font-size: 15px;
    color: #6b7280;
    cursor: pointer;
    border-radius: 6px;
    transition: all 0.2s;
    font-weight: 500;

    &:hover {
      color: #2563eb;
      background: rgba(37, 99, 235, 0.06);
    }

    &.active {
      color: #2563eb;
      font-weight: 600;
    }

    .active-indicator {
      position: absolute;
      bottom: 0;
      left: 50%;
      transform: translateX(-50%);
      width: 24px;
      height: 3px;
      background: linear-gradient(90deg, #2563eb, #3b82f6);
      border-radius: 2px;
    }
  }
}

// ========== 右侧 ==========
.topbar-right {
  flex-shrink: 0;
  display: flex;
  align-items: center;
  gap: 20px;
}

.status-badge {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 6px 14px;
  border-radius: 20px;
  font-size: 13px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s;
  border: 1px solid transparent;

  .status-dot {
    width: 8px;
    height: 8px;
    border-radius: 50%;
  }

  &.open {
    background: rgba(16, 185, 129, 0.1);
    border-color: rgba(16, 185, 129, 0.3);
    color: #10b981;
    .status-dot {
      background: #10b981;
      box-shadow: 0 0 6px #10b981;
      animation: pulse 2s infinite;
    }
  }

  &.closed {
    background: rgba(239, 68, 68, 0.1);
    border-color: rgba(239, 68, 68, 0.3);
    color: #ef4444;
    .status-dot { background: #ef4444; }
  }

  &:hover { opacity: 0.85; }
}

@keyframes pulse {
  0%, 100% { opacity: 1; }
  50% { opacity: 0.5; }
}

.user-area {
  position: relative;
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  padding: 6px 12px;
  border-radius: 8px;
  transition: all 0.2s;

  &:hover { background: rgba(37, 99, 235, 0.06); }

  .user-avatar {
    width: 32px;
    height: 32px;
    border-radius: 50%;
    background: linear-gradient(135deg, #2563eb, #3b82f6);
    color: #fff;
    font-size: 14px;
    font-weight: 700;
    display: flex;
    align-items: center;
    justify-content: center;
  }

  .user-name {
    font-size: 14px;
    color: #1f2937;
    font-weight: 500;
  }

  i {
    color: #9ca3af;
    font-size: 12px;
    transition: transform 0.2s;
    &.rotated { transform: rotate(180deg); }
  }
}

.user-dropdown {
  position: absolute;
  top: calc(100% + 8px);
  right: 0;
  width: 160px;
  background: #ffffff;
  border: 1px solid #e5e7eb;
  border-radius: 10px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.12);
  overflow: hidden;
  z-index: 1000;

  .dropdown-item {
    display: flex;
    align-items: center;
    gap: 8px;
    padding: 12px 16px;
    font-size: 14px;
    color: #6b7280;
    cursor: pointer;
    transition: all 0.15s;

    i { font-size: 14px; }

    &:hover { background: rgba(37, 99, 235, 0.06); color: #2563eb; }
    &.danger:hover { background: rgba(239, 68, 68, 0.06); color: #ef4444; }
  }

  .dropdown-divider {
    height: 1px;
    background: #f3f4f6;
    margin: 4px 0;
  }
}
</style>

<style lang="scss">
// 弹层样式（非scoped）
.status-radio-group {
  display: flex;
  flex-direction: column;
  gap: 12px;
  width: 100%;
}

.status-radio-item {
  width: 100%;
  padding: 16px 20px;
  border-radius: 10px;
  border: 1px solid #e5e7eb;
  background: #f9fafb;
  margin: 0 !important;
  display: block !important;

  .el-radio__input { margin-right: 12px; }
  .el-radio__inner {
    background: #ffffff;
    border-color: #d1d5db;
  }
  &.is-checked {
    border-color: #2563eb;
    background: rgba(37, 99, 235, 0.06);
    .el-radio__inner { background: #2563eb; border-color: #2563eb; }
    .el-radio__label { color: #2563eb; }
  }

  .radio-content {
    display: flex;
    flex-direction: column;
    gap: 4px;
    .radio-title { font-size: 15px; font-weight: 600; color: #1f2937; }
    .radio-desc { font-size: 13px; color: #6b7280; font-weight: 400; }
  }
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  padding-top: 16px;
  border-top: 1px solid #f3f4f6;
}
</style>
