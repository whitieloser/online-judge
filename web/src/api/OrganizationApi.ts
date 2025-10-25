
import type {PageResult} from "@/api/Common.ts";
import httpClient from "@/api/client.ts";
import type {OrganizationVO, SearchRequest} from "@/api/Organization.ts";

export const OrganizationApi = {
  search: async (param: SearchRequest): Promise<PageResult<OrganizationVO>> => {
    const {data} = await httpClient.post<PageResult<OrganizationVO>>(`/organization/search`, param)
    return data
  },
}
