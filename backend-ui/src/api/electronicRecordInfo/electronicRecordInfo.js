import request from '@/utils/request'

// 查询电子著作信息录入列表
export function listElectronicRecordInfo(query) {
  return request({
    url: '/electronicRecordInfo/electronicRecordInfo/list',
    method: 'get',
    params: query
  })
}

// 查询电子著作信息录入详细
export function getElectronicRecordInfo(id) {
  return request({
    url: '/electronicRecordInfo/electronicRecordInfo/' + id,
    method: 'get'
  })
}

// 新增电子著作信息录入
export function addElectronicRecordInfo(data) {
  return request({
    url: '/electronicRecordInfo/electronicRecordInfo',
    method: 'post',
    data: data
  })
}

// 修改电子著作信息录入
export function updateElectronicRecordInfo(data) {
  return request({
    url: '/electronicRecordInfo/electronicRecordInfo/put',
    method: 'post',
    data: data
  })
}

// 刪除电子著作信息录入
export function delElectronicRecordInfo(id) {
  return request({
    url: '/electronicRecordInfo/electronicRecordInfo/' + id +'/delete',
    method: 'get'
  })
}

export function submitAudit(ids, status) {
  return request({
    url: `/electronicRecordInfo/electronicRecordInfo/submitAudit/${ids}/${status}`,
    method: 'get'
  })
}
