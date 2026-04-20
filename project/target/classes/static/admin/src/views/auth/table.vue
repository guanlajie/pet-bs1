<template>
	<el-main class="bg auth-page">
		<div class="auth-layout">
			<!-- 左侧：用户组导航 -->
			<div class="auth-sidebar">
				<div class="sidebar-header">
					<i class="el-icon-lock"></i>
					<span>权限管理</span>
				</div>
				<div class="sidebar-body">
					<div
						v-for="(group, index) in userGroupConfig"
						:key="group.name"
						class="group-item"
						:class="[`color-${index % 5}`, { 'active': currentUserGroup === group.name }]"
						@click="selectUserGroup(group.name)">
						<div class="group-item-icon">
							<i :class="group.icon"></i>
						</div>
						<div class="group-item-info">
							<span class="group-name">{{ group.name }}</span>
							<span class="group-count">{{ getGroupMenuCount(group.name) }} 个菜单</span>
						</div>
						<i v-if="currentUserGroup === group.name" class="el-icon-arrow-right active-arrow"></i>
					</div>
					<div v-if="loading_user_group" class="sidebar-loading">
						<i class="el-icon-loading"></i> 加载中...
					</div>
				</div>
			</div>

			<!-- 右侧：菜单列表 -->
			<div class="auth-content">
				<!-- 顶部操作栏（含搜索） -->
				<div class="content-header">
					<div class="header-left">
						<span class="current-group-label">
							<i :class="getCurrentGroupIcon()"></i>
							{{ currentUserGroup || '请选择用户组' }}
						</span>
						<el-tag size="small" :type="getCurrentGroupTagType()" v-if="currentUserGroup">
							{{ currentGroupMenus.length }} 个菜单
						</el-tag>
						<el-input
							v-model="searchKeyword"
							placeholder="搜索模块/标题/路径…"
							prefix-icon="el-icon-search"
							clearable
							size="small"
							style="width: 220px; margin-left: 12px">
						</el-input>
					</div>
					<div class="header-right" v-if="user_group === '管理员'">
						<el-button type="danger" size="small" icon="el-icon-delete" :disabled="selection.length === 0" @click="delInfo()">
							批量删除{{ selection.length > 0 ? `(${selection.length})` : '' }}
						</el-button>
						<el-button type="primary" size="small" icon="el-icon-plus" @click="addMenuForCurrentGroup">
							添加菜单
						</el-button>
					</div>
				</div>

				<!-- 按模块分组展示 -->
				<div class="table-wrap" v-loading="loading">
					<template v-if="groupedModules.length > 0">
						<div
							v-for="(mod, mIdx) in groupedModules"
							:key="mod.name"
							class="mod-group">
							<!-- 模块组头 -->
							<div class="mod-group-header" @click="toggleModule(mod.name)">
								<span class="mod-group-toggle">
									<i :class="collapsedModules[mod.name] ? 'el-icon-arrow-right' : 'el-icon-arrow-down'"></i>
								</span>
								<!-- 组名：普通模式 / 编辑模式 -->
								<template v-if="editingModName === mod.name">
									<el-input
										:ref="'modNameInput_' + mod.name"
										v-model="editingModNameValue"
										size="mini"
										style="width: 160px"
										@click.native.stop
										@keyup.enter.native="saveModName(mod)"
										@blur="saveModName(mod)">
									</el-input>
									<el-button
										type="success" size="mini" icon="el-icon-check"
										style="margin-left:6px"
										@click.stop="saveModName(mod)">保存</el-button>
									<el-button
										size="mini" icon="el-icon-close"
										style="margin-left:4px"
										@click.stop="cancelEditModName">取消</el-button>
								</template>
								<template v-else>
									<span class="mod-group-name">{{ mod.name }}</span>
									<el-button
										v-if="user_group === '管理员'"
										type="text" size="mini" icon="el-icon-edit"
										class="mod-name-edit-btn"
										@click.stop="startEditModName(mod.name)">
									</el-button>
								</template>
								<el-tag size="mini" type="info" class="mod-group-count">{{ mod.items.length }} 条</el-tag>
								<span class="mod-group-line"></span>
							</div>
							<!-- 模块内菜单表格 -->
							<el-table
								v-if="!collapsedModules[mod.name]"
								:data="mod.items"
								:show-header="mIdx === 0"
								border
								size="small"
								style="width: 100%"
								:row-class-name="() => 'group-row'"
								@selection-change="(val) => onGroupSelectionChange(val, mod.name)">
								<el-table-column type="selection" width="45" align="center"></el-table-column>
								<el-table-column label="页面标题" prop="page_title" min-width="130"></el-table-column>
								<el-table-column label="路径" prop="path" min-width="180" show-overflow-tooltip>
									<template slot-scope="{ row }">
										<span class="path-text">{{ row.path }}</span>
									</template>
								</el-table-column>
								<el-table-column label="表名" prop="table_name" min-width="120" show-overflow-tooltip></el-table-column>
								<el-table-column label="菜单类型" width="90" align="center">
									<template slot-scope="{ row }">
										<el-tag size="mini" :type="isAdminMenu(row) ? 'danger' : 'success'">
											{{ isAdminMenu(row) ? '后台' : '前端' }}
										</el-tag>
									</template>
								</el-table-column>
								<el-table-column label="权限" width="110" align="center">
									<template slot-scope="{ row }">
										<span class="perm-tags">
											<el-tag v-if="row.get" type="success" size="mini">查</el-tag>
											<el-tag v-if="row.add" type="primary" size="mini">增</el-tag>
											<el-tag v-if="row.del" type="danger" size="mini">删</el-tag>
											<el-tag v-if="row.set" type="warning" size="mini">改</el-tag>
										</span>
									</template>
								</el-table-column>
								<el-table-column v-if="user_group === '管理员'" label="操作" width="140" align="center" fixed="right">
									<template slot-scope="{ row }">
										<el-button type="primary" size="mini" icon="el-icon-edit" @click="editMenu(row)">编辑</el-button>
										<el-button type="danger" size="mini" icon="el-icon-delete" @click="deleteMenu(row)">删除</el-button>
									</template>
								</el-table-column>
							</el-table>
						</div>
					</template>
					<el-empty v-else description="暂无权限菜单数据" style="padding: 40px 0;"></el-empty>
				</div>

				<!-- 底部统计 -->
				<div class="pagination-wrap" v-if="currentGroupMenus.length > 0">
					<span class="count-info">
						共 <b>{{ groupedModules.length }}</b> 个模块，
						<b>{{ filteredCount }}</b> 条菜单
						<template v-if="selection.length > 0">，已选 <b style="color:#f56c6c">{{ selection.length }}</b> 条</template>
					</span>
				</div>
			</div>
		</div>
	</el-main>
