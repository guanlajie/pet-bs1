<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
							<el-col v-if="$check_field('get','item_name') || $check_field('add','item_name') || $check_field('set','item_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="物品名称" prop="item_name">
															<el-input id="item_name" v-model="form['item_name']" placeholder="请输入物品名称"
							  v-if="(form['pet_items_id'] && $check_field('set','item_name')) || (!form['pet_items_id'] && $check_field('add','item_name'))" :disabled="disabledObj['item_name_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','item_name')">{{form['item_name']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','item_classification') || $check_field('add','item_classification') || $check_field('set','item_classification')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="物品分类" prop="item_classification">
											<el-select id="item_classification" v-model="form['item_classification']" @change="on_item_classification_change"						v-if="(form['pet_items_id'] && $check_field('set','item_classification')) || (!form['pet_items_id'] && $check_field('add','item_classification'))">
						<el-option v-for="o in list_item_classification" :key="o['item_classification']" :label="o['item_classification']"
							:value="o['item_classification']">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','item_classification')">{{form['item_classification']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','item_specifications') || $check_field('add','item_specifications') || $check_field('set','item_specifications')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="物品规格" prop="item_specifications">
															<el-input id="item_specifications" v-model="form['item_specifications']" placeholder="请输入物品规格"
							  v-if="(form['pet_items_id'] && $check_field('set','item_specifications')) || (!form['pet_items_id'] && $check_field('add','item_specifications'))" :disabled="disabledObj['item_specifications_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','item_specifications')">{{form['item_specifications']}}</div>
											</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','item_price') || $check_field('add','item_price') || $check_field('set','item_price')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="物品价格" prop="item_price">
											<el-input-number id="item_price" v-model.number="form['item_price']"
						v-if="(form['pet_items_id'] && $check_field('set','item_price')) || (!form['pet_items_id'] && $check_field('add','item_price'))" :disabled="disabledObj['item_price_isDisabled']"></el-input-number>
					<div v-else-if="$check_field('get','item_price')">{{form['item_price']}}</div>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','item_picture') || $check_field('add','item_picture') || $check_field('set','item_picture')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="物品图片" prop="item_picture">
											<el-upload :disabled="disabledObj['item_picture_isDisabled']" class="avatar-uploader" drag
						accept="image/gif, image/jpeg, image/png, image/jpg" action="" :http-request="upload_item_picture"
						:show-file-list="false" v-if="(form['pet_items_id'] && $check_field('set','item_picture')) || (!form['pet_items_id'] && $check_field('add','item_picture'))">
						<img id="item_picture" v-if="form['item_picture']" :src="$fullUrl(form['item_picture'])" class="avatar">
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
					<el-image v-else-if="$check_field('get','item_picture')" style="width: 100px; height: 100px"
						:src="$fullUrl(form['item_picture'])" :preview-src-list="[$fullUrl(form['item_picture'])]">
						<div slot="error" class="image-slot">
							<img src="../../../public/img/error.png" style="width: 90px; height: 90px" />
						</div>
					</el-image>
							</el-form-item>
			</el-col>
								<el-col v-if="$check_field('get','item_profile') || $check_field('add','item_profile') || $check_field('set','item_profile')" :xs="24" :sm="24" :lg="24" class="el_form_editor_warp">
							<el-form-item label="物品简介" prop="item_profile">
								<quill-editor v-model.number="form['item_profile']"
						v-if="(form['pet_items_id'] && $check_field('set','item_profile')) || (!form['pet_items_id'] && $check_field('add','item_profile')) ">
					</quill-editor>
					<div v-else-if="$check_field('get','item_profile')" v-html="form['item_profile']"></div>
				</el-form-item>
			</el-col>
						
	
	
		
		
						<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp" v-if="!form['source_user_id'] && 0 > 0">
			  <el-form-item label="购买限次">
				<el-input id="limit_times" v-model="form['item_purchase_limit_times']" placeholder="购买限制次数，0为不限"
						  v-if="$check_option('/pet_items/view','can_limits')"
				></el-input>
				<div v-else-if="$check_action('/pet_items/view','get')" v-html="form['item_purchase_limit_times']"></div>
			  </el-form-item>
			</el-col>
			
	
	
		
		
	
		</el-row>
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/pet_items/view','set') || $check_action('/pet_items/view','add') || $check_option('/pet_items/table','examine')">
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
				field: "pet_items_id",
				url_add: "~/api/pet_items/add?",
				url_set: "~/api/pet_items/set?",
				url_get_obj: "~/api/pet_items/get_obj?",
				url_upload: "~/api/pet_items/upload?",
				query: {
					"pet_items_id": 0,
				},
				form: {
					"item_name": '',
					"item_classification": '',
					"item_specifications": '',
					"item_price": 0,
					"item_picture": '',
					"item_profile": '',
					"pet_items_id": 0,
					"item_purchase_limit_times": 0,
				},
				disabledObj: {
					"item_name_isDisabled": false,
					"item_classification_isDisabled": false,
					"item_specifications_isDisabled": false,
					"item_price_isDisabled": false,
					"item_picture_isDisabled": false,
					"item_profile_isDisabled": false,
				},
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
			upload_item_picture(param) {
				this.uploadFile(param.file, "item_picture");
			},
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
			get_obj_after(json, func) {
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
				return null;
			},
			is_view() {
				var bl = false;
				if (!bl) { bl = this.$check_action('/pet_items/table', 'add'); }
				if (!bl) { bl = this.$check_action('/pet_items/table', 'set'); }
				if (!bl) { bl = this.$check_action('/pet_items/view', 'add'); }
				if (!bl) { bl = this.$check_action('/pet_items/view', 'set'); }
				if (!bl) { bl = this.$check_action('/pet_items/view', 'get'); }
				return bl;
			},
			uploadimg(param) {
				this.uploadFile(param.file, "avatar");
			},
		},
		created() {
			this.get_list_item_classification();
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
