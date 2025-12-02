import request from '@/utils/request'

// 查询著录信息录入列表
export function listRecordInfo(query) {
  return request({
    url: '/recordInfo/recordInfo/list',
    method: 'get',
    params: query
  })
}

// 查询著录信息录入详细
export function getRecordInfo(id) {
  return request({
    url: '/recordInfo/recordInfo/' + id,
    method: 'get'
  })
}

// 新增著录信息录入
export function addRecordInfo(data) {
  return request({
    url: '/recordInfo/recordInfo',
    method: 'post',
    data: data
  })
}

// 修改著录信息录入
export function updateRecordInfo(data) {
  return request({
    url: '/recordInfo/recordInfo/put',
    method: 'post',
    data: data
  })
}

// 刪除著录信息录入
export function delRecordInfo(id) {
  return request({
    url: '/recordInfo/recordInfo/' + id + '/delete',
    method: 'get'
  })
}
