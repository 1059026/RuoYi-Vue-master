<template>
  <el-dialog title="信息发布" :visible.sync="visible" width="800px" append-to-body>
    <div class="app-container">
      <el-row :gutter="20">
        <!--部门数据-->
        <el-col :span="8">
          <div class="head-container">
            <el-input
              v-model="deptName"
              placeholder="请输入部门名称"
              clearable
              size="small"
              prefix-icon="el-icon-search"
              style="margin-bottom: 20px"
            />
          </div>
          <div class="head-container">
            <el-tree
              :data="deptOptions"
              :props="defaultProps"
              :expand-on-click-node="false"
              :filter-node-method="filterNode"
              ref="tree"
              default-expand-all
              @node-click="handleNodeClick"
            />
          </div>
        </el-col>
        <!--用户数据-->
        <el-col :span="16">
          <el-table
            ref="userTable"
            v-loading="loading"
            :data="userList"
            @select="handleSelect"
            @select-all="handleSelectAll"
            :row-key="'userId'"
          >
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="用户名称" prop="userName" />
            <el-table-column label="手机号码" prop="phonenumber" />
          </el-table>
        </el-col>
      </el-row>
      <el-row>
        <el-col>
          <p>已选中的人员: {{ selectedUsers.map(u => u.userName).join(', ') }}</p>
        </el-col>
      </el-row>
    </div>
    <div slot="footer" class="dialog-footer">
      <el-button type="primary" @click="submitForm">发布信息</el-button>
      <el-button @click="cancel">取 消</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { listUser, deptTreeSelect } from "@/api/system/user";
import { executeByEventId } from "@/api/overflow/workflowInstance";
import { finishPublish } from "@/api/system/case";

export default {
  name: "PublishDialog",
  props: {
    eventId: {
      type: [Number, String],
      default: null
    }
  },
  data() {
    return {
      visible: false,
      loading: true,
      deptName: undefined,
      deptOptions: [],
      defaultProps: {
        children: "children",
        label: "label"
      },
      userList: [],
      selectedUsers: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        deptId: undefined
      }
    };
  },
  methods: {
    // 筛选节点
    filterNode(value, data) {
      if (!value) return true;
      return data.label.indexOf(value) !== -1;
    },
    // 节点单击事件
    handleNodeClick(data) {
      this.queryParams.deptId = data.id;
      this.getUserList();
    },
    // 获取用户列表
    getUserList() {
      this.loading = true;
      listUser(this.queryParams).then(response => {
        this.userList = response.rows;
        this.loading = false;
        this.updateTableSelection();
      });
    },
    // 多选框选中数据
    handleSelect(selection, row) {
      const isSelected = selection.some(u => u.userId === row.userId);
      if (isSelected) {
        this.selectedUsers.push(row);
      } else {
        this.selectedUsers = this.selectedUsers.filter(u => u.userId !== row.userId);
      }
    },
    handleSelectAll(selection) {
      const isSelectAll = selection.length > 0;
      if (isSelectAll) {
        this.userList.forEach(user => {
          if (!this.selectedUsers.some(u => u.userId === user.userId)) {
            this.selectedUsers.push(user);
          }
        });
      } else {
        const userIdsOnCurrentPage = this.userList.map(u => u.userId);
        this.selectedUsers = this.selectedUsers.filter(u => !userIdsOnCurrentPage.includes(u.userId));
      }
    },
    updateTableSelection() {
      this.$nextTick(() => {
        this.$refs.userTable.clearSelection();
        this.userList.forEach(user => {
          if (this.selectedUsers.some(u => u.userId === user.userId)) {
            this.$refs.userTable.toggleRowSelection(user, true);
          }
        });
      });
    },
    // 提交按钮
    submitForm() {
      if (!this.eventId) {
        this.$modal.msgError("无法发布信息：缺少事件ID");
        return;
      }
      executeByEventId(this.eventId).then(response => {
        if (response.code === 200) {
          finishPublish(this.eventId).then(() => {
            this.$modal.msgSuccess("信息已发布");
            this.visible = false;
            this.$emit('ok');
          });
        }
      });
    },
    // 取消按钮
    cancel() {
      this.visible = false;
    },
    // 打开弹窗
    open() {
      this.visible = true;
      this.getDeptTree();
      this.getUserList();
    },
    // 获取部门树
    getDeptTree() {
      deptTreeSelect().then(response => {
        this.deptOptions = response.data;
      });
    }
  }
};
</script>
