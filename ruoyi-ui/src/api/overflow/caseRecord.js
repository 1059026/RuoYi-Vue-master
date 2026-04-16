import request from '@/utils/request'

// 记录事件处理过程
export function addRecordNode(data) {
  return request({
    url: '/overflow/record/node',
    method: 'post',
    data: data
  })
}

// 生成AI报告
export function generateReport(data) {
  return request({
    url: '/overflow/aireport/generate',
    method: 'post',
    data: data,
    timeout: 60000 // 设置60秒超时
  })
}