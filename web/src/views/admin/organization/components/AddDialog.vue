<script setup lang="ts">
import { reactive, ref } from 'vue'
import type { CreateRequest } from '@/api/Organization.ts'
import { OrganizationApi } from '@/api/OrganizationApi.ts'
import type { FormInstance, Rule } from 'ant-design-vue/es/form'
import { message } from 'ant-design-vue'
import { useUserInfoStore } from '@/stores/UserInfo.ts'

const emit = defineEmits<{
  (e: 'close'): void
  (e: 'success'): void
}>()

const userStore = useUserInfoStore()
const formRef = ref<FormInstance>()
const loading = ref(false)

const form = reactive<CreateRequest>({
  name: '',
  description: '',
  creatorId: userStore.currentUser?.id || '',
})

// 表单校验规则
const rules: Record<string, Rule[]> = {
  name: [
    { required: true, message: '请输入组织名称', trigger: 'blur' },
    {
      validator: (_, value) => {
        if (!value) return Promise.resolve()
        if (value.length < 2 || value.length > 50) {
          return Promise.reject(new Error('组织名称长度2-50位'))
        }
        return Promise.resolve()
      },
      trigger: 'blur'
    }
  ],
  description: [
    { required: true, message: '请输入组织描述', trigger: 'blur' },
    {
      validator: (_, value) => {
        if (!value) return Promise.resolve()
        if (value.length < 2) {
          return Promise.reject(new Error('描述长度至少2位'))
        }
        if (value.length > 500) {
          return Promise.reject(new Error('描述长度不能超过500位'))
        }
        return Promise.resolve()
      },
      trigger: 'blur'
    }
  ]
}

const onSubmit = async () => {
  try {
    await formRef.value?.validate()
  } catch (error) {
    message.error('表单校验失败')
    return
  }

  if (!form.creatorId) {
    message.error('未获取到当前用户信息，无法创建组织')
    return
  }

  try {
    loading.value = true
    const result = await OrganizationApi.create(form)
    if (result && result > 0) {
      message.success('创建成功')
      emit('success')
      emit('close')
    } else {
      message.error('创建失败：API 返回数据格式不正确')
    }
  } catch (error) {
    message.error('创建失败：' + (error as any)?.message || '未知错误')
  } finally {
    loading.value = false
  }
}
</script>

<template>
<a-form ref="formRef" :model="form" :rules="rules" layout="vertical">
  <a-form-item label="组织名称" name="name">
    <a-input v-model:value="form.name" placeholder="输入组织名称" />
  </a-form-item>
  <a-form-item label="组织描述" name="description">
    <a-textarea v-model:value="form.description" :rows="5" placeholder="输入组织描述" />
  </a-form-item>
  <a-space>
    <a-button type="primary" :loading="loading" @click="onSubmit">创建</a-button>
    <a-button @click="$emit('close')">取消</a-button>
  </a-space>
</a-form>
</template>

<style scoped>

</style>
