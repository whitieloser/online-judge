
import { createApp } from 'vue'
import { createPinia } from 'pinia'
import piniaPluginPersistedState from 'pinia-plugin-persistedstate'

import App from './App.vue'
import Antd from 'ant-design-vue';
import router from './router'
import './assets/main.css';
import 'ant-design-vue/dist/reset.css';
import 'bytemd/dist/index.css';

const pinia = createPinia()
pinia.use(piniaPluginPersistedState)

const app = createApp(App)

app.use(pinia)
app.use(router)
app.use(Antd)
app.mount('#app')
