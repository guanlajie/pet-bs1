<template>
	<el-main class="bg table_wrap comtabel_t">
		<el-form label-position="right" :model="query" class="form p_4" label-width="120">
			<el-row class="rows row1">



							<el-col :xs="24" :sm="24" :lg="8" class="el_form_search_wrap">
					<el-form-item label="宠物名称">
									<el-input v-model="query.pet_name"></el-input>
								</el-form-item>
				</el-col>
									<el-col :xs="24" :sm="24" :lg="8" class="el_form_search_wrap">
					<el-form-item label="宠物种类">
									<el-input v-model="query.pet_species"></el-input>
								</el-form-item>
				</el-col>
																		<el-col :xs="24" :sm="24" :lg="8" class="el_form_search_wrap">
					<el-form-item label="用户姓名">
									<el-input v-model="query.user_name"></el-input>
								</el-form-item>
				</el-col>
													<el-col :xs="24" :sm="24" :lg="8" class="el_form_search_wrap">
					<el-form-item label="审核状态">
						<el-select v-model="query.examine_state">
							<el-option value="">全部</el-option>
							<el-option value="未审核">未审核</el-option>
							<el-option value="已通过">已通过</el-option>
							<el-option value="未通过">未通过</el-option>
						</el-select>
					</el-form-item>
				</el-col>
	</el-row>
	<el-row class="rows row2">

		<el-col :xs="24" :sm="24" :lg="24" class="search_btn_wrap search_btns">

				<el-col :xs="24" :sm="10" :lg="8" class="search_btn_1 search_btn_wrap_1 btns">

										<el-button type="primary" @click="search()" class="search_btn_find">查询</el-button>
						<el-button @click="reset()" style="margin-right: 74px;" class="search_btn_reset">重置</el-button>
																		

						<el-button v-if="$check_action('/application_for_adoption/table','del') || $check_action('/application_for_adoption/view','del')" class="search_btn_del" type="danger" @click="delInfo()">删除</el-button>
								
				</el-col>
		</el-col>
	</el-row >

		</el-form>
				<el-table :data="list" @selection-change="selectionChange" @sort-change="$sortChange" style="width: 100%" id="dataTable">
					<el-table-column fixed type="selection" tooltip-effect="dark" width="55">
			</el-table-column>
				<el-table-column prop="pet_name" @sort-change="$sortChange" label="宠物名称" 				v-if="$check_field('get','pet_name')" min-width="200">
					</el-table-column>
					<el-table-column prop="pet_species" @sort-change="$sortChange" label="宠物种类" 				v-if="$check_field('get','pet_species')" min-width="200">
					</el-table-column>
					<el-table-column prop="pet_age" @sort-change="$sortChange" label="宠物年龄" 				v-if="$check_field('get','pet_age')" min-width="200">
					</el-table-column>
					<el-table-column prop="pet_weight" @sort-change="$sortChange" label="宠物体重" 				v-if="$check_field('get','pet_weight')" min-width="200">
					</el-table-column>
					<el-table-column prop="ordinary_users" @sort-change="$sortChange" label="普通用户" 				v-if="$check_field('get','ordinary_users')" min-width="200">
						<template slot-scope="scope">
					{{ get_user_ordinary_users(scope.row['ordinary_users']) }}
				</template>
					</el-table-column>
					<el-table-column prop="user_name" @sort-change="$sortChange" label="用户姓名" 				v-if="$check_field('get','user_name')" min-width="200">
					</el-table-column>
					<el-table-column prop="application_time" @sort-change="$sortChange" label="申请时间" 				v-if="$check_field('get','application_time')" min-width="200">
						<template slot-scope="scope">
					{{ $toTime(scope.row["application_time"],"yyyy-MM-dd hh:mm:ss") }}
				</template>
					</el-table-column>
					<el-table-column prop="application_remarks" @sort-change="$sortChange" label="申请备注" 				v-if="$check_field('get','application_remarks')" min-width="200">
					</el-table-column>
				<el-table-column label="审核状态" prop="examine_state">
			</el-table-column>

			<el-table-column label="审核回复" prop="examine_reply">
			</el-table-column>


            <el-table-column prop="shop_manager" label="寄养商家"
                v-if="user_group === '管理员'" min-width="160">
                <template slot-scope="scope">
                    {{ get_shop_name(get_shop_manager_by_pet_name(scope.row['pet_name'])) }}
                </template>
            </el-table-column>

            <el-table-column sortable prop="create_time" label="创建时间" min-width="200">
                <template slot-scope="scope">
                	{{ $toTime(scope.row["create_time"],"yyyy-MM-dd hh:mm:ss") }}
                </template>
            </el-table-column>

			<el-table-column sortable prop="update_time" label="更新时间" min-width="200">
                <template slot-scope="scope">
                	{{ $toTime(scope.row["update_time"],"yyyy-MM-dd hh:mm:ss") }}
                </template>
			</el-table-column>







			<el-table-column fixed="right" label="操作" min-width="200" v-if="$check_action('/application_for_adoption/table','set') || $check_action('/application_for_adoption/view','set') || $check_action('/application_for_adoption/view','get') 
						" >


				<template slot-scope="scope">
					<div class="view_a">
					<router-link class="e-button el-button--small is-plain el-button--success" style="margin: 5px !important;"
					v-if="$check_action('/application_for_adoption/table','set') || $check_action('/application_for_adoption/view','set') || $check_action('/application_for_adoption/view','get')"
						:to="'./view?' + field + '=' + scope.row[field]"
						 size="small">
						<span>详情</span>
					</router-link>
					<el-button class="e-button el-button--small is-plain el-button--primary" style="margin: 5px !important;" size="small" @click="changeSigning(scope.row, scope.$index)" v-if="$check_option('/application_for_adoption/table', 'examine')">
						<span>审核</span>
					</el-button>
				</div>
				</template>
			</el-table-column>

		</el-table>

		<!-- 分页器 -->
		<div class="mt text_center">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:current-page="query.page" :page-sizes="[7, 10, 30, 100]" :page-size="query.size"
				layout="total, sizes, prev, pager, next, jumper" :total="count">
			</el-pagination>
		</div>
		<!-- /分页器 -->
		<el-dialog title="审核" :visible.sync="dialogVisible" width="30%" :show-close="true" :before-close="handleClose">
			<el-form ref="verifyForm" :rules="rules" :model="verifyItem">
				<el-form-item label="审核状态" prop="radio">
					<el-radio-group v-model="verifyItem.examine_state">
						<el-radio label="已通过" value="已通过"></el-radio>
						<el-radio label="未通过" value="已通过"></el-radio>
					</el-radio-group>
				</el-form-item>
								<el-form-item label="审核回复" prop="reply">
					<el-input type="textarea" placeholder="请填写审核回复" v-model="verifyItem.examine_reply"></el-input>
				</el-form-item>
							</el-form>
			<span slot="footer" class="dialog-footer">
				<el-button @click="dialogVisible = false">取 消</el-button>
				<el-button type="primary" @click="assureVerify">确 定</el-button>
			</span>
		</el-dialog>
								
		<div class="modal_wrap" v-if="showModal">
			<div class="modal_box">
				<!-- <div class="modal_box_close" @click="closeModal">X</div> -->
				<p class="modal_box_title">重要提醒</p>
				<p class="modal_box_text">当前有数据达到预警值！</p>
				<p class="modal_box_text">{{ message }}</p>
				<div class="btn_box">
					<span @click="closeModal">取消</span>
					<span @click="closeModal">确定</span>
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
				// 弹框
				showModal: false,
				// 获取数据地址
				url_get_list: "~/api/application_for_adoption/get_list?like=0",
				url_del: "~/api/application_for_adoption/del?",

				// 字段ID
				field: "application_for_adoption_id",
				dialogVisible: false,
				verifyIdx: 0,
				verifyItem: {},
				rules: {
					"examine_state": [
						{ required: true, message: '请选择审核状态', trigger: 'change' },
					],
				},

				// 查询
				query: {
					"size": 7,
					"page": 1,
					"pet_name": "",
					"pet_species": "",
					"user_name": "",
					"examine_state": "",
					"login_time": "",
					"create_time": "",
					"orderby": `create_time desc`
				},

				// 数据
				list: [],
				// 用户列表
				list_user_ordinary_users: [],
				// 商家用户列表
				list_user_shop_manager: [],
				// 宠物信息列表（用于通过宠物名查分类）
				list_pet_information: [],
				// 宠物分类列表
				list_pet_classification: [],
				message: '',
			}
		},
		methods: {
			// 关闭弹框
			closeModal() {
				this.showModal = false;
			},
			// 审核弹窗
			changeSigning(query, index) {
				let beforeQuery = JSON.parse(JSON.stringify(query));
				this.verifyIdx = index;
				this.verifyItem = beforeQuery;
				this.dialogVisible = true;
			},
			assureVerify() {
				let _this = this;
				let examineForm = this.$refs["verifyForm"];
				examineForm.validate((valid) => {
					if (valid) {
						var url = "~/api/application_for_adoption/set?application_for_adoption_id=" + this.verifyItem['application_for_adoption_id'];
						_this.$post(url, {
							'examine_state': _this.verifyItem.examine_state,
							'examine_reply': _this.verifyItem.examine_reply
						}, (json, status) => {
							if (json.result) {
								_this.$toast('审核成功！', 'success');
								_this.dialogVisible = false;
								_this.get_list();
							} else if (json.error) {
								_this.$toast(json.error.message, 'danger');
							}
						});
					}
				});
			},
			/**
			 * @description 获取到列表事件
			 */
			get_list_after: function get_list_after(res, func, url) {
				let _this = this;
			},
			get_list_before(param) {
				var user_group = this.user.user_group;
				if (user_group === '普通用户') {
					param['sqlwhere'] = "(ordinary_users = " + this.user.user_id + ")";
				} else if (user_group === '普通管理员') {
					// 根据该商家负责的宠物分类对应的宠物名称过滤
					var my_classes = this.list_pet_classification
						.filter(o => o && o['shop_manager'] == this.user.user_id)
						.map(o => o['pet_classification']);
					var my_pet_names = this.list_pet_information
						.filter(o => o && my_classes.indexOf(o['pet_classification']) !== -1)
						.map(o => "'" + o['pet_name'] + "'");
					if (my_pet_names.length > 0) {
						param['sqlwhere'] = "(pet_name in (" + my_pet_names.join(',') + "))";
					} else {
						param['sqlwhere'] = "(1=0)";
					}
				}
				return param;
			},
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
			get_user_ordinary_users(id) {
				var obj = this.list_user_ordinary_users.getObj({ "user_id": id });
				var ret = "";
				if (obj) {
					ret = obj.nickname + "-" + obj.username;
				}
				return ret;
			},
			// 根据宠物名称查找关联的商家ID（通过 pet_information → pet_classification）
			get_shop_manager_by_pet_name(pet_name) {
				if (!pet_name) return 0;
				var petObj = this.list_pet_information.find(o => o && o['pet_name'] === pet_name);
				if (!petObj) return 0;
				var classObj = this.list_pet_classification.find(
					o => o && o['pet_classification'] === petObj['pet_classification']
				);
				return classObj ? classObj['shop_manager'] : 0;
			},
			get_shop_name(id) {
				var obj = this.list_user_shop_manager.getObj({ "user_id": id });
				if (obj) return obj.nickname + "-" + obj.username;
				return '';
			},
			async get_list_user_shop_manager() {
				var json = await this.$get("~/api/user/get_list?user_group=普通管理员");
				if (json.result && json.result.list) {
					this.list_user_shop_manager = json.result.list;
				}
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
				// 商家角色：分类列表加载完后重新触发列表查询（确保 get_list_before 过滤生效）
				if (this.user.user_group === '普通管理员') {
					this.get_list();
				}
			},
		},
		created() {
			this.get_list_user_ordinary_users();
			this.get_list_user_shop_manager();
			this.get_list_pet_information();
			this.get_list_pet_classification();
		}
	}
