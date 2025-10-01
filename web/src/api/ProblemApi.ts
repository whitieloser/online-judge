import httpClient from "@/api/client.ts";
import type {PageResult} from "@/api/Common.ts";
import type {ProblemVO, SearchParams} from "@/api/Problem.ts";

export const ProblemApi ={
  search: async (param:SearchParams) : Promise<PageResult<ProblemVO>> => {
    const {data} = await httpClient.post<PageResult<ProblemVO>>(`/problem/search`, param)
    return data
  },

}
