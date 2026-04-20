<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form_sub" status-icon label-width="120px" v-if="is_view()">
			<el-row class="row_ce">

				<el-col v-if="$check_field('get','shop_name') || $check_field('add','shop_name') || $check_field('set','shop_name')"
					:xs="24" :sm="12" :lg="8" class="el_form_item_warp">
					<el-form-item label="店铺名称" prop="shop_name">
						<el-input id="shop_name" v-model="form_sub['shop_name']" placeholder="请输入店铺名称"
							v-if="(form_sub['shop_info_id'] && $check_field('set','shop_name')) || (!form_sub['shop_info_id'] && $check_field('add','shop_name'))"></el-input>
						<div v-else-if="$check_field('get','shop_name')">{{form_sub['shop_name']}}</div>
					</el-form-item>
				</el-col>

				<el-col v-if="$check_field('get','shop_address') || $check_field('add','shop_address') || $check_field('set','shop_address')"
					:xs="24" :sm="12" :lg="8" class="el_form_item_warp">
					<el-form-item label="店铺地址" prop="shop_address">
						<el-input id="shop_address" v-model="form_sub['shop_address']" placeholder="请输入店铺地址"
							v-if="(form_sub['shop_info_id'] && $check_field('set','shop_address')) || (!form_sub['shop_info_id'] && $check_field('add','shop_address'))"></el-input>
						<div v-else-if="$check_field('get','shop_address')">{{form_sub['shop_address']}}</div>
					</el-form-item>
				</el-col>

				<el-col v-if="$check_field('get','contact_phone') || $check_field('add','contact_phone') || $check_field('set','contact_phone')"
					:xs="24" :sm="12" :lg="8" class="el_form_item_warp">
					<el-form-item label="联系电话" prop="contact_phone">
						<el-input id="contact_phone" v-model="form_sub['contact_phone']" placeholder="请输入联系电话"
							v-if="(form_sub['shop_info_id'] && $check_field('set','contact_phone')) || (!form_sub['shop_info_id'] && $check_field('add','contact_phone'))"></el-input>
						<div v-else-if="$check_field('get','contact_phone')">{{form_sub['contact_phone']}}</div>
					</el-form-item>
				</el-col>

				<el-col v-if="$check_field('get','qualification') || $check_field('add','qualification') || $check_field('set','qualification')"
					:xs="24" :sm="12" :lg="8" class="el_form_item_warp">
					<el-form-item label="资质证明" prop="qualification">
						<div v-if="(form_sub['shop_info_id'] && $check_field('set','qualification')) || (!form_sub['shop_info_id'] && $check_field('add','qualification'))">
							<el-upload class="avatar-uploader" drag accept="image/gif, image/jpeg, image/png, image/jpg"
								action="" :http-request="uploadimg_qualification" :show-file-list="false">
								<img v-if="form_sub.qualification" :src="$fullUrl(form_sub.qualification)" class="avatar">
								<i v-else class="el-icon-plus avatar-uploader-icon"></i>
							</el-upload>
						</div>
						<div v-else-if="$check_field('get','qualification')">
							<img v-if="form_sub.qualification" :src="$fullUrl(form_sub.qualification)" class="avatar">
						</div>
					</el-form-item>
				</el-col>

				<el-col v-if="$check_field('get','service_intro') || $check_field('add','service_intro') || $check_field('set','service_intro')"
					:xs="24" :sm="24" :lg="24" class="el_form_item_warp">
					<el-form-item label="服务介绍" prop="service_intro">
						<el-input type="textarea" :rows="5" id="service_intro" v-model="form_sub['service_intro']" placeholder="请输入服务介绍"
							v-if="(form_sub['shop_info_id'] && $check_field('set','service_intro')) || (!form_sub['shop_info_id'] && $check_field('add','service_intro'))"></el-input>
						<div v-else-if="$check_field('get','service_intro')" style="white-space:pre-wrap;">{{form_sub['service_intro']}}</div>
					</el-form-item>
				</el-col>

			</el-row>

			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/shop_info/view','set') || $check_action('/shop_info/view','add')">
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
				field: "shop_info_id",
				url_add: "~/api/shop_info/add?",
				url_set: "~/api/shop_info/set?",
				url_get_obj: "~/api/shop_info/get_obj?",
				url_upload: "~/api/shop_info/upload?",

				query: {
					"shop_info_id": 0,
				},

				form: {
					"shop_info_id": 0,
				},

				form_sub: {
					"shop_info_id": 0,
					"shop_name": '',
					"shop_address": '',
					"service_intro": '',
					"qualification": '',
					"contact_phone": '',
					"examine_state": '已通过',
					"user_id": 0,
				},
			}
		},
		methods: {
			/**
			 * 获取对象之后：填充 form_sub
			 */
			get_obj_after(json, func) {
				if (json.result && json.result.obj) {
					var o = json.result.obj;
					delete o["create_time"];
					delete o["update_time"];
					this.form_sub = Object.assign(this.form_sub, o);
				}
			},

			/**
			 * 提交前处理：普通管理员自动绑定 user_id
			 */
			submit_before(param) {
				if (this.user.user_group === '普通管理员') {
					this.form_sub["user_id"] = this.user.user_id;
				}
				return param;
			},

			/**
			 * 重写 submit：直接提交 form_sub 到 shop_info 接口
			 */
			async submit(param, func) {
				var form_sub = Object.assign({}, this.form_sub);
				if (this.user.user_group === '普通管理员') {
					form_sub["user_id"] = this.user.user_id;
				}
				if (form_sub["shop_info_id"]) {
					var res = await this.$post("~/api/shop_info/set?shop_info_id=" + form_sub["shop_info_id"], form_sub);
					if (res.result) {
						this.$toast("修改成功!", "success");
						this.$router.go(-1);
					} else if (res.error) {
						this.$toast(res.error.message, "error");
					}
				} else {
					var res = await this.$post("~/api/shop_info/add?", form_sub);
					if (res.result) {
						this.$toast("添加成功!", "success");
						this.$router.go(-1);
					} else if (res.error) {
						this.$toast(res.error.message, "error");
					}
				}
			},

			is_view() {
				var bl = false;
				if (!bl) { bl = this.$check_action('/shop_info/table', 'add'); }
				if (!bl) { bl = this.$check_action('/shop_info/table', 'set'); }
				if (!bl) { bl = this.$check_action('/shop_info/view', 'add'); }
				if (!bl) { bl = this.$check_action('/shop_info/view', 'set'); }
				if (!bl) { bl = this.$check_action('/shop_info/view', 'get'); }
				return bl;
			},

			/**
			 * 上传资质证明图片
			 */
			uploadimg_qualification(param) {
				var _this = this;
				this.uploadFile(param.file, "qualification", function(url) {
					_this.form_sub.qualification = url;
				});
			},
		},
		created() {
			// 如果 URL 有 shop_info_id，加载数据
			var shop_info_id = this.$route.query.shop_info_id;
			if (shop_info_id) {
				this.$get("~/api/shop_info/get_obj?", { shop_info_id }, (res) => {
					if (res.result && res.result.obj) {
						var o = res.result.obj;
						delete o["create_time"];
						delete o["update_time"];
						this.form_sub = Object.assign(this.form_sub, o);
					}
				});
			} else if (this.user.user_group === '普通管理员') {
				// 普通管理员进入时自动加载自己的店铺
				this.$get("~/api/shop_info/get_obj?", { user_id: this.user.user_id }, (res) => {
					if (res.result && res.result.obj) {
						var o = res.result.obj;
						delete o["create_time"];
						delete o["update_time"];
						this.form_sub = Object.assign(this.form_sub, o);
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
</style>
