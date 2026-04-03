<template>
  <div class="register-container">
    <van-nav-bar
      title="用户注册"
      left-arrow
      @click-left="router.back()"
      fixed
      placeholder
    />

    <div class="form-container">
      <van-form @submit="onSubmit">
        <div class="avatar-uploader">
          <van-uploader v-model="fileList" max-count="1" :after-read="afterRead" @delete="onDelete" :max-size="5000 * 1024" @oversize="onOversize">
            <template #default v-if="!fileList.length">
              <div class="upload-placeholder">
                <van-icon name="photograph" size="30" color="#9ca3af" />
                <span>上传头像</span>
              </div>
            </template>
          </van-uploader>
        </div>

        <van-cell-group inset>
          <van-field
            v-model="form.username"
            name="username"
            label="用户名"
            placeholder="请输入用户名"
            :rules="[{ required: true, message: '请填写用户名' }]"
          />
          <van-field
            v-model="form.password"
            type="password"
            name="password"
            label="密码"
            placeholder="请输入密码"
            :rules="[{ required: true, message: '请填写密码' }]"
          />
          <van-field
            v-model="form.confirmPassword"
            type="password"
            name="confirmPassword"
            label="确认密码"
            placeholder="请再次输入密码"
            :rules="[
              { required: true, message: '请填写确认密码' },
              { validator: validateConfirmPassword, message: '两次密码不一致' }
            ]"
          />
          <van-field
            v-model="form.name"
            name="name"
            label="姓名"
            placeholder="请输入真实姓名"
            :rules="[{ required: true, message: '请填写姓名' }]"
          />
          <van-field
            v-model="form.phone"
            type="tel"
            name="phone"
            label="手机号"
            placeholder="请输入手机号"
            :rules="[
              { required: true, message: '请填写手机号' },
              { pattern: /^1[3-9]\d{9}$/, message: '手机号格式错误' }
            ]"
          />
          <van-field name="sex" label="性别">
            <template #input>
              <van-radio-group v-model="form.sex" direction="horizontal">
                <van-radio name="男">男</van-radio>
                <van-radio name="女">女</van-radio>
              </van-radio-group>
            </template>
          </van-field>
          <van-field
            v-model="form.idNumber"
            name="idNumber"
            label="身份证号"
            placeholder="请输入身份证号"
            :rules="[
              { required: true, message: '请填写身份证号' },
              { pattern: /(^\d{15}$)|(^\d{18}$)|(^\d{17}(\d|X|x)$)/, message: '身份证号格式错误' }
            ]"
          />
        </van-cell-group>
        <div style="margin: 30px 16px; display: flex; flex-direction: column; gap: 15px;">
          <van-button round block type="primary" native-type="submit" :loading="loading">
            注 册
          </van-button>
          <van-button round block plain type="primary" @click.prevent="goToLogin">
            返回登录
          </van-button>
        </div>
      </van-form>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import request from '../utils/request';
import { showSuccessToast, showToast } from 'vant';

const router = useRouter();
const loading = ref(false);
const fileList = ref<any[]>([]);

const form = ref({
  username: '',
  password: '',
  confirmPassword: '',
  name: '',
  phone: '',
  sex: '男',
  idNumber: '',
  avatar: ''
});

const validateConfirmPassword = (val: string) => val === form.value.password;

const onOversize = () => {
  showToast('图片大小不能超过 5MB');
};

const afterRead = async (file: any) => {
  file.status = 'uploading';
  file.message = '上传中...';

  try {
    const formData = new FormData();
    formData.append('file', file.file);

    const token = localStorage.getItem('token');
    const headers: HeadersInit = { 'Accept': '*/*' };
    if (token) headers['authentication'] = token;

    const response = await fetch('http://localhost:8080/admin/common/upload', {
      method: 'POST',
      body: formData,
      headers: headers
    });

    const res = await response.json();
    if (res.code === 1) {
      form.value.avatar = res.data;
      file.status = 'done';
      file.message = '上传成功';
    } else {
      throw new Error(res.msg || 'Upload failed');
    }
  } catch (error) {
    file.status = 'failed';
    file.message = '上传失败';
    console.error('Upload error', error);
  }
};

const onDelete = () => {
  form.value.avatar = '';
};

const onSubmit = async () => {
  loading.value = true;
  try {
    await request.post('/user/user/register', form.value);
    showSuccessToast('注册成功，请登录');
    router.replace('/login');
  } catch (error) {
    console.error('Register error', error);
  } finally {
    loading.value = false;
  }
};

const goToLogin = () => {
  router.replace('/login');
};
</script>

<style scoped>
.register-container {
  height: 100%;
  display: flex;
  flex-direction: column;
  background: #f0f2f5;
  overflow-y: auto;
}

.form-container {
  padding-top: 20px;
}

.avatar-uploader {
  display: flex;
  justify-content: center;
  margin-bottom: 20px;
}

.upload-placeholder {
  width: 80px;
  height: 80px;
  background-color: #f9fafb;
  border: 1px dashed #d1d5db;
  border-radius: 8px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #9ca3af;
  font-size: 12px;
}

.upload-placeholder span {
  margin-top: 4px;
}
</style>
