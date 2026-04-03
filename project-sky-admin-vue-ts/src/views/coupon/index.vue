<template>
  <div class="dashboard-container">
    <div class="container">
      <div class="tableBar">
        <el-input v-model="name" placeholder="请输入优惠券名称" style="width: 200px" clearable @keyup.enter.native="init(true)" />
        <label style="margin-left: 10px; margin-right: 5px">类型：</label>
        <el-select v-model="type" placeholder="全部" clearable style="width: 120px" @change="init(true)">
          <el-option v-for="item in typeOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
        <el-button class="normal-btn continue" style="margin-left: 10px" @click="init(true)">查询</el-button>
        <el-button class="normal-btn continue" @click="reset">重置</el-button>
        <el-button type="primary" style="float: right" @click="goAdd">+ 新增优惠券</el-button>
      </div>

      <el-table v-if="tableData.length" :data="tableData" class="tableBox">
        <el-table-column prop="id" label="ID" width="70" />
        <el-table-column prop="name" label="优惠券名称" />
        <el-table-column prop="typeName" label="类型">
          <template slot-scope="scope">
            <span :class="scope.row.type === 1 ? 'type-full' : scope.row.type === 2 ? 'type-discount' : 'type-direct'">
              {{ scope.row.typeName }}
            </span>
          </template>
        </el-table-column>
        <el-table-column label="优惠内容">
          <template slot-scope="scope">
            <span v-if="scope.row.type === 1">满{{ scope.row.thresholdAmount }}减{{ scope.row.discountValue }}</span>
            <span v-else-if="scope.row.type === 2">{{ scope.row.discountValue }}折<template v-if="scope.row.maxDiscount">（最高减{{ scope.row.maxDiscount }}元）</template></span>
            <span v-else>立减{{ scope.row.discountValue }}元</span>
          </template>
        </el-table-column>
        <el-table-column label="有效期">
          <template slot-scope="scope">
            <div>{{ formatDate(scope.row.validFrom) }}</div>
            <div>至 {{ formatDate(scope.row.validUntil) }}</div>
          </template>
        </el-table-column>
        <el-table-column label="发放/已用">
          <template slot-scope="scope">
            {{ scope.row.usedQuantity || 0 }} / {{ scope.row.totalQuantity || 0 }}
          </template>
        </el-table-column>
        <el-table-column label="状态">
          <template slot-scope="scope">
            <span :class="scope.row.status === 1 ? 'status-enable' : 'status-disable'">
              {{ scope.row.status === 1 ? '启用' : '禁用' }}
            </span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" align="center">
          <template slot-scope="scope">
            <el-button type="text" size="small" class="blueBug" @click="editHandle(scope.row.id)">编辑</el-button>
            <el-button type="text" size="small" :class="scope.row.status === 1 ? 'delBut' : 'blueBug'" @click="statusHandle(scope.row)">
              {{ scope.row.status === 1 ? '禁用' : '启用' }}
            </el-button>
            <el-button type="text" size="small" class="delBut" @click="deleteHandle(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <Empty v-else :is-search="isSearch" />
      <el-pagination v-if="counts > 10" class="pageList" :page-sizes="[10, 20, 30]" :page-size="pageSize" layout="total, sizes, prev, pager, next, jumper" :total="counts" @size-change="handleSizeChange" @current-change="handleCurrentChange" />
    </div>
  </div>
</template>

<script lang="ts">
import { Component, Vue } from 'vue-property-decorator'
import HeadLable from '@/components/HeadLable/index.vue'
import Empty from '@/components/Empty/index.vue'
import { getCouponPage, enableOrDisableCoupon, deleteCoupon } from '@/api/coupon'

@Component({
  name: 'CouponManagement',
  components: { HeadLable, Empty }
})
export default class extends Vue {
  private name = ''
  private type: number | null = null
  private counts = 0
  private page = 1
  private pageSize = 10
  private tableData = []
  private isSearch = false
  private typeOptions = [
    { value: 1, label: '满减' },
    { value: 2, label: '折扣' },
    { value: 3, label: '立减' }
  ]

  created() { this.init() }

  private async init(isSearch?: boolean) {
    this.isSearch = !!isSearch
    const params: any = { page: this.page, pageSize: this.pageSize }
    if (this.name) params.name = this.name
    if (this.type !== null) params.type = this.type
    await getCouponPage(params).then((res: any) => {
      if (res.data.code === 1) {
        this.tableData = res.data.data.records || []
        this.counts = Number(res.data.data.total) || 0
      }
    }).catch(() => {})
  }

  private reset() { this.name = ''; this.type = null; this.init(false) }
  private goAdd() { this.$router.push('/coupon/add') }
  private editHandle(id: number) { this.$router.push(`/coupon/add?id=${id}`) }

  private async statusHandle(row: any) {
    const newStatus = row.status === 1 ? 0 : 1
    await enableOrDisableCoupon({ id: row.id, status: newStatus }).then((res: any) => {
      if (res.data.code === 1) { this.$message.success('设置成功'); this.init() }
    }).catch(() => {})
  }

  private async deleteHandle(id: number) {
    await this.$confirm('确认删除该优惠券吗？', '提示').then(async () => {
      await deleteCoupon(String(id)).then((res: any) => {
        if (res.data.code === 1) { this.$message.success('删除成功'); this.init() }
      }).catch(() => {})
    }).catch(() => {})
  }

  private handleSizeChange(val: number) { this.pageSize = val; this.init() }
  private handleCurrentChange(val: number) { this.page = val; this.init() }
  private formatDate(dateStr: string) { return dateStr ? dateStr.split('T')[0] : '' }
}
</script>

<style scoped lang="scss">
.dashboard-container { margin: 30px; }
.container { background: #fff; padding: 30px 28px; border-radius: 4px; }
.tableBar { margin-bottom: 20px; }
.tableBox { width: 100%; border: 1px solid #dce8f1; border-bottom: 0; }
.pageList { text-align: center; margin-top: 30px; }
.normal-btn { background: #333; color: #fff; }
.blueBug { color: #0ea5e9 !important; }
.delBut { color: #f56c6c !important; }
.status-enable { color: #67c23a; }
.status-disable { color: #f56c6c; }
.type-full { color: #e6a23c; }
.type-discount { color: #409eff; }
.type-direct { color: #67c23a; }
</style>
