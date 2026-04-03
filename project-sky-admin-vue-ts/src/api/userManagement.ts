import request from '@/utils/request'

export const getUserPage = (params: any) => {
  return request({
    url: '/user/page',
    method: 'get',
    params
  });
};

export const getUserDetail = (id: string) => {
  return request({
    url: `/user/${id}`,
    method: 'get'
  });
};
