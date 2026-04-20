<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
							<el-col v-if="$check_field('get','ordinary_users') || $check_field('add','ordinary_users') || $check_field('set','ordinary_users')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="普通用户" prop="ordinary_users">
																					<div v-if="user_group !== '管理员'">
							{{ get_user_session_ordinary_users(form['ordinary_users']) }}
							<el-select v-if="(form['pet_foster_id'] && $check_field('set','ordinary_users')) || (!form['pet_foster_id'] && $check_field('add','ordinary_users'))" id="ordinary_users" v-model="form['ordinary_users']" :disabled="disabledObj['ordinary_users_isDisabled']">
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
							  v-if="(form['pet_foster_id'] && $check_field('set','user_name')) || (!form['pet_foster_id'] && $check_field('add','user_name'))" :disabled="disabledObj['user_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','user_name')">{{form['user_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_classification') || $check_field('add','pet_classification') || $check_field('set','pet_classification')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物分类" prop="pet_classification">
											<el-select id="pet_classification" v-model="form['pet_classification']" @change="on_pet_classification_change"						v-if="(form['pet_foster_id'] && $check_field('set','pet_classification')) || (!form['pet_foster_id'] && $check_field('add','pet_classification'))">
						<el-option v-for="o in list_pet_classification" :key="o['pet_classification']" :label="o['pet_classification']"
							:value="o['pet_classification']">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','pet_classification')">{{form['pet_classification']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_breed') || $check_field('add','pet_breed') || $check_field('set','pet_breed')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物品种" prop="pet_breed">
															<el-input id="pet_breed" v-model="form['pet_breed']" placeholder="请输入宠物品种"
							  v-if="(form['pet_foster_id'] && $check_field('set','pet_breed')) || (!form['pet_foster_id'] && $check_field('add','pet_breed'))" :disabled="disabledObj['pet_breed_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_breed')">{{form['pet_breed']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','foster_time') || $check_field('add','foster_time') || $check_field('set','foster_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="寄养时间" prop="foster_time">
											<el-date-picker :disabled="disabledObj['foster_time_isDisabled']" v-if="(form['pet_foster_id'] && $check_field('set','foster_time')) || (!form['pet_foster_id'] && $check_field('add','foster_time'))" id="foster_time"
						v-model="form['foster_time']" type="datetime" placeholder="选择日期时间">
					</el-date-picker>
					<div v-else-if="$check_field('get','foster_time')">{{form['foster_time']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','return_time') || $check_field('add','return_time') || $check_field('set','return_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="领回时间" prop="return_time">
											<el-date-picker :disabled="disabledObj['return_time_isDisabled']" v-if="(form['pet_foster_id'] && $check_field('set','return_time')) || (!form['pet_foster_id'] && $check_field('add','return_time'))" id="return_time"
						v-model="form['return_time']" type="datetime" placeholder="选择日期时间">
					</el-date-picker>
					<div v-else-if="$check_field('get','return_time')">{{form['return_time']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','foster_remarks') || $check_field('add','foster_remarks') || $check_field('set','foster_remarks')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="寄养备注" prop="foster_remarks">
															<el-input id="foster_remarks" v-model="form['foster_remarks']" placeholder="请输入寄养备注"
							  v-if="(form['pet_foster_id'] && $check_field('set','foster_remarks')) || (!form['pet_foster_id'] && $check_field('add','foster_remarks'))" :disabled="disabledObj['foster_remarks_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','foster_remarks')">{{form['foster_remarks']}}</div>
											</el-form-item>
			</el-col>

				<el-col v-if="$check_field('get','service_status') || $check_field('add','service_status') || $check_field('set','service_status')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
					<el-form-item label="服务状态" prop="service_status">
						<el-select id="service_status" v-model="form['service_status']"
							v-if="(form['pet_foster_id'] && $check_field('set','service_status')) || (!form['pet_foster_id'] && $check_field('add','service_status'))">
							<el-option v-for="o in list_service_status" :key="o" :label="o" :value="o"></el-option>
						</el-select>
						<div v-else-if="$check_field('get','service_status')">{{form['service_status']}}</div>
					</el-form-item>
				</el-col>
						
	
	
		
		
	
	
	
		
		
	
		</el-row>
			<el-col v-if="user_group === '管理员'" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="寄养商家">
					<span>{{ get_shop_name(get_shop_manager_by_classification(form['pet_classification'])) }}</span>
				</el-form-item>
			</el-col>
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/pet_foster/view','set') || $check_action('/pet_foster/view','add') || $check_option('/pet_foster/table','examine')">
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
				field: "pet_foster_id",
				url_add: "~/api/pet_foster/add?",
				url_set: "~/api/pet_foster/set?",
				url_get_obj: "~/api/pet_foster/get_obj?",
				url_upload: "~/api/pet_foster/upload?",

				query: {
					"pet_foster_id": 0,
				},

				form: {
								"ordinary_users": 0, // 普通用户
										"user_name":  '', // 用户姓名
										"pet_classification":  '', // 宠物分类
										"pet_breed":  '', // 宠物品种
										"foster_time":  '', // 寄养时间
										"return_time":  '', // 领回时间
										"foster_remarks":  '', // 寄养备注
								"shop_manager":  0, // 负责商家
								"service_status":  '待接单', // 服务状态
											"pet_foster_id": 0, // ID
															},
				disabledObj:{
								"ordinary_users_isDisabled": false,
										"user_name_isDisabled": false,
										"pet_classification_isDisabled": false,
										"pet_breed_isDisabled": false,
										"foster_time_isDisabled": false,
										"return_time_isDisabled": false,
										"foster_remarks_isDisabled": false,
								"shop_manager_isDisabled": false,
								"service_status_isDisabled": false,
										},

	
					// 用户列表
				list_user_ordinary_users: [],
						// 用户组
				group_user_ordinary_users: "",
					
									// 商家用户列表
				list_user_shop_manager: [],

				// 宠物分类选项列表
				list_pet_classification: [""],
				
				// 服务状态选项列表
				list_service_status: ['待接单', '已接单', '服务中', '已完成', '已取消'],
	
			
			
			
			
		
			}
		},
		methods: {

	
	
				/**
			 * 获取普通用户用户列表
			 */
			async get_list_user_ordinary_users() {
                var json = await this.$get("~/api/user/get_list?user_group=普通用户");
                if(json.result && json.result.list){
                    this.list_user_ordinary_users = json.result.list;
                }
                else if(json.error){
                    console.error(json.error);
                }
			},
					/**
			 * 获取普通用户用户组
			 */
			async get_group_user_ordinary_users() {
							this.form["ordinary_users"] = this.user.user_id;
							var json = await this.$get("~/api/user_group/get_obj?name=普通用户");
				if(json.result && json.result.obj){
					this.group_user_ordinary_users = json.result.obj;
				}
				else if(json.error){
					console.error(json.error);
				}
			},
			get_user_session_ordinary_users(id){
				var _this = this;
				var user_id = {"user_id":id}
				var url = "~/api/"+_this.group_user_ordinary_users.source_table+"/get_obj?"
				this.$get(url, user_id, function(res) {
					if (res.result && res.result.obj) {
						var arr = []
						for (let key in res.result.obj) {
							arr.push(key)
						}
						var arrForm = []
									for (let key in _this.form) {
							arrForm.push(key)
						}
												_this.form["ordinary_users"] = id
									_this.disabledObj['ordinary_users' + '_isDisabled'] = true
						for (var i=0;i<arr.length;i++){
						  if (arr[i]!=='examine_state' && arr[i]!=='examine_reply') {
							for (var j = 0; j < arrForm.length; j++) {
							  if (arr[i] === arrForm[j]) {
								if (arr[i] !== "ordinary_users") {
			                      _this.form[arrForm[j]] = res.result.obj[arr[i]]
			                      _this.disabledObj[arrForm[j] + '_isDisabled'] = true
								  break;
								} else {
								  _this.disabledObj[arrForm[j] + '_isDisabled'] = true
								}
							  }
							}
						  }
						}
					}
				});
			},
					get_user_ordinary_users(id){
				var obj = this.list_user_ordinary_users.getObj({"user_id":id});
				var ret = "";
				if(obj){
					if(obj.nickname){
						ret = obj.nickname;}
					else{
						ret = obj.username;
					}
				}
				return ret;
			},
			
	
			
				/**
			 * 获取宠物分类列表
			 */
			
						async get_list_pet_classification() {
				var url = "~/api/pet_classification/get_list?";
				var user_group = this.user.user_group;
				if (user_group === '普通管理员') {
					url += "shop_manager=" + this.user.user_id + "&";
				}
				var json = await this.$get(url);
				if(json.result && json.result.list && json.result.list.length > 0){
					this.list_pet_classification = json.result.list;
				} else if (user_group === '普通管理员') {
					// 商家无专属分类时，回退加载全部分类供选择
					var json2 = await this.$get("~/api/pet_classification/get_list?");
					if(json2.result && json2.result.list){
						this.list_pet_classification = json2.result.list;
					}
				}
				else if(json.error){
					console.error(json.error);
				}
				// 分类列表加载完后，若已有 pet_classification 则同步 shop_manager
				if (this.form['pet_classification']) {
					var sm = this.get_shop_manager_by_classification(this.form['pet_classification']);
					if (sm) {
						this.form['shop_manager'] = sm;
					}
				}
			},
								
			
	
			
	
			
	
			
	
		
			/**
			 * 获取对象之前
			 * @param {Object} param
			 */
			get_obj_before(param) {
				var form = "";
																				
				if(this.form && form){
					Object.keys(this.form).forEach(key => {
						Object.keys(form).forEach(dbKey => {
							// if(dbKey === "charging_standard"){
							// 	this.form['charging_rules'] = form[dbKey];
							// 	this.disabledObj['charging_rules_isDisabled'] = true;
							// };
							if(key === dbKey){
								this.disabledObj[key+'_isDisabled'] = true;
								this.form[key] = form[dbKey]
							}
							if(dbKey === "source_table"){
								this.form['source_table'] = form[dbKey];
							}
							if(dbKey === "source_id"){
								this.form['source_id'] = form[dbKey];
							}
							if(dbKey === "source_user_id"){
								this.form['source_user_id'] = form[dbKey];
							}
						})
					})
				}
									        if (this.form["foster_time"] && this.form["foster_time"].indexOf("-")===-1){
            this.form["foster_time"] = this.$toTime(parseInt(this.form["foster_time"]),"yyyy-MM-dd hh:mm:ss")
        }
			        if (this.form["return_time"] && this.form["return_time"].indexOf("-")===-1){
            this.form["return_time"] = this.$toTime(parseInt(this.form["return_time"]),"yyyy-MM-dd hh:mm:ss")
        }
								$.db.del("form");

				return param;
			},

			/**
			 * 获取对象之后
			 * @param {Object} json
			 * @param {Object} func
			 */
			get_obj_after(json, func){
																									if(this.form["foster_time"]=="0000-00-00 00:00:00"){
				  this.form["foster_time"] = null;
				}
				if(parseInt(this.form["foster_time"]) > 9999){
					this.form["foster_time"] = this.$toTime(parseInt(this.form["foster_time"]),"yyyy-MM-dd hh:mm:ss")
				}
										if(this.form["return_time"]=="0000-00-00 00:00:00"){
				  this.form["return_time"] = null;
				}
				if(parseInt(this.form["return_time"]) > 9999){
					this.form["return_time"] = this.$toTime(parseInt(this.form["return_time"]),"yyyy-MM-dd hh:mm:ss")
				}
				// 加载记录后根据宠物分类同步 shop_manager
				// 在 get_list_pet_classification 完成后统一同步，此处不再重复处理
											
			
			},

																																																													async submit(param, func){
				if (!param) {
					param = this.form;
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
			
			/**
			 * 提交前验证事件
			 * @param {Object} 请求参数
			 * @return {String} 验证成功返回null, 失败返回错误提示
			 */
						submit_check(param) {
					
																																																			if (!param.foster_time){
					return "寄养时间不能为空";
				}
																	if (!param.return_time){
					return "领回时间不能为空";
				}
																											return null;
			},

			is_view(){
				// var bl = this.user_group == "管理员";
				var bl = false;

				if(!bl){
					bl = this.$check_action('/pet_foster/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_foster/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_foster/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_foster/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/pet_foster/view','get');
					console.log(bl ? "你有视图查询权限视作有查询权限" : "你没有视图查询权限");
				}

				console.log(bl ? "具有当前页面的查看权，请注意这不代表你有字段的查看权" : "无权查看当前页，请注意即便有字段查询权限没有页面查询权限也不行");

				return bl;
			},
			/**
			 * 上传文件
			 * @param {Object} param
			 */
			uploadimg(param) {
				this.uploadFile(param.file, "avatar");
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
		// 根据宠物分类名称查找其关联的商家ID
		get_shop_manager_by_classification(pet_classification) {
			if (!pet_classification) return 0;
			var obj = this.list_pet_classification.find(
				o => o && o['pet_classification'] === pet_classification
			);
			return obj ? obj['shop_manager'] : 0;
		},
		// 选择宠物分类时自动同步 shop_manager 到 form
		on_pet_classification_change(val) {
			this.form['shop_manager'] = this.get_shop_manager_by_classification(val);
		},

		},
		created() {
			this.get_list_user_shop_manager();
					this.get_list_user_ordinary_users();
					this.get_group_user_ordinary_users();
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
