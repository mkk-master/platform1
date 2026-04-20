import { defineStore } from 'pinia'
import { loginApi, logoutApi } from '../api/auth'
import { clearToken, getToken, setToken } from '../utils/token'

export const useAuthStore = defineStore('auth', {
  state: () => ({
    token: getToken(),
    username: '',
    role: ''
  }),
  getters: {
    isLoggedIn: (state) => Boolean(state.token)
  },
  actions: {
    async login(form) {
      const { data } = await loginApi(form)
      if (data.code !== 0) {
        throw new Error(data.message || 'login failed')
      }
      this.token = data.data.token
      this.username = data.data.username
      this.role = data.data.role
      setToken(this.token)
    },
    async logout() {
      try {
        await logoutApi()
      } finally {
        this.token = ''
        this.username = ''
        this.role = ''
        clearToken()
      }
    }
  }
})