</script>

<style type="text/css">
	.bg {
		background: white;
	}

	.form.p_4 {
		padding: 1rem;
	}

	.form .el-input {
		width: initial;
	}

	.mt {
		margin-top: 1rem;
	}

	.text_center {
		text-align: center;
	}

	.float-right {
		float: right;
	}


	.modal_wrap{
		width: 100vw;
		height: 100vh;
		position: fixed;
		top: 0;
		left: 0;
		background: rgba(0,0,0,0.5);
		z-index: 9999999999;
	}
	.modal_wrap .modal_box{
		width: 400px;
		height: auto;
		background: url("../../assets/modal_bg.jpg") no-repeat center;
		background-size: cover;
		position: absolute;
		top: 50%;
		left: 50%;
		margin-left: -200px;
		margin-top: -100px;
		border-radius: 10px;
		padding: 10px;
		}
	.modal_wrap .modal_box .modal_box_close{
		font-size: 20px;
		position: absolute;
		top: 10px;
		right: 10px;
		cursor: pointer;
		}
	.modal_wrap .modal_box .modal_box_title{
	  text-align: center;
    font-size: 18px;
    margin: 16px auto;
    color: #fff;
    border-bottom: 1px solid rgba(117, 116, 116,0.5);
    padding-bottom: 16px;
    width: 356px;
		}
	.modal_wrap .modal_box .modal_box_text{
		text-align: center;
		font-size: 14px;
		color: #fff;
		margin: 5px auto;
		width: 90%;
		}
	.modal_wrap .modal_box .btn_box{
		display: flex;
		flex-direction: row;
		justify-content: center;
		margin-top: 42px;
		margin-bottom: 20px;
		}
			.modal_wrap .modal_box .btn_box span{
				display: inline-block;
				width: 80px;
				height: 30px;
				line-height: 30px;
				text-align: center;
				border: 1px solid #ccc;
				font-size: 14px;
				cursor: pointer;
				color: #fff;
			}
	.modal_wrap .modal_box .btn_box span:nth-child(2){
		background: #409EFF;
		color: #fff;
		border-color: #409EFF;
		margin-left: 15px;
	}
	.el-date-editor .el-range-separator{
		width: 10% !important;
	}
</style>
