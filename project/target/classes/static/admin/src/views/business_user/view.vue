<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce">

			<!-- 账号信息 -->
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="账号" prop="username">
					<span v-if="obj.username">{{ obj.username }}</span>
					<el-input v-else v-model="form.username" placeholder="请输入账号"></el-input>
				</el-form-item>
			</el-col>

			<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="密码" prop="password">
					<el-input type="password" v-model="form.password"
						:placeholder="obj.username ? '留空则不修改密码' : '请输入密码'"
						show-password></el-input>
				</el-form-item>
			</el-col>

			<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="昵称" prop="nickname">
					<el-input v-model="form.nickname" placeholder="请输入昵称"></el-input>
				</el-form-item>
			</el-col>

			<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="状态" prop="state">
					<el-select :disabled="user_group!=='管理员'" v-model="form.state" placeholder="请选择">
						<el-option v-for="group in list_user_state" :key="group.value" :label="group.name" :value="group.value"></el-option>
					</el-select>
				</el-form-item>
			</el-col>

			<!-- 店铺字段 -->
			<el-col v-if="user_group=='管理员' || $check_field('get','shop_name') || $check_field('add','shop_name') || $check_field('set','shop_name')"
				:xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="店铺名称" prop="shop_name">
					<el-input id="shop_name" v-model="form_sub['shop_name']" placeholder="请输入店铺名称"
						v-if="(form_sub['shop_info_id'] && (user_group=='管理员' || $check_field('set','shop_name'))) || (!form_sub['shop_info_id'] && (user_group=='管理员' || $check_field('add','shop_name')))"></el-input>
					<div v-else-if="user_group=='管理员' || $check_field('get','shop_name')">{{ form_sub['shop_name'] }}</div>
				</el-form-item>
			</el-col>

			<el-col v-if="user_group=='管理员' || $check_field('get','shop_address') || $check_field('add','shop_address') || $check_field('set','shop_address')"
				:xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="店铺地址" prop="shop_address">
					<el-input id="shop_address" v-model="form_sub['shop_address']" placeholder="请输入店铺地址"
						v-if="(form_sub['shop_info_id'] && (user_group=='管理员' || $check_field('set','shop_address'))) || (!form_sub['shop_info_id'] && (user_group=='管理员' || $check_field('add','shop_address')))"></el-input>
					<div v-else-if="user_group=='管理员' || $check_field('get','shop_address')">{{ form_sub['shop_address'] }}</div>
				</el-form-item>
			</el-col>

			<el-col v-if="user_group=='管理员' || $check_field('get','contact_phone') || $check_field('add','contact_phone') || $check_field('set','contact_phone')"
				:xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="联系电话" prop="contact_phone">
					<el-input id="contact_phone" v-model="form_sub['contact_phone']" placeholder="请输入联系电话"
						v-if="(form_sub['shop_info_id'] && (user_group=='管理员' || $check_field('set','contact_phone'))) || (!form_sub['shop_info_id'] && (user_group=='管理员' || $check_field('add','contact_phone')))"></el-input>
					<div v-else-if="user_group=='管理员' || $check_field('get','contact_phone')">{{ form_sub['contact_phone'] }}</div>
				</el-form-item>
			</el-col>

			<el-col v-if="user_group=='管理员' || $check_field('get','examine_state') || $check_field('set','examine_state')"
				:xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="审核状态" prop="examine_state">
					<el-select v-model="form_sub['examine_state']"
						v-if="form_sub['shop_info_id'] && (user_group=='管理员' || $check_field('set','examine_state'))">
						<el-option label="已通过" value="已通过"></el-option>
						<el-option label="未审核" value="未审核"></el-option>
						<el-option label="已拒绝" value="已拒绝"></el-option>
					</el-select>
					<div v-else-if="user_group=='管理员' || $check_field('get','examine_state')">{{ form_sub['examine_state'] }}</div>
				</el-form-item>
			</el-col>

			<el-col v-if="user_group=='管理员' || $check_field('get','qualification') || $check_field('add','qualification') || $check_field('set','qualification')"
				:xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="资质证明" prop="qualification">
					<div v-if="(form_sub['shop_info_id'] && (user_group=='管理员' || $check_field('set','qualification'))) || (!form_sub['shop_info_id'] && (user_group=='管理员' || $check_field('add','qualification')))">
						<el-upload class="avatar-uploader" drag accept="image/gif, image/jpeg, image/png, image/jpg"
							action="" :http-request="uploadimg_qualification" :show-file-list="false">
							<img v-if="form_sub.qualification" :src="$fullUrl(form_sub.qualification)" class="avatar">
							<i v-else class="el-icon-plus avatar-uploader-icon"></i>
						</el-upload>
					</div>
					<div v-else-if="user_group=='管理员' || $check_field('get','qualification')">
						<img v-if="form_sub.qualification" :src="$fullUrl(form_sub.qualification)" class="avatar">
					</div>
				</el-form-item>
			</el-col>

			<el-col v-if="user_group=='管理员' || $check_field('get','service_intro') || $check_field('add','service_intro') || $check_field('set','service_intro')"
				:xs="24" :sm="24" :lg="24" class="el_form_item_warp">
				<el-form-item label="服务介绍" prop="service_intro">
					<el-input type="textarea" :rows="5" id="service_intro" v-model="form_sub['service_intro']" placeholder="请输入服务介绍"
						v-if="(form_sub['shop_info_id'] && (user_group=='管理员' || $check_field('set','service_intro'))) || (!form_sub['shop_info_id'] && (user_group=='管理员' || $check_field('add','service_intro')))"></el-input>
					<div v-else-if="user_group=='管理员' || $check_field('get','service_intro')" style="white-space:pre-wrap;">{{ form_sub['service_intro'] }}</div>
				</el-form-item>
			</el-col>

		</el-row>

		<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
			<el-form-item v-if="user_group=='管理员' || $check_action('/business_user/view','set') || $check_action('/business_user/view','add')">
				<el-button type="primary" @click="submit()">提交</el-button>
				<el-button @click="cancel()">取消</el-button>
			</el-form-item>
			<el-form-item v-else>
				<el-button @click="cancel()">返回</el-button>
			</el-form-item>
		</el-col>

		</el-form>
	</el-main>
