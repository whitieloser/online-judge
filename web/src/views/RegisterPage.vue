<script lang="ts" setup>
import { reactive } from 'vue';
import { UserOutlined, LockOutlined } from '@ant-design/icons-vue';
import type { Rule } from 'ant-design-vue/es/form';
import type { RegisterParams} from "@/api/Sign.ts";
import {message} from "ant-design-vue";
import {SinApi} from "@/api/SignApi.ts";
import {useRouter} from "vue-router";

const router = useRouter();
const formState = reactive<RegisterParams>({
  account: '',
  password: '',
  checkPassword: '',
});

const checkAccount = async (_rule: Rule, value: string) => {
  if (!value) {
    return Promise.reject('请输入账号');
  }
  if (value.length < 4 || value.length > 16) {
    return Promise.reject('账号长度4-16位');
  }
  if (!/^[a-zA-Z_]+$/.test(value)) {
    return Promise.reject('账号只能包含字母、下划线');
  }
  return Promise.resolve();
};
const checkPassword = async (_rule: Rule, value: string) => {
  if (!value) {
    return Promise.reject('请输入密码');
  }
  if (value.length < 8) {
    return Promise.reject('密码长度至少8位');
  }
  if (!/^[a-zA-Z0-9_]+$/.test(value)) {
    return Promise.reject('密码只能包含字母、数字和下划线');
  }
  return Promise.resolve();
};
const checkCheckPassword = async (_rule: Rule, value: string) => {
  if (!value) {
    return Promise.reject('请再次输入密码');
  }
  if (value != formState.password) {
    return Promise.reject('两次输入的密码不一致');
  }
  return Promise.resolve();
}
const rules: Record<string, Rule[]> = {
  account: [{ required: true, validator: checkAccount, trigger: 'change' }],
  password: [{ required: true, validator: checkPassword, trigger: 'change' }],
  checkPassword: [{ required: true, validator: checkCheckPassword, trigger: 'change' }],
};

const onFinish =async (values:RegisterParams) => {
  try {
    await SinApi.register(values);
    message.success("注册成功");
    // 跳转到首页
    await router.push('/login');
  }catch (error){
    message.error("注册失败，请重新输入")
  }
};

</script>

<template>
  <div class="mx-auto w-[1080px] flex justify-center">
    <a-card class="w-5/12 mt-20 shadow-2xl rounded-3xl">
      <div class="flex justify-center mb-6">
        <img src="/src/assets/imgs/logo.png" alt="信工图标" class="w-20 h-20 mr-2">
        <p class="text-xl justify-center pt-8">HZIEE OJ</p>
      </div>
      <h1 class="text-2xl mb-6 ml-2">注册新账号</h1>
      <a-form
        :model="formState"
        :rules="rules"
        @finish="onFinish"
      >
        <a-form-item
          name="account"
          class="flex justify-center"
        >
          <a-input class="w-96" v-model:value="formState.account" placeholder="请输入账号">
            <template #prefix>
              <UserOutlined style="color: rgba(0, 0, 0, 0.25)" />
            </template>
          </a-input>
        </a-form-item>

        <a-form-item
          name="password"
          class="flex justify-center"
        >
          <a-input-password class="w-96" v-model:value="formState.password"  placeholder="请输入密码">
            <template #prefix>
              <LockOutlined style="color: rgba(0, 0, 0, 0.25)" />
            </template>
          </a-input-password>
        </a-form-item>
        <a-form-item
          name="checkPassword"
          class="flex justify-center mb-8"
        >
          <a-input-password class="w-96" v-model:value="formState.checkPassword"  placeholder="请再次输入密码">
            <template #prefix>
              <LockOutlined style="color: rgba(0, 0, 0, 0.25)" />
            </template>
          </a-input-password>
        </a-form-item>
        <a-form-item class="flex justify-center">
          <a-button class="w-96" type="primary" html-type="submit">注册</a-button>
        </a-form-item>
      </a-form>
      <div class="ml-2 flex justify-between w-96 mb-6">
        <a class="text-sm text-[#1677ff]" href="#">忘记密码？</a>
        <a class="text-sm text-[#1677ff]" @click="router.push('/login')">前往登录？</a>
      </div>
      <div class="ml-2 flex justify-between w-96 tracking-widest">
        <span>注册或登录即代表您同意
          <a class="text-sm text-[#1677ff]" href="#">《用户协议》</a>
          <span>和</span>
          <a class="text-sm text-[#1677ff]" href="#">《隐私协议》</a>
        </span>
      </div>
    </a-card>
  </div>

</template>
<style scoped></style>

