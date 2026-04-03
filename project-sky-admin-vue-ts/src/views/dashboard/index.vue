<template>
  <div class="dashboard-screen">
    <!-- 页面标题 -->
    <div class="screen-header">
      <div class="header-left">
        <div class="clock">
          <span class="clock-date">{{ currentDate }}</span>
          <span class="clock-time">{{ currentTime }}</span>
        </div>
      </div>
      <h1 class="screen-title">外卖管理系统数据大屏</h1>
      <div class="header-right">
        <div class="status-badge" :class="businessStatus ? 'online' : 'offline'">
          <span class="pulse-dot"></span>
          {{ businessStatus ? '营业中' : '休息中' }}
        </div>
      </div>
    </div>

    <!-- 顶部指标卡片 -->
    <div class="metrics-row">
      <div class="metric-card" v-for="(card, index) in metricCards" :key="index" :class="'metric-' + card.type">
        <div class="metric-icon">
          <i :class="card.icon"></i>
        </div>
        <div class="metric-content">
          <div class="metric-label">{{ card.label }}</div>
          <div class="metric-value">
            <span class="value-num">{{ card.value }}</span>
            <span class="value-unit">{{ card.unit }}</span>
          </div>
          <div class="metric-trend" :class="getTrendDir(card.trend)">
            <i :class="getTrendIcon(card.trend)"></i>
            {{ getTrendVal(card.trend) }}%
          </div>
        </div>
        <div class="metric-glow"></div>
      </div>
    </div>

    <!-- 中部图表区域 -->
    <div class="charts-row">
      <!-- 7日营业额趋势 -->
      <div class="chart-panel">
        <div class="panel-header">
          <span class="panel-title">近7日营业额趋势</span>
          <span class="panel-sub">单位：元</span>
        </div>
        <div class="chart-body">
          <div ref="lineChartRef" class="echart-container"></div>
        </div>
      </div>

      <!-- 菜品分类占比 -->
      <div class="chart-panel">
        <div class="panel-header">
          <span class="panel-title">菜品分类销量占比</span>
          <span class="panel-sub">当日</span>
        </div>
        <div class="chart-body">
          <div ref="pieChartRef" class="echart-container"></div>
        </div>
      </div>
    </div>

    <!-- 底部实时订单区 -->
    <div class="orders-section">
      <div class="section-header">
        <div class="section-title">
          <i class="el-icon-document"></i>
          实时订单流
          <span class="live-badge">
            <span class="live-dot"></span>LIVE
          </span>
        </div>
        <router-link to="/order" class="more-link">
          查看全部订单 <i class="el-icon-arrow-right"></i>
        </router-link>
      </div>
      <div class="orders-scroll" v-if="recentOrders.length">
        <div
          v-for="order in recentOrders"
          :key="order.id"
          class="order-card"
          :class="'status-' + order.status"
        >
          <div class="order-status-bar"></div>
          <div class="order-main">
            <div class="order-left">
              <div class="order-number">{{ order.number }}</div>
              <div class="order-dishes">{{ order.orderDishes }}</div>
            </div>
            <div class="order-right">
              <div class="order-amount">¥{{ order.amount }}</div>
              <div class="order-status-text">{{ getStatusText(order.status) }}</div>
              <div class="order-time">{{ order.estimatedDeliveryTime }}</div>
            </div>
          </div>
        </div>
      </div>
      <div class="orders-empty" v-else>
        <i class="el-icon-document-delete"></i>
        <span>暂无实时订单</span>
      </div>
    </div>

    <!-- 订单状态分布条 -->
    <div class="status-bar-section">
      <div class="status-bar-label">订单状态分布</div>
      <div class="status-bar-track">
        <div
          v-for="item in orderStatusBars"
          :key="item.label"
          class="status-bar-item"
          :style="{ width: item.pct + '%', background: item.color }"
          :title="item.label + ': ' + item.value"
        ></div>
      </div>
      <div class="status-bar-legend">
        <div v-for="item in orderStatusBars" :key="item.label" class="legend-item">
          <span class="legend-dot" :style="{ background: item.color }"></span>
          <span class="legend-label">{{ item.label }}</span>
          <span class="legend-value">{{ item.value }}</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script lang="ts">
