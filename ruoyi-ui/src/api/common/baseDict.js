import request from '@/utils/request'

export function listBaseDict(query) {
  return request({
    url: '/overflow/baseDict/list',
    method: 'get',
    params: query
  })
}

export function getBaseDict(dictType) {
  return request({
    url: '/overflow/baseDict/type/' + dictType,
    method: 'get'
  })
}