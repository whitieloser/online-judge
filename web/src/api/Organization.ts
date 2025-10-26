export interface SearchRequest{
  name: string | null;
  status: number | null;
}

export interface CreateRequest{
  name: string;
  description: string;
  creatorId: string;
}

export interface UpdateRequest{
  id: string;
  name: string;
  description: string;
}

export interface JoinRequest{
  userId: string;
  organizationId: string;
}

export interface LeaveRequest{
  id: string;
  organizationId: string;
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