</template>

<script>
	import mixin from "@/mixins/page.js";

	export default {
		mixins: [mixin],
		data() {
			return {
				field: "auth_id",
				url_get_list: "~/api/auth/get_list?like=0",
				url_del: "~/api/auth/del?",
				url_set: "~/api/auth/set?",

				query: {
					size: 9999,
					page: 1,
					user_group: ""
				},

				list: [],
				currentGroupList: [],
				selection: [],
				groupSelections: {},
				collapsedModules: {},
				currentUserGroup: "",
				loading: false,
				list_user_group: [],
				loading_user_group: false,

				searchKeyword: "",

				// 组名内联编辑
				editingModName: "",
				editingModNameValue: ""
			}
		},
		computed: {
			userGroupConfig() {
				const icons = ['el-icon-s-custom', 'el-icon-user', 'el-icon-s-cooperation', 'el-icon-view', 'el-icon-s-flag'];
				const tagTypes = ['danger', 'success', 'warning', 'info', 'primary'];
				return this.list_user_group.map((group, index) => ({
					name: group.name,
					icon: icons[index % icons.length],
					tagType: tagTypes[index % tagTypes.length]
				}));
			},
			currentGroupMenus() {
				if (!this.currentUserGroup) return [];
				return this.currentGroupList;
			},
			// 经搜索过滤后的列表
			filteredList() {
				const kw = this.searchKeyword.trim().toLowerCase();
				if (!kw) return this.currentGroupMenus;
				return this.currentGroupMenus.filter(m =>
					(m.mod_name && m.mod_name.toLowerCase().includes(kw)) ||
					(m.page_title && m.page_title.toLowerCase().includes(kw)) ||
					(m.path && m.path.toLowerCase().includes(kw))
				);
			},
			// 按 mod_name 分组，每组 { name, items[] }
			groupedModules() {
				const map = new Map();
				for (const item of this.filteredList) {
					const key = item.mod_name || '(未命名)';
					if (!map.has(key)) map.set(key, []);
					map.get(key).push(item);
				}
				return Array.from(map, ([name, items]) => ({ name, items }));
			},
			filteredCount() {
				return this.filteredList.length;
			}
		},
		created() {
			this.get_list_user_group();
		},
		methods: {
			async get_list_user_group() {
				this.loading_user_group = true;
				var json = await this.$get("~/api/user_group/get_list?");
				this.loading_user_group = false;
				if (json.result && json.result.list) {
					this.list_user_group = json.result.list;
					if (this.list_user_group.length > 0 && !this.currentUserGroup) {
						this.currentUserGroup = this.list_user_group[0].name;
						this.getGroupAuthList(this.currentUserGroup);
					}
				}
			},
			selectUserGroup(groupName) {
				this.currentUserGroup = groupName;
				this.getGroupAuthList(groupName);
			},
			async getGroupAuthList(userGroup) {
				this.loading = true;
				try {
					const res = await this.$get("~/api/auth/get_list?", { user_group: userGroup });
					this.currentGroupList = (res.result && res.result.list) ? res.result.list : [];
				} catch (e) {
					this.currentGroupList = [];
				}
				// 重置折叠状态和选中状态
				this.collapsedModules = {};
				this.groupSelections = {};
				this.selection = [];
				this.searchKeyword = "";
				this.loading = false;
			},
			getGroupMenuCount(groupName) {
				if (groupName === this.currentUserGroup) return this.currentGroupList.length;
				return this.list.filter(item => item.user_group === groupName).length;
			},
			getCurrentGroupIcon() {
				const config = this.userGroupConfig.find(g => g.name === this.currentUserGroup);
				return config ? config.icon : 'el-icon-folder';
			},
			getCurrentGroupTagType() {
				const config = this.userGroupConfig.find(g => g.name === this.currentUserGroup);
				return config ? config.tagType : 'info';
			},
			isAdminMenu(item) {
				if (!item.path) return false;
				const path = item.path.toLowerCase();
				if (path.endsWith('/list') || path.endsWith('/details')) return false;
				if (path.endsWith('/table') || path.endsWith('/view')) return true;
				return item.user_group === '管理员';
			},
			// 折叠/展开某个模块
			toggleModule(modName) {
				// 编辑中不触发折叠
				if (this.editingModName === modName) return;
				this.$set(this.collapsedModules, modName, !this.collapsedModules[modName]);
			},
			// 开始编辑组名
			startEditModName(modName) {
				this.editingModName = modName;
				this.editingModNameValue = modName;
				this.$nextTick(() => {
					const ref = this.$refs['modNameInput_' + modName];
					const input = Array.isArray(ref) ? ref[0] : ref;
					if (input) input.focus();
				});
			},
			// 取消编辑
			cancelEditModName() {
				this.editingModName = "";
				this.editingModNameValue = "";
			},
			// 保存组名：批量更新该组所有菜单的 mod_name
			async saveModName(mod) {
				const newName = this.editingModNameValue.trim();
				if (!newName || newName === mod.name) {
					this.cancelEditModName();
					return;
				}
				this.loading = true;
				let success = 0;
				for (const item of mod.items) {
					const res = await this.$post(this.url_set, {
						auth_id: item.auth_id,
						mod_name: newName
					});
					if (res.result) {
						item.mod_name = newName;
						success++;
					}
				}
				this.loading = false;
				this.editingModName = "";
				this.editingModNameValue = "";
				if (success > 0) {
					this.$message.success(`已将 ${success} 条菜单的模块名改为「${newName}」`);
					// 重新拉取保证数据同步
					this.getGroupAuthList(this.currentUserGroup);
				}
			},
			// 每个子表格的选中变化，合并到总 selection
			onGroupSelectionChange(val, modName) {
				this.$set(this.groupSelections, modName, val);
				// 汇总所有模块的选中行
				let all = [];
				for (const rows of Object.values(this.groupSelections)) {
					all = all.concat(rows);
				}
				this.selection = all;
			},
			editMenu(menu) {
				this.$router.push('./view?' + this.field + '=' + menu[this.field]);
			},
			deleteMenu(menu) {
				this.$confirm(`确定删除 "${menu.mod_name}" 吗？`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(async () => {
					const query = {};
					query[this.field] = menu[this.field];
					const res = await this.$get(this.url_del, query);
					if (res.result) {
						this.$message.success('删除成功');
						this.getGroupAuthList(this.currentUserGroup);
					}
				});
			},
			addMenuForCurrentGroup() {
				this.$router.push('./view?user_group=' + encodeURIComponent(this.currentUserGroup));
			},
			async delInfo() {
				if (this.selection.length === 0) {
					this.$message.warning('请先勾选要删除的菜单');
					return;
				}
				this.$confirm(`确定删除选中的 ${this.selection.length} 个菜单吗？`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(async () => {
					let success = 0;
					for (let item of this.selection) {
						const query = {};
						query[this.field] = item[this.field];
						const res = await this.$get(this.url_del, query);
						if (res.result) success++;
					}
					this.$message.success(`成功删除 ${success} 个菜单`);
					this.selection = [];
					this.getGroupAuthList(this.currentUserGroup);
				});
			},
			selectionChange(val) {
				this.selection = val;
			}
		}
	}
</script>

<style scoped>
/* 整体布局 */
.auth-page {
	padding: 0 !important;
	height: 100%;
	background: #f0f2f5;
}

.auth-layout {
	display: flex;
	height: 100%;
	min-height: calc(100vh - 120px);
	gap: 0;
}

/* ===== 左侧导航 ===== */
.auth-sidebar {
	width: 220px;
	flex-shrink: 0;
	background: #fff;
	border-right: 1px solid #e4e7ed;
	display: flex;
	flex-direction: column;
	border-radius: 4px 0 0 4px;
}

.sidebar-header {
	padding: 18px 20px;
	font-size: 15px;
	font-weight: bold;
	color: #303133;
	border-bottom: 1px solid #ebeef5;
	display: flex;
	align-items: center;
	gap: 8px;
	background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
	color: #fff;
	border-radius: 4px 0 0 0;
}

.sidebar-header i {
	font-size: 18px;
}

.sidebar-body {
	flex: 1;
	padding: 8px 0;
	overflow-y: auto;
}

.group-item {
	display: flex;
	align-items: center;
	padding: 12px 16px;
	cursor: pointer;
	transition: all 0.2s;
	border-left: 3px solid transparent;
	gap: 10px;
}

.group-item:hover {
	background: #f5f7fa;
}

.group-item.active {
	background: #ecf5ff;
}

/* 颜色主题 */
.group-item.color-0 .group-item-icon i { color: #f56c6c; }
.group-item.color-0.active { border-left-color: #f56c6c; background: #fef0f0; }
.group-item.color-1 .group-item-icon i { color: #67c23a; }
.group-item.color-1.active { border-left-color: #67c23a; background: #f0f9eb; }
.group-item.color-2 .group-item-icon i { color: #e6a23c; }
.group-item.color-2.active { border-left-color: #e6a23c; background: #fdf6ec; }
.group-item.color-3 .group-item-icon i { color: #409eff; }
.group-item.color-3.active { border-left-color: #409eff; background: #ecf5ff; }
.group-item.color-4 .group-item-icon i { color: #909399; }
.group-item.color-4.active { border-left-color: #909399; background: #f4f4f5; }

.group-item-icon {
	width: 34px;
	height: 34px;
	border-radius: 8px;
	background: #f5f7fa;
	display: flex;
	align-items: center;
	justify-content: center;
	flex-shrink: 0;
}

.group-item-icon i {
	font-size: 18px;
}

.group-item-info {
	flex: 1;
	display: flex;
	flex-direction: column;
	min-width: 0;
}

.group-name {
	font-size: 14px;
	font-weight: 500;
	color: #303133;
	white-space: nowrap;
	overflow: hidden;
	text-overflow: ellipsis;
}

.group-count {
	font-size: 11px;
	color: #909399;
	margin-top: 2px;
}

.active-arrow {
	color: #409eff;
	font-size: 12px;
}

.sidebar-loading {
	text-align: center;
	color: #909399;
	font-size: 13px;
	padding: 20px;
}

/* ===== 右侧内容 ===== */
.auth-content {
	flex: 1;
	min-width: 0;
	display: flex;
	flex-direction: column;
	background: #fff;
	border-radius: 0 4px 4px 0;
	overflow: hidden;
}

.content-header {
	display: flex;
	justify-content: space-between;
	align-items: center;
	padding: 14px 20px;
	border-bottom: 1px solid #ebeef5;
	background: #fafafa;
}

.header-left {
	display: flex;
	align-items: center;
	gap: 10px;
}

.current-group-label {
	font-size: 15px;
	font-weight: bold;
	color: #303133;
	display: flex;
	align-items: center;
	gap: 6px;
}

.current-group-label i {
	color: #409eff;
	font-size: 16px;
}

.header-right {
	display: flex;
	gap: 8px;
}

/* 表格区域 */
.table-wrap {
	flex: 1;
	padding: 16px 20px 0;
	overflow: auto;
}

.mod-name {
	font-weight: 500;
	color: #303133;
}

.path-text {
	font-family: monospace;
	font-size: 12px;
	background: #f5f7fa;
	padding: 2px 6px;
	border-radius: 3px;
	color: #606266;
}

.perm-tags {
	display: flex;
	gap: 3px;
	justify-content: center;
	flex-wrap: wrap;
}

/* 分页/底部统计 */
.pagination-wrap {
	padding: 12px 20px;
	border-top: 1px solid #ebeef5;
	text-align: right;
	background: #fafafa;
}

.count-info {
	font-size: 13px;
	color: #606266;
}

/* 模块分组 */
.mod-group {
	margin-bottom: 2px;
}

.mod-group-header {
	display: flex;
	align-items: center;
	gap: 8px;
	padding: 8px 12px;
	background: #f5f7fa;
	border-left: 4px solid #409eff;
	cursor: pointer;
	user-select: none;
	transition: background 0.2s;
}

.mod-group-header:hover {
	background: #ecf5ff;
}

.mod-group-toggle {
	color: #409eff;
	font-size: 13px;
	width: 16px;
}

.mod-group-name {
	font-size: 14px;
	font-weight: 600;
	color: #303133;
}

.mod-group-count {
	flex-shrink: 0;
}

.mod-group-line {
	flex: 1;
	height: 1px;
	background: #dcdfe6;
	margin-left: 8px;
}

/* 组名编辑按钮：悬浮时才显示 */
.mod-name-edit-btn {
	opacity: 0;
	transition: opacity 0.2s;
	padding: 0 4px;
	color: #909399 !important;
}

.mod-group-header:hover .mod-name-edit-btn {
	opacity: 1;
}
</style>
