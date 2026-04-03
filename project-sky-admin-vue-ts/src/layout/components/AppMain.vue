<template>
  <section class="app-main">
    <Breadcrumb class="breadcrumb-nav" />
    <transition name="fade-transform" mode="out-in">
      <router-view />
    </transition>
  </section>
</template>

<script lang="ts">
import { Component, Vue } from 'vue-property-decorator'
import Breadcrumb from './Breadcrumb/index.vue'

@Component({
  'name': 'AppMain',
  components: { Breadcrumb },
})
export default class extends Vue {}
</script>

<style lang="scss" scoped>
.app-main {
  min-height: calc(100vh - 64px);
  overflow-y: auto;
}

.breadcrumb-nav {
  padding: 0 24px 8px;
  background: #0f172a;
}
</style>
