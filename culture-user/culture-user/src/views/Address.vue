<template>
  <div class="address-container">
    <van-nav-bar
      title="地址管理"
      :left-arrow="isFromSubmitOrder"
      @click-left="onClickLeft"
      fixed
      placeholder
    >
      <template #right>
        <span @click="onAdd" style="color: #2563eb; font-size: 14px;">新增地址</span>
      </template>
    </van-nav-bar>

    <van-address-list
      v-model="chosenAddressId"
      :list="list"
      default-tag-text="默认"
      @edit="onEdit"
      @select="onSelect"
    >
      <template #item-bottom="item">
        <div class="address-actions">
          <van-button size="mini" type="primary" plain @click.stop="setDefaultAddress(item)">设为默认</van-button>
          <van-button size="mini" type="danger" plain @click.stop="deleteAddress(item)">删除</van-button>
        </div>
      </template>
    </van-address-list>

    <van-popup v-model:show="showEdit" position="bottom" :style="{ height: '100%' }">
      <van-nav-bar
        :title="isEdit ? '编辑地址' : '新增地址'"
        left-arrow
        @click-left="showEdit = false"
      />
      <van-address-edit
        :address-info="editingAddress"
        :show-delete="isEdit"
        :area-list="areaList"
        @save="onSave"
        @delete="onDelete"
      />
    </van-popup>
    <!-- 底部导航 -->
    <van-tabbar route v-if="!isFromSubmitOrder">
      <van-tabbar-item replace to="/home" icon="shop-o">点餐</van-tabbar-item>
      <van-tabbar-item replace to="/cart" icon="cart-o">购物车</van-tabbar-item>
      <van-tabbar-item replace to="/order" icon="orders-o">订单</van-tabbar-item>
      <van-tabbar-item replace to="/address" icon="location-o">地址簿</van-tabbar-item>
      <van-tabbar-item replace to="/account" icon="user-o">账号</van-tabbar-item>
    </van-tabbar>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import request from '../utils/request';
import { showToast } from 'vant';

const areaList = {
  province_list: {
    110000: '北京市',
    330000: '浙江省',
  },
  city_list: {
    110100: '北京市',
    330100: '杭州市',
  },
  county_list: {
    110101: '东城区',
    110102: '西城区',
    330106: '西湖区',
  },
};

const router = useRouter();
const route = useRoute();
const list = ref<any[]>([]);
const chosenAddressId = ref('');
const showEdit = ref(false);
const isEdit = ref(false);
const editingAddress = ref<any>({});

const isFromSubmitOrder = computed(() => route.query.from === 'submitOrder');

const onClickLeft = () => {
  router.back();
};

const fetchAddressList = async () => {
  try {
    const res: any = await request.get('/user/addressBook/list');
    list.value = res.map((item: any) => ({
      id: item.id,
      name: item.consignee,
      tel: item.phone,
      address: `${item.provinceName || ''}${item.cityName || ''}${item.districtName || ''}${item.detail}`,
      isDefault: item.isDefault === 1,
      raw: item
    }));
    const defaultAddr = list.value.find(item => item.isDefault);
    if (defaultAddr) {
      chosenAddressId.value = defaultAddr.id;
    }
  } catch (error) {
    console.error(error);
  }
};

const onAdd = () => {
  isEdit.value = false;
  editingAddress.value = {};
  showEdit.value = true;
};

const onEdit = (item: any) => {
  isEdit.value = true;
  editingAddress.value = {
    id: item.id,
    name: item.raw.consignee,
    tel: item.raw.phone,
    province: item.raw.provinceName,
    city: item.raw.cityName,
    county: item.raw.districtName,
    addressDetail: item.raw.detail,
    isDefault: item.isDefault
  };
  showEdit.value = true;
};

const onSelect = (item: any) => {
  if (router.currentRoute.value.query.from === 'submitOrder') {
    chosenAddressId.value = item.id;
    localStorage.setItem('selectedAddressId', item.id);
    router.back();
  }
};

const onSave = async (content: any) => {
  const payload = {
    id: content.id,
    consignee: content.name,
    phone: content.tel,
    provinceName: content.province,
    cityName: content.city,
    districtName: content.county,
    detail: content.addressDetail,
    isDefault: content.isDefault ? 1 : 0,
    sex: '1'
  };

  try {
    if (isEdit.value) {
      await request.put('/user/addressBook', payload);
    } else {
      await request.post('/user/addressBook', payload);
    }
    showToast('保存成功');
    showEdit.value = false;
    fetchAddressList();
  } catch (error) {
    console.error(error);
  }
};

const onDelete = async (content: any) => {
  try {
    await request.delete(`/user/addressBook?id=${content.id}`);
    showToast('删除成功');
    showEdit.value = false;
    fetchAddressList();
  } catch (error) {
    console.error(error);
  }
};

const deleteAddress = async (item: any) => {
  try {
    await request.delete(`/user/addressBook?id=${item.id}`);
    showToast('删除成功');
    fetchAddressList();
  } catch (error) {
    console.error(error);
  }
};

const setDefaultAddress = async (item: any) => {
  try {
    await request.put('/user/addressBook/default', { id: item.id });
    showToast('设置成功');
    fetchAddressList();
  } catch (error) {
    console.error(error);
  }
};

onMounted(() => {
  fetchAddressList();
});
</script>

<style scoped>
.address-container {
  height: 100%;
  background: #f0f2f5;
  padding-bottom: 50px;
  overflow-y: auto;
}

.address-container :deep(.van-address-list__bottom) {
  display: none;
}

.address-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  margin-top: 10px;
  padding-top: 10px;
  border-top: 1px solid #f3f4f6;
}
</style>
