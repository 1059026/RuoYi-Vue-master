import request from '@/utils/request'

export function getScoreRules(caseType) {
  return request({
    url: '/system/score/rules/' + caseType,
    method: 'get'
  })
}

export function getScoreMain(eventId) {
  return request({
    url: '/system/score/main/' + eventId,
    method: 'get'
  })
}

export function saveScore(data) {
  return request({
    url: '/system/score/save',
    method: 'post',
    data: data
  })
}
