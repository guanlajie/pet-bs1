<template>
	<el-main class="bg view_wrap">
		<!-- 页面标题 -->
		<div class="page-header">
			<h2>{{ form.auth_id ? '编辑菜单' : '添加菜单' }}</h2>
			<el-tag v-if="form.auth_id" type="info">ID: {{ form.auth_id }}</el-tag>
			<!-- 菜单类型预览 -->
			<el-tag v-if="isAdminMenu" type="danger" effect="dark" class="menu-type-tag">
				<i class="el-icon-s-tools"></i> 后台管理菜单
			</el-tag>
			<el-tag v-else type="success" effect="dark" class="menu-type-tag">
				<i class="el-icon-user"></i> 前端用户菜单
			</el-tag>
		</div>

		<el-form label-position="right" :model="form" class="form p_4" label-width="120" :rules="rules" ref="form">
			
			<!-- 基本信息卡片 -->
			<el-card class="form-card">
				<div slot="header">
					<i class="el-icon-info"></i>
					<span>基本信息</span>
				</div>
				<el-row :gutter="20">
					<el-col :xs="24" :sm="12" :lg="8">
						<el-form-item label="模块名称" prop="mod_name">
							<el-input v-model="form.mod_name" placeholder="如：普通用户、课程信息">
								<template slot="append">管理</template>
							</el-input>
							<div class="form-tip">用于菜单分组显示</div>
						</el-form-item>
					</el-col>
					<el-col :xs="24" :sm="12" :lg="8">
						<el-form-item label="页面标题" prop="page_title">
							<el-input v-model="form.page_title" placeholder="如：普通用户列表"></el-input>
							<div class="form-tip">页面显示的标题</div>
						</el-form-item>
					</el-col>
					<el-col :xs="24" :sm="12" :lg="8">
						<el-form-item label="表名" prop="table_name">
							<el-input v-model="form.table_name" placeholder="如：ordinary_user">
								<template slot="prepend">
									<i class="el-icon-s-data"></i>
								</template>
							</el-input>
							<div class="form-tip">数据库表名（英文）</div>
						</el-form-item>
					</el-col>
				</el-row>
			</el-card>

			<!-- 路由配置卡片 -->
			<el-card class="form-card" :class="isAdminMenu ? 'admin-card' : 'user-card'">
				<div slot="header">
					<i class="el-icon-link"></i>
					<span>路由配置</span>
					<el-tag v-if="isAdminMenu" type="danger" size="mini" class="header-tag">后台管理</el-tag>
					<el-tag v-else type="success" size="mini" class="header-tag">前端用户</el-tag>
				</div>
				<el-row :gutter="20">
					<el-col :xs="24" :sm="12" :lg="8">
						<el-form-item label="访问路径" prop="path">
							<el-input v-model="form.path" placeholder="如：/ordinary_user/table" @change="onPathChange">
								<template slot="prepend">#</template>
							</el-input>
							<div class="form-tip">
								<span v-if="isAdminMenu" class="tip-admin">
									<i class="el-icon-s-tools"></i> 后台管理路径，以 /table 或 /view 结尾
								</span>
								<span v-else class="tip-user">
									<i class="el-icon-user"></i> 前端用户路径，以 /list 或 /details 结尾
								</span>
							</div>
						</el-form-item>
					</el-col>
					<el-col :xs="24" :sm="12" :lg="8">
						<el-form-item label="用户组" prop="user_group">
							<el-select v-model="form.user_group" placeholder="选择用户组" style="width: 100%" v-loading="loading_user_group">
								<el-option
									v-for="group in list_user_group"
									:key="group.name"
									:label="group.name"
									:value="group.name"
								>
									<span style="float: left">{{ group.name }}</span>
									<span style="float: right; color: #8492a6; font-size: 13px">{{ group.description }}</span>
								</el-option>
							</el-select>
							<div class="form-tip">选择可以访问此菜单的用户组</div>
						</el-form-item>
					</el-col>
					<el-col :xs="24" :sm="12" :lg="8">
						<el-form-item label="父级菜单">
							<el-input v-model="form.parent" placeholder="留空为顶级菜单">
								<template slot="prepend">
									<i class="el-icon-folder"></i>
								</template>
							</el-input>
							<div class="form-tip">填写模块名称作为子菜单</div>
						</el-form-item>
					</el-col>
				</el-row>
				<el-row :gutter="20">
					<el-col :xs="24" :sm="12" :lg="8">
						<el-form-item label="排序号">
							<el-input-number v-model="form.parent_sort" :min="0" :max="999" style="width: 100%"></el-input-number>
							<div class="form-tip">数字越小越靠前</div>
						</el-form-item>
					</el-col>
					<el-col :xs="24" :sm="12" :lg="8">
						<el-form-item label="打开方式">
							<el-select v-model="form.mode" placeholder="选择打开方式" style="width: 100%">
								<el-option label="新标签页 (_blank)" value="_blank"></el-option>
								<el-option label="当前页 (_self)" value="_self"></el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :xs="24" :sm="12" :lg="8">
						<el-form-item label="表格导航">
							<el-input v-model="form.table_nav" placeholder="0或1"></el-input>
						</el-form-item>
					</el-col>
				</el-row>
			</el-card>

			<!-- 权限配置卡片 -->
			<el-card class="form-card">
				<div slot="header">
					<i class="el-icon-key"></i>
					<span>权限配置</span>
				</div>
				<el-form-item label="操作权限">
					<div class="permission-box">
						<el-checkbox v-model="form.get" border>
							<i class="el-icon-view"></i> 查看
						</el-checkbox>
						<el-checkbox v-model="form.add" border>
							<i class="el-icon-plus"></i> 添加
						</el-checkbox>
						<el-checkbox v-model="form.del" border>
							<i class="el-icon-delete"></i> 删除
						</el-checkbox>
						<el-checkbox v-model="form.set" border>
							<i class="el-icon-edit"></i> 修改
						</el-checkbox>
					</div>
				</el-form-item>
			</el-card>

			<!-- 字段配置卡片 -->
			<el-card class="form-card">
				<div slot="header">
					<i class="el-icon-s-operation"></i>
					<span>字段配置</span>
					<el-tooltip content="控制用户在添加、修改、查看时能看到哪些字段">
						<i class="el-icon-question" style="color: #909399; margin-left: 5px;"></i>
					</el-tooltip>
				</div>
				<el-row :gutter="20">
					<el-col :xs="24" :sm="12" :lg="8">
						<el-form-item label="添加字段">
							<el-input type="textarea" :rows="3" v-model="form.field_add" placeholder="username,nickname,avatar"></el-input>
							<div class="form-tip">添加页面显示的字段，逗号分隔</div>
						</el-form-item>
					</el-col>
					<el-col :xs="24" :sm="12" :lg="8">
						<el-form-item label="修改字段">
							<el-input type="textarea" :rows="3" v-model="form.field_set" placeholder="username,nickname,avatar"></el-input>
							<div class="form-tip">修改页面显示的字段，逗号分隔</div>
						</el-form-item>
					</el-col>
					<el-col :xs="24" :sm="12" :lg="8">
						<el-form-item label="查看字段">
							<el-input type="textarea" :rows="3" v-model="form.field_get" placeholder="username,nickname,avatar"></el-input>
							<div class="form-tip">详情页面显示的字段，逗号分隔</div>
						</el-form-item>
					</el-col>
				</el-row>
			</el-card>

			<!-- 高级配置卡片 -->
			<el-card class="form-card">
				<div slot="header">
					<i class="el-icon-setting"></i>
					<span>高级配置</span>
				</div>
				<el-row :gutter="20">
					<el-col :xs="24" :sm="12" :lg="8">
						<el-form-item label="位置">
							<el-input v-model="form.position" placeholder="top或其他"></el-input>
						</el-form-item>
					</el-col>
				</el-row>
				<el-form-item label="选项配置">
					<el-input type="textarea" :rows="6" v-model="form.option" placeholder='{
  "can_show_comment": true,
  "can_comment": true,
  "examine": true,
  "pay": true
}'></el-input>
					<div class="form-tip">JSON格式，常用选项：can_show_comment(显示评论)、can_comment(允许评论)、examine(审核)、pay(支付)</div>
				</el-form-item>
			</el-card>
		</el-form>

		<!-- 底部按钮 -->
		<div class="btn_wrap">
			<el-button type="primary" size="medium" icon="el-icon-check" @click="submit()">保存</el-button>
			<el-button size="medium" icon="el-icon-close" @click="cancel()">返回</el-button>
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
				url_get_obj: "~/api/auth/get_obj?",
				url_add: "~/api/auth/add?",
				url_set: "~/api/auth/set?",

				query: {
					auth_id: ""
				},
				
				list_user_group: [],
				loading_user_group: false,

				form: {
					auth_id: "",
					mod_name: "",
					page_title: "",
					table_name: "",
					path: "",
					user_group: "管理员",
					parent: "",
					parent_sort: 0,
					mode: "_blank",
					table_nav: "0",
					get: true,
					add: true,
					del: true,
					set: true,
					field_add: "",
					field_set: "",
					field_get: "",
					position: "",
					option: "{}"
				},

				rules: {
					mod_name: [
						{ required: true, message: '请输入模块名称', trigger: 'blur' }
					],
					page_title: [
						{ required: true, message: '请输入页面标题', trigger: 'blur' }
					],
					table_name: [
						{ required: true, message: '请输入表名', trigger: 'blur' }
					],
					path: [
						{ required: true, message: '请输入路径', trigger: 'blur' }
					],
					user_group: [
						{ required: true, message: '请选择用户组', trigger: 'change' }
					]
				}
			}
		},
		computed: {
			// 判断是否为后台管理菜单
			isAdminMenu() {
				if (!this.form.path) return true; // 默认后台
				const path = this.form.path.toLowerCase();
				if (path.endsWith('/list') || path.endsWith('/details')) {
					return false;
				}
				if (path.endsWith('/table') || path.endsWith('/view')) {
					return true;
				}
				return this.form.user_group === '管理员';
			}
		},
		methods: {
			async get_list_user_group() {
				this.loading_user_group = true;
				var json = await this.$get("~/api/user_group/get_list?");
				this.loading_user_group = false;
				if (json.result && json.result.list) {
					this.list_user_group = json.result.list;
				} else if (json.error) {
					console.error(json.error);
				}
			},
			submit_check() {
				// 验证JSON格式
				if (this.form.option) {
					try {
						JSON.parse(this.form.option);
					} catch (e) {
						return "选项配置必须是有效的JSON格式";
					}
				}
				return null;
			},
			onPathChange(val) {
				// 路径变化时自动提示
				const path = val.toLowerCase();
				if (path.endsWith('/list') || path.endsWith('/details')) {
					this.$message.info('检测到前端用户路径，将归类为前端菜单');
				} else if (path.endsWith('/table') || path.endsWith('/view')) {
					this.$message.info('检测到后台管理路径，将归类为后台菜单');
				}
			},
			get_obj_after(json) {
				if (json.result && json.result.obj) {
					this.form = json.result.obj;
					// 确保布尔值正确
					this.form.get = !!this.form.get;
					this.form.add = !!this.form.add;
					this.form.del = !!this.form.del;
					this.form.set = !!this.form.set;
					// 确保option是字符串
					if (typeof this.form.option === 'object') {
						this.form.option = JSON.stringify(this.form.option, null, 2);
					}
				}
			}
		},
		created() {
			if (this.$route.query.auth_id) {
				this.query.auth_id = this.$route.query.auth_id;
			}
			this.get_list_user_group();
		}
	}
