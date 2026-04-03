<template>
  <div class="setmeal-overview-card">
    <div class="card-header">
      <span class="card-title">套餐总览</span>
      <router-link to="setmeal" class="detail-link">
        套餐管理 <i class="el-icon-arrow-right"></i>
      </router-link>
    </div>
    <div class="setmeal-stats">
      <div class="stat-item sold">
        <i class="el-icon-circle-check"></i>
        <div class="stat-content">
          <div class="stat-num">{{ setMealData.sold !== undefined ? setMealData.sold : 0 }}</div>
          <div class="stat-label">已启售</div>
        </div>
      </div>
      <div class="stat-item discontinued">
        <i class="el-icon-circle-close"></i>
        <div class="stat-content">
          <div class="stat-num">{{ setMealData.discontinued  !== undefined ? setMealData.discontinued  : 0 }}</div>
          <div class="stat-label">已停售</div>
        </div>
      </div>
      <router-link to="setmeal/add" class="stat-item add-setmeal">
        <i class="el-icon-plus"></i>
        <div class="stat-content">
          <div class="stat-num">+</div>
          <div class="stat-label">新增套餐</div>
        </div>
      </router-link>
    </div>
  </div>
</template>

<script lang="ts">
import { Component, Vue, Prop } from 'vue-property-decorator'
@Component({ name: 'SetMeal' })
export default class extends Vue {
  @Prop() private setMealData!: any
}
</script>

<style lang="scss" scoped>
.setmeal-overview-card {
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

  .setmeal-stats {
    display: flex;
    gap: 12px;

    .stat-item {
      flex: 1;
      display: flex;
      align-items: center;
      gap: 10px;
      padding: 14px;
      background: #f9fafb;
      border-radius: 10px;
      border: 1px solid #e5e7eb;
      text-decoration: none;
      transition: transform 0.2s;

      &:hover { transform: translateY(-2px); }

      i { font-size: 24px; flex-shrink: 0; }
      &.sold i { color: #10b981; }
      &.discontinued i { color: #ef4444; }
      &.add-setmeal i { color: #2563eb; }

      .stat-content {
        .stat-num {
          font-size: 22px;
          font-weight: 800;
          color: #1f2937;
          font-family: 'Courier New', monospace;
          line-height: 1.2;
        }
        .stat-label {
          font-size: 11px;
          color: #9ca3af;
        }
      }
    }
  }
}
</style>
