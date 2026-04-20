<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
							<el-col v-if="$check_field('get','item_classification') || $check_field('add','item_classification') || $check_field('set','item_classification')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="物品分类" prop="item_classification">
															<el-input id="item_classification" v-model="form['item_classification']" placeholder="请输入物品分类"
							  v-if="(form['item_classification_id'] && $check_field('set','item_classification')) || (!form['item_classification_id'] && $check_field('add','item_classification'))" :disabled="disabledObj['item_classification_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','item_classification')">{{form['item_classification']}}</div>
											</el-form-item>
			</el-col>
						
	
	
		
		
	
	
	
		
		
	
		</el-row>
			<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/item_classification/view','set') || $check_action('/item_classification/view','add') || $check_option('/item_classification/table','examine')">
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
				field: "item_classification_id",
				url_add: "~/api/item_classification/add?",
				url_set: "~/api/item_classification/set?",
				url_get_obj: "~/api/item_classification/get_obj?",
				url_upload: "~/api/item_classification/upload?",

				query: {
					"item_classification_id": 0,
				},

				form: {
					"item_classification": '',
					"item_classification_id": 0,
				},
				disabledObj: {
					"item_classification_isDisabled": false,
				},

			}
		},
		methods: {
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
				if (!bl) { bl = this.$check_action('/item_classification/table', 'add'); }
				if (!bl) { bl = this.$check_action('/item_classification/table', 'set'); }
				if (!bl) { bl = this.$check_action('/item_classification/view', 'add'); }
				if (!bl) { bl = this.$check_action('/item_classification/view', 'set'); }
				if (!bl) { bl = this.$check_action('/item_classification/view', 'get'); }
				return bl;
			},
			uploadimg(param) {
				this.uploadFile(param.file, "avatar");
			},
		},
		created() {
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
