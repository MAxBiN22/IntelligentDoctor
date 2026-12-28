import request from '@/utils/request'

// 查询product列表
export function listProduct(query) {
  return request({
    url: '/wx/product/list',
    method: 'get',
    params: query
  })
}

// 查询product详细
export function getProduct(ProductID) {
  return request({
    url: '/wx/product/' + ProductID,
    method: 'get'
  })
}

// 新增product
export function addProduct(data) {
  return request({
    url: '/wx/product',
    method: 'post',
    data: data
  })
}

// 修改product
export function updateProduct(data) {
  return request({
    url: '/wx/product',
    method: 'put',
    data: data
  })
}

// 删除product
export function delProduct(ProductID) {
  return request({
    url: '/wx/product/' + ProductID,
    method: 'delete'
  })
}
