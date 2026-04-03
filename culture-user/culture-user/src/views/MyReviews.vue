<template>
  <div class="my-reviews-container">
    <van-nav-bar title="我的评价" left-arrow @click-left="router.back()" fixed placeholder />

    <div class="reviews-list" v-if="reviews.length > 0">
      <div class="review-card" v-for="item in reviews" :key="item.id">
        <div class="review-header">
          <div class="score">
            <van-rate :value="item.score" disabled size="14" color="#ffd21e" void-icon="star" void-color="#334155" />
          </div>
          <div class="review-time">{{ item.createTime }}</div>
        </div>
        <div class="review-content">{{ item.content || '该用户未留下文字评价' }}</div>
        <div class="reply-section" v-if="item.replyContent">
          <div class="reply-label">商家回复：</div>
          <div class="reply-content">{{ item.replyContent }}</div>
        </div>
      </div>
    </div>

    <div v-else class="empty-state">
      <van-empty description="暂无评价记录" />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import request from '../utils/request'

const router = useRouter()
const reviews = ref<any[]>([])

onMounted(async () => {
  try {
    reviews.value = await request.get('/user/review/my')
  } catch (e) {
    console.error(e)
  }
})
</script>

<style scoped>
.my-reviews-container {
  min-height: 100vh;
  background: #f0f2f5;
  padding: 15px;
  padding-bottom: 20px;
}

.review-card {
  background: #ffffff;
  border-radius: 12px;
  padding: 15px;
  margin-bottom: 12px;
  border: 1px solid #e5e7eb;
}

.review-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.score {}

.review-time {
  font-size: 12px;
  color: #9ca3af;
}

.review-content {
  font-size: 14px;
  color: #1f2937;
  line-height: 1.6;
}

.reply-section {
  margin-top: 10px;
  padding-top: 10px;
  border-top: 1px dashed #e5e7eb;
}

.reply-label {
  font-size: 12px;
  color: #2563eb;
  margin-bottom: 4px;
}

.reply-content {
  font-size: 13px;
  color: #6b7280;
  line-height: 1.5;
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