import { Component, Vue } from 'vue-property-decorator'
import echarts from 'echarts'
import { getBusinessData, getOrderData, getOverviewDishes, getSetMealStatistics } from '@/api/index'
import { getTimeQuantumDataes, getSalesRanking } from '@/api/charts'
import { getOrderListBy } from '@/api/order'

@Component({ name: 'Dashboard' })
export default class extends Vue {
  private overviewData: any = {}
  private orderviewData: any = {}
  private dishesData: any = {}
  private setMealData: any = {}
  private recentOrders: any[] = []
  private businessStatus = true
  private currentTime = ''
  private currentDate = ''
  private lineChart: any = null
  private pieChart: any = null
  private trendData: any[] = []
  private categoryData: any[] = []

  // 随机趋势值（模拟数据，真实项目从后端获取）
  private trends = [12, -3, 18, 8, 23, -5, 15]

  private getNum(val: any, fallback: any) {
    return val !== undefined && val !== null ? val : fallback
  }

  get metricCards() {
    return [
      {
        type: 'turnover',
        icon: 'el-icon-money',
        label: '今日营业额',
        value: this.getNum(this.overviewData.turnover, '0'),
        unit: '元',
        trend: this.trends[0],
      },
      {
        type: 'orders',
        icon: 'el-icon-document',
        label: '有效订单',
        value: this.getNum(this.overviewData.validOrderCount, '0'),
        unit: '单',
        trend: this.trends[1],
      },
      {
        type: 'waiting',
        icon: 'el-icon-time',
        label: '待处理订单',
        value: this.getNum(this.orderviewData.waitingOrders, 0) + this.getNum(this.orderviewData.deliveredOrders, 0),
        unit: '单',
        trend: this.trends[2],
      },
      {
        type: 'completed',
        icon: 'el-icon-circle-check',
        label: '已完成订单',
        value: this.getNum(this.orderviewData.completedOrders, '0'),
        unit: '单',
        trend: this.trends[3],
      },
      {
        type: 'price',
        icon: 'el-icon-shopping-cart',
        label: '平均客单价',
        value: this.getNum(this.overviewData.unitPrice, '0'),
        unit: '元',
        trend: this.trends[4],
      },
      {
        type: 'users',
        icon: 'el-icon-user',
        label: '新增用户',
        value: this.getNum(this.overviewData.newUsers, '0'),
        unit: '人',
        trend: this.trends[5],
      },
    ]
  }

  get orderStatusBars() {
    const all = this.orderviewData.allOrders || 1
    const statuses = [
      { label: '待付款', value: 0, color: '#f59e0b' },
      { label: '待接单', value: this.getNum(this.orderviewData.waitingOrders, 0), color: '#38bdf8' },
      { label: '待派送', value: this.getNum(this.orderviewData.deliveredOrders, 0), color: '#a78bfa' },
      { label: '已完成', value: this.getNum(this.orderviewData.completedOrders, 0), color: '#10b981' },
      { label: '已取消', value: this.getNum(this.orderviewData.cancelledOrders, 0), color: '#ef4444' },
    ]
    return statuses.map((s: any) => ({ label: s.label, value: s.value, color: s.color, pct: this.calcPct(s.value, all) }))
  }

  private calcPct(value: number, all: number) {
    return Math.max(1, Math.round((value / all) * 100))
  }

  private getTrendDir(trend: number) {
    return trend >= 0 ? 'up' : 'down'
  }

  private getTrendIcon(trend: number) {
    return trend >= 0 ? 'el-icon-top' : 'el-icon-bottom'
  }

  private getTrendVal(trend: number) {
    return Math.abs(trend)
  }

