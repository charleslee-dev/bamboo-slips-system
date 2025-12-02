import request from '@/utils/request'

// 查询简牍信息录入列表
export function listBambooSlips(query) {
  return request({
    url: '/bambooSlips/bambooSlips/list',
    method: 'get',
    params: query
  })
}

// 查询简牍信息录入详细
export function getBambooSlips(id) {
  return request({
    url: '/bambooSlips/bambooSlips/' + id,
    method: 'get'
  })
}

// 新增简牍信息录入
export function addBambooSlips(data) {
  return request({
    url: '/bambooSlips/bambooSlips',
    method: 'post',
    data: data
  })
}

// 修改简牍信息录入
export function updateBambooSlips(data) {
  return request({
    url: '/bambooSlips/bambooSlips/put',
    method: 'post',
    data: data
  })
}

// 提交简牍信息
export function submitAuditBambooSlips(ids, status) {
  return request({
    url: `/bambooSlips/bambooSlips/submitAudit/${ids}/${status}`,
    method: 'get'
  })
}

// 刪除简牍信息录入
export function delBambooSlips(id) {
  return request({
    url: '/bambooSlips/bambooSlips/' + id + '/delete',
    method: 'get'
  })
}

export function cropImage(data) {
  return request({
    url: '/common/cropImage',
    method: 'post',
    data: data
  })
}
