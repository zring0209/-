<template>
  <div class="my-orders-page">
    <h2>我的订单</h2>
    <div class="tabs">
      <span :class="{ active: activeTab === 'bought' }" @click="activeTab = 'bought'; loadData()">我买到的</span>
      <span :class="{ active: activeTab === 'sold' }" @click="activeTab = 'sold'; loadData()">我卖出的</span>
    </div>
    <div class="order-list" v-if="orderList.length > 0">
      <div class="order-item" v-for="order in orderList" :key="order.id">
        <div class="order-info">
          <span class="order-no">订单号：{{ order.orderNo }}</span>
          <span class="order-amount">¥{{ order.amount }}</span>
          <span :class="['order-status', 'status-' + order.status]">
            {{ statusText(order.status) }}
          </span>
        </div>
        <p class="order-time">{{ order.createTime }}</p>
      </div>
    </div>
    <div class="empty" v-else>
      <p>暂无订单记录</p>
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
import { getBoughtOrders, getSoldOrders } from '../api'

export default {
  name: 'MyOrders',
  setup() {
    const activeTab = ref('bought')
    const orderList = ref([])
    const pageNum = ref(1)
    const pageSize = ref(10)
    const total = ref(0)

    const loadData = async () => {
      const user = JSON.parse(localStorage.getItem('user'))
      if (!user) return
      try {
        const apiFn = activeTab.value === 'bought' ? getBoughtOrders : getSoldOrders
        const res = await apiFn({ userId: user.id, pageNum: pageNum.value, pageSize: pageSize.value })
        orderList.value = res.data.records
        total.value = res.data.total
      } catch (e) { console.error(e) }
    }

    const statusText = (s) => ({ 0: '已取消', 1: '待确认', 2: '已完成' }[s] || '未知')

    onMounted(loadData)

    return { activeTab, orderList, pageNum, pageSize, total, statusText, loadData }
  }
}
</script>

<style scoped>
.my-orders-page { max-width: 800px; margin: 0 auto; }
h2 { margin-bottom: 16px; }
.tabs { display: flex; gap: 0; margin-bottom: 20px; border-radius: 8px; overflow: hidden; border: 1px solid #ddd; }
.tabs span { flex: 1; text-align: center; padding: 10px; cursor: pointer; background: white; font-size: 14px; transition: all 0.2s; }
.tabs span.active { background: #667eea; color: white; }
.order-item { background: white; border-radius: 10px; padding: 16px 20px; margin-bottom: 10px; }
.order-info { display: flex; justify-content: space-between; align-items: center; margin-bottom: 8px; }
.order-no { font-size: 13px; color: #888; }
.order-amount { font-size: 18px; color: #e74c3c; font-weight: bold; }
.order-status { padding: 3px 10px; border-radius: 4px; font-size: 12px; }
.status-0 { background: #f5f5f5; color: #999; }
.status-1 { background: #fff3e0; color: #f39c12; }
.status-2 { background: #e8f5e9; color: #27ae60; }
.order-time { font-size: 12px; color: #bbb; }
.empty { text-align: center; padding: 60px; color: #999; }
.pagination { display: flex; justify-content: center; align-items: center; gap: 16px; margin-top: 20px; }
.pagination button { padding: 8px 20px; background: white; border: 1px solid #ddd; border-radius: 6px; cursor: pointer; }
.pagination button:disabled { opacity: 0.5; cursor: not-allowed; }
</style>
