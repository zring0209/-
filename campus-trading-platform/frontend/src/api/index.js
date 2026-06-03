import request from './request'

// ========== 用户接口 ==========
export const login = (data) => request.post('/user/login', data)
export const register = (data) => request.post('/user/register', data)
export const getUserInfo = (id) => request.get(`/user/info/${id}`)

// ========== 分类接口 ==========
export const getCategories = () => request.get('/category/list')

// ========== 商品接口 ==========
export const getGoodsList = (params) => request.get('/goods/list', { params })
export const getGoodsDetail = (id) => request.get(`/goods/detail/${id}`)
export const publishGoods = (data) => request.post('/goods/publish', data)
export const updateGoods = (data) => request.put('/goods/update', data)
export const offlineGoods = (id) => request.put(`/goods/offline/${id}`)
export const getMyGoods = (params) => request.get('/goods/my', { params })

// ========== 订单接口 ==========
export const createOrder = (goodsId, buyerId) => request.post('/order/create', null, { params: { goodsId, buyerId } })
export const getBoughtOrders = (params) => request.get('/order/bought', { params })
export const getSoldOrders = (params) => request.get('/order/sold', { params })
