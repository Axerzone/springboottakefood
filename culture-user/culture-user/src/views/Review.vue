<template>
  <div class="review-container">
    <van-nav-bar title="发表评价" left-arrow @click-left="router.back()" fixed placeholder />

    <div class="review-content" v-if="orderId">
      <div class="order-info">
        <div class="shop-name">社区外卖</div>
        <div class="order-number">订单号：{{ orderNumber }}</div>
      </div>

      <div class="score-section">
        <div class="section-label">总体评分</div>
        <van-rate v-model="form.score" :size="28" color="#ffd21e" void-icon="star" void-color="#334155" allow-half />
        <div class="score-text">{{ scoreText }}</div>
      </div>

      <div class="content-section">
        <div class="section-label">评价内容</div>
        <van-field
          v-model="form.content"
          type="textarea"
          placeholder="分享您的用餐体验吧~"
          rows="4"
          maxlength="500"
          show-word-limit
          class="review-textarea"
        />
      </div>

      <div class="submit-btn">
        <van-button type="primary" block round color="#2563eb" :loading="loading" @click="submitReview">
          提交评价
        </van-button>
      </div>
    </div>

    <div v-else class="empty-state">
      <van-empty description="未找到可评价的订单" />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import request from '../utils/request'
import { showSuccessToast } from 'vant'

const route = useRoute()
const router = useRouter()

const orderId = ref(route.query.orderId as string)
const orderNumber = ref(route.query.orderNumber as string || '')
const loading = ref(false)
const form = ref({ score: 5, content: '' })

const scoreText = computed(() => {
  const map = ['', '非常差', '较差', '一般', '满意', '非常满意']
  return map[form.value.score] || ''
})

const submitReview = async () => {
  if (form.value.score === 0) {
    return
  }
  loading.value = true
  try {
    await request.post('/user/review/submit', {
      orderId: Number(orderId.value),
      score: form.value.score,
      content: form.value.content
    })
    showSuccessToast('评价成功，感谢您的反馈！')
    setTimeout(() => router.back(), 1500)
  } catch (e) {
    // error handled by interceptor
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.review-container {
  min-height: 100vh;
  background: #f0f2f5;
  padding-bottom: 40px;
}

.review-content {
  padding: 15px;
}

.order-info {
  background: #ffffff;
  border-radius: 12px;
  padding: 15px;
  margin-bottom: 15px;
  border: 1px solid #e5e7eb;
}

.shop-name {
  font-size: 15px;
  font-weight: bold;
  color: #1f2937;
  margin-bottom: 5px;
}

.order-number {
  font-size: 12px;
  color: #9ca3af;
}

.score-section {
  background: #ffffff;
  border-radius: 12px;
  padding: 20px 15px;
  margin-bottom: 15px;
  border: 1px solid #e5e7eb;
  text-align: center;
}

.section-label {
  font-size: 14px;
  color: #6b7280;
  margin-bottom: 12px;
}

.score-text {
  margin-top: 10px;
  font-size: 14px;
  color: #2563eb;
  font-weight: bold;
}

.content-section {
  background: #ffffff;
  border-radius: 12px;
  padding: 15px;
  margin-bottom: 15px;
  border: 1px solid #e5e7eb;
}

:deep(.review-textarea) {
  background: #f8fafc;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  padding: 12px;
  color: #1f2937;
  font-size: 14px;
}

:deep(.review-textarea .van-field__control) {
  color: #1f2937;
}

:deep(.review-textarea .van-field__word-limit) {
  color: #9ca3af;
}

.submit-btn {
  margin-top: 20px;
}

.empty-state {
  padding-top: 100px;
}

:deep(.van-nav-bar) {
  background: #ffffff;
}

:deep(.van-nav-bar__title) {
  color: #1f2937;
}

:deep(.van-nav-bar__arrow) {
  color: #1f2937;
}
</style>
