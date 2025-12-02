import request from '@/utils/request'

// 查询专家信息录入列表
export function listExpertInfo(query) {
  return request({
    url: '/expertInfo/expertInfo/list',
    method: 'get',
    params: query
  })
}

// 查询专家信息录入详细
export function getExpertInfo(id) {
  return request({
    url: '/expertInfo/expertInfo/' + id,
    method: 'get'
  })
}

// 新增专家信息录入
export function addExpertInfo(data) {
  return request({
    url: '/expertInfo/expertInfo',
    method: 'post',
    data: data
  })
}

// 修改专家信息录入
export function updateExpertInfo(data) {
  return request({
    url: '/expertInfo/expertInfo/put',
    method: 'post',
    data: data
  })
}

// 刪除专家信息录入
export function delExpertInfo(id) {
  return request({
    url: '/expertInfo/expertInfo/' + id + '/delete',
    method: 'get'
  })
}

export function submitAudit(ids, status) {
  return request({
    url: `/expertInfo/expertInfo/submitAudit/${ids}/${status}`,
    method: 'get'
  })
}
