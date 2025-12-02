import request from '@/utils/request'

// 查询文献资源列表
export function listLiteratureResource(query) {
  return request({
    url: '/literatureResource/literatureResource/list',
    method: 'get',
    params: query
  })
}

// 查询文献资源详细
export function getLiteratureResource(id) {
  return request({
    url: '/literatureResource/literatureResource/' + id,
    method: 'get'
  })
}

// 新增文献资源
export function addLiteratureResource(data) {
  return request({
    url: '/literatureResource/literatureResource',
    method: 'post',
    data: data
  })
}

// 修改文献资源
export function updateLiteratureResource(data) {
  return request({
    url: '/literatureResource/literatureResource/put',
    method: 'post',
    data: data
  })
}

// 刪除文献资源
export function delLiteratureResource(id) {
  return request({
    url: '/literatureResource/literatureResource/' + id + '/delete',
    method: 'get'
  })
}

export function submitAudit(ids, status) {
  return request({
    url: `/literatureResource/literatureResource/submitAudit/${ids}/${status}`,
    method: 'get'
  })
}