</script>

<style type="text/css">
	.page-header {
		display: flex;
		align-items: center;
		gap: 15px;
		margin-bottom: 20px;
		padding: 0 20px;
	}
	.page-header h2 {
		margin: 0;
		font-size: 20px;
		color: #303133;
	}
	.menu-type-tag {
		margin-left: auto;
		font-size: 14px;
		padding: 8px 15px;
	}
	.form-card {
		margin-bottom: 20px;
		border: 2px solid transparent;
		transition: all 0.3s;
	}
	.form-card.admin-card {
		border-color: #fde2e2;
	}
	.form-card.user-card {
		border-color: #e2f3d9;
	}
	.form-card .el-card__header {
		background: #f5f7fa;
		font-weight: bold;
		color: #303133;
		display: flex;
		align-items: center;
		gap: 10px;
	}
	.form-card .el-card__header i {
		margin-right: 5px;
		color: #409EFF;
	}
	.form-card .el-card__header .header-tag {
		margin-left: auto;
	}
	.form-tip {
		font-size: 12px;
		color: #909399;
		margin-top: 5px;
		line-height: 1.4;
	}
	.form-tip .tip-admin {
		color: #f56c6c;
	}
	.form-tip .tip-user {
		color: #67c23a;
	}
	.permission-box {
		display: flex;
		gap: 15px;
		flex-wrap: wrap;
	}
	.permission-box .el-checkbox {
		margin-right: 0;
		padding: 8px 15px;
	}
	.permission-box .el-checkbox.is-checked {
		background: #ecf5ff;
		border-color: #409EFF;
	}
	.btn_wrap {
		margin-top: 30px;
		padding-left: 120px;
		padding-bottom: 30px;
	}
	.btn_wrap .el-button {
		margin-right: 15px;
		padding: 12px 30px;
	}
</style>
