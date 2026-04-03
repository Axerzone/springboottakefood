<template>
  <div class="app-wrapper">
    <div class="app-container">
      <router-view></router-view>
    </div>
  </div>
</template>

<script setup lang="ts">
</script>

<style>
html, body, #app {
  width: 100%;
  height: 100%;
  margin: 0;
  padding: 0;
  background: #f0f2f5;
  overflow: hidden;
}

.app-wrapper {
  width: 100%;
  height: 100%;
  display: flex;
  justify-content: center;
  position: relative;
}

.app-container {
  width: 100%;
  max-width: 800px;
  height: 100%;
  position: relative;
  background-color: #f0f2f5;
  z-index: 10;
  margin: 0 auto;
}

/* 覆盖Vant的导航栏定位，使其只在app-container内部fixed */
.van-nav-bar--fixed {
  position: absolute !important;
  width: 100%;
  max-width: 800px;
  left: 50% !important;
  transform: translateX(-50%);
}

/* 覆盖Vant的底部导航定位，使其只在app-container内部fixed */
.van-tabbar--fixed {
  position: absolute !important;
  width: 100%;
  max-width: 800px;
  left: 50% !important;
  transform: translateX(-50%);
}
</style>
