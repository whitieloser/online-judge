<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { UserApi } from '@/api/UserApi.ts'
import type { UserVO, searchParams } from '@/api/User.ts'
import InfoDialog from './components/InfoDialog.vue'
import UpdateDialog from './components/UpdateDialog.vue'
import DeleteDialog from './components/DeleteDialog.vue'
import { message } from 'ant-design-vue'
const columns = [
  {
    title: 'ID',
    dataIndex: 'id',
    key: 'id',
    align: 'center',
  },
  {
    title: '账号',
    dataIndex: 'account',
    key: 'account',
    align: 'center',
  },
  {
    title: '昵称',
    dataIndex: 'name',
    key: 'name',
    align: 'center',
  },
  {
    title: '性别',
    key: 'gender',
    dataIndex: 'gender',
    align: 'center',
  },
  {
    title: '邮箱',
    key: 'email',
    dataIndex: 'email',
    align: 'center',
  },
  {
    title: '角色',
    key: 'role',
    dataIndex: 'role',
    align: 'center',
  },
  {
    title: '通过率',
    key: 'passRate',
    dataIndex: 'passRate',
    align: 'center',
  },
  {
    title: '操作',
    dataIndex: 'operation',
    align: 'center',
  },
];

const loading = ref(false)
const tableData = ref<UserVO[]>([])
const pagination = reactive({
  current: 1,
  pageSize: 10,
  total: 0,
})

const queryParams = ref<searchParams>({
  id: null,
  account: null,
  gender: null,
})

const sanitizeParams = (params: searchParams) => {
  return {
    id: params.id !== null && String(params.id).trim() !== '' ? String(params.id).trim() : null,
    account: params.account !== null && String(params.account).trim() !== '' ? String(params.account).trim() : null,
    gender: params.gender === 0 || params.gender === 1 ? params.gender : null,
  }
}

const fetchData = async () => {
  loading.value = true
  try {
    const params = {
      ...sanitizeParams(queryParams.value),
      pageNumber: pagination.current,
      pageSize: pagination.pageSize,
    }
    const data = await UserApi.search(params)
    tableData.value = data?.records || []
    pagination.current = data?.pageNumber || 1
    pagination.pageSize = data?.pageSize || 10
    pagination.total = data?.totalRow || 0
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  fetchData()
})

const onSearch = () => {
  pagination.current = 1
  fetchData()
}

const onReset = () => {
  queryParams.value = { id: null, account: null, gender: null }
  pagination.current = 1
  fetchData()
}

const handleTableChange = (pag: any) => {
  pagination.current = pag?.current || 1
  pagination.pageSize = pag?.pageSize || 10
  fetchData()
}

const deleteDialogOpen = ref(false)
const deletingUserId = ref<string | null>(null)
const deletingUserName = ref<string | null>(null)

const onDelete = (id: string) => {
  const user = tableData.value.find(item => item.id === id)
  if (user) {
    deletingUserId.value = user.id
    deletingUserName.value = user.name || user.account
    deleteDialogOpen.value = true
  }
}

const onDeleteDialogOpenChange = (open: boolean) => {
  deleteDialogOpen.value = open
  if (!open) {
    deletingUserId.value = null
    deletingUserName.value = null
  }
}

const onDeleteSuccess = () => {
  deleteDialogOpen.value = false
  deletingUserId.value = null
  deletingUserName.value = null
  fetchData()
}

const getRoleColor = (role: string) => {
  switch (role) {
    case 'ROLE_SUPER_ADMIN':
      return 'volcano'
    case 'ROLE_ADMIN':
      return 'geekblue'
    case 'ROLE_USER':
      return 'green'
    default:
      return 'default'
  }
}

const getRoleLabel = (role: string) => {
  switch (role) {
    case 'ROLE_SUPER_ADMIN':
      return '超级管理员'
    case 'ROLE_ADMIN':
      return '管理员'
    case 'ROLE_USER':
      return '用户'
    default:
      return role
  }
}

const getGenderLabel = (gender: number | null | undefined) => {
  switch (gender) {
    case 0:
      return '男'
    case 1:
      return '女'
    default:
      return ''
  }
}

const formatPassRate = (record: any) => {
  const submit = Number(record?.submit ?? 0)
  const solved = Number(record?.solved ?? 0)
  if (!submit || submit <= 0) return '0.00%'
  const rate = (solved / submit) * 100
  return `${rate.toFixed(2)}%`
}

