<template>
  <div class="home-page">
    <!-- 搜索区 -->
    <div class="search-bar">
      <input v-model="keyword" type="text" placeholder="搜索你想要的宝贝..." @keyup.enter="search" />
      <button @click="search">搜索</button>
    </div>

    <!-- 分类筛选 -->
    <div class="category-bar">
      <span
        :class="['category-item', { active: !selectedCategory }]"
        @click="selectedCategory = null; pageNum = 1; loadGoods()"
      >全部</span>
      <span
        v-for="cat in categories"
        :key="cat.id"
        :class="['category-item', { active: selectedCategory === cat.id }]"
        @click="selectedCategory = cat.id; pageNum = 1; loadGoods()"
      >{{ cat.name }}</span>
    </div>

    <!-- 商品列表 -->
    <div class="goods-grid" v-if="goodsList.length > 0">
      <div class="goods-card" v-for="goods in goodsList" :key="goods.id" @click="goDetail(goods.id)">
        <div class="goods-condition" :class="'cond-' + goods.condition">
          {{ conditionText(goods.condition) }}
        </div>
        <div class="goods-image">
          <span class="image-placeholder">{{ goods.title.charAt(0) }}</span>
        </div>
        <div class="goods-info">
          <h3 class="goods-title">{{ goods.title }}</h3>
          <p class="goods-desc">{{ goods.description ? goods.description.substring(0, 40) + '...' : '' }}</p>
          <div class="goods-bottom">
            <div class="goods-price">
              <span class="price">¥{{ goods.price }}</span>
              <span class="original" v-if="goods.originalPrice">¥{{ goods.originalPrice }}</span>
            </div>
            <span class="goods-views">👁 {{ goods.viewCount }}</span>
          </div>
          <span class="goods-campus">{{ goods.campus || '未知校区' }}</span>
        </div>
      </div>
    </div>
    <div class="empty" v-else>
      <p>暂无商品，快来发布第一个吧！</p>
    </div>

    <!-- 分页 -->
    <div class="pagination" v-if="total > pageSize">
      <button :disabled="pageNum <= 1" @click="pageNum--; loadGoods()">上一页</button>
      <span>{{ pageNum }} / {{ Math.ceil(total / pageSize) }}</span>
      <button :disabled="pageNum >= Math.ceil(total / pageSize)" @click="pageNum++; loadGoods()">下一页</button>
    </div>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getCategories, getGoodsList } from '../api'

export default {
  name: 'Home',
  setup() {
    const router = useRouter()
    const categories = ref([])
    const goodsList = ref([])
    const keyword = ref('')
    const selectedCategory = ref(null)
    const pageNum = ref(1)
    const pageSize = ref(8)
    const total = ref(0)

    const loadCategories = async () => {
      try {
        const res = await getCategories()
        categories.value = res.data
      } catch (e) { console.error(e) }
    }

    const loadGoods = async () => {
      try {
        const res = await getGoodsList({
          pageNum: pageNum.value,
          pageSize: pageSize.value,
          categoryId: selectedCategory.value,
          keyword: keyword.value
        })
        goodsList.value = res.data.records
        total.value = res.data.total
      } catch (e) { console.error(e) }
    }

    const search = () => {
      pageNum.value = 1
      loadGoods()
    }

    const goDetail = (id) => router.push(`/detail/${id}`)

    const conditionText = (v) => {
      const map = { 1: '全新', 2: '几乎全新', 3: '轻微使用', 4: '明显使用' }
      return map[v] || '未知'
    }

    onMounted(() => {
      loadCategories()
      loadGoods()
    })

    return { categories, goodsList, keyword, selectedCategory, pageNum, pageSize, total, search, goDetail, conditionText, loadGoods }
  }
}
</script>

<style scoped>
.search-bar { display: flex; gap: 10px; margin-bottom: 20px; }
.search-bar input { flex: 1; padding: 12px 16px; border: 2px solid #e0e0e0; border-radius: 10px; font-size: 15px; outline: none; transition: border 0.2s; }
.search-bar input:focus { border-color: #667eea; }
.search-bar button { padding: 12px 28px; background: linear-gradient(135deg, #667eea, #764ba2); color: white; border: none; border-radius: 10px; font-size: 15px; cursor: pointer; }
.category-bar { display: flex; gap: 8px; flex-wrap: wrap; margin-bottom: 24px; }
.category-item { padding: 6px 16px; background: white; border-radius: 20px; font-size: 13px; cursor: pointer; border: 1px solid #e0e0e0; transition: all 0.2s; }
.category-item:hover, .category-item.active { background: #667eea; color: white; border-color: #667eea; }
.goods-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(270px, 1fr)); gap: 16px; }
.goods-card { background: white; border-radius: 12px; overflow: hidden; cursor: pointer; position: relative; transition: transform 0.2s, box-shadow 0.2s; }
.goods-card:hover { transform: translateY(-3px); box-shadow: 0 8px 25px rgba(0,0,0,0.1); }
.goods-condition { position: absolute; top: 8px; left: 8px; padding: 3px 10px; border-radius: 4px; font-size: 11px; color: white; z-index: 1; }
.cond-1 { background: #27ae60; }
.cond-2 { background: #2980b9; }
.cond-3 { background: #f39c12; }
.cond-4 { background: #e74c3c; }
.goods-image { height: 160px; background: linear-gradient(135deg, #e8ecf1, #d5dce6); display: flex; align-items: center; justify-content: center; }
.image-placeholder { font-size: 48px; color: #bbb; font-weight: bold; }
.goods-info { padding: 14px; }
.goods-title { font-size: 15px; font-weight: 600; margin-bottom: 6px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
.goods-desc { font-size: 12px; color: #999; margin-bottom: 10px; line-height: 1.4; }
.goods-bottom { display: flex; justify-content: space-between; align-items: center; margin-bottom: 6px; }
.price { font-size: 20px; color: #e74c3c; font-weight: bold; }
.original { font-size: 12px; color: #bbb; text-decoration: line-through; margin-left: 6px; }
.goods-views { font-size: 12px; color: #999; }
.goods-campus { font-size: 11px; color: #667eea; background: #f0f0ff; padding: 2px 8px; border-radius: 4px; }
.empty { text-align: center; padding: 60px 0; color: #999; font-size: 16px; }
.pagination { display: flex; justify-content: center; align-items: center; gap: 16px; margin-top: 30px; }
.pagination button { padding: 8px 20px; background: white; border: 1px solid #ddd; border-radius: 6px; cursor: pointer; }
.pagination button:disabled { opacity: 0.5; cursor: not-allowed; }
</style>
