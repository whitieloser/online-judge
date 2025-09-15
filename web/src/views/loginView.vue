<script lang="ts" setup>
import { ref, onMounted } from 'vue'
import { TestApi } from '@/api/testApi.ts'

const data = ref<string>('')

onMounted(async () => {
  try {
    const result = await TestApi.getTest()
    data.value = String(result)
    console.log('获取到的数据:', result)
  } catch (error) {
    console.error('获取数据失败:', error)
    data.value = '获取数据失败'
  }
})
</script>

<template>
  <div class="bg-blue-400 h-[100px] w-full ml-4 text-center text-white flex items-center justify-center">
    {{ data }}
  </div>
</template>

<style scoped></style>
