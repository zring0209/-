<template>
  <div class="my-goods-page">
    <h2>我发布的商品</h2>
    <div class="goods-list" v-if="goodsList.length > 0">
      <div class="goods-item" v-for="goods in goodsList" :key="goods.id">
        <div class="goods-info">
          <h3 @click="$router.push(`/detail/${goods.id}`)">{{ goods.title }}</h3>
          <p>¥{{ goods.price }} | {{ statusText(goods.status) }}</p>
        </div>
        <div class="goods-actions">
          <button
            v-if="goods.status === 1"
            class="offline-btn"
            @click="handleOffline(goods.id)"
          >下架</button>
          <span v-else-if="goods.status === 2" class="tag sold">已售出</span>
          <span v-else class="tag offline">已下架</span>
        </div>
      </div>
    </div>
    <div class="empty" v-else>
      <p>还没有发布任何商品</p>
      <router-link to="/publish">去发布</router-link>
    </div>
    <div class="pagination" v-if="total > pageSize">
      <button :disabled="pageNum <= 1" @click="pageNum--; loadData()">上一页</button>
      <span>{{ pageNum }} / {{ Math.ceil(total / pageSize) }}</span>
      <button :disabled="pageNum >= Math.ceil(total / pageSize)" @click="pageNum++; loadData()">下一页</button>
    </div>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { getMyGoods, offlineGoods } from '../api'

export default {
  name: 'MyGoods',
  setup() {
    const goodsList = ref([])
    const pageNum = ref(1)
    const pageSize = ref(10)
    const total = ref(0)

    const loadData = async () => {
      const user = JSON.parse(localStorage.getItem('user'))
      if (!user) return
      try {
        const res = await getMyGoods({ userId: user.id, pageNum: pageNum.value, pageSize: pageSize.value })
        goodsList.value = res.data.records
        total.value = res.data.total
      } catch (e) { console.error(e) }
    }

    const handleOffline = async (id) => {
      if (!confirm('确定下架该商品？')) return
      try {
        await offlineGoods(id)
        loadData()
      } catch (e) { alert('操作失败') }
    }

    const statusText = (s) => ({ 0: '已下架', 1: '在售', 2: '已售出' }[s] || '未知')

    onMounted(loadData)

    return { goodsList, pageNum, pageSize, total, handleOffline, statusText }
  }
}
</script>

<style scoped>
.my-goods-page { max-width: 800px; margin: 0 auto; }
h2 { margin-bottom: 20px; }
.goods-item { display: flex; justify-content: space-between; align-items: center; padding: 16px 20px; background: white; border-radius: 10px; margin-bottom: 10px; }
.goods-info h3 { font-size: 15px; cursor: pointer; color: #333; margin-bottom: 4px; }
.goods-info h3:hover { color: #667eea; }
.goods-info p { font-size: 13px; color: #999; }
.offline-btn { padding: 6px 16px; background: #fff3f3; color: #e74c3c; border: 1px solid #ffd5d5; border-radius: 6px; cursor: pointer; font-size: 13px; }
.tag { padding: 4px 12px; border-radius: 6px; font-size: 12px; }
.tag.sold { background: #e8f5e9; color: #27ae60; }
.tag.offline { background: #f5f5f5; color: #999; }
.empty { text-align: center; padding: 60px; color: #999; }
.empty a { color: #667eea; }
.pagination { display: flex; justify-content: center; align-items: center; gap: 16px; margin-top: 20px; }
.pagination button { padding: 8px 20px; background: white; border: 1px solid #ddd; border-radius: 6px; cursor: pointer; }
.pagination button:disabled { opacity: 0.5; cursor: not-allowed; }
</style>
