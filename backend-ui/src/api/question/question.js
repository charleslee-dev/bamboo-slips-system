import request from '@/utils/request'

// 查询question列表
export function listQuestion(query) {
  return request({
    url: '/question/question/list',
    method: 'get',
    params: query
  })
}

// 查询question详细
export function getQuestion(id) {
  return request({
    url: '/question/question/' + id,
    method: 'get'
  })
}

// 新增question
export function addQuestion(data) {
  return request({
    url: '/question/question',
    method: 'post',
    data: data
  })
}

// 修改question
export function updateQuestion(data) {
  return request({
    url: '/question/question/put',
    method: 'post',
    data: data
  })
}

// 刪除question
export function delQuestion(id) {
  return request({
    url: '/question/question/' + id + '/delete',
    method: 'get'
  })
}
