import request from '@/utils/request'

export const getNoticePage = (params: any) => {
  return request({
    url: '/notice/page',
    method: 'get',
    params
  });
};

export const addNotice = (params: any) => {
  return request({
    url: '/notice',
    method: 'post',
    data: params
  });
};

export const editNotice = (params: any) => {
  return request({
    url: '/notice',
    method: 'put',
    data: params
  });
};

export const getNoticeDetail = (id: string) => {
  return request({
    url: `/notice/${id}`,
    method: 'get'
  });
};

export const deleteNotice = (id: string) => {
  return request({
    url: `/notice/${id}`,
    method: 'delete'
  });
};

export const enableOrDisableNotice = (params: any) => {
  return request({
    url: `/notice/status/${params.status}`,
    method: 'post',
    params: { id: params.id }
  });
};
