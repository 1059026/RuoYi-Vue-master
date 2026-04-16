import request from '@/utils/request'

// 查询今日警情记录列表
export function listToday(query) {
  return request({
    url: '/system/today/list',
    method: 'get',
    params: query
  })
}

// 查询今日警情记录详细
export function getToday(id) {
  return request({
    url: '/system/today/' + id,
    method: 'get'
  })
}

// 新增今日警情记录
export function addToday(data) {
  return request({
    url: '/system/today',
    method: 'post',
    data: data
  })
}

// 修改今日警情记录
export function updateToday(data) {
  return request({
    url: '/system/today',
    method: 'put',
    data: data
  })
}

// 删除今日警情记录
export function delToday(id) {
  return request({
    url: '/system/today/' + id,
    method: 'delete'
  })
}
