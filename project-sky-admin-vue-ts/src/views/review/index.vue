<template>
  <div class="dashboard-container">
    <div class="container">
      <div class="tableBar">
        <label style="margin-right: 5px">评分：</label>
        <el-select v-model="score" placeholder="全部" clearable style="width: 120px" @change="init(true)">
          <el-option v-for="item in scoreOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
        <el-button class="normal-btn continue" style="margin-left: 10px" @click="init(true)">查询</el-button>
        <el-button class="normal-btn continue" @click="reset">重置</el-button>
      </div>

      <el-table v-if="tableData.length" :data="tableData" class="tableBox">
        <el-table-column prop="id" label="ID" width="70" />
        <el-table-column prop="userName" label="用户" />
        <el-table-column prop="dishName" label="评价菜品" />
        <el-table-column prop="score" label="评分">
          <template slot-scope="scope">
            <el-rate :value="scope.row.score" disabled text-color="#ff9900" />
          </template>
        </el-table-column>
        <el-table-column prop="content" label="评价内容" show-overflow-tooltip />
        <el-table-column prop="replyContent" label="商家回复" show-overflow-tooltip>
          <template slot-scope="scope">
            <span v-if="scope.row.replyContent">{{ scope.row.replyContent }}</span>
            <span v-else style="color: #999">待回复</span>
          </template>
        </el-table-column>
        <el-table-column label="状态">
          <template slot-scope="scope">
            <span :class="scope.row.status === 1 ? 'status-enable' : 'status-disable'">
              {{ scope.row.status === 1 ? '显示' : '隐藏' }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="评价时间" width="160" />
        <el-table-column label="操作" width="200" align="center">
          <template slot-scope="scope">
            <el-button type="text" size="small" class="blueBug" @click="replyHandle(scope.row)">回复</el-button>
            <el-button type="text" size="small" :class="scope.row.status === 1 ? 'delBut' : 'blueBug'" @click="statusHandle(scope.row)">
              {{ scope.row.status === 1 ? '隐藏' : '显示' }}
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <Empty v-else :is-search="isSearch" />
      <el-pagination v-if="counts > 10" class="pageList" :page-sizes="[10, 20, 30]" :page-size="pageSize" layout="total, sizes, prev, pager, next, jumper" :total="counts" @size-change="handleSizeChange" @current-change="handleCurrentChange" />

      <el-dialog title="回复评价" :visible.sync="replyDialogVisible" width="500px">
        <el-form :model="replyForm" label-width="80px">
          <el-form-item label="评价内容">
            <div class="review-content">{{ currentReview ? currentReview.content : '' }}</div>
          </el-form-item>
          <el-form-item label="回复内容" required>
            <el-input v-model="replyForm.replyContent" type="textarea" :rows="3" placeholder="请输入回复内容" />
          </el-form-item>
        </el-form>
        <span slot="footer">
          <el-button @click="replyDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitReply">提交回复</el-button>
        </span>
      </el-dialog>
    </div>
  </div>
</template>

<script lang="ts">
import { Component, Vue } from 'vue-property-decorator'
import HeadLable from '@/components/HeadLable/index.vue'
import Empty from '@/components/Empty/index.vue'
import { getReviewPage, replyReview, enableOrDisableReview } from '@/api/reviewManagement'

@Component({
  name: 'ReviewManagement',
  components: { HeadLable, Empty }
})
export default class extends Vue {
  private score: number | null = null
  private counts = 0
  private page = 1
  private pageSize = 10
  private tableData = []
  private isSearch = false
  private replyDialogVisible = false
  private currentReview: any = null
  private replyForm: any = { replyContent: '' }
  private scoreOptions = [
    { value: 5, label: '5星' },
    { value: 4, label: '4星' },
    { value: 3, label: '3星' },
    { value: 2, label: '2星' },
    { value: 1, label: '1星' }
  ]

  created() { this.init() }

  private async init(isSearch?: boolean) {
    this.isSearch = !!isSearch
    const params: any = { page: this.page, pageSize: this.pageSize }
    if (this.score !== null) params.score = this.score
    await getReviewPage(params).then((res: any) => {
      if (res.data.code === 1) {
        this.tableData = res.data.data.records || []
        this.counts = Number(res.data.data.total) || 0
      }
    }).catch(() => {})
  }

  private reset() {
    this.score = null
    this.init(false)
  }

  private replyHandle(row: any) {
    this.currentReview = row
    this.replyForm.replyContent = row.replyContent || ''
    this.replyDialogVisible = true
  }

  private async submitReply() {
    if (!this.replyForm.replyContent.trim()) {
      this.$message.error('请输入回复内容')
      return
    }
    await replyReview({ id: this.currentReview.id, replyContent: this.replyForm.replyContent }).then((res: any) => {
      if (res.data.code === 1) {
        this.$message.success('回复成功')
        this.replyDialogVisible = false
        this.init()
      }
    }).catch(() => {})
  }

  private async statusHandle(row: any) {
    const newStatus = row.status === 1 ? 0 : 1
    await enableOrDisableReview({ id: row.id, status: newStatus }).then((res: any) => {
      if (res.data.code === 1) {
        this.$message.success('设置成功')
        this.init()
      }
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
.review-content { background: #f5f5f5; padding: 10px; border-radius: 4px; color: #666; }
</style>
