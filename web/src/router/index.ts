import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: () => import('../views/pages/HomePage.vue'),
    },
    {
      path: '/login',
      name: 'login',
      component: () => import('../views/LoginPage.vue'),
    },
    {
      path: '/register',
      name: 'register',
      component: () => import('../views/RegisterPage.vue'),
    },
    {
      path: '/questionBank',
      name: 'questionBank',
      component: () => import('../views/pages/QuestionBankPage.vue'),
    },
    {
      path: '/assessment',
      name: 'assessment',
      component: () => import('../views/pages/AssessmentPage.vue'),
    },
    {
      path: '/rank',
      name: 'rank',
      component: () => import('../views/pages/RankPage.vue'),
    },
    {
      path: '/personal',
      name: 'personalCenter',
      component: () => import('../views/pages/user/CenterPage.vue'),
    },
    {
      path: '/user/edit/:userId?',
      name: 'userEdit',
      component: () => import('../views/pages/user/EditPage.vue'),
    },
    {
      path: '/admin/center',
      name: 'adminCenter',
      component: () => import('../views/admin/CenterPage.vue'),
    },
    {
      path: '/admin/user',
      name: 'UserManage',
      component: () => import('../views/admin/UsersPage.vue'),
    },
  ],
})
export default router
