<template>
	<el-main class="bg table_wrap comtabel_t">
		<el-form label-position="right" :model="query" class="form p_4" label-width="120">
			<el-row class="rows row1">



										<el-col :xs="24" :sm="24" :lg="8" class="el_form_search_wrap">
					<el-form-item label="用户姓名">
									<el-input v-model="query.user_name"></el-input>
								</el-form-item>
				</el-col>
																			</el-row>
	<el-row class="rows row2">

		<el-col :xs="24" :sm="24" :lg="24" class="search_btn_wrap search_btns">

				<el-col :xs="24" :sm="10" :lg="8" class="search_btn_1 search_btn_wrap_1 btns">

										<el-button type="primary" @click="search()" class="search_btn_find">查询</el-button>
						<el-button @click="reset()" style="margin-right: 74px;" class="search_btn_reset">重置</el-button>
																		

						<el-button v-if="$check_action('/pet_foster/table','del') || $check_action('/pet_foster/view','del')" class="search_btn_del" type="danger" @click="delInfo()">删除</el-button>
								
				</el-col>
		</el-col>
	</el-row >

		</el-form>
				<el-table :data="list" @selection-change="selectionChange" @sort-change="$sortChange" style="width: 100%" id="dataTable">
					<el-table-column fixed type="selection" tooltip-effect="dark" width="55">
			</el-table-column>
				<el-table-column prop="ordinary_users" @sort-change="$sortChange" label="普通用户" 				v-if="$check_field('get','ordinary_users')" min-width="200">
						<template slot-scope="scope">
					{{ get_user_ordinary_users(scope.row['ordinary_users']) }}
				</template>
					</el-table-column>
					<el-table-column prop="user_name" @sort-change="$sortChange" label="用户姓名" 				v-if="$check_field('get','user_name')" min-width="200">
					</el-table-column>
					<el-table-column prop="pet_classification" @sort-change="$sortChange" label="宠物分类" 				v-if="$check_field('get','pet_classification')" min-width="200">
					</el-table-column>
					<el-table-column prop="pet_breed" @sort-change="$sortChange" label="宠物品种" 				v-if="$check_field('get','pet_breed')" min-width="200">
					</el-table-column>
					<el-table-column prop="foster_time" @sort-change="$sortChange" label="寄养时间" 				v-if="$check_field('get','foster_time')" min-width="200">
						<template slot-scope="scope">
					{{ $toTime(scope.row["foster_time"],"yyyy-MM-dd hh:mm:ss") }}
				</template>
					</el-table-column>
					<el-table-column prop="return_time" @sort-change="$sortChange" label="领回时间" 				v-if="$check_field('get','return_time')" min-width="200">
						<template slot-scope="scope">
					{{ $toTime(scope.row["return_time"],"yyyy-MM-dd hh:mm:ss") }}
				</template>
					</el-table-column>
					<el-table-column prop="foster_remarks" @sort-change="$sortChange" label="寄养备注" 				v-if="$check_field('get','foster_remarks')" min-width="200">
					</el-table-column>
					<el-table-column prop="service_status" label="服务状态" v-if="$check_field('get','service_status')" min-width="120">
					</el-table-column>
					<el-table-column prop="shop_manager" label="寄养商家" v-if="user_group === '管理员'" min-width="160">
						<template slot-scope="scope">
							{{ get_shop_name(scope.row['shop_manager']) }}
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







			<el-table-column fixed="right" label="操作" min-width="200" v-if="$check_action('/pet_foster/table','set') || $check_action('/pet_foster/view','set') || $check_action('/pet_foster/view','get') 
						" >


				<template slot-scope="scope">
					<div class="view_a">
					<router-link class="e-button el-button--small is-plain el-button--success" style="margin: 5px !important;"
					v-if="$check_action('/pet_foster/table','set') || $check_action('/pet_foster/view','set') || $check_action('/pet_foster/view','get')"
						:to="'./view?' + field + '=' + scope.row[field]"
						 size="small">
						<span>详情</span>
					</router-link>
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
				url_get_list: "~/api/pet_foster/get_list?like=0",
				url_del: "~/api/pet_foster/del?",

				// 字段ID
				field: "pet_foster_id",

				// 查询
				query: {
					"size": 7,
					"page": 1,
									"user_name": "",
													"login_time": "",
					"create_time": "",
					"orderby": `create_time desc`
				},

				// 数据
				list: [],
															// 用户列表
				list_user_ordinary_users: [],
										// 商家列表
				list_user_shop_manager: [],
																	message: '',
			}
		},
		methods: {
			// 关闭弹框
			closeModal(){
				this.showModal = false;
				},
			/**
			 * @description 获取到列表事件
			 * @param {Object} res 响应结果
			 */
			get_list_after: function get_list_after(res, func, url) {
				let _this = this
																																										},
			get_list_before(param){
				var user_group = this.user.user_group;
				if(user_group != "管理员"){
						let sqlwhere = "(";
										if(user_group=="普通用户"){
						sqlwhere+= "ordinary_users = " + this.user.user_id + " or ";
					}
																	if(user_group=="普通管理员"){
						sqlwhere+= "shop_manager = " + this.user.user_id + " or ";
					}
																																								if (sqlwhere.length>1){
						sqlwhere = sqlwhere.substr(0,sqlwhere.length-4);
						sqlwhere += ")";
						param["sqlwhere"] = sqlwhere;
					}
					}
				return param;
			},

														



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

			get_shop_name(id){
				var obj = this.list_user_shop_manager.getObj({"user_id":id});
				var ret = "";
				if(obj){
					ret = obj.nickname + "-" + obj.username;
				}
				return ret;
			},

				/**
			 * 获取商家用户列表
			 */
				async get_list_user_shop_manager() {
					var json = await this.$get("~/api/user/get_list?user_group=普通管理员");
					if(json.result && json.result.list){
						this.list_user_shop_manager = json.result.list;
					}
					else if(json.error){
						console.error(json.error);
					}
				},

				/**
				* 获取商家用户列表
				*/
				async get_list_user_shop_manager() {
					var json = await this.$get("~/api/user/get_list?user_group=普通管理员");
					if(json.result && json.result.list){
						this.list_user_shop_manager = json.result.list;
					}
					else if(json.error){
						console.error(json.error);
					}
				},
				
				get_user_ordinary_users(id){
				var obj = this.list_user_ordinary_users.getObj({"user_id":id});
				var ret = "";
				if(obj){
					ret = obj.nickname+"-"+obj.username;
					// if(obj.nickname){
					// 	ret = obj.nickname;
					// }
					// else{
					// 	ret = obj.username;
					// }
				}
				return ret;
			},
																},
				created() {
							this.get_list_user_ordinary_users();
							this.get_list_user_shop_manager();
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
