import request from '@/utils/request'

export function totalNum() {
  return request({
    url: '/index/totalNum',
    method: 'get'
  })
}

export function bambooSlipsCount() {
  return request({
    url: '/index/bambooSlipsCount',
    method: 'get'
  })
}

export function searchCount() {
  return request({
    url: '/index/searchCount',
    method: 'get'
  })
}
