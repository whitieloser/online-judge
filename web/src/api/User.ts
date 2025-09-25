export interface UserVO{
  id: number;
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
