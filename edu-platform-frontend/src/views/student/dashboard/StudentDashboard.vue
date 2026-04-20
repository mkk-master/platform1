<template>
  <div class="page">
    <el-card>
      <h2>学生工作台</h2>
      <p>当前用户：{{ authStore.username || '未获取' }}</p>
      <p>角色：{{ authStore.role || 'STUDENT' }}</p>
      <el-button type="danger" @click="handleLogout">退出登录</el-button>
    </el-card>
  </div>
</template>

<script setup>
import { ElMessage } from 'element-plus'
import { useRouter } from 'vue-router'
import { useAuthStore } from '../../../store/auth'

const router = useRouter()
const authStore = useAuthStore()

async function handleLogout() {
  await authStore.logout()
  ElMessage.success('已退出登录')
  router.push('/login')
}
</script>

<style scoped>
.page {
  min-height: 100vh;
  padding: 24px;
  background: #f2f5fa;
}
</style>
