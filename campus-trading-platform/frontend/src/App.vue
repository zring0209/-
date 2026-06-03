<template>
  <div id="app">
    <nav class="navbar">
      <div class="nav-left">
        <router-link to="/home" class="logo">🎓 校园二手交易</router-link>
      </div>
      <div class="nav-right">
        <template v-if="user">
          <router-link to="/publish" class="nav-btn publish-btn">发布商品</router-link>
          <router-link to="/my-goods" class="nav-btn">我的发布</router-link>
          <router-link to="/my-orders" class="nav-btn">我的订单</router-link>
          <span class="nav-user">{{ user.nickname || user.username }}</span>
          <button class="nav-btn logout-btn" @click="logout">退出</button>
        </template>
        <template v-else>
          <router-link to="/login" class="nav-btn">登录</router-link>
          <router-link to="/register" class="nav-btn">注册</router-link>
        </template>
      </div>
    </nav>
    <main class="main-content">
      <router-view @login-success="onLoginSuccess" />
    </main>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'

export default {
  name: 'App',
  setup() {
    const user = ref(null)
    const router = useRouter()

    onMounted(() => {
      const stored = localStorage.getItem('user')
      if (stored) {
        user.value = JSON.parse(stored)
      }
    })

    const onLoginSuccess = (u) => {
      user.value = u
      localStorage.setItem('user', JSON.stringify(u))
    }

    const logout = () => {
      localStorage.removeItem('user')
      user.value = null
      router.push('/login')
    }

    return { user, onLoginSuccess, logout }
  }
}
</script>

<style>
* { margin: 0; padding: 0; box-sizing: border-box; }
body { font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'PingFang SC', 'Microsoft YaHei', sans-serif; background: #f5f6fa; color: #333; }

.navbar {
  display: flex; justify-content: space-between; align-items: center;
  padding: 0 24px; height: 56px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white; position: sticky; top: 0; z-index: 100;
}
.logo { color: white; font-size: 20px; font-weight: bold; text-decoration: none; }
.nav-right { display: flex; align-items: center; gap: 12px; }
.nav-btn { color: rgba(255,255,255,0.9); text-decoration: none; padding: 6px 14px; border-radius: 6px; font-size: 14px; transition: all 0.2s; border: none; cursor: pointer; background: none; }
.nav-btn:hover { background: rgba(255,255,255,0.15); color: white; }
.publish-btn { background: rgba(255,255,255,0.2); color: white; font-weight: 500; }
.logout-btn { color: rgba(255,255,255,0.7); }
.nav-user { font-size: 14px; opacity: 0.9; }
.main-content { max-width: 1200px; margin: 0 auto; padding: 20px 16px; }
</style>
