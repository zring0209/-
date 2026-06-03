<template>
  <div class="detail-page" v-if="goods">
    <div class="detail-main">
      <div class="detail-image">
        <span class="image-placeholder">{{ goods.title.charAt(0) }}</span>
      </div>
      <div class="detail-info">
        <h1 class="detail-title">{{ goods.title }}</h1>
        <div class="detail-price">
          <span class="price">¥{{ goods.price }}</span>
          <span class="original" v-if="goods.originalPrice">原价 ¥{{ goods.originalPrice }}</span>
        </div>
        <div class="detail-meta">
          <span class="tag cond-tag">{{ conditionText(goods.condition) }}</span>
          <span class="tag">{{ goods.campus || '未知校区' }}</span>
          <span>👁 {{ goods.viewCount }} 次浏览</span>
        </div>
        <div class="detail-desc">
          <h3>商品描述</h3>
          <p>{{ goods.description || '暂无描述' }}</p>
        </div>
        <div class="detail-actions">
          <button
            v-if="!isOwner && goods.status === 1"
            class="buy-btn"
            @click="handleBuy"
            :disabled="buying"
          >{{ buying ? '购买中...' : '立即购买' }}</button>
          <span class="sold-tag" v-if="goods.status === 2">已售出</span>
          <span class="offline-tag" v-if="goods.status === 0">已下架</span>
        </div>
        <p class="buy-error" v-if="buyError">{{ buyError }}</p>
      </div>
    </div>

    <!-- 卖家信息 -->
    <div class="seller-card">
      <h3>卖家信息</h3>
      <p>昵称：{{ seller.nickname || seller.username || '未知' }}</p>
      <p v-if="seller.phone">联系方式：{{ seller.phone }}</p>
    </div>
  </div>
  <div class="loading" v-else>加载中...</div>
</template>

<script>
import { ref, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getGoodsDetail, createOrder, getUserInfo } from '../api'

export default {
  name: 'Detail',
  setup() {
    const route = useRoute()
    const router = useRouter()
    const goods = ref(null)
    const seller = ref({})
    const buying = ref(false)
    const buyError = ref('')

    const currentUser = computed(() => {
      const u = localStorage.getItem('user')
      return u ? JSON.parse(u) : null
    })

    const isOwner = computed(() => {
      return currentUser.value && goods.value && currentUser.value.id === goods.value.userId
    })

    const loadDetail = async () => {
      try {
        const res = await getGoodsDetail(route.params.id)
        goods.value = res.data
        if (res.data.userId) {
          const u = await getUserInfo(res.data.userId)
          seller.value = u.data || {}
        }
      } catch (e) { console.error(e) }
    }

    const handleBuy = async () => {
      buyError.value = ''
      buying.value = true
      try {
        await createOrder(goods.value.id, currentUser.value.id)
        alert('购买成功！')
        router.push('/my-orders')
      } catch (e) {
        buyError.value = e.message || '购买失败'
      } finally {
        buying.value = false
      }
    }

    const conditionText = (v) => {
      const map = { 1: '全新', 2: '几乎全新', 3: '轻微使用', 4: '明显使用' }
      return map[v] || '未知'
    }

    onMounted(loadDetail)

    return { goods, seller, buying, buyError, isOwner, handleBuy, conditionText }
  }
}
</script>

<style scoped>
.detail-page { max-width: 900px; margin: 0 auto; }
.detail-main { display: flex; gap: 30px; background: white; border-radius: 16px; padding: 30px; margin-bottom: 20px; }
.detail-image { width: 360px; height: 280px; background: linear-gradient(135deg, #e8ecf1, #d5dce6); border-radius: 12px; display: flex; align-items: center; justify-content: center; flex-shrink: 0; }
.image-placeholder { font-size: 72px; color: #bbb; font-weight: bold; }
.detail-info { flex: 1; }
.detail-title { font-size: 22px; margin-bottom: 16px; }
.detail-price { margin-bottom: 16px; }
.detail-price .price { font-size: 28px; color: #e74c3c; font-weight: bold; }
.detail-price .original { font-size: 14px; color: #bbb; text-decoration: line-through; margin-left: 10px; }
.detail-meta { display: flex; gap: 10px; align-items: center; margin-bottom: 20px; font-size: 13px; color: #888; }
.tag { padding: 4px 12px; background: #f0f0ff; border-radius: 6px; color: #667eea; }
.cond-tag { background: #e8f5e9; color: #27ae60; }
.detail-desc { margin-bottom: 24px; }
.detail-desc h3 { margin-bottom: 8px; font-size: 15px; }
.detail-desc p { font-size: 14px; color: #666; line-height: 1.8; }
.buy-btn { padding: 12px 40px; background: linear-gradient(135deg, #e74c3c, #c0392b); color: white; border: none; border-radius: 8px; font-size: 16px; cursor: pointer; }
.buy-btn:disabled { opacity: 0.6; }
.sold-tag, .offline-tag { padding: 10px 24px; background: #f0f0f0; border-radius: 8px; color: #999; font-size: 15px; }
.buy-error { color: #e74c3c; margin-top: 10px; font-size: 13px; }
.seller-card { background: white; border-radius: 16px; padding: 24px; }
.seller-card h3 { margin-bottom: 12px; }
.seller-card p { font-size: 14px; color: #666; line-height: 2; }
.loading { text-align: center; padding: 60px; color: #999; }
</style>
