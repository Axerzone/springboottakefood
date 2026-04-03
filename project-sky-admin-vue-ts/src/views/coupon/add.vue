<template>
  <div class="dashboard-container">
    <div class="container">
      <HeadLable :title="isEdit ? '编辑优惠券' : '新增优惠券'" />
      <el-form ref="form" :model="form" :rules="rules" label-width="140px" style="max-width: 800px">
        <el-form-item label="优惠券名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入优惠券名称" />
        </el-form-item>
        <el-form-item label="优惠券类型" prop="type">
          <el-radio-group v-model="form.type" @change="onTypeChange">
            <el-radio :label="1">满减券</el-radio>
            <el-radio :label="2">折扣券</el-radio>
            <el-radio :label="3">立减券</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item v-if="form.type === 1" label="满减门槛（元）" prop="thresholdAmount">
          <el-input-number v-model="form.thresholdAmount" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item :label="form.type === 2 ? '折扣率（如0.85）' : '优惠金额（元）'" prop="discountValue">
          <el-input-number v-model="form.discountValue" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item v-if="form.type === 2" label="最高折扣金额（元）">
          <el-input-number v-model="form.maxDiscount" :min="0" :precision="2" placeholder="不填则不设上限" />
        </el-form-item>
        <el-form-item label="有效期开始" prop="validFrom">
          <el-date-picker v-model="form.validFrom" type="datetime" placeholder="选择开始时间" value-format="yyyy-MM-dd HH:mm:ss" />
        </el-form-item>
        <el-form-item label="有效期结束" prop="validUntil">
          <el-date-picker v-model="form.validUntil" type="datetime" placeholder="选择结束时间" value-format="yyyy-MM-dd HH:mm:ss" />
        </el-form-item>
        <el-form-item label="发放总量" prop="totalQuantity">
          <el-input-number v-model="form.totalQuantity" :min="1" />
        </el-form-item>
        <el-form-item label="每人限领" prop="perUserLimit">
          <el-input-number v-model="form.perUserLimit" :min="1" :max="99" />
        </el-form-item>
        <el-form-item label="适用范围" prop="scopeType">
          <el-radio-group v-model="form.scopeType">
            <el-radio :label="1">全场通用</el-radio>
            <el-radio :label="2">指定商品/套餐</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitForm">保存</el-button>
          <el-button @click="goBack">取消</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script lang="ts">
import { Component, Vue } from 'vue-property-decorator'
import HeadLable from '@/components/HeadLable/index.vue'
import { addCoupon, editCoupon, getCouponDetail } from '@/api/coupon'

@Component({
  name: 'CouponAdd',
  components: { HeadLable }
})
export default class extends Vue {
  private isEdit = false
  private form: any = {
    name: '',
    type: 1,
    thresholdAmount: null,
    discountValue: null,
    maxDiscount: null,
    validFrom: '',
    validUntil: '',
    totalQuantity: 100,
    perUserLimit: 1,
    scopeType: 1
  }
  private rules: any = {
    name: [{ required: true, message: '请输入优惠券名称', trigger: 'blur' }],
    type: [{ required: true, message: '请选择类型', trigger: 'change' }],
    thresholdAmount: [{ required: true, message: '请输入满减门槛', trigger: 'blur' }],
    discountValue: [{ required: true, message: '请输入优惠值', trigger: 'blur' }],
    validFrom: [{ required: true, message: '请选择有效期开始', trigger: 'change' }],
    validUntil: [{ required: true, message: '请选择有效期结束', trigger: 'change' }],
    totalQuantity: [{ required: true, message: '请输入发放总量', trigger: 'blur' }]
  }

  created() {
    const id = (this.$route.query as any).id
    if (id) {
      this.isEdit = true
      this.loadDetail(id)
    }
  }

  private async loadDetail(id: string) {
    await getCouponDetail(id).then((res: any) => {
      if (res.data.code === 1) {
        const d = res.data.data
        this.form = {
          id: d.id,
          name: d.name,
          type: d.type,
          thresholdAmount: d.thresholdAmount,
          discountValue: d.discountValue,
          maxDiscount: d.maxDiscount,
          validFrom: d.validFrom,
          validUntil: d.validUntil,
          totalQuantity: d.totalQuantity,
          perUserLimit: d.perUserLimit,
          scopeType: d.scopeType
        }
      }
    }).catch(() => {})
  }

  private onTypeChange() {
    this.form.thresholdAmount = null
    this.form.discountValue = null
    this.form.maxDiscount = null
  }

  private async submitForm() {
    await (this.$refs.form as any).validate(async (valid: boolean) => {
      if (valid) {
        const api = this.isEdit ? editCoupon : addCoupon
        await api(this.form).then((res: any) => {
          if (res.data.code === 1) {
            this.$message.success(this.isEdit ? '修改成功' : '新增成功')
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
