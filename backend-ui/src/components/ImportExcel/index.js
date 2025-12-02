import request from '@/utils/request'

export function importBatchFile(url, file) {
  return request({
    url: `${url}?file=${file}`,
    method: 'get'
  })
}

export function insertBatchData(url, data) {
  return request({
    url: `${url}`,
    method: 'post',
    data: data
  })
}
