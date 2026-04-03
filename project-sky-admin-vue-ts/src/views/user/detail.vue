<template>
  <div class="dashboard-container">
    <div class="container">
      <HeadLable title="用户详情" />
      <div v-if="detail" class="detail-content">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="用户ID">{{ detail.id }}</el-descriptions-item>
          <el-descriptions-item label="姓名">{{ detail.name || '未设置' }}</el-descriptions-item>
          <el-descriptions-item label="手机号">{{ detail.phone || '未设置' }}</el-descriptions-item>
          <el-descriptions-item label="性别">{{ detail.sex === '0' ? '女' : detail.sex === '1' ? '男' : '未知' }}</el-descriptions-item>
          <el-descriptions-item label="身份证号">{{ detail.idNumber || '未填写' }}</el-descriptions-item>
          <el-descriptions-item label="注册时间">{{ detail.createTime }}</el-descriptions-item>
        </el-descriptions>

        <div class="statistics-card">
          <div class="stat-title">消费统计</div>
          <el-row :gutter="20">
            <el-col :span="12">
              <div class="stat-item">
                <div class="stat-label">累计订单</div>
                <div class="stat-value">{{ detail.totalOrders || 0 }} 笔</div>
              </div>
            </el-col>
            <el-col :span="12">
              <div class="stat-item">
                <div class="stat-label">累计消费</div>
                <div class="stat-value">￥{{ detail.totalSpending || 0 }}</div>
              </div>
            </el-col>
          </el-row>
        </div>
      </div>
      <Empty v-else :is-search="false" />
    </div>
  </div>
</template>

<script lang="ts">
import { Component, Vue } from 'vue-property-decorator'
import HeadLable from '@/components/HeadLable/index.vue'
import Empty from '@/components/Empty/index.vue'
import { getUserDetail } from '@/api/userManagement'

@Component({
  name: 'UserDetail',
  components: { HeadLable, Empty }
})
export default class extends Vue {
  private detail: any = null

  created() {
    const id = (this.$route.query as any).id
    if (id) {
      this.loadDetail(id)
    }
  }

  private async loadDetail(id: string) {
    await getUserDetail(id).then((res: any) => {
      if (res.data.code === 1) {
        this.detail = res.data.data
      }
    }).catch(() => {})
  }
}
</script>

<style scoped lang="scss">
.dashboard-container { margin: 30px; }
.container { background: #fff; padding: 30px 28px; border-radius: 4px; }
.detail-content { margin-top: 20px; }
.statistics-card { margin-top: 30px; background: #f9fafb; border-radius: 8px; padding: 20px; }
.stat-title { font-size: 16px; font-weight: bold; margin-bottom: 15px; color: #333; }
.stat-item { text-align: center; padding: 20px; background: #fff; border-radius: 8px; border: 1px solid #eee; }
.stat-label { font-size: 14px; color: #666; margin-bottom: 10px; }
.stat-value { font-size: 24px; font-weight: bold; color: #0ea5e9; }
</style>
