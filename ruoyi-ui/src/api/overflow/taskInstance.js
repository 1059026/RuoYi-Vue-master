import request from '@/utils/request'

// 查询任务实例列表
export function listTaskInstance(query) {
  return request({
    url: '/overflow/taskInstance/list',
    method: 'get',
    params: query
  })
}

// 查询我的待办任务
export function listMyPendingTasks(query) {
  return request({
    url: '/overflow/taskInstance/myPendingTasks',
    method: 'get',
    params: query
  })
}

// 按节点类型查询历史平均耗时（毫秒）
export function getAverageDurationByNodeType(nodeType) {
  return request({
    url: '/overflow/taskInstance/averageDuration',
    method: 'get',
    params: { nodeType }
  })
}

// 查询任务实例详细
export function getTaskInstance(id) {
  return request({
    url: '/overflow/taskInstance/' + id,
    method: 'get'
  })
}

// 新增任务实例
export function addTaskInstance(data) {
  return request({
    url: '/overflow/taskInstance',
    method: 'post',
    data: data
  })
}

// 修改任务实例
export function updateTaskInstance(data) {
  return request({
    url: '/overflow/taskInstance',
    method: 'put',
    data: data
  })
}

// 删除任务实例
export function delTaskInstance(id) {
  return request({
    url: '/overflow/taskInstance/' + id,
    method: 'delete'
  })
}
