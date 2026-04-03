import request from '@/utils/request'

export const getReviewPage = (params: any) => {
  return request({
    url: '/review/page',
    method: 'get',
    params
  });
};

export const getReviewDetail = (id: string) => {
  return request({
    url: `/review/${id}`,
    method: 'get'
  });
};

export const replyReview = (params: any) => {
  return request({
    url: '/review/reply',
    method: 'put',
    data: params
  });
};

export const enableOrDisableReview = (params: any) => {
  return request({
    url: `/review/status/${params.status}`,
    method: 'post',
    params: { id: params.id }
  });
};
