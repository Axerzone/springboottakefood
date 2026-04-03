<template>
  <div class="dashboard-container">
    <div class="container">
      <HeadLable :title="isEdit ? '编辑通知' : '发布通知'" />
      <el-form ref="form" :model="form" :rules="rules" label-width="120px" style="max-width: 800px">
        <el-form-item label="通知类型" prop="type">
          <el-radio-group v-model="form.type">
            <el-radio :label="1">系统通知</el-radio>
            <el-radio :label="2">促销通知</el-radio>
            <el-radio :label="3">节日通知</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="通知标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入通知标题" maxlength="100" show-word-limit />
        </el-form-item>
        <el-form-item label="通知内容" prop="content">
          <el-input v-model="form.content" type="textarea" :rows="5" placeholder="请输入通知内容" maxlength="1000" show-word-limit />
        </el-form-item>
        <el-form-item label="优先级">
          <el-input-number v-model="form.priority" :min="0" :max="100" />
          <span style="margin-left: 10px; color: #999; font-size: 12px">数字越大排序越靠前</span>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitForm">发布</el-button>
          <el-button @click="goBack">取消</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script lang="ts">
import { Component, Vue } from 'vue-property-decorator'
import HeadLable from '@/components/HeadLable/index.vue'
import { addNotice, editNotice, getNoticeDetail } from '@/api/notice'

@Component({
  name: 'NoticeAdd',
  components: { HeadLable }
})
export default class extends Vue {
  private isEdit = false
  private form: any = { type: 1, title: '', content: '', priority: 0 }
  private rules: any = {
    type: [{ required: true }],
    title: [{ required: true, message: '请输入通知标题', trigger: 'blur' }],
    content: [{ required: true, message: '请输入通知内容', trigger: 'blur' }]
  }

  created() {
    const id = (this.$route.query as any).id
    if (id) {
      this.isEdit = true
      this.loadDetail(id)
    }
  }

  private async loadDetail(id: string) {
    await getNoticeDetail(id).then((res: any) => {
      if (res.data.code === 1) {
        const d = res.data.data
        this.form = { id: d.id, type: d.type, title: d.title, content: d.content, priority: d.priority, status: d.status }
      }
    }).catch(() => {})
  }

  private async submitForm() {
    await (this.$refs.form as any).validate(async (valid: boolean) => {
      if (valid) {
        const api = this.isEdit ? editNotice : addNotice
        await api(this.form).then((res: any) => {
          if (res.data.code === 1) {
            this.$message.success(this.isEdit ? '修改成功' : '发布成功')
            this.goBack()
          }
        }).catch(() => {})
      }
    })
  }

  private goBack() { this.$router.back() }
}
</script>

<style scoped lang="scss">
.dashboard-container { margin: 30px; }
.container { background: #fff; padding: 30px 28px; border-radius: 4px; }
</style>
