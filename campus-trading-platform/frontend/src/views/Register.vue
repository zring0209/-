<template>
  <div class="auth-page">
    <div class="auth-card">
      <h2>注册</h2>
      <p class="subtitle">加入校园二手交易平台</p>
      <form @submit.prevent="handleRegister">
        <div class="form-group">
          <label>用户名</label>
          <input v-model="form.username" type="text" placeholder="请输入用户名" required />
        </div>
        <div class="form-group">
          <label>密码</label>
          <input v-model="form.password" type="password" placeholder="请输入密码" required />
        </div>
        <div class="form-group">
          <label>昵称</label>
          <input v-model="form.nickname" type="text" placeholder="请输入昵称" />
        </div>
        <div class="form-group">
          <label>手机号</label>
          <input v-model="form.phone" type="text" placeholder="请输入手机号" />
        </div>
        <p class="error-msg" v-if="error">{{ error }}</p>
        <button type="submit" class="submit-btn" :disabled="loading">
          {{ loading ? '注册中...' : '注册' }}
        </button>
      </form>
      <p class="switch-link">已有账号？<router-link to="/login">立即登录</router-link></p>
    </div>
  </div>
</template>

<script>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { register } from '../api'

export default {
  name: 'Register',
  setup() {
    const router = useRouter()
    const form = reactive({ username: '', password: '', nickname: '', phone: '' })
    const error = ref('')
    const loading = ref(false)

    const handleRegister = async () => {
      error.value = ''
      loading.value = true
      try {
        await register(form)
        router.push('/login')
      } catch (e) {
        error.value = e.message || '注册失败'
      } finally {
        loading.value = false
      }
    }

    return { form, error, loading, handleRegister }
  }
}
</script>

<style scoped>
.auth-page { display: flex; justify-content: center; align-items: center; min-height: 80vh; }
.auth-card { background: white; padding: 40px; border-radius: 16px; box-shadow: 0 4px 24px rgba(0,0,0,0.08); width: 400px; }
.auth-card h2 { text-align: center; margin-bottom: 4px; }
.subtitle { text-align: center; color: #999; font-size: 14px; margin-bottom: 28px; }
.form-group { margin-bottom: 16px; }
.form-group label { display: block; margin-bottom: 6px; font-weight: 500; font-size: 14px; color: #555; }
.form-group input { width: 100%; padding: 10px 14px; border: 1px solid #ddd; border-radius: 8px; font-size: 15px; outline: none; }
.form-group input:focus { border-color: #667eea; }
.error-msg { color: #e74c3c; font-size: 13px; margin-bottom: 12px; }
.submit-btn { width: 100%; padding: 12px; background: linear-gradient(135deg, #667eea, #764ba2); color: white; border: none; border-radius: 8px; font-size: 16px; cursor: pointer; }
.submit-btn:hover { opacity: 0.9; }
.submit-btn:disabled { opacity: 0.6; cursor: not-allowed; }
.switch-link { text-align: center; margin-top: 16px; font-size: 14px; color: #999; }
.switch-link a { color: #667eea; }
</style>
