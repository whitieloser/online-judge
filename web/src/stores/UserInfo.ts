import { defineStore } from 'pinia'
import type { UserVO } from '@/api/Sign'
import { ref } from 'vue'

export const useUserInfoStore = defineStore('userInfo', () => {
  const currentUser = ref<UserVO | null>(null)

  // 设置用户信息
  function setUser(userInfo: UserVO) {
    currentUser.value = userInfo
  }

  // 清除用户信息
  function clearUser() {
    currentUser.value = null
  }

  const getUserInfo = () => {
    return currentUser.value
  }

  // 检查是否为管理员
  const isAdmin = () => {
    return currentUser.value?.role === 'ROLE_SUPER_ADMIN' || currentUser.value?.role === 'ROLE_ADMIN'
  }

  return {
    currentUser,
    setUser,
    clearUser,
    isAdmin,
  }
},{
  persist: true
})
