import request from '@/utils/request'

export function listScoreRule(query) {
  return request({
    url: '/system/scoreRule/list',
    method: 'get',
    params: query
  })
}

export function getScoreRule(id) {
  return request({
    url: '/system/scoreRule/' + id,
    method: 'get'
  })
}

export function addScoreRule(data) {
  return request({
    url: '/system/scoreRule',
    method: 'post',
    data: data
  })
}

export function updateScoreRule(data) {
  return request({
    url: '/system/scoreRule',
    method: 'put',
    data: data
  })
}

export function delScoreRule(id) {
  return request({
    url: '/system/scoreRule/' + id,
    method: 'delete'
  })
}