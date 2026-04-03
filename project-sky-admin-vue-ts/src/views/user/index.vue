<template>
  <div class="dashboard-container">
    <div class="container">
      <div class="tableBar">
        <el-input v-model="name" placeholder="请输入用户姓名" style="width: 200px" clearable @keyup.enter.native="init(true)" />
        <el-input v-model="phone" placeholder="请输入手机号" style="width: 200px; margin-left: 10px" clearable @keyup.enter.native="init(true)" />
        <el-button class="normal-btn continue" style="margin-left: 10px" @click="init(true)">查询</el-button>
        <el-button class="normal-btn continue" @click="init(false)">重置</el-button>
      </div>

      <el-table v-if="tableData.length" :data="tableData" class="tableBox">
        <el-table-column prop="id" label="用户ID" width="80" />
        <el-table-column prop="name" label="姓名" />
        <el-table-column prop="phone" label="手机号" />
        <el-table-column prop="sex" label="性别">
          <template slot-scope="scope">
            <span>{{ scope.row.sex === '0' ? '女' : scope.row.sex === '1' ? '男' : '未知' }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="idNumber" label="身份证号" />
        <el-table-column prop="createTime" label="注册时间" />
        <el-table-column label="操作" width="100" align="center">
          <template slot-scope="scope">
            <el-button type="text" size="small" class="blueBug" @click="viewDetail(scope.row.id)">查看详情</el-button>
          </template>
        </el-table-column>
      </el-table>
      <Empty v-else :is-search="isSearch" />
      <el-pagination v-if="counts > 10" class="pageList" :page-sizes="[10, 20, 30, 40]" :page-size="pageSize" layout="total, sizes, prev, pager, next, jumper" :total="counts" @size-change="handleSizeChange" @current-change="handleCurrentChange" />
    </div>
  </div>
</template>

<script lang="ts">
import { Component, Vue } from 'vue-property-decorator'
import HeadLable from '@/components/HeadLable/index.vue'
import Empty from '@/components/Empty/index.vue'
import { getUserPage } from '@/api/userManagement'

@Component({
  name: 'UserManagement',
  components: { HeadLable, Empty }
})
export default class extends Vue {
  private name = ''
  private phone = ''
  private counts = 0
  private page = 1
  private pageSize = 10
  private tableData = []
  private isSearch = false

  created() {
    this.init()
  }

  private async init(isSearch?: boolean) {
    if (isSearch !== false) {
      this.isSearch = !!isSearch
    } else {
      this.name = ''
      this.phone = ''
      this.isSearch = false
    }
    const params: any = { page: this.page, pageSize: this.pageSize }
    if (this.name) params.name = this.name
    if (this.phone) params.phone = this.phone
    await getUserPage(params).then((res: any) => {
      if (res.data.code === 1) {
        this.tableData = res.data.data.records || []
        this.counts = Number(res.data.data.total) || 0
      }
    }).catch(() => {})
  }

  private viewDetail(id: string) {
    this.$router.push({ path: `/user/detail?id=${id}` })
  }

  private handleSizeChange(val: number) {
    this.pageSize = val
    this.init()
  }

  private handleCurrentChange(val: number) {
    this.page = val
    this.init()
  }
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
</style>
