import request from '@/utils/request'

// 查询机构列表
export function listBaseDept(query) {
  return request({
    url: '/overflow/baseDept/list',
    method: 'get',
    params: query
  })
}

// 查询机构详细
export function getBaseDept(id) {
  return request({
    url: '/overflow/baseDept/' + id,
    method: 'get'
  })
}

// 新增机构
export function addBaseDept(data) {
  return request({
    url: '/overflow/baseDept',
    method: 'post',
    data: data
  })
}

// 修改机构
export function updateBaseDept(data) {
  return request({
    url: '/overflow/baseDept',
    method: 'put',
    data: data
  })
}

// 删除机构
export function delBaseDept(id) {
  return request({
    url: '/overflow/baseDept/' + id,
    method: 'delete'
  })
}
