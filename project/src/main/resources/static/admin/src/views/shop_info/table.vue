<template>
	<el-main class="bg table_wrap comtabel_t">
		<el-form label-position="right" :model="query" class="form p_4" label-width="120">
			<el-row class="rows row1">
				<el-col :xs="24" :sm="24" :lg="8" class="el_form_search_wrap">
					<el-form-item label="店铺名称">
						<el-input v-model="query.shop_name"></el-input>
					</el-form-item>
				</el-col>
			</el-row>
			<el-row class="rows row2">
				<el-col :xs="24" :sm="24" :lg="24" class="search_btn_wrap search_btns">
					<el-col :xs="24" :sm="10" :lg="8" class="search_btn_1 search_btn_wrap_1 btns">
						<el-button type="primary" @click="search()" class="search_btn_find">查询</el-button>
						<el-button @click="reset()" style="margin-right: 74px;" class="search_btn_reset">重置</el-button>
						<el-button v-if="$check_action('/shop_info/table','add') || $check_action('/shop_info/view','add')" @click="$router.push('./view?')">修改资料</el-button>
					</el-col>
				</el-col>
			</el-row>
		</el-form>

		<el-table :data="list" @selection-change="selectionChange" @sort-change="$sortChange" style="width: 100%" id="dataTable">
			<el-table-column fixed type="selection" tooltip-effect="dark" width="55">
			</el-table-column>
			<el-table-column prop="shop_name" @sort-change="$sortChange" label="店铺名称"
				v-if="$check_field('get','shop_name')" min-width="200">
			</el-table-column>
			<el-table-column prop="shop_address" @sort-change="$sortChange" label="店铺地址"
				v-if="$check_field('get','shop_address')" min-width="200">
			</el-table-column>
			<el-table-column prop="contact_phone" @sort-change="$sortChange" label="联系电话"
				v-if="$check_field('get','contact_phone')" min-width="160">
			</el-table-column>
			<el-table-column prop="examine_state" label="审核状态" min-width="120">
			</el-table-column>

			<el-table-column sortable prop="update_time" label="更新时间" min-width="200">
				<template slot-scope="scope">
					{{ $toTime(scope.row["update_time"],"yyyy-MM-dd hh:mm:ss") }}
				</template>
			</el-table-column>
			<el-table-column fixed="right" label="操作" min-width="160"
				v-if="$check_action('/shop_info/table','set') || $check_action('/shop_info/view','set') || $check_action('/shop_info/view','get')">
				<template slot-scope="scope">
					<div class="view_a">
						<router-link class="e-button el-button--small is-plain el-button--success"
							style="margin: 5px !important;"
							v-if="$check_action('/shop_info/table','set') || $check_action('/shop_info/view','set') || $check_action('/shop_info/view','get')"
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
	</el-main>
</template>

<script>
	import mixin from "@/mixins/page.js";

	export default {
		mixins: [mixin],
		data() {
			return {
				showModal: false,
				// 获取数据地址
				url_get_list: "~/api/shop_info/get_list?like=0",
				url_del: "~/api/shop_info/del?",

				// 字段ID
				field: "shop_info_id",

				// 查询
				query: {
					"size": 7,
					"page": 1,
					"shop_name": "",
					"create_time": "",
					"orderby": `create_time desc`
				},

				// 数据
				list: [],
				message: '',
			}
		},
		methods: {
			/**
			 * 获取列表前处理：普通管理员只看自己的店铺
			 */
			get_list_before(param) {
				var user_group = this.user.user_group;
				if (user_group === '普通管理员') {
					param["user_id"] = this.user.user_id;
				}
				return param;
			},

			/**
			 * @description 获取到列表事件
			 */
			get_list_after: function get_list_after(res, func, url) {
			},
		},
		created() {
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
</style>
