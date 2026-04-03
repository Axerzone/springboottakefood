<template>
  <div class="dashboard-container">
    <div class="container">
      <HeadLable title="店铺设置" />
      <div class="settings-content" v-if="form">
        <div class="section-title">营业时间设置</div>
        <el-form :model="form" label-width="120px" style="max-width: 700px">
          <el-form-item label="启用时间限制">
            <el-switch v-model="form.isBusinessHoursEnabled" :active-value="1" :inactive-value="0" />
          </el-form-item>
          <div v-if="form.isBusinessHoursEnabled === 1">
            <el-row :gutter="20" v-for="(day, idx) in weekDays" :key="idx">
              <el-col :span="4"><div class="day-label">{{ day }}</div></el-col>
              <el-col :span="8">
                <el-time-picker v-model="openTimes[idx]" placeholder="开门时间" value-format="HH:mm:ss" style="width: 100%" />
              </el-col>
              <el-col :span="2" style="text-align: center; line-height: 32px">至</el-col>
              <el-col :span="8">
                <el-time-picker v-model="closeTimes[idx]" placeholder="关门时间" value-format="HH:mm:ss" style="width: 100%" />
              </el-col>
            </el-row>
          </div>

          <div class="section-title" style="margin-top: 30px">店铺公告</div>
          <el-form-item label="公告内容">
            <el-input v-model="form.announcement" type="textarea" :rows="4" placeholder="请输入店铺公告，将展示在用户端首页" maxlength="500" show-word-limit />
          </el-form-item>

          <el-form-item>
            <el-button type="primary" @click="saveSettings">保存设置</el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script lang="ts">
import { Component, Vue } from 'vue-property-decorator'
import HeadLable from '@/components/HeadLable/index.vue'
import { getStoreSettings, saveStoreSettings } from '@/api/storeSettings'

@Component({
  name: 'StoreSettings',
  components: { HeadLable }
})
export default class extends Vue {
  private form: any = null
  private weekDays = ['周一', '周二', '周三', '周四', '周五', '周六', '周日']
  private openTimes: any[] = []
  private closeTimes: any[] = []
  private fieldMap = [
    ['mondayOpen', 'mondayClose'],
    ['tuesdayOpen', 'tuesdayClose'],
    ['wednesdayOpen', 'wednesdayClose'],
    ['thursdayOpen', 'thursdayClose'],
    ['fridayOpen', 'fridayClose'],
    ['saturdayOpen', 'saturdayClose'],
    ['sundayOpen', 'sundayClose']
  ]

  created() { this.loadSettings() }

  private async loadSettings() {
    await getStoreSettings().then((res: any) => {
      if (res.data.code === 1) {
        this.form = res.data.data || {}
        this.syncTimeFields()
      }
    }).catch(() => {})
  }

  private syncTimeFields() {
    this.openTimes = []
    this.closeTimes = []
    for (const [open, close] of this.fieldMap) {
      this.openTimes.push(this.form[open])
      this.closeTimes.push(this.form[close])
    }
  }

  private async saveSettings() {
    for (let i = 0; i < this.fieldMap.length; i++) {
      this.form[this.fieldMap[i][0]] = this.openTimes[i]
      this.form[this.fieldMap[i][1]] = this.closeTimes[i]
    }
    await saveStoreSettings(this.form).then((res: any) => {
      if (res.data.code === 1) {
        this.$message.success('保存成功')
      }
    }).catch(() => {})
  }
}
</script>

<style scoped lang="scss">
.dashboard-container { margin: 30px; }
.container { background: #fff; padding: 30px 28px; border-radius: 4px; }
.settings-content { margin-top: 20px; }
.section-title { font-size: 16px; font-weight: bold; margin-bottom: 15px; color: #333; padding-left: 10px; border-left: 4px solid #0ea5e9; }
.day-label { line-height: 32px; font-weight: bold; color: #333; }
.el-row { margin-bottom: 15px; }
</style>
