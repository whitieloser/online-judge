<script setup lang="ts">
import BasicHeader from "@/components/BasicHeader.vue";
import GlobalFooter from "@/components/GlobalFooter.vue";
import bgImage from "@/assets/imgs/Background.png";
</script>

<template>
  <div class="w-full min-h-screen">
    <a-layout class="mx-auto min-h-screen flex flex-col">
      <a-layout-header class=" relative z-10" :style="{ backgroundColor: '#ffffff', boxShadow: '2px 1px 2px 2px rgba(0,0,0,0.2)' }">
        <BasicHeader />
      </a-layout-header>
      <a-layout-content
        class="flex-1 bg-no-repeat bg-cover bg-center"
        :style="{ backgroundImage: `url(${bgImage})` }"
      >
        <router-view/>
      </a-layout-content>
      <a-layout-footer class=" relative z-10" :style="{ backgroundColor: '#ffffff', boxShadow: '2px -1px 2px 2px rgba(0,0,0,0.2)' }">
        <GlobalFooter/>
      </a-layout-footer>
    </a-layout>
  </div>
</template>

<style scoped>

</style>
