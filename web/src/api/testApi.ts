import httpClient from '@/api/client.ts'

export const TestApi = {
  getTest: async (): Promise<string> => {
    // 拦截器已经处理了响应，直接返回数据
    const result = await httpClient.get('/test/')
    return result
  }
};
