import request from '@/utils/request'

// 查询简牍影像列表
export function listBambooSlipsImage(query) {
  return request({
    url: '/bambooSlipsImage/bambooSlipsImage/list',
    method: 'get',
    params: query
  })
}

// 查询简牍影像详细
export function getBambooSlipsImage(id) {
  return request({
    url: '/bambooSlipsImage/bambooSlipsImage/' + id,
    method: 'get'
  })
}

// 新增简牍影像
export function addBambooSlipsImage(data) {
  return request({
    url: '/bambooSlipsImage/bambooSlipsImage',
    method: 'post',
    data: data
  })
}

// 修改简牍影像
export function updateBambooSlipsImage(data) {
  return request({
    url: '/bambooSlipsImage/bambooSlipsImage/put',
    method: 'post',
    data: data
  })
}

// 刪除简牍影像
export function delBambooSlipsImage(id) {
  return request({
    url: '/bambooSlipsImage/bambooSlipsImage/' + id + '/delete',
    method: 'get'
  })
}


export function bambooSlipsImageMark(imgId) {
  return request({
    url: '/characterPattern/characterPattern/bambooSlipsImageMark/' + imgId,
    method: 'get'
  })
}
