<template>
  <div class="publish-page">
    <div class="publish-card">
      <h2>发布商品</h2>
      <form @submit.prevent="handlePublish">
        <div class="form-group">
          <label>商品标题 <span class="required">*</span></label>
          <input v-model="form.title" type="text" placeholder="请输入商品标题" required maxlength="100" />
        </div>
        <div class="form-row">
          <div class="form-group">
            <label>售价 <span class="required">*</span></label>
            <input v-model="form.price" type="number" step="0.01" placeholder="¥" required />
          </div>
          <div class="form-group">
            <label>原价</label>
            <input v-model="form.originalPrice" type="number" step="0.01" placeholder="¥" />
          </div>
        </div>
        <div class="form-row">
          <div class="form-group">
            <label>分类 <span class="required">*</span></label>
            <select v-model="form.categoryId" required>
              <option value="">请选择分类</option>
              <option v-for="cat in categories" :key="cat.id" :value="cat.id">{{ cat.name }}</option>
            </select>
          </div>
          <div class="form-group">
            <label>成色</label>
            <select v-model="form.condition">
              <option :value="1">全新</option>
              <option :value="2">几乎全新</option>
              <option :value="3">轻微使用</option>
              <option :value="4">明显使用</option>
            </select>
          </div>
        </div>
        <div class="form-group">
          <label>校区</label>
          <input v-model="form.campus" type="text" placeholder="如：东校区" />
        </div>
        <div class="form-group">
          <label>商品描述</label>
          <textarea v-model="form.description" rows="5" placeholder="请详细描述商品情况..."></textarea>
        </div>
        <p class="error-msg" v-if="error">{{ error }}</p>
        <button type="submit" class="submit-btn" :disabled="submitting">
          {{ submitting ? '发布中...' : '立即发布' }}
        </button>
      </form>
    </div>
  </div>
</template>

<script>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getCategories, publishGoods } from '../api'

export default {
  name: 'Publish',
  setup() {
    const router = useRouter()
    const categories = ref([])
    const error = ref('')
    const submitting = ref(false)

    const form = reactive({
      title: '',
      price: '',
      originalPrice: '',
      categoryId: '',
      condition: 2,
      campus: '',
      description: ''
    })

    const loadCategories = async () => {
      try {
        const res = await getCategories()
        categories.value = res.data
      } catch (e) { console.error(e) }
    }

    const handlePublish = async () => {
      error.value = ''
      const user = JSON.parse(localStorage.getItem('user'))
      if (!user) {
        error.value = '请先登录'
        return
      }
      submitting.value = true
      try {
        await publishGoods({
          ...form,
          userId: user.id,
          price: parseFloat(form.price),
          originalPrice: form.originalPrice ? parseFloat(form.originalPrice) : null,
          categoryId: form.categoryId ? parseInt(form.categoryId) : null
        })
        router.push('/home')
      } catch (e) {
        error.value = e.message || '发布失败'
      } finally {
        submitting.value = false
      }
    }

    onMounted(loadCategories)

    return { categories, form, error, submitting, handlePublish }
  }
}
</script>

<style scoped>
.publish-page { max-width: 680px; margin: 0 auto; }
.publish-card { background: white; border-radius: 16px; padding: 36px; }
.publish-card h2 { margin-bottom: 28px; }
.form-group { margin-bottom: 18px; flex: 1; }
.form-row { display: flex; gap: 16px; }
.form-group label { display: block; margin-bottom: 6px; font-weight: 500; font-size: 14px; color: #555; }
.required { color: #e74c3c; }
.form-group input, .form-group select, .form-group textarea {
  width: 100%; padding: 10px 14px; border: 1px solid #ddd; border-radius: 8px;
  font-size: 14px; outline: none; font-family: inherit;
}
.form-group input:focus, .form-group select:focus, .form-group textarea:focus { border-color: #667eea; }
.form-group textarea { resize: vertical; }
.error-msg { color: #e74c3c; font-size: 13px; margin-bottom: 12px; }
.submit-btn { width: 100%; padding: 14px; background: linear-gradient(135deg, #667eea, #764ba2); color: white; border: none; border-radius: 8px; font-size: 16px; cursor: pointer; }
.submit-btn:disabled { opacity: 0.6; cursor: not-allowed; }
</style>
