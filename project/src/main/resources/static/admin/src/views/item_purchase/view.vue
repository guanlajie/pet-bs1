<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
							<el-col v-if="$check_field('get','item_name') || $check_field('add','item_name') || $check_field('set','item_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="物品名称" prop="item_name">
															<el-input id="item_name" v-model="form['item_name']" placeholder="请输入物品名称"
							  v-if="(form['item_purchase_id'] && $check_field('set','item_name')) || (!form['item_purchase_id'] && $check_field('add','item_name'))" :disabled="disabledObj['item_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','item_name')">{{form['item_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','item_classification') || $check_field('add','item_classification') || $check_field('set','item_classification')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="物品分类" prop="item_classification">
															<el-input id="item_classification" v-model="form['item_classification']" placeholder="请输入物品分类"
							  v-if="(form['item_purchase_id'] && $check_field('set','item_classification')) || (!form['item_purchase_id'] && $check_field('add','item_classification'))" :disabled="disabledObj['item_classification_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','item_classification')">{{form['item_classification']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','item_specifications') || $check_field('add','item_specifications') || $check_field('set','item_specifications')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="物品规格" prop="item_specifications">
															<el-input id="item_specifications" v-model="form['item_specifications']" placeholder="请输入物品规格"
							  v-if="(form['item_purchase_id'] && $check_field('set','item_specifications')) || (!form['item_purchase_id'] && $check_field('add','item_specifications'))" :disabled="disabledObj['item_specifications_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','item_specifications')">{{form['item_specifications']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','item_price') || $check_field('add','item_price') || $check_field('set','item_price')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="物品价格" prop="item_price">
											<el-input-number id="item_price" v-model.number="form['item_price']"
						v-if="(form['item_purchase_id'] && $check_field('set','item_price')) || (!form['item_purchase_id'] && $check_field('add','item_price'))" :disabled="disabledObj['item_price_isDisabled']"></el-input-number>
					<div v-else-if="$check_field('get','item_price')">{{form['item_price']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','ordinary_user') || $check_field('add','ordinary_user') || $check_field('set','ordinary_user')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="普通用户" prop="ordinary_user">
																					<div v-if="user_group !== '管理员'">
							{{ get_user_session_ordinary_user(form['ordinary_user']) }}
							<el-select v-if="(form['item_purchase_id'] && $check_field('set','ordinary_user')) || (!form['item_purchase_id'] && $check_field('add','ordinary_user'))" id="ordinary_user" v-model="form['ordinary_user']" :disabled="disabledObj['ordinary_user_isDisabled']">
								<el-option v-for="o in list_user_ordinary_user" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
										   :value="o['user_id']">
								</el-option>
							</el-select>
							<el-select v-else-if="$check_field('get','ordinary_user')" id="ordinary_user" v-model="form['ordinary_user']" :disabled="true">
								<el-option v-for="o in list_user_ordinary_user" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
										   :value="o['user_id']">
								</el-option>
							</el-select>
						</div>
						<el-select v-else id="ordinary_user" v-model="form['ordinary_user']" :disabled="disabledObj['ordinary_user_isDisabled']">
							<el-option v-for="o in list_user_ordinary_user" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
									   :value="o['user_id']">
							</el-option>
						</el-select>
																</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','user_name') || $check_field('add','user_name') || $check_field('set','user_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="用户姓名" prop="user_name">
															<el-input id="user_name" v-model="form['user_name']" placeholder="请输入用户姓名"
							  v-if="(form['item_purchase_id'] && $check_field('set','user_name')) || (!form['item_purchase_id'] && $check_field('add','user_name'))" :disabled="disabledObj['user_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','user_name')">{{form['user_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','purchase_time') || $check_field('add','purchase_time') || $check_field('set','purchase_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="购买时间" prop="purchase_time">
											<el-date-picker :disabled="disabledObj['purchase_time_isDisabled']" v-if="(form['item_purchase_id'] && $check_field('set','purchase_time')) || (!form['item_purchase_id'] && $check_field('add','purchase_time'))" id="purchase_time"
						v-model="form['purchase_time']" type="date" placeholder="选择日期" value-format="yyyy-MM-dd">
					</el-date-picker>
					<div v-else-if="$check_field('get','purchase_time')">{{form['purchase_time']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','purchase_quantity') || $check_field('add','purchase_quantity') || $check_field('set','purchase_quantity')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="购买数量" prop="purchase_quantity">
											<el-input-number id="purchase_quantity" v-model.number="form['purchase_quantity']"
						v-if="(form['item_purchase_id'] && $check_field('set','purchase_quantity')) || (!form['item_purchase_id'] && $check_field('add','purchase_quantity'))" :disabled="disabledObj['purchase_quantity_isDisabled']"></el-input-number>
					<div v-else-if="$check_field('get','purchase_quantity')">{{form['purchase_quantity']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','purchase_amount') || $check_field('add','purchase_amount') || $check_field('set','purchase_amount')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="购买金额" prop="purchase_amount">
															<el-input id="purchase_amount" v-model="form['purchase_amount']" placeholder="请输入购买金额"
							  v-if="(form['item_purchase_id'] && $check_field('set','purchase_amount')) || (!form['item_purchase_id'] && $check_field('add','purchase_amount'))"  @focus="set_purchase_amount()" :disabled="disabledObj['purchase_amount_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','purchase_amount')">{{form['purchase_amount']}}</div>
											</el-form-item>
			</el-col>
						
	
	
		
		
	
	
	
		
		
	
		</el-row>
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/item_purchase/view','set') || $check_action('/item_purchase/view','add') || $check_option('/item_purchase/table','examine')">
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
				field: "item_purchase_id",
				url_add: "~/api/item_purchase/add?",
				url_set: "~/api/item_purchase/set?",
				url_get_obj: "~/api/item_purchase/get_obj?",
				url_upload: "~/api/item_purchase/upload?",
				query: {
					"item_purchase_id": 0,
				},
				form: {
					"item_name": '',
					"item_classification": '',
					"item_specifications": '',
					"item_price": 0,
					"ordinary_user": 0,
					"user_name": '',
					"purchase_time": '',
					"purchase_quantity": 0,
					"purchase_amount": '',
					"item_purchase_id": 0,
				},
				disabledObj: {
					"item_name_isDisabled": false,
					"item_classification_isDisabled": false,
					"item_specifications_isDisabled": false,
					"item_price_isDisabled": false,
					"ordinary_user_isDisabled": false,
					"user_name_isDisabled": false,
					"purchase_time_isDisabled": false,
					"purchase_quantity_isDisabled": false,
					"purchase_amount_isDisabled": false,
				},
				list_user_ordinary_user: [],
				group_user_ordinary_user: "",
				list_item_classification: [],
			}
		},
		methods: {
			async get_list_item_classification() {
				var json = await this.$get("~/api/item_classification/get_list?");
				if (json.result && json.result.list) {
					this.list_item_classification = json.result.list;
				} else if (json.error) {
					console.error(json.error);
				}
			},
			async get_list_user_ordinary_user() {
				var json = await this.$get("~/api/user/get_list?user_group=普通用户");
				if (json.result && json.result.list) {
					this.list_user_ordinary_user = json.result.list;
				} else if (json.error) {
					console.error(json.error);
				}
			},
			async get_group_user_ordinary_user() {
				this.form["ordinary_user"] = this.user.user_id;
				var json = await this.$get("~/api/user_group/get_obj?name=普通用户");
				if (json.result && json.result.obj) {
					this.group_user_ordinary_user = json.result.obj;
				} else if (json.error) {
					console.error(json.error);
				}
			},
			get_user_session_ordinary_user(id) {
				var _this = this;
				var user_id = { "user_id": id };
				var url = "~/api/" + _this.group_user_ordinary_user.source_table + "/get_obj?";
				this.$get(url, user_id, function(res) {
					if (res.result && res.result.obj) {
						var arr = [];
						for (let key in res.result.obj) { arr.push(key); }
						var arrForm = [];
						for (let key in _this.form) { arrForm.push(key); }
						_this.form["ordinary_user"] = id;
						_this.disabledObj['ordinary_user_isDisabled'] = true;
						for (var i = 0; i < arr.length; i++) {
							if (arr[i] !== 'examine_state' && arr[i] !== 'examine_reply') {
								for (var j = 0; j < arrForm.length; j++) {
									if (arr[i] === arrForm[j]) {
										if (arr[i] !== "ordinary_user") {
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
			get_user_ordinary_user(id) {
				var obj = this.list_user_ordinary_user.getObj({ "user_id": id });
				var ret = "";
				if (obj) {
					ret = obj.nickname ? obj.nickname : obj.username;
				}
				return ret;
			},
			set_purchase_amount() {
				this.form.purchase_amount = parseFloat(this.form.item_price) * parseFloat(this.form.purchase_quantity);
			},
			toFixed: function(num) {
				if (!isNaN(num)) {
					return ((num + '').indexOf('.') == -1) ? num : num.toFixed(2);
				}
			},
			get_obj_before(param) {
				var form = "";
				form = $.db.get("form");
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
				if (this.form["purchase_time"] && this.form["purchase_time"].indexOf("-") === -1) {
					this.form["purchase_time"] = this.$toTime(parseInt(this.form["purchase_time"]), "yyyy-MM-dd");
				}
				$.db.del("form");
				return param;
			},
			get_obj_after(json, func) {
				if (this.form["purchase_time"] == "0000-00-00") {
					this.form["purchase_time"] = null;
				}
				if (parseInt(this.form["purchase_time"]) > 9999) {
					this.form["purchase_time"] = this.$toTime(parseInt(this.form["purchase_time"]), "yyyy-MM-dd");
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
				if (!param.purchase_time) {
					return "购买时间不能为空";
				}
				return null;
			},
			is_view() {
				var bl = false;
				if (!bl) { bl = this.$check_action('/item_purchase/table', 'add'); }
				if (!bl) { bl = this.$check_action('/item_purchase/table', 'set'); }
				if (!bl) { bl = this.$check_action('/item_purchase/view', 'add'); }
				if (!bl) { bl = this.$check_action('/item_purchase/view', 'set'); }
				if (!bl) { bl = this.$check_action('/item_purchase/view', 'get'); }
				return bl;
			},
			uploadimg(param) {
				this.uploadFile(param.file, "avatar");
			},
		},
		created() {
			this.get_list_item_classification();
			this.get_list_user_ordinary_user();
			this.get_group_user_ordinary_user();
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
