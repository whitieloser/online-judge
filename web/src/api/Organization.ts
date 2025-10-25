export interface SearchRequest{
  name: string | null;
  status: number | null;
}

export interface OrganizationVO{
  id: string;
  name: string;
  description: string;
  creatorId: string;
  currentMembers: number;
  createTime: string;
  updateTime: string;
}
