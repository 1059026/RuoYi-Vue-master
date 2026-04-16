import request from '@/utils/request'

export function listConfiguration(query) {
  return request({
    url: '/system/configuration/list',
    method: 'get',
    params: query
  })
}

export function getConfiguration(id) {
  return request({
    url: '/system/configuration/' + id,
    method: 'get'
  })
}

export function addConfiguration(data) {
  return request({
    url: '/system/configuration',
    method: 'post',
    data: data
  })
}

export function updateConfiguration(data) {
  return request({
    url: '/system/configuration',
    method: 'put',
    data: data
  })
}

export function delConfiguration(id) {
  return request({
    url: '/system/configuration/' + id,
    method: 'delete'
  })
}