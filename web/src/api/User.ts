export interface UserVO{
  id: string;
  account: string;
  role: string;
  gender: number;
  name: string;
  profile: string | null;
  email: string | null;
  solved: number ;
  submit: number;
  createTime: string;
  updateTime: string;
}

export interface UpdateUserLoginParams{
  userId: string;
  gender: number;
  name: string;
  profile: string | null;
  email: string | null;
}

export interface SearchParams{
  id: string | null;
  account: string | null;
  gender: number | null;
}

export interface AdminUpdateParams{
  userId: string;
  name: string;
  gender: number;
  profile: string | null;
  email: string | null;
  role: string;
}
