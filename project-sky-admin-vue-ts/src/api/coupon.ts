import request from '@/utils/request'

export const getCouponPage = (params: any) => {
  return request({
    url: '/coupon/page',
    method: 'get',
    params
  });
};

export const addCoupon = (params: any) => {
  return request({
    url: '/coupon',
    method: 'post',
    data: params
  });
};

export const editCoupon = (params: any) => {
  return request({
    url: '/coupon',
    method: 'put',
    data: params
  });
};

export const getCouponDetail = (id: string) => {
  return request({
    url: `/coupon/${id}`,
    method: 'get'
  });
};

export const deleteCoupon = (id: string) => {
  return request({
    url: `/coupon/${id}`,
    method: 'delete'
  });
};

export const enableOrDisableCoupon = (params: any) => {
  return request({
    url: `/coupon/status/${params.status}`,
    method: 'post',
    params: { id: params.id }
  });
};
