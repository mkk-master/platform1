import { createRouter, createWebHistory } from 'vue-router'
import LoginView from '../views/login/LoginView.vue'
import StudentDashboard from '../views/student/dashboard/StudentDashboard.vue'
import { getToken } from '../utils/token'

const routes = [
  { path: '/', redirect: '/student/dashboard' },
  { path: '/login', component: LoginView },
  { path: '/student/dashboard', component: StudentDashboard, meta: { requiresAuth: true } }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to) => {
  if (!to.meta.requiresAuth) {
    return true
  }
  if (!getToken()) {
    return '/login'
  }
  return true
})

export default router
