<script setup lang="ts">
import {computed, h, ref} from 'vue';
import { HomeOutlined,BarsOutlined, ProjectOutlined, DatabaseOutlined, AppstoreOutlined } from '@ant-design/icons-vue';
import type { MenuProps } from 'ant-design-vue';
import { useRouter } from 'vue-router';
import {useLayoutsStore} from "@/stores/LayoutsState.ts";
import {storeToRefs} from "pinia";
import {useUserInfoStore} from "@/stores/UserInfo.ts";
const router = useRouter();
const current = ref<string[]>(['home']);
const layoutStore = useLayoutsStore();
const { state } = storeToRefs(layoutStore);
const userStore = useUserInfoStore();

const userInfo = computed(() => userStore.currentUser);

const items = ref<MenuProps['items']>([
  {
    key: 'home',
    icon: () => h(HomeOutlined),
    label: '首页',
    title: '首页',
  },
  {
    key: 'questionBank',
    icon: () => h(ProjectOutlined),
    label: '题库',
    title: '题库',
  },
  {
    key: 'assessment',
    icon: () => h(DatabaseOutlined),
    label: '测评',
    title: '测评',
  },
  {
    key: 'rank',
    icon: () => h(BarsOutlined),
    label: '排行榜',
    title: '排行榜',
  },
  {
    key: 'adminCenter',
    icon: () => h(AppstoreOutlined),
    label: '管理中心',
    title: '管理中心',
  },
]);

const handleClick: MenuProps['onClick'] = menuInfo => {
  const routeName = menuInfo.key as string;
  if (routeName && router.hasRoute(routeName)) {
    router.push({ name: routeName });
    if(routeName === 'adminCenter'){
        state.value ='admin'
    }
  } else {
    console.warn('未找到对应路由:', menuInfo.key);
  }
};

const loginOrRegister = (type: string) =>{
  router.push({ name: type });
}

const logout = () =>{
  userStore.clearUser();
  router.push('/login');
}
</script>
<template>
  <div class="mx-auto w-[1080px] flex">
      <a-col :span="4" class=" flex items-center">
        <img src="/src/assets/imgs/logo.png" alt="网站图标" class="w-14 h-14 mr-2">
        <h1 class="h-14 text-base  pt-6">HZIEE OJ</h1>
      </a-col>
      <a-col :span="16" class="bg-orange-200">
        <a-menu v-model:selectedKeys="current" mode="horizontal" :items="items" @click="handleClick"/>
      </a-col>
      <a-col v-if="!userInfo" :span="4" >
        <a @click="loginOrRegister('login')">登录</a> ｜ <a @click="loginOrRegister('register')">注册</a>
      </a-col>
      <a-col v-else :span="4">
        <a @click="logout">退出登录</a>
      </a-col>
  </div>
</template>

<style scoped>

</style>
