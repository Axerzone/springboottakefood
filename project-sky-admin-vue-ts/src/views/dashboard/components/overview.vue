<template>
  <div class="metric-overview-card">
    <div class="card-header">
      <span class="card-title">今日营业概况</span>
      <router-link to="statistics" class="detail-link">
        详细数据 <i class="el-icon-arrow-right"></i>
      </router-link>
    </div>
    <div class="metrics-grid">
      <div class="metric-item" v-for="(item, index) in metrics" :key="index" :class="'accent-' + index">
        <div class="metric-value">{{ item.value }}</div>
        <div class="metric-label">{{ item.label }}</div>
      </div>
    </div>
  </div>
</template>

<script lang="ts">
import { Component, Vue, Prop } from 'vue-property-decorator'
@Component({ name: 'Overview' })
export default class extends Vue {
  @Prop() private overviewData!: any

  get metrics() {
    return [
      { label: '营业额（元）', value: this.overviewData.turnover !== undefined ? this.overviewData.turnover : '0' },
      { label: '有效订单', value: this.overviewData.validOrderCount !== undefined ? this.overviewData.validOrderCount : '0' },
      { label: '订单完成率', value: this.overviewData.orderCompletionRate ? (this.overviewData.orderCompletionRate * 100).toFixed(0) + '%' : '0%' },
      { label: '平均客单价', value: '¥' + (this.overviewData.unitPrice !== undefined ? this.overviewData.unitPrice : '0') },
      { label: '新增用户', value: this.overviewData.newUsers !== undefined ? this.overviewData.newUsers : '0' },
    ]
  }
}
</script>

<style lang="scss" scoped>
.metric-overview-card {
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

  .metrics-grid {
    display: grid;
    grid-template-columns: repeat(5, 1fr);
    gap: 12px;

    .metric-item {
      text-align: center;
      padding: 14px 8px;
      background: #f9fafb;
      border-radius: 10px;
      border: 1px solid #e5e7eb;
      border-top: 2px solid transparent;

      &.accent-0 { border-top-color: #2563eb; }
      &.accent-1 { border-top-color: #a78bfa; }
      &.accent-2 { border-top-color: #10b981; }
      &.accent-3 { border-top-color: #f59e0b; }
      &.accent-4 { border-top-color: #f97316; }

      .metric-value {
        font-size: 22px;
        font-weight: 800;
        color: #1f2937;
        font-family: 'Courier New', monospace;
        margin-bottom: 4px;
      }
      .metric-label {
        font-size: 11px;
        color: #9ca3af;
      }
    }
  }
}
</style>
