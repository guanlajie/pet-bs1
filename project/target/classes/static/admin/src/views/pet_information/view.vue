<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
							<el-col v-if="$check_field('get','pet_name') || $check_field('add','pet_name') || $check_field('set','pet_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物名称" prop="pet_name">
															<el-input id="pet_name" v-model="form['pet_name']" placeholder="请输入宠物名称"
							  v-if="(form['pet_information_id'] && $check_field('set','pet_name')) || (!form['pet_information_id'] && $check_field('add','pet_name'))" :disabled="disabledObj['pet_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_name')">{{form['pet_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_classification') || $check_field('add','pet_classification') || $check_field('set','pet_classification')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物分类" prop="pet_classification">
											<el-select id="pet_classification" v-model="form['pet_classification']" @change="on_pet_classification_change"						v-if="(form['pet_information_id'] && $check_field('set','pet_classification')) || (!form['pet_information_id'] && $check_field('add','pet_classification'))">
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
							  v-if="(form['pet_information_id'] && $check_field('set','pet_breed')) || (!form['pet_information_id'] && $check_field('add','pet_breed'))" :disabled="disabledObj['pet_breed_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_breed')">{{form['pet_breed']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','adoption_status') || $check_field('add','adoption_status') || $check_field('set','adoption_status')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="领养状态" prop="adoption_status">
											<el-select id="adoption_status" v-model="form['adoption_status']"
						v-if="(form['pet_information_id'] && $check_field('set','adoption_status')) || (!form['pet_information_id'] && $check_field('add','adoption_status'))">
						<el-option v-for="o in list_adoption_status" :key="o" :label="o" :value="o">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','adoption_status')">{{form['adoption_status']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_age') || $check_field('add','pet_age') || $check_field('set','pet_age')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物年龄" prop="pet_age">
															<el-input id="pet_age" v-model="form['pet_age']" placeholder="请输入宠物年龄"
							  v-if="(form['pet_information_id'] && $check_field('set','pet_age')) || (!form['pet_information_id'] && $check_field('add','pet_age'))" :disabled="disabledObj['pet_age_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_age')">{{form['pet_age']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_weight') || $check_field('add','pet_weight') || $check_field('set','pet_weight')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物体重" prop="pet_weight">
															<el-input id="pet_weight" v-model="form['pet_weight']" placeholder="请输入宠物体重"
							  v-if="(form['pet_information_id'] && $check_field('set','pet_weight')) || (!form['pet_information_id'] && $check_field('add','pet_weight'))" :disabled="disabledObj['pet_weight_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','pet_weight')">{{form['pet_weight']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','health_status') || $check_field('add','health_status') || $check_field('set','health_status')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="健康状态" prop="health_status">
															<el-input id="health_status" v-model="form['health_status']" placeholder="请输入健康状态"
							  v-if="(form['pet_information_id'] && $check_field('set','health_status')) || (!form['pet_information_id'] && $check_field('add','health_status'))" :disabled="disabledObj['health_status_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','health_status')">{{form['health_status']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_pictures') || $check_field('add','pet_pictures') || $check_field('set','pet_pictures')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="宠物图片" prop="pet_pictures">
											<el-upload :disabled="disabledObj['pet_pictures_isDisabled']" class="avatar-uploader" drag
						accept="image/gif, image/jpeg, image/png, image/jpg" action="" :http-request="upload_pet_pictures"
						:show-file-list="false" v-if="(form['pet_information_id'] && $check_field('set','pet_pictures')) || (!form['pet_information_id'] && $check_field('add','pet_pictures'))">
						<img id="pet_pictures" v-if="form['pet_pictures']" :src="$fullUrl(form['pet_pictures'])" class="avatar">
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
					<el-image v-else-if="$check_field('get','pet_pictures')" style="width: 100px; height: 100px"
						:src="$fullUrl(form['pet_pictures'])" :preview-src-list="[$fullUrl(form['pet_pictures'])]">
						<div slot="error" class="image-slot">
							<img src="../../../public/img/error.png" style="width: 90px; height: 90px" />
						</div>
					</el-image>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','pet_profile') || $check_field('add','pet_profile') || $check_field('set','pet_profile')" :xs="24" :sm="24" :lg="24" class="el_form_editor_warp">
							<el-form-item label="宠物简介" prop="pet_profile">
								<quill-editor v-model.number="form['pet_profile']"
						v-if="(form['pet_information_id'] && $check_field('set','pet_profile')) || (!form['pet_information_id'] && $check_field('add','pet_profile')) ">
					</quill-editor>
					<div v-else-if="$check_field('get','pet_profile')" v-html="form['pet_profile']"></div>
				</el-form-item>
			</el-col>
						
	
	
		
		
						<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp" v-if="!form['source_user_id'] && 0 > 0">
			  <el-form-item label="申请领养限次">
				<el-input id="limit_times" v-model="form['application_for_adoption_limit_times']" placeholder="申请领养限制次数，0为不限"
						  v-if="$check_option('/pet_information/view','can_limits')"
				></el-input>
				<div v-else-if="$check_action('/pet_information/view','get')" v-html="form['application_for_adoption_limit_times']"></div>
			  </el-form-item>
			</el-col>
			
	
	
		
		
	
		</el-row>
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/pet_information/view','set') || $check_action('/pet_information/view','add') || $check_option('/pet_information/table','examine')">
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
				field: "pet_information_id",
				url_add: "~/api/pet_information/add?",
				url_set: "~/api/pet_information/set?",
				url_get_obj: "~/api/pet_information/get_obj?",
				url_upload: "~/api/pet_information/upload?",

				query: {
					"pet_information_id": 0,
				},

				form: {
					"pet_name": '',
					"pet_classification": '',
					"pet_breed": '',
					"adoption_status": '',
					"pet_age": '',
					"pet_weight": '',
					"health_status": '',
					"pet_pictures": '',
					"pet_profile": '',
					"pet_information_id": 0,
					"application_for_adoption_limit_times": 0,
				},
				disabledObj: {
					"pet_name_isDisabled": false,
					"pet_classification_isDisabled": false,
					"pet_breed_isDisabled": false,
					"adoption_status_isDisabled": false,
					"pet_age_isDisabled": false,
					"pet_weight_isDisabled": false,
					"health_status_isDisabled": false,
					"pet_pictures_isDisabled": false,
					"pet_profile_isDisabled": false,
				},

				// 宠物分类选项列表
				list_pet_classification: [""],
				// 领养状态选项列表
				list_adoption_status: ['待领养', '已领养'],
			}
		},
		methods: {
			/**
			 * 获取宠物分类列表
			 */
			async get_list_pet_classification() {
				var json = await this.$get("~/api/pet_classification/get_list?");
				if (json.result && json.result.list) {
					this.list_pet_classification = json.result.list;
				} else if (json.error) {
					console.error(json.error);
				}
			},
			upload_pet_pictures(param) {
				this.uploadFile(param.file, "pet_pictures");
			},
			/**
			 * 获取对象之前
			 */
			get_obj_before(param) {
				var form = "";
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
				$.db.del("form");
				return param;
			},
			/**
			 * 获取对象之后
			 */
			get_obj_after(json, func) {
				// 在 get_list_pet_classification 完成后统一同步 shop_manager
			},
			async submit(param, func) {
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
			 * 提交前验证
			 */
			submit_check(param) {
				return null;
			},
			is_view() {
				var bl = false;
				if (!bl) { bl = this.$check_action('/pet_information/table', 'add'); }
				if (!bl) { bl = this.$check_action('/pet_information/table', 'set'); }
				if (!bl) { bl = this.$check_action('/pet_information/view', 'add'); }
				if (!bl) { bl = this.$check_action('/pet_information/view', 'set'); }
				if (!bl) { bl = this.$check_action('/pet_information/view', 'get'); }
				return bl;
			},
			uploadimg(param) {
				this.uploadFile(param.file, "avatar");
			},
		},
		created() {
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