</template>

<script>
	import mixin from "@/mixins/page.js";
	export default {
		mixins: [mixin],
		data() {
			return {
				field: "user_id",
				url_add: "~/api/user/register?",
				url_set: "~/api/user/set?",
				url_get_obj: "~/api/user/get_obj?",
				url_upload: "~/api/user/upload?",

				group_table: "shop_info",
				is_password: true,

				query: {
					"user_id": 0,
				},

				obj: {
					user_id: 0,
					username: '',
					nickname: '',
					password: '',
					avatar: '',
					user_group: "普通管理员",
					state: 1,
				},

				form: {
					user_id: 0,
					username: '',
					nickname: '',
					password: '',
					avatar: '',
					user_group: "普通管理员",
					state: 1,
				},

				form_sub: {
					"shop_info_id": 0,
					"shop_name": '',
					"shop_address": '',
					"service_intro": '',
					"qualification": '',
					"contact_phone": '',
					"examine_state": '未审核',
					"user_id": 0,
				},

				list_user_state: [{
					value: 1,
					name: "可用"
				}, {
					value: 2,
					name: "异常"
				}, {
					value: 3,
					name: "已冻结"
				}, {
					value: 4,
					name: "已注销"
				}],
			}
		},
		methods: {
			/**
			 * 获取对象之后（编辑模式：根据 user 对象联查 shop_info）
			 */
			get_obj_after(json, func) {
				var user = json.result.obj;
				this.is_password = user.password ? false : true;
				var user_id = user.user_id;
				this.$get("~/api/" + this.group_table + "/get_obj?", { user_id }, (res) => {
					if (res.result && res.result.obj) {
						var o = res.result.obj;
						delete o["create_time"];
						delete o["update_time"];
						this.form_sub = Object.assign(this.form_sub, o);
					} else if (res.error) {
						console.log(res.error);
					}
				});
			},

			async submit(param, func) {
				if (!param) {
					param = this.form;
				}
				param.avatar = param.avatar == "" ? "/api/upload/default_avatar.jpg" : param.avatar;
				// 编辑模式且密码为空，不提交密码字段
				if (param.user_id && !param.password) {
					delete param.password;
				}
				var pm = this.events("submit_before", Object.assign({}, param)) || param;
				var msg = await this.events("submit_check", pm);
				var ret;
				if (msg) {
					this.$toast(msg, 'danger');
				} else {
					ret = this.events("submit_main", pm, func);
				}
				return ret;
			},

			// 提交前校验
			async submit_check(param) {
				var ret = null;
				var { username, password, nickname, user_group } = param;

				if (!username) {
					ret = "账号不能为空";
				} else if (username.length > 16 || username.length < 5) {
					ret = "账号长度应为5到16个字符之间！";
				} else if (!param.user_id && !password) {
					ret = "密码不能为空!";
				} else if (password && (password.length > 16 || password.length < 5)) {
					ret = "密码长度应为5到16个字符之间！";
				} else if (nickname && (nickname.length > 12 || nickname.length < 2)) {
					ret = "昵称长度应为2个字符到12个字符之间";
				} else if (!user_group) {
					ret = "用户组不能为空!";
				}
				return ret;
			},

			// 提交成功后：联查 user 获取 user_id，再提交 shop_info
			submit_after(json, func) {
				var form = Object.assign({}, this.form);
				delete form.password;
				this.get_register(form);
			},

			// 查找注册后的 user 记录
			get_register(form) {
				var form_sub = this.form_sub;
				this.$get("~/api/user/get_obj?", form, (res) => {
					if (res.result && res.result.obj) {
						form_sub.user_id = res.result.obj.user_id;
						this.submit_sub(form_sub);
					} else if (res.error) {
						console.error(res.error);
						this.$toast(res.error.message, "error");
					}
				});
			},

			// 提交 shop_info 附加信息
			submit_sub(form_sub) {
				form_sub = this.events("submit_before", Object.assign({}, form_sub)) || form_sub;
				if (form_sub["shop_info_id"]) {
					this.$post("~/api/" + this.group_table + "/set?shop_info_id=" + form_sub["shop_info_id"], form_sub, (res) => {
						if (res.result) {
							this.$toast("修改成功!", "success");
							this.$router.go(-2);
						} else if (res.error) {
							console.error(res.error);
							this.$toast(res.error.message, "error");
						}
					});
				} else {
					this.$post("~/api/" + this.group_table + "/add?", form_sub, (res) => {
						if (res.result) {
							this.$toast("添加成功!", "success");
							this.$router.go(-2);
						} else if (res.error) {
							var user_id = form_sub["user_id"];
							this.$get("~/api/user/del?", { user_id });
							console.error(res.error);
							this.$toast(res.error.message, "error");
						}
					});
				}
			},

			is_view() {
				if (this.user_group == '管理员') return true;
				var bl = false;
				if (!bl) { bl = this.$check_action('/business_user/table', 'add'); }
				if (!bl) { bl = this.$check_action('/business_user/table', 'set'); }
				if (!bl) { bl = this.$check_action('/business_user/view', 'add'); }
				if (!bl) { bl = this.$check_action('/business_user/view', 'set'); }
				if (!bl) { bl = this.$check_action('/business_user/view', 'get'); }
				return bl;
			},

			uploadimg_qualification(param) {
				var _this = this;
				this.uploadFile(param.file, "qualification", function(url) {
					_this.form_sub.qualification = url;
				});
			},
		},
		created() {
			var user_id = this.$route.query.user_id;
			var shop_info_id = this.$route.query.shop_info_id;
			if (shop_info_id) {
				// 通过 shop_info_id 加载：先取 shop_info，再取关联的 user
				this.$get("~/api/shop_info/get_obj?", { shop_info_id }, (res) => {
					if (res.result && res.result.obj) {
						var o = res.result.obj;
						delete o["create_time"];
						delete o["update_time"];
						this.form_sub = Object.assign(this.form_sub, o);
						if (o.user_id) {
							this.$get("~/api/user/get_obj?", { user_id: o.user_id }, (userRes) => {
								if (userRes.result && userRes.result.obj) {
									var u = userRes.result.obj;
									this.obj = Object.assign(this.obj, u);
									this.form = Object.assign(this.form, {
										user_id: u.user_id,
										username: u.username,
										nickname: u.nickname,
										avatar: u.avatar,
										user_group: u.user_group,
										state: u.state,
									});
									this.is_password = u.password ? false : true;
								}
							});
						}
					}
				});
			} else if (user_id) {
				// 通过 user_id 加载
				this.$get("~/api/user/get_obj?", { user_id }, (userRes) => {
					if (userRes.result && userRes.result.obj) {
						var u = userRes.result.obj;
						this.obj = Object.assign(this.obj, u);
						this.form = Object.assign(this.form, {
							user_id: u.user_id,
							username: u.username,
							nickname: u.nickname,
							avatar: u.avatar,
							user_group: u.user_group,
							state: u.state,
						});
						this.is_password = u.password ? false : true;
						this.$get("~/api/shop_info/get_obj?", { user_id }, (res) => {
							if (res.result && res.result.obj) {
								var o = res.result.obj;
								delete o["create_time"];
								delete o["update_time"];
								this.form_sub = Object.assign(this.form_sub, o);
							}
						});
					}
				});
			}
		},
	}
</script>

<style>
	.avatar-uploader .el-upload {
		border: 1px dashed #d9d9d9;
		border-radius: 6px;
		cursor: pointer;
		position: relative;
		overflow: hidden;
	}
	.avatar-uploader .el-upload:hover { border-color: #409EFF; }
	.avatar-uploader-icon {
		font-size: 28px; color: #8c939d;
		width: 178px; height: 178px;
		line-height: 178px; text-align: center;
	}
	.avatar { width: 178px; height: 178px; display: block; }
</style>
