
import type {UserVO} from "@/api/User.ts";
import httpClient from '@/api/client.ts'

export const UserApi ={
  getUser: async (params: number): Promise<UserVO> => {
    const {data} = await httpClient.get<UserVO>(`/user/login-info`,{params: {userId: params}})
    return data
  }
}
