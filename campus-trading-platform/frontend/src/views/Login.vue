<template>
  <div class="auth-page">
    <div class="auth-card">
      <h2>登录</h2>
      <p class="subtitle">校园二手交易平台</p>
      <form @submit.prevent="handleLogin">
        <div class="form-group">
          <label>用户名</label>
          <input v-model="form.username" type="text" placeholder="请输入用户名" required />
        </div>
        <div class="form-group">
          <label>密码</label>
          <input v-model="form.password" type="password" placeholder="请输入密码" required />
        </div>
        <p class="error-msg" v-if="error">{{ error }}</p>
        <button type="submit" class="submit-btn" :disabled="loading">
          {{ loading ? '登录中...' : '登录' }}
        </button>
      </form>
      <p class="switch-link">还没有账号？<router-link to="/register">立即注册</router-link></p>
      <div class="test-accounts">
        <p class="test-title">测试账号</p>
        <p>zhangsan / 123456</p>
        <p>lisi / 123456</p>
        <p>admin / 123456（管理员）</p>
      </div>
    </div>
  </div>
</template>

<script>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { login } from '../api'

export default {
  name: 'Login',
  emits: ['login-success'],
  setup(props, { emit }) {
    const router = useRouter()
    const form = reactive({ username: '', password: '' })
    const error = ref('')
    const loading = ref(false)

    const handleLogin = async () => {
      error.value = ''
      loading.value = true
      try {
        const res = await login(form)
        emit('login-success', res.data)
        router.push('/home')
      } catch (e) {
        error.value = e.message || '登录失败'
      } finally {
        loading.value = false
      }
    }

    return { form, error, loading, handleLogin }
  }
}
</script>

<style scoped>
.auth-page { display: flex; justify-content: center; align-items: center; min-height: 80vh; }
.auth-card { background: white; padding: 40px; border-radius: 16px; box-shadow: 0 4px 24px rgba(0,0,0,0.08); width: 400px; }
.auth-card h2 { text-align: center; margin-bottom: 4px; color: #333; }
.subtitle { text-align: center; color: #999; font-size: 14px; margin-bottom: 28px; }
.form-group { margin-bottom: 20px; }
.form-group label { display: block; margin-bottom: 6px; font-weight: 500; font-size: 14px; color: #555; }
.form-group input { width: 100%; padding: 10px 14px; border: 1px solid #ddd; border-radius: 8px; font-size: 15px; outline: none; transition: border 0.2s; }
.form-group input:focus { border-color: #667eea; }
.error-msg { color: #e74c3c; font-size: 13px; margin-bottom: 12px; }
.submit-btn { width: 100%; padding: 12px; background: linear-gradient(135deg, #667eea, #764ba2); color: white; border: none; border-radius: 8px; font-size: 16px; cursor: pointer; transition: opacity 0.2s; }
.submit-btn:hover { opacity: 0.9; }
.submit-btn:disabled { opacity: 0.6; cursor: not-allowed; }
.switch-link { text-align: center; margin-top: 16px; font-size: 14px; color: #999; }
.switch-link a { color: #667eea; }
.test-accounts { margin-top: 20px; padding: 14px; background: #f8f9fa; border-radius: 8px; font-size: 13px; color: #888; }
.test-title { font-weight: 500; color: #666; margin-bottom: 6px; }
.test-accounts p { line-height: 1.8; }
</style>
