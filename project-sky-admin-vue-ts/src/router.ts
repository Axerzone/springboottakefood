import Vue from "vue";
import Router from "vue-router";
import Layout from "@/layout/index.vue";
import {
  getToken,
  setToken,
  removeToken,
  getStoreId,
  setStoreId,
  removeStoreId,
  setUserInfo,
  getUserInfo,
  removeUserInfo
} from "@/utils/cookies";
import store from "@/store";

Vue.use(Router);

const router = new Router({
  scrollBehavior: (to, from, savedPosition) => {
    if (savedPosition) {
      return savedPosition;
    }
    return { x: 0, y: 0 };
  },
  base: process.env.BASE_URL,
  routes: [
    {
      path: "/login",
      component: () =>
        import(/* webpackChunkName: "login" */ "@/views/login/index.vue"),
      meta: { title: "社区外卖系统", hidden: true, notNeedAuth: true }
    },
    {
      path: "/404",
      component: () => import(/* webpackChunkName: "404" */ "@/views/404.vue"),
      meta: { title: "社区外卖系统", hidden: true, notNeedAuth: true }
    },
    {
      path: "/",
      component: Layout as any,
      redirect: "/dashboard",
      children: [
        {
          path: "dashboard",
          component: () =>
            import(/* webpackChunkName: "dashboard" */ "@/views/dashboard/index.vue"),
          name: "Dashboard",
          meta: {
            title: "工作台",
            icon: "dashboard",
            affix: true
          }
        },
		{
          path: "statistics",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/statistics/index.vue"),
          meta: {
            title: "数据统计",
            icon: "icon-statistics"
          }
        },
        {
          path: "order",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/orderDetails/index.vue"),
          meta: {
            title: "订单管理",
            icon: "icon-order"
          }
        },
        {
          path: "setmeal",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/setmeal/index.vue"),
          meta: {
            title: "套餐管理",
            icon: "icon-combo"
          }
        },
        {
          path: "dish",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/dish/index.vue"),
          meta: {
            title: "菜品管理",
            icon: "icon-dish"
          }
        },
        {
          path: "dish/add",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/dish/addDishtype.vue"),
          meta: {
            title: "添加菜品",
            hidden: true
          }
        },
        
        {
          path: "category",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/category/index.vue"),
          meta: {
            title: "分类管理",
            icon: "icon-category"
          }
        },
        {
          path: "employee",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/employee/index.vue"),
          meta: {
            title: "员工管理",
            icon: "icon-employee"
          }
        },
        
        {
          path: "employee/add",
          component: () =>
            import(/* webpackChunkName: "dashboard" */ "@/views/employee/addEmployee.vue"),
          meta: {
            title: "添加员工",
            hidden: true
          }
        },
        
        {
          path: "setmeal/add",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/setmeal/addSetmeal.vue"),
          meta: {
            title: "添加套餐",
            hidden: true
          }
        },
        {
          path: "user",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/user/index.vue"),
          meta: {
            title: "用户管理",
            icon: "icon-user"
          }
        },
        {
          path: "user/detail",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/user/detail.vue"),
          meta: {
            title: "用户详情",
            hidden: true
          }
        },
        {
          path: "review",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/review/index.vue"),
          meta: {
            title: "评价管理",
            icon: "icon-star"
          }
        },
        {
          path: "store",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/store/index.vue"),
          meta: {
            title: "店铺设置",
            icon: "icon-shop"
          }
        },
        {
          path: "notice",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/notice/index.vue"),
          meta: {
            title: "运营通知",
            icon: "icon-notice"
          }
        },
        {
          path: "notice/add",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/notice/add.vue"),
          meta: {
            title: "通知编辑",
            hidden: true
          }
        },
        {
          path: "discount",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/discount/index.vue"),
          meta: {
            title: "营销管理",
            icon: "icon-discount"
          }
        },
        {
          path: "discount/add",
          component: () =>
            import(/* webpackChunkName: "shopTable" */ "@/views/discount/add.vue"),
          meta: {
            title: "添加折扣",
            hidden: true
          }
        }
      ]
    },
    {
      path: "*",
      redirect: "/404",
      meta: { hidden: true }
    }
  ]
});

export default router;
