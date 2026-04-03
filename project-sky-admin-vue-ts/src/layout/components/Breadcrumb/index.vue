<template>
  <div class="breadcrumb-container">
    <div class="breadcrumb">
      <span
        v-for="(item, index) in breadcrumbList"
        :key="item.path"
        class="breadcrumb-item"
        :class="{ active: index === breadcrumbList.length - 1 }"
        @click="handleClick(item, index)"
      >
        {{ item.meta.title || item.name }}
        <span v-if="index < breadcrumbList.length - 1" class="separator">/</span>
      </span>
    </div>
  </div>
</template>

<script lang="ts">
import { Component, Vue } from 'vue-property-decorator'
import { Route } from 'vue-router'

@Component({
  name: 'Breadcrumb'
})
export default class extends Vue {
  get breadcrumbList() {
    const matched = (this.$route.matched as any[]).filter(
      r => r.meta && r.meta.title && !r.meta.hidden
    )
    return matched.length ? matched : [{ path: '/', name: '首页', meta: { title: '首页' } }]
  }

  private handleClick(item: any, index: number) {
    if (index < this.breadcrumbList.length - 1) {
      this.$router.push(item.path)
    }
  }
}
</script>

<style lang="scss" scoped>
.breadcrumb-container {
  padding: 16px 24px 0;
}

.breadcrumb {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 13px;
}

.breadcrumb-item {
  color: #64748b;
  cursor: pointer;
  transition: color 0.2s;
  display: flex;
  align-items: center;
  gap: 4px;

  &:hover { color: #2563eb; }

  &.active {
    color: #9ca3af;
    cursor: default;
    font-weight: 500;
  }

  .separator {
    color: #d1d5db;
    margin: 0 4px;
    font-size: 12px;
  }
}
</style>
