<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
							<el-col v-if="$check_field('get','pet_name') || $check_field('add','pet_name') || $check_field('set','pet_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物名称" prop="pet_name">
															<el-input id="pet_name" v-model="form['pet_name']" placeholder="请输入宠物名称"
							  v-if="(form['application_for_adoption_id'] && $check_field('set','pet_name')) || (!form['application_for_adoption_id'] && $check_field('add','pet_name'))" :disabled="disabledObj['pet_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_name')">{{form['pet_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_species') || $check_field('add','pet_species') || $check_field('set','pet_species')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物种类" prop="pet_species">
															<el-input id="pet_species" v-model="form['pet_species']" placeholder="请输入宠物种类"
							  v-if="(form['application_for_adoption_id'] && $check_field('set','pet_species')) || (!form['application_for_adoption_id'] && $check_field('add','pet_species'))" :disabled="disabledObj['pet_species_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_species')">{{form['pet_species']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_age') || $check_field('add','pet_age') || $check_field('set','pet_age')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物年龄" prop="pet_age">
															<el-input id="pet_age" v-model="form['pet_age']" placeholder="请输入宠物年龄"
							  v-if="(form['application_for_adoption_id'] && $check_field('set','pet_age')) || (!form['application_for_adoption_id'] && $check_field('add','pet_age'))" :disabled="disabledObj['pet_age_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_age')">{{form['pet_age']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_weight') || $check_field('add','pet_weight') || $check_field('set','pet_weight')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物体重" prop="pet_weight">
															<el-input id="pet_weight" v-model="form['pet_weight']" placeholder="请输入宠物体重"
							  v-if="(form['application_for_adoption_id'] && $check_field('set','pet_weight')) || (!form['application_for_adoption_id'] && $check_field('add','pet_weight'))" :disabled="disabledObj['pet_weight_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_weight')">{{form['pet_weight']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','ordinary_users') || $check_field('add','ordinary_users') || $check_field('set','ordinary_users')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="普通用户" prop="ordinary_users">
																					<div v-if="user_group !== '管理员'">
							{{ get_user_session_ordinary_users(form['ordinary_users']) }}
							<el-select v-if="(form['application_for_adoption_id'] && $check_field('set','ordinary_users')) || (!form['application_for_adoption_id'] && $check_field('add','ordinary_users'))" id="ordinary_users" v-model="form['ordinary_users']" :disabled="disabledObj['ordinary_users_isDisabled']">
								<el-option v-for="o in list_user_ordinary_users" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
										   :value="o['user_id']">
								</el-option>
							</el-select>
							<el-select v-else-if="$check_field('get','ordinary_users')" id="ordinary_users" v-model="form['ordinary_users']" :disabled="true">
								<el-option v-for="o in list_user_ordinary_users" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
										   :value="o['user_id']">
								</el-option>
							</el-select>
						</div>
						<el-select v-else id="ordinary_users" v-model="form['ordinary_users']" :disabled="disabledObj['ordinary_users_isDisabled']">
							<el-option v-for="o in list_user_ordinary_users" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
									   :value="o['user_id']">
							</el-option>
						</el-select>
																</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','user_name') || $check_field('add','user_name') || $check_field('set','user_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="用户姓名" prop="user_name">
															<el-input id="user_name" v-model="form['user_name']" placeholder="请输入用户姓名"
							  v-if="(form['application_for_adoption_id'] && $check_field('set','user_name')) || (!form['application_for_adoption_id'] && $check_field('add','user_name'))" :disabled="disabledObj['user_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','user_name')">{{form['user_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','application_time') || $check_field('add','application_time') || $check_field('set','application_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="申请时间" prop="application_time">
											<el-date-picker :disabled="disabledObj['application_time_isDisabled']" v-if="(form['application_for_adoption_id'] && $check_field('set','application_time')) || (!form['application_for_adoption_id'] && $check_field('add','application_time'))" id="application_time"
						v-model="form['application_time']" type="datetime" placeholder="选择日期时间">
					</el-date-picker>
					<div v-else-if="$check_field('get','application_time')">{{form['application_time']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','application_remarks') || $check_field('add','application_remarks') || $check_field('set','application_remarks')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="申请备注" prop="application_remarks">
															<el-input id="application_remarks" v-model="form['application_remarks']" placeholder="请输入申请备注"
							  v-if="(form['application_for_adoption_id'] && $check_field('set','application_remarks')) || (!form['application_for_adoption_id'] && $check_field('add','application_remarks'))" :disabled="disabledObj['application_remarks_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','application_remarks')">{{form['application_remarks']}}</div>
											</el-form-item>
			</el-col>
								<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="审核状态" prop="examine_state">
					<el-select id="examine_state" v-model="form['examine_state']"
						v-if="(form['examine_state'] && $check_examine()) || (!form['examine_state'] && $check_examine())" :disabled="true">
						<el-option key="未审核" label="未审核" value="未审核"></el-option>
						<el-option key="已通过" label="已通过" value="已通过"></el-option>
						<el-option key="未通过" label="未通过" value="未通过"></el-option>
					</el-select>
					<div v-else>{{form["examine_state"]}}</div>
				</el-form-item>
			</el-col>
					<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="审核回复" prop="examine_reply">
					<el-input id="examine_reply" v-model="form['examine_reply']" placeholder="请输入审核回复"
						v-if="(form['examine_reply'] && $check_examine()) || (!form['examine_reply'] && $check_examine())" :disabled="true"></el-input>
					<div v-else>{{form["examine_reply"]}}</div>
				</el-form-item>
			</el-col>
	
	
	
		
		
	
	
	
		
		
	
		</el-row>
			<el-col v-if="user_group === '管理员'" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="负责商家">
					<span>{{ get_shop_name(get_shop_manager_by_pet_name(form['pet_name'])) }}</span>
				</el-form-item>
			</el-col>
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/application_for_adoption/view','set') || $check_action('/application_for_adoption/view','add') || $check_option('/application_for_adoption/table','examine')">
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
				field: "application_for_adoption_id",
				url_add: "~/api/application_for_adoption/add?",
				url_set: "~/api/application_for_adoption/set?",
				url_get_obj: "~/api/application_for_adoption/get_obj?",
				url_upload: "~/api/application_for_adoption/upload?",

				query: {
					"application_for_adoption_id": 0,
				},

				form: {
					"pet_name": '',
					"pet_species": '',
					"pet_age": '',
					"pet_weight": '',
					"ordinary_users": 0,
					"user_name": '',
					"application_time": '',
					"application_remarks": '',
					"examine_state": "未审核",
					"examine_reply": "",
					"application_for_adoption_id": 0,
				},
				disabledObj: {
					"pet_name_isDisabled": false,
					"pet_species_isDisabled": false,
					"pet_age_isDisabled": false,
					"pet_weight_isDisabled": false,
					"ordinary_users_isDisabled": false,
					"user_name_isDisabled": false,
					"application_time_isDisabled": false,
					"application_remarks_isDisabled": false,
				},

				// 用户列表
				list_user_ordinary_users: [],
				// 用户组
				group_user_ordinary_users: "",
				// 商家用户列表
				list_user_shop_manager: [],
				// 宠物信息列表（通过宠物名查分类）
				list_pet_information: [],
				// 宠物分类列表
				list_pet_classification: [],
			}
		},
		methods: {
			/**
			 * 获取普通用户用户列表
			 */
			async get_list_user_ordinary_users() {
				var json = await this.$get("~/api/user/get_list?user_group=普通用户");
				if (json.result && json.result.list) {
					this.list_user_ordinary_users = json.result.list;
				} else if (json.error) {
					console.error(json.error);
				}
			},
			/**
			 * 获取普通用户用户组
			 */
			async get_group_user_ordinary_users() {
				this.form["ordinary_users"] = this.user.user_id;
				var json = await this.$get("~/api/user_group/get_obj?name=普通用户");
				if (json.result && json.result.obj) {
					this.group_user_ordinary_users = json.result.obj;
				} else if (json.error) {
					console.error(json.error);
				}
			},
			get_user_session_ordinary_users(id) {
				var _this = this;
				var user_id = { "user_id": id };
				var url = "~/api/" + _this.group_user_ordinary_users.source_table + "/get_obj?";
				this.$get(url, user_id, function(res) {
					if (res.result && res.result.obj) {
						var arr = [];
						for (let key in res.result.obj) { arr.push(key); }
						var arrForm = [];
						for (let key in _this.form) { arrForm.push(key); }
						_this.form["ordinary_users"] = id;
						_this.disabledObj['ordinary_users_isDisabled'] = true;
						for (var i = 0; i < arr.length; i++) {
							if (arr[i] !== 'examine_state' && arr[i] !== 'examine_reply') {
								for (var j = 0; j < arrForm.length; j++) {
									if (arr[i] === arrForm[j]) {
										if (arr[i] !== "ordinary_users") {
											_this.form[arrForm[j]] = res.result.obj[arr[i]];
											_this.disabledObj[arrForm[j] + '_isDisabled'] = true;
											break;
										} else {
											_this.disabledObj[arrForm[j] + '_isDisabled'] = true;
										}
									}
								}
							}
						}
					}
				});
			},
			get_user_ordinary_users(id) {
				var obj = this.list_user_ordinary_users.getObj({ "user_id": id });
				var ret = "";
				if (obj) {
					ret = obj.nickname ? obj.nickname : obj.username;
				}
				return ret;
			},
			// 根据宠物名称查找关联商家ID（pet_name → pet_information.pet_classification → pet_classification.shop_manager）
			get_shop_manager_by_pet_name(pet_name) {
				if (!pet_name) return 0;
				var petObj = this.list_pet_information.find(o => o && o['pet_name'] === pet_name);
				if (!petObj) return 0;
				var classObj = this.list_pet_classification.find(
					o => o && o['pet_classification'] === petObj['pet_classification']
				);
				return classObj ? classObj['shop_manager'] : 0;
			},
			async get_list_user_shop_manager() {
				var json = await this.$get("~/api/user/get_list?user_group=普通管理员");
				if (json.result && json.result.list) {
					this.list_user_shop_manager = json.result.list;
				}
			},
			get_shop_name(id) {
				var obj = this.list_user_shop_manager.getObj({ "user_id": id });
				if (obj) return obj.nickname + "-" + obj.username;
				return '';
			},
			async get_list_pet_information() {
				var json = await this.$get("~/api/pet_information/get_list?");
				if (json.result && json.result.list) {
					this.list_pet_information = json.result.list;
				}
			},
			async get_list_pet_classification() {
				var json = await this.$get("~/api/pet_classification/get_list?");
				if (json.result && json.result.list) {
					this.list_pet_classification = json.result.list;
				}
			},
			/**
			 * 获取对象之前
			 */
			get_obj_before(param) {
				var form = "";
				form = $.db.get("form");
				if (form != null) {
					if ("examine_state" in form) { delete form.examine_state; }
					if ("examine_reply" in form) { delete form.examine_reply; }
				}
				$.push(this.form, form);
				if (this.form && form) {
					Object.keys(this.form).forEach(key => {
						Object.keys(form).forEach(dbKey => {
							if (key === dbKey) {
								this.disabledObj[key + '_isDisabled'] = true;
								this.form[key] = form[dbKey];
							}
							if (dbKey === "source_table") this.form['source_table'] = form[dbKey];
							if (dbKey === "source_id") this.form['source_id'] = form[dbKey];
							if (dbKey === "source_user_id") this.form['source_user_id'] = form[dbKey];
						});
					});
				}
				if (this.form["application_time"] && this.form["application_time"].indexOf("-") === -1) {
					this.form["application_time"] = this.$toTime(parseInt(this.form["application_time"]), "yyyy-MM-dd hh:mm:ss");
				}
				$.db.del("form");
				return param;
			},
			/**
			 * 获取对象之后
			 */
			get_obj_after(json, func) {
				if (this.form["application_time"] === "0000-00-00 00:00:00") {
					this.form["application_time"] = null;
				}
				if (parseInt(this.form["application_time"]) > 9999) {
					this.form["application_time"] = this.$toTime(parseInt(this.form["application_time"]), "yyyy-MM-dd hh:mm:ss");
				}
			},
			async submit(param, func) {
				if (!param) { param = this.form; }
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
			submit_check(param) {
				if (!param.application_time) { return "申请时间不能为空"; }
				return null;
			},
			is_view() {
				var bl = false;
				if (!bl) { bl = this.$check_action('/application_for_adoption/table', 'add'); }
				if (!bl) { bl = this.$check_action('/application_for_adoption/table', 'set'); }
				if (!bl) { bl = this.$check_action('/application_for_adoption/view', 'add'); }
				if (!bl) { bl = this.$check_action('/application_for_adoption/view', 'set'); }
				if (!bl) { bl = this.$check_action('/application_for_adoption/view', 'get'); }
				return bl;
			},
			uploadimg(param) {
				this.uploadFile(param.file, "avatar");
			},
		},
		created() {
			this.get_list_user_shop_manager();
			this.get_list_user_ordinary_users();
			this.get_group_user_ordinary_users();
			this.get_list_pet_information();
			this.get_list_pet_classification();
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

	.avatar-uploader .el-upload:hover {
		border-color: #409EFF;
	}

	.avatar-uploader-icon {
		font-size: 28px;
		color: #8c939d;
		width: 178px;
		height: 178px;
		line-height: 178px;
		text-align: center;
	}

	.avatar {
		width: 178px;
		height: 178px;
		display: block;
	}
	
	.img_multiple{
		overflow: hidden;
	}
	.img_multiple .img_block{
		float: left;
		margin-right: 5px;
		margin-bottom: 5px;
		position: relative;
	}
	.img_multiple .img_block img{
		height: 100px;
		width: auto;
	}
	.img_multiple .img_del{
		position: absolute;
		top: 5px;
		right: 5px;
		width: 20px;
		height: 20px;
		background: #0000008a;
		color: #fff;
		line-height: 20px;
		text-align: center;
		border-radius: 100%;
		cursor: pointer;
	}




	
</style>
