import request from '@/utils/request'

// 更新信息发布状态
export function finishPublish(eventId) {
  return request({
    url: '/system/today/finishPublish/' + eventId,
    method: 'get'
  })
}
