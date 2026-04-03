<template>
  <div class="order-status-card">
    <div class="card-header">
      <span class="card-title">订单状态概览</span>
      <router-link to="/order" class="detail-link">
        订单明细 <i class="el-icon-arrow-right"></i>
      </router-link>
    </div>
    <div class="status-grid">
      <div
        v-for="item in statusItems"
        :key="item.status"
        class="status-item"
        :style="{ borderLeftColor: item.color }"
      >
        <div class="status-num" :style="{ color: item.color }">{{ item.num }}</div>
        <div class="status-label">{{ item.label }}</div>
        <router-link v-if="[2,3,5,6].includes(item.status)" :to="'/order?status=' + item.status" class="status-link">查看</router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts">
import { Component, Vue, Prop } from 'vue-property-decorator'
@Component({ name: 'Orderview' })
export default class extends Vue {
  @Prop() private orderviewData!: any

  get statusItems() {
    return [
      { status: 2, label: '待接单', num: this.orderviewData.waitingOrders !== undefined ? this.orderviewData.waitingOrders : 0, color: '#38bdf8' },
      { status: 3, label: '待派送', num: this.orderviewData.deliveredOrders !== undefined ? this.orderviewData.deliveredOrders : 0, color: '#a78bfa' },
      { status: 5, label: '已完成', num: this.orderviewData.completedOrders !== undefined ? this.orderviewData.completedOrders : 0, color: '#10b981' },
      { status: 6, label: '已取消', num: this.orderviewData.cancelledOrders !== undefined ? this.orderviewData.cancelledOrders : 0, color: '#ef4444' },
      { status: 0, label: '全部订单', num: this.orderviewData.allOrders !== undefined ? this.orderviewData.allOrders : 0, color: '#f59e0b' },
    ]
  }
}
</script>

<style lang="scss" scoped>
.order-status-card {
  background: #ffffff;
  border: 1px solid #e5e7eb;
  border-radius: 14px;
  padding: 18px 20px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);

  .card-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    margin-bottom: 16px;

    .card-title {
      font-size: 14px;
      font-weight: 600;
      color: #1f2937;
    }
    .detail-link {
      font-size: 12px;
      color: #2563eb;
      text-decoration: none;
      &:hover { color: #3b82f6; }
    }
  }

  .status-grid {
    display: flex;
    gap: 12px;

    .status-item {
      flex: 1;
      text-align: center;
      padding: 14px 8px;
      background: #f9fafb;
      border-radius: 10px;
      border: 1px solid #e5e7eb;
      border-left: 3px solid transparent;
      transition: transform 0.2s;

      &:hover { transform: translateY(-2px); }

      .status-num {
        font-size: 26px;
        font-weight: 800;
        font-family: 'Courier New', monospace;
        margin-bottom: 4px;
      }
      .status-label {
        font-size: 12px;
        color: #9ca3af;
        margin-bottom: 6px;
      }
      .status-link {
        font-size: 11px;
        color: #2563eb;
        text-decoration: none;
        &:hover { color: #3b82f6; }
      }
    }
  }
}
</style>