  getStatusText(status: number) {
    const map: { [key: number]: string } = {
      1: '待付款', 2: '待接单', 3: '待派送', 4: '派送中', 5: '已完成', 6: '已取消',
    }
    return map[status] || '未知'
  }

  created() {
    this.updateClock()
    setInterval(() => this.updateClock(), 1000)
    this.init()
  }

  private updateClock() {
    const now = new Date()
    this.currentDate = now.toLocaleDateString('zh-CN', { year: 'numeric', month: '2-digit', day: '2-digit', weekday: 'long' })
    this.currentTime = now.toLocaleTimeString('zh-CN', { hour: '2-digit', minute: '2-digit', second: '2-digit' })
  }

  private async init() {
    await Promise.all([
      this.getBusinessData(),
      this.getOrderStatisticsData(),
      this.getOverStatisticsData(),
      this.getSetMealStatisticsData(),
      this.getRecentOrders(),
      this.getTrendData(),
      this.getCategoryData(),
    ])
    this.$nextTick(() => {
      this.initCharts()
    })
  }

  async getBusinessData() {
    const data = await getBusinessData()
    if (data.data.code === 1) {
      this.overviewData = data.data.data
    }
  }

  async getOrderStatisticsData() {
    const data = await getOrderData()
    if (data.data.code === 1) {
      this.orderviewData = data.data.data
    }
  }

  async getOverStatisticsData() {
    const data = await getOverviewDishes()
    if (data.data.code === 1) {
      this.dishesData = data.data.data
    }
  }

  async getSetMealStatisticsData() {
    const data = await getSetMealStatistics()
    if (data.data.code === 1) {
      this.setMealData = data.data.data
    }
  }

  async getRecentOrders() {
    try {
      const res: any = await getOrderListBy({ page: 1, pageSize: 6 })
      if (res.data.code === 1) {
        this.recentOrders = (res.data.data.records || []).slice(0, 5)
      }
    } catch { /* ignore */ }
  }

  async getTrendData() {
    try {
      const end = new Date()
      const start = new Date(end.getTime() - 6 * 86400000)
      const fmt = (d: Date) => `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`
      const res: any = await getTimeQuantumDataes({ type: 1, start: fmt(start), end: fmt(end) })
      if (res.data.code === 1) {
        this.trendData = res.data.data || []
      }
    } catch { /* ignore */ }
  }

  async getCategoryData() {
    try {
      const today = new Date()
      const fmt = (d: Date) => `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`
      const res: any = await getSalesRanking({ type: 1, date: fmt(today) })
      if (res.data.code === 1) {
        this.categoryData = res.data.data || []
      }
    } catch { /* ignore */ }
  }

  private initCharts() {
    this.initLineChart()
    this.initPieChart()
  }

