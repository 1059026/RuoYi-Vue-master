import request from '@/utils/request'

// 查询工作流定义列表
export function listWorkflow(query) {
  return request({
    url: '/overflow/workflow/list',
    method: 'get',
    params: query
  })
}

// 查询工作流定义详细
export function getWorkflow(id) {
  return request({
    url: '/overflow/workflow/' + id,
    method: 'get'
  })
}

// 新增工作流定义
export function addWorkflow(data) {
  return request({
    url: '/overflow/workflow',
    method: 'post',
    data: data
  })
}

// 修改工作流定义
export function updateWorkflow(data) {
  return request({
    url: '/overflow/workflow',
    method: 'put',
    data: data
  })
}

// 删除工作流定义
export function delWorkflow(id) {
  return request({
    url: '/overflow/workflow/' + id,
    method: 'delete'
  })
}

// 根据类型查询工作流
export function getWorkflowByType(type) {
  return request({
    url: '/overflow/workflow/type/' + type,
    method: 'get'
  })
}
