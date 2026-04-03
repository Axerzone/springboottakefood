import request from '@/utils/request'

export const getStoreSettings = () => {
  return request({
    url: '/store/settings',
    method: 'get'
  });
};

export const saveStoreSettings = (params: any) => {
  return request({
    url: '/store/settings',
    method: 'put',
    data: params
  });
};
