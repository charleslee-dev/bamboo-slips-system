import request from '@/utils/request'

// 查询網站用戶列表
export function listEndUser(query) {
  return request({
    url: '/end/user/list',
    method: 'get',
    params: query
  })
}

// 查询網站用戶详细
export function getEndUser(id) {
  return request({
    url: '/end/user/' + id,
    method: 'get'
  })
}

// 新增網站用戶
export function addEndUser(data) {
  return request({
    url: '/end/user',
    method: 'post',
    data: data
  })
}

// 修改網站用戶
export function updateEndUser(data) {
  return request({
    url: '/end/user/put',
    method: 'post',
    data: data
  })
}

export function updateStatus(data) {
  return request({
    url: `/end/user/updateStatus`,
    method: 'post',
    data: data
  })
}

// 刪除網站用戶
export function delEndUser(id) {
  return request({
    url: `/end/user/delete/${id}`,
    method: 'get'
  })
}

export function resetUserPwd(userId, pwd) {
  return request({
    url: `/end/user/resetPwd/${userId}?password=${pwd}`,
    method: 'get'
  })
}
