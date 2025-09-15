import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

export interface ClientUser {
  id: string;
  name: string;
  deviceId: string;
  accessTokenExpiredAt: number;
}

export interface AuthTokens {
  accessToken: string;
  refreshToken: string;
  user: ClientUser;
}

export const useAppAuthStore = defineStore('auth', () => {
  // 状态
  const user = ref<ClientUser | null>(null)
  const accessToken = ref<string>('')
  const refreshToken = ref<string>('')

  // 计算属性
  const isAuthenticated = computed(() => !!user.value && !!accessToken.value)
  const currentUser = computed(() => user.value)

  // 动作
  const signin = (tokens: AuthTokens) => {
    user.value = tokens.user
    accessToken.value = tokens.accessToken
    refreshToken.value = tokens.refreshToken
    
    // 保存到本地存储
    localStorage.setItem('auth_tokens', JSON.stringify(tokens))
  }

  const signout = () => {
    user.value = null
    accessToken.value = ''
    refreshToken.value = ''
    
    // 清除本地存储
    localStorage.removeItem('auth_tokens')
  }

  const initializeAuth = () => {
    try {
      const storedTokens = localStorage.getItem('auth_tokens')
      if (storedTokens) {
        const tokens: AuthTokens = JSON.parse(storedTokens)
        
        // 检查 token 是否过期
        if (tokens.user.accessTokenExpiredAt > Date.now()) {
          signin(tokens)
        } else {
          signout()
        }
      }
    } catch (error) {
      console.error('初始化认证状态失败:', error)
      signout()
    }
  }

  return {
    // 状态
    user,
    accessToken,
    refreshToken,
    // 计算属性
    isAuthenticated,
    currentUser,
    // 动作
    signin,
    signout,
    initializeAuth,
  }
})
