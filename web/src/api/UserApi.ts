
import type {UpdateUserLoginParams, UserVO} from "@/api/User.ts";
import httpClient from '@/api/client.ts'

export const UserApi ={
  getUser: async (params: string): Promise<UserVO | null> => {
      const {data} = await httpClient.get<UserVO>(`/user/login-info`,{params: {userId: params}})
      return data
  },
  updateLoginUser: async (params: UpdateUserLoginParams): Promise<boolean> => {
    const {data} = await httpClient.post(`/user/update-login`, params)
    return data
  },
}
