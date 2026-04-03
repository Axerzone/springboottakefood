<template>
  <div class="dashboard-container">
    <div class="container">
      <div class="tableBar">
        <label style="margin-right: 5px">类型：</label>
        <el-select v-model="type" placeholder="全部" clearable style="width: 130px" @change="init(true)">
          <el-option v-for="item in typeOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
        <el-button class="normal-btn continue" style="margin-left: 10px" @click="init(true)">查询</el-button>
        <el-button class="normal-btn continue" @click="reset">重置</el-button>
        <el-button type="primary" style="float: right" @click="goAdd">+ 发布通知</el-button>
      </div>

      <el-table v-if="tableData.length" :data="tableData" class="tableBox">
        <el-table-column prop="id" label="ID" width="70" />
        <el-table-column prop="title" label="通知标题" show-overflow-tooltip />
        <el-table-column prop="content" label="内容" show-overflow-tooltip />
        <el-table-column prop="typeName" label="类型">
          <template slot-scope="scope">
            <el-tag :type="scope.row.type === 1 ? 'info' : scope.row.type === 2 ? 'warning' : 'success'" size="small">
              {{ scope.row.typeName }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="priority" label="优先级" />
        <el-table-column label="状态">
          <template slot-scope="scope">
            <span :class="scope.row.status === 1 ? 'status-enable' : 'status-disable'">
              {{ scope.row.status === 1 ? '上线' : '下线' }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="publishTime" label="发布时间" width="160" />
        <el-table-column label="操作" width="200" align="center">
          <template slot-scope="scope">
            <el-button type="text" size="small" class="blueBug" @click="editHandle(scope.row.id)">编辑</el-button>
            <el-button type="text" size="small" :class="scope.row.status === 1 ? 'delBut' : 'blueBug'" @click="statusHandle(scope.row)">
              {{ scope.row.status === 1 ? '下线' : '上线' }}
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
import { getNoticePage, enableOrDisableNotice, deleteNotice } from '@/api/notice'

@Component({
  name: 'NoticeManagement',
  components: { HeadLable, Empty }
})
export default class extends Vue {
  private type: number | null = null
  private counts = 0
  private page = 1
  private pageSize = 10
  private tableData = []
  private isSearch = false
  private typeOptions = [
    { value: 1, label: '系统通知' },
    { value: 2, label: '促销通知' },
    { value: 3, label: '节日通知' }
  ]

  created() { this.init() }

  private async init(isSearch?: boolean) {
    this.isSearch = !!isSearch
    const params: any = { page: this.page, pageSize: this.pageSize }
    if (this.type !== null) params.type = this.type
    await getNoticePage(params).then((res: any) => {
      if (res.data.code === 1) {
        const records = (res.data.data.records || []).map((r: any) => {
          r.typeName = ['', '系统通知', '促销通知', '节日通知'][r.type] || ''
          return r
        })
        this.tableData = records
        this.counts = Number(res.data.data.total) || 0
      }
    }).catch(() => {})
  }

  private reset() { this.type = null; this.init(false) }
  private goAdd() { this.$router.push('/notice/add') }
  private editHandle(id: number) { this.$router.push(`/notice/add?id=${id}`) }

  private async statusHandle(row: any) {
    const newStatus = row.status === 1 ? 0 : 1
    await enableOrDisableNotice({ id: row.id, status: newStatus }).then((res: any) => {
      if (res.data.code === 1) { this.$message.success('设置成功'); this.init() }
    }).catch(() => {})
  }

  private async deleteHandle(id: number) {
    await this.$confirm('确认删除该通知吗？', '提示').then(async () => {
      await deleteNotice(String(id)).then((res: any) => {
        if (res.data.code === 1) { this.$message.success('删除成功'); this.init() }
      }).catch(() => {})
    }).catch(() => {})
  }

  private handleSizeChange(val: number) { this.pageSize = val; this.init() }
  private handleCurrentChange(val: number) { this.page = val; this.init() }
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
</style>