  private initLineChart() {
    const el = this.$refs.lineChartRef as HTMLElement
    if (!el) return
    this.lineChart = echarts.init(el)

    const days = this.trendData.map((d: any) => (d.date ? d.date.slice(5) : ''))
    const amounts = this.trendData.map((d: any) => d.amount || 0)
    if (!days.length) {
      const end = new Date()
      for (let i = 6; i >= 0; i--) {
        const d = new Date(end.getTime() - i * 86400000)
        days.push(`${d.getMonth() + 1}/${d.getDate()}`)
        amounts.push(Math.floor(Math.random() * 3000 + 1000))
      }
    }

    this.lineChart.setOption({
      backgroundColor: 'transparent',
      grid: { top: 20, right: 30, bottom: 30, left: 60 },
      tooltip: {
        trigger: 'axis',
        backgroundColor: '#ffffff',
        borderColor: '#2563eb',
        textStyle: { color: '#1f2937' },
        formatter: (params: any) => `${params[0].name}<br/><span style="color:#2563eb;font-weight:bold">¥ ${params[0].value.toLocaleString()}</span>`,
      },
      xAxis: {
        type: 'category',
        data: days,
        axisLine: { lineStyle: { color: '#e5e7eb' } },
        axisLabel: { color: '#9ca3af', fontSize: 12 },
        axisTick: { show: false },
      },
      yAxis: {
        type: 'value',
        axisLine: { show: false },
        axisLabel: { color: '#9ca3af', fontSize: 12, formatter: (v: number) => v >= 1000 ? `${v / 1000}k` : `${v}` },
        splitLine: { lineStyle: { color: '#f3f4f6', type: 'dashed' } },
      },
      series: [{
        type: 'line',
        data: amounts,
        smooth: 0.5,
        symbol: 'circle',
        symbolSize: 8,
        lineStyle: { color: '#2563eb', width: 3 },
        itemStyle: { color: '#2563eb', borderColor: '#ffffff', borderWidth: 2 },
        areaStyle: {
          color: new (echarts as any).graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(37, 99, 235, 0.15)' },
            { offset: 1, color: 'rgba(37, 99, 235, 0)' },
          ]),
        },
      }],
    })
  }

  private initPieChart() {
    const el = this.$refs.pieChartRef as HTMLElement
    if (!el) return
    this.pieChart = echarts.init(el)

    const rawData = this.categoryData.length
      ? this.categoryData
      : [
          { name: '热销菜品', value: 45 },
          { name: '主食套餐', value: 28 },
          { name: '饮品小食', value: 17 },
          { name: '甜点', value: 10 },
        ]
    const colors = ['#2563eb', '#10b981', '#f59e0b', '#a78bfa', '#ef4444', '#f97316']

    this.pieChart.setOption({
      backgroundColor: 'transparent',
      tooltip: {
        trigger: 'item',
        backgroundColor: '#ffffff',
        borderColor: '#2563eb',
        textStyle: { color: '#1f2937' },
        formatter: '{b}: {c}% ({d}%)',
      },
      legend: {
        orient: 'vertical',
        right: 10,
        top: 'center',
        textStyle: { color: '#9ca3af', fontSize: 12 },
        itemWidth: 10,
        itemHeight: 10,
      },
      series: [{
        type: 'pie',
        radius: ['45%', '72%'],
        center: ['38%', '50%'],
        avoidLabelOverlap: true,
        label: { show: false },
        emphasis: {
          label: { show: true, fontSize: 14, fontWeight: 'bold', color: '#1f2937', formatter: '{b}\n{d}%' },
          itemStyle: { shadowBlur: 20, shadowColor: 'rgba(37, 99, 235, 0.3)' },
        },
        data: rawData.map((d: any, i: number) => ({
          name: d.name || d.categoryName || `分类${i + 1}`,
          value: d.value || d.amount || 0,
          itemStyle: { color: colors[i % colors.length] },
        })),
      }],
    })
  }

  beforeDestroy() {
    this.lineChart && this.lineChart.dispose()
    this.pieChart && this.pieChart.dispose()
  }
}
</script>

<style lang="scss" scoped>
.dashboard-screen {
  padding: 0 24px 24px;
  min-height: calc(100vh - 64px);
  background: #f0f2f5;
  overflow-x: hidden;
}

// ========== 页面标题 ==========
.screen-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 20px 0 16px;
  border-bottom: 1px solid #e5e7eb;

  .screen-title {
    font-size: 22px;
    font-weight: 700;
    color: #1f2937;
    letter-spacing: 4px;
    margin: 0;
    background: linear-gradient(90deg, #2563eb, #3b82f6);
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
  }

  .header-left, .header-right {
    width: 200px;
  }

  .header-right { text-align: right; }
}