const router = useRouter()
const drawerOpen = ref(false)
const drawerMode = ref<'view' | 'edit'>('view')
const selectedUser = ref<UserVO | null>(null)

const openDrawer = (mode: 'view' | 'edit', user: UserVO) => {
  drawerMode.value = mode
  selectedUser.value = user
  drawerOpen.value = true
}

const closeDrawer = () => {
  drawerOpen.value = false
  selectedUser.value = null
}

const onUpdateSuccess = () => {
  fetchData() // 刷新数据列表
}

const onEdit = (record: UserVO) => {
  openDrawer('edit', record)
}

const onView = (record: UserVO) => {
  openDrawer('view', record)
}

const onAction = (key: string, record: any) => {
  switch (key) {
    case 'edit':
      onEdit(record)
      break
    case 'view':
      onView(record)
      break
    case 'delete':
      onDelete(record.id)
      break
    default:
      break
  }
}

const onMenuClick = (info: any, record: any) => {
  onAction(String(info?.key ?? ''), record)
}

</script>

<template>
  <div style="margin-bottom: 16px;">
    <a-form layout="inline">
      <a-form-item label="ID">
        <a-input
          v-model:value="queryParams.id"
          placeholder="输入ID"
          allow-clear
          @pressEnter="onSearch"
          style="width: 200px"
        />
      </a-form-item>
      <a-form-item label="账号">
        <a-input
          v-model:value="queryParams.account"
          placeholder="输入账号"
          allow-clear
          @pressEnter="onSearch"
          style="width: 200px"
        />
      </a-form-item>
      <a-form-item label="性别">
        <a-select
          v-model:value="queryParams.gender"
          placeholder="选择性别"
          allow-clear
          style="width: 160px"
        >
          <a-select-option :value="0">男</a-select-option>
          <a-select-option :value="1">女</a-select-option>
        </a-select>
      </a-form-item>
      <a-form-item>
        <a-space>
          <a-button type="primary" @click="onSearch">搜索</a-button>
          <a-button @click="onReset">重置</a-button>
        </a-space>
      </a-form-item>
    </a-form>
  </div>
  <a-table
    :columns="columns"
    :data-source="tableData"
    :loading="loading"
    rowKey="id"
    :pagination="{ current: pagination.current, pageSize: pagination.pageSize, total: pagination.total, showSizeChanger: false }"
    @change="handleTableChange"
  >

    <template #bodyCell="{ column, record }">
      <template v-if="column.key === 'role'">
        <span>
          <a-tag :color="getRoleColor(record.role)">
            {{ getRoleLabel(record.role) }}
          </a-tag>
        </span>
      </template>
      <template v-else-if="column.key === 'gender'">
        <span>{{ getGenderLabel(record.gender) }}</span>
      </template>
      <template v-else-if="column.dataIndex === 'passRate'">
        <span>{{ formatPassRate(record) }}</span>
      </template>
      <template v-else-if="column.dataIndex === 'operation'">
        <a-dropdown :trigger="['click']">
          <a class="ant-dropdown-link" @click.prevent>...</a>
          <template #overlay>
            <a-menu @click="onMenuClick($event, record)">
              <a-menu-item key="edit">修改</a-menu-item>
              <a-menu-item key="view">查看详情</a-menu-item>
              <a-menu-divider />
              <a-menu-item key="delete">删除</a-menu-item>
            </a-menu>
          </template>
        </a-dropdown>
      </template>
    </template>
  </a-table>
  <a-drawer
    :open="drawerOpen"
    :width="620"
    placement="right"
    destroyOnClose
    @close="closeDrawer"
  >
    <template #title>
      {{ drawerMode === 'view' ? '用户详情' : '修改用户信息' }}
    </template>
    <component
      :is="drawerMode === 'view' ? InfoDialog : UpdateDialog"
      v-if="selectedUser"
      :user="selectedUser"
      @close="closeDrawer"
      @success="onUpdateSuccess"
    />
  </a-drawer>
  <delete-dialog
    :open="deleteDialogOpen"
    :user-id="deletingUserId"
    :user-name="deletingUserName"
    @update:open="onDeleteDialogOpenChange"
    @success="onDeleteSuccess"
  />
</template>

<style scoped>

</style>
