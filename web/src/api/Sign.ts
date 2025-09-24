export interface  LoginParams{
  account: string;
  password: string;
}

export interface RegisterParams{
  account: string;
  password: string;
  checkPassword: string;
}

export interface Id{
  id: string;
}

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