.clock {
  display: flex;
  flex-direction: column;
  .clock-date { font-size: 12px; color: #9ca3af; }
  .clock-time { font-size: 16px; color: #2563eb; font-weight: 600; font-family: 'Courier New', monospace; }
}

.status-badge {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 5px 14px;
  border-radius: 20px;
  font-size: 13px;
  font-weight: 600;
  border: 1px solid;

  &.online {
    color: #10b981;
    border-color: rgba(16, 185, 129, 0.3);
    background: rgba(16, 185, 129, 0.08);
    .pulse-dot { background: #10b981; animation: pulse-green 2s infinite; }
  }
  &.offline {
    color: #ef4444;
    border-color: rgba(239, 68, 68, 0.3);
    background: rgba(239, 68, 68, 0.08);
    .pulse-dot { background: #ef4444; }
  }
}

.pulse-dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
}

@keyframes pulse-green {
  0%, 100% { box-shadow: 0 0 0 0 rgba(16, 185, 129, 0.5); }
  50% { box-shadow: 0 0 0 6px rgba(16, 185, 129, 0); }
}

// ========== 指标卡片行 ==========
.metrics-row {
  display: grid;
  grid-template-columns: repeat(6, 1fr);
  gap: 16px;
  padding: 24px 0 20px;
}

.metric-card {
  position: relative;
  background: #ffffff;
  border: 1px solid #e5e7eb;
  border-radius: 14px;
  padding: 20px 18px;
  overflow: hidden;
  transition: transform 0.3s, box-shadow 0.3s;
  cursor: default;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);

  &:hover {
    transform: translateY(-2px);
    box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1);
  }

  .metric-glow {
    position: absolute;
    top: 0; left: 0; right: 0;
    height: 3px;
    border-radius: 14px 14px 0 0;
  }

  &.metric-turnover .metric-glow { background: linear-gradient(90deg, #2563eb, #3b82f6); }
  &.metric-orders .metric-glow { background: linear-gradient(90deg, #a78bfa, #8b5cf6); }
  &.metric-waiting .metric-glow { background: linear-gradient(90deg, #f59e0b, #f97316); }
  &.metric-completed .metric-glow { background: linear-gradient(90deg, #10b981, #059669); }
  &.metric-price .metric-glow { background: linear-gradient(90deg, #2563eb, #10b981); }
  &.metric-users .metric-glow { background: linear-gradient(90deg, #f97316, #ef4444); }

  .metric-icon {
    margin-bottom: 10px;
    i {
      font-size: 22px;
      color: #2563eb;
    }
  }

  .metric-label {
    font-size: 12px;
    color: #9ca3af;
    margin-bottom: 6px;
    letter-spacing: 1px;
  }

  .metric-value {
    display: flex;
    align-items: baseline;
    gap: 4px;
    margin-bottom: 8px;

    .value-num {
      font-size: 30px;
      font-weight: 800;
      color: #1f2937;
      line-height: 1;
      font-family: 'Courier New', monospace;
    }
    .value-unit {
      font-size: 13px;
      color: #9ca3af;
    }
  }

  .metric-trend {
    font-size: 12px;
    font-weight: 600;
    display: inline-flex;
    align-items: center;
    gap: 2px;
    padding: 2px 8px;
    border-radius: 10px;

    &.up {
      color: #10b981;
      background: rgba(16, 185, 129, 0.1);
      i { color: #10b981; }
    }
    &.down {
      color: #ef4444;
      background: rgba(239, 68, 68, 0.1);
      i { color: #ef4444; }
    }
  }
}

// ========== 图表行 ==========
.charts-row {
  display: grid;
  grid-template-columns: 1.4fr 1fr;
  gap: 16px;
  padding-bottom: 20px;
}

.chart-panel {
  background: #ffffff;
  border: 1px solid #e5e7eb;
  border-radius: 14px;
  overflow: hidden;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);

  .panel-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 16px 20px;
    border-bottom: 1px solid #e5e7eb;

    .panel-title {
      font-size: 14px;
      font-weight: 600;
      color: #1f2937;
    }
    .panel-sub {
      font-size: 12px;
      color: #9ca3af;
    }
  }

  .chart-body {
    padding: 10px;

    .echart-container {
      height: 220px;
      width: 100%;
    }
  }
}

// ========== 实时订单区 ==========
.orders-section {
  background: #ffffff;
  border: 1px solid #e5e7eb;
  border-radius: 14px;
  margin-bottom: 16px;
  overflow: hidden;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);

  .section-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 16px 20px;
    border-bottom: 1px solid #e5e7eb;

    .section-title {
      display: flex;
      align-items: center;
      gap: 8px;
      font-size: 14px;
      font-weight: 600;
      color: #1f2937;
      i { color: #2563eb; font-size: 16px; }
    }

    .more-link {
      font-size: 12px;
      color: #2563eb;
      text-decoration: none;
      &:hover { color: #3b82f6; }
    }
  }

  .orders-scroll {
    display: flex;
    gap: 12px;
    padding: 14px 16px;
    overflow-x: auto;
    scrollbar-width: thin;
    scrollbar-color: #e5e7eb transparent;
  }

  .order-card {
    flex-shrink: 0;
    width: 200px;
    background: #f9fafb;
    border: 1px solid #e5e7eb;
    border-radius: 10px;
    overflow: hidden;
    display: flex;
    transition: transform 0.2s;

    &:hover { transform: translateY(-2px); }

    .order-status-bar {
      width: 4px;
      flex-shrink: 0;
    }
    &.status-1 .order-status-bar { background: #f59e0b; }
    &.status-2 .order-status-bar { background: #2563eb; }
    &.status-3 .order-status-bar { background: #a78bfa; }
    &.status-4 .order-status-bar { background: #f97316; }
    &.status-5 .order-status-bar { background: #10b981; }
    &.status-6 .order-status-bar { background: #ef4444; }

    .order-main {
      flex: 1;
      padding: 12px;
      display: flex;
      flex-direction: column;
      gap: 6px;

      .order-number {
        font-size: 12px;
        color: #9ca3af;
        font-family: 'Courier New', monospace;
      }
      .order-dishes {
        font-size: 12px;
        color: #6b7280;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
      }
      .order-amount {
        font-size: 16px;
        font-weight: 700;
        color: #1f2937;
      }
      .order-status-text {
        font-size: 11px;
        color: #2563eb;
        font-weight: 600;
      }
      .order-time {
        font-size: 10px;
        color: #9ca3af;
      }
    }
  }

  .orders-empty {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    padding: 40px;
    gap: 10px;
    i { font-size: 36px; color: #e5e7eb; }
    span { font-size: 14px; color: #9ca3af; }
  }
}

// LIVE 徽章
.live-badge {
  display: inline-flex;
  align-items: center;
  gap: 5px;
  background: rgba(239, 68, 68, 0.08);
  border: 1px solid rgba(239, 68, 68, 0.2);
  border-radius: 10px;
  padding: 2px 8px;
  font-size: 10px;
  color: #ef4444;
  font-weight: 700;
  letter-spacing: 1px;

  .live-dot {
    width: 6px;
    height: 6px;
    border-radius: 50%;
    background: #ef4444;
    animation: pulse-live 1.5s infinite;
  }
}

@keyframes pulse-live {
  0%, 100% { opacity: 1; transform: scale(1); }
  50% { opacity: 0.5; transform: scale(0.8); }
}

// ========== 订单状态分布条 ==========
.status-bar-section {
  background: #ffffff;
  border: 1px solid #e5e7eb;
  border-radius: 14px;
  padding: 16px 20px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);

  .status-bar-label {
    font-size: 13px;
    color: #9ca3af;
    margin-bottom: 12px;
  }

  .status-bar-track {
    display: flex;
    height: 8px;
    border-radius: 4px;
    overflow: hidden;
    background: #f3f4f6;
    margin-bottom: 12px;

    .status-bar-item {
      height: 100%;
      min-width: 1%;
      transition: width 1s ease;
    }
  }

  .status-bar-legend {
    display: flex;
    gap: 20px;
    flex-wrap: wrap;

    .legend-item {
      display: flex;
      align-items: center;
      gap: 6px;
      font-size: 12px;

      .legend-dot {
        width: 8px;
        height: 8px;
        border-radius: 50%;
      }
      .legend-label { color: #9ca3af; }
      .legend-value { color: #1f2937; font-weight: 600; }
    }
  }
}
</style>
