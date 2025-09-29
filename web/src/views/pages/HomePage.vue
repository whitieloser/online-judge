<script setup lang="ts">


import {useUserInfoStore} from "@/stores/UserInfo.ts";

const userInfoStore = useUserInfoStore();

const data = userInfoStore.currentUser;
</script>

<template>
  主页
  <div>
    {{ data }}
  </div>
</template>

<style scoped>

</style>
