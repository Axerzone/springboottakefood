<template>
  <div class="app-wrapper">
    <!-- 顶部导航栏 -->
    <topbar class="topbar-wrapper" />

    <!-- 主体内容区 -->
    <div class="main-wrapper">
      <div class="app-main">
        <transition name="fade-transform" mode="out-in">
          <router-view />
        </transition>
      </div>
    </div>
  </div>
</template>

<script lang="ts">
import { Component, Vue } from 'vue-property-decorator'
import Topbar from './components/Topbar/index.vue'

@Component({
  name: 'Layout',
  components: { Topbar },
})
export default class extends Vue {}
</script>

<style lang="scss" scoped>
.app-wrapper {
  height: 100vh;
  width: 100vw;
  overflow: hidden;
  background: #f0f2f5;
}

.topbar-wrapper {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 100;
}

.main-wrapper {
  padding-top: 64px;
  height: 100vh;
  overflow: hidden;
}

.app-main {
  height: 100%;
  overflow-y: auto;
  overflow-x: hidden;
}
</style>
