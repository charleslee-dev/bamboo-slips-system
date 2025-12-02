import request from '@/utils/request'

// 查询文字字形信息录入列表
export function listCharacterPattern(query) {
  return request({
    url: '/characterPattern/characterPattern/list',
    method: 'get',
    params: query
  })
}

// 查询文字字形信息录入详细
export function getCharacterPattern(id) {
  return request({
    url: '/characterPattern/characterPattern/' + id,
    method: 'get'
  })
}

// 新增文字字形信息录入
export function addCharacterPattern(data) {
  return request({
    url: '/characterPattern/characterPattern',
    method: 'post',
    data: data
  })
}

export function batchAddCharacterPattern(data) {
  return request({
    url: '/characterPattern/characterPattern/batchAdd',
    method: 'post',
    data: data
  })
}

// 修改文字字形信息录入
export function updateCharacterPattern(data) {
  return request({
    url: '/characterPattern/characterPattern/put',
    method: 'post',
    data: data
  })
}

// 刪除文字字形信息录入
export function delCharacterPattern(id) {
  return request({
    url: '/characterPattern/characterPattern/' + id + '/delete',
    method: 'get'
  })
}

// 提交文字字形信息
export function submitAudit(ids, status) {
  return request({
    url: `/characterPattern/characterPattern/submitAudit/${ids}/${status}`,
    method: 'get'
  })
}
