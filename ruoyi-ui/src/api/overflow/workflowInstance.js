import request from '@/utils/request'

// 查询工作流实例列表
export function listWorkflowInstance(query) {
  return request({
    url: '/overflow/workflowInstance/list',
    method: 'get',
    params: query
  })
}

// 查询工作流实例详细
export function getWorkflowInstance(id) {
  return request({
    url: '/overflow/workflowInstance/' + id,
    method: 'get'
  })
}

// 根据事件ID推进任务流
export function executeByEventId(eventId, data) {
  return request({
    url: '/overflow/workflowInstance/executeByEventId/' + eventId,
    method: 'post',
    data: data
  })
}

// 启动工作流
export function startWorkflow(workflowId, variables) {
  return request({
    url: '/overflow/workflowInstance/start/' + workflowId,
    method: 'post',
    data: variables
  })
}

// 执行任务
export function executeTask(taskId, outputData) {
  return request({
    url: '/overflow/workflowInstance/execute/' + taskId,
    method: 'post',
    data: outputData
  })
}

// 获取流程实例进度
export function getWorkflowInstanceProgress(instanceId) {
  return request({
    url: '/overflow/workflowInstance/progress/' + instanceId,
    method: 'get'
  })
}
