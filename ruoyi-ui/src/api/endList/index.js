import request from '@/utils/request'

// 获取事件处理过程记录
export function listCaseRecordByCaseId(caseId) {
  return request({
    url: '/overflow/record/listByCaseId/' + caseId,
    method: 'get'
  })
}