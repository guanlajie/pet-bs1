import Vue from 'vue';
import VueRouter from 'vue-router';
import index from '../views/index.vue';
import login from '../views/login.vue';
import forgot from '../views/forgot.vue';
Vue.use(VueRouter)

const routes = [
    // 主页
    {
        path: '/',
        name: 'index',
        component: index,
        meta: {
            index: 0,
            title: '首页'
        }
    },

    // 登录
    {
        path: '/login',
        name: 'login',
        component: login,
        meta: {
            index: 0,
            title: '登录'
        }
    },

    	
	
    // 忘记密码
    {
        path: '/forgot',
        name: "forgot",
        component: forgot,
        meta: {
            index: 0,
            title: '忘记密码'
        }
    },

    // 修改密码
    {
        path: '/user/password',
        name: "password",
        component: () => import("../views/user/password.vue"),
        meta: {
            index: 0,
            title: '修改密码'
        }
    },

    // 视频播放页
    {
        path: "/media/video",
        name: "video",
        component: () => import('../views/media/video.vue'),
        meta: {
            index: 0,
            title: "视频"
        }
    },

    // 音频播放页
    {
        path: "/media/audio",
        name: "audio",
        component: () => import('../views/media/audio.vue'),
        meta: {
            index: 0,
            title: "音频"
        }
    },

    
    
                // 轮播图路由
        {
            path: '/slides/table',
            name: 'slides_table',
            component: () => import('../views/slides/table.vue'),
            meta: {
                index: 0,
                title: '轮播图列表'
            }
        },
        {
            path: '/slides/view',
            name: 'slides_view',
            component: () => import('../views/slides/view.vue'),
            meta: {
                index: 0,
                title: '轮播图详情'
            }
        },
                    // 文章路由
            {
                path: '/article/table',
                name: 'article_table',
                component: () => import('../views/article/table.vue'),
                meta: {
                    index: 0,
                    title: '宠物资讯列表'
                }
            },
            {
                path: '/article/view',
                name: 'article_view',
                component: () => import('../views/article/view.vue'),
                meta: {
                    index: 0,
                    title: '宠物资讯详情'
                }
            },

            // 文章分类路由
            {
                path: '/article_type/table',
                name: 'article_type_table',
                component: () => import('../views/article_type/table.vue'),
                meta: {
                    index: 0,
                    title: '宠物资讯分类列表'
                }
            },
            {
                path: '/article_type/view',
                name: 'article_type_view',
                component: () => import('../views/article_type/view.vue'),
                meta: {
                    index: 0,
                    title: '宠物资讯分类详情'
                }
            },
                            
    
    
            // 公告路由
        {
            path: '/notice/table',
            name: 'notice_table',
            component: () => import('../views/notice/table.vue'),
            meta: {
                index: 0,
                title: '公告消息列表'
            }
        },
        {
            path: '/notice/view',
            name: 'notice_view',
            component: () => import('../views/notice/view.vue'),
            meta: {
                index: 0,
                title: '公告消息详情'
            }
        },
            	    
            // 评论路由
        {
            path: '/comment/table',
            name: 'comment_table',
            component: () => import('../views/comment/table.vue'),
            meta: {
                index: 0,
                title: '评论列表'
            }
        },
        {
            path: '/comment/view',
            name: 'comment_view',
            component: () => import('../views/comment/view.vue'),
            meta: {
                index: 0,
                title: '评论详情'
            }
        },
        	            // 普通用户路由
        {
            path: '/ordinary_user/table',
            name: 'ordinary_user_table',
            component: () => import('../views/ordinary_user/table.vue'),
            meta: {
                index: 0,
                title: '普通用户列表'
            }
        },
        {
            path: '/ordinary_user/view',
            name: 'ordinary_user_view',
            component: () => import('../views/ordinary_user/view.vue'),
            meta: {
                index: 0,
                title: '普通用户详情'
            }
        },
        // 商家路由
        {
            path: '/business_user/table',
            name: 'business_user_table',
            component: () => import('../views/business_user/table.vue'),
            meta: {
                index: 0,
                title: '商家列表'
            }
        },
        {
            path: '/business_user/view',
            name: 'business_user_view',
            component: () => import('../views/business_user/view.vue'),
            meta: {
                index: 0,
                title: '商家详情'
            }
        },
						            // 洗美预约路由
        {
            path: '/beauty_wash_appointment/table',
            name: 'beauty_wash_appointment_table',
            component: () => import('../views/beauty_wash_appointment/table.vue'),
            meta: {
                index: 0,
                title: '洗美预约列表'
            }
        },
        {
            path: '/beauty_wash_appointment/view',
            name: 'beauty_wash_appointment_view',
            component: () => import('../views/beauty_wash_appointment/view.vue'),
            meta: {
                index: 0,
                title: '洗美预约详情'
            }
        },
						            // 宠物寄养路由
        {
            path: '/pet_foster/table',
            name: 'pet_foster_table',
            component: () => import('../views/pet_foster/table.vue'),
            meta: {
                index: 0,
                title: '宠物寄养列表'
            }
        },
        {
            path: '/pet_foster/view',
            name: 'pet_foster_view',
            component: () => import('../views/pet_foster/view.vue'),
            meta: {
                index: 0,
                title: '宠物寄养详情'
            }
        },
						            // 宠物分类路由
        {
            path: '/pet_classification/table',
            name: 'pet_classification_table',
            component: () => import('../views/pet_classification/table.vue'),
            meta: {
                index: 0,
                title: '宠物分类列表'
            }
        },
        {
            path: '/pet_classification/view',
            name: 'pet_classification_view',
            component: () => import('../views/pet_classification/view.vue'),
            meta: {
                index: 0,
                title: '宠物分类详情'
            }
        },
						            // 宠物信息路由
        {
            path: '/pet_information/table',
            name: 'pet_information_table',
            component: () => import('../views/pet_information/table.vue'),
            meta: {
                index: 0,
                title: '宠物信息列表'
            }
        },
        {
            path: '/pet_information/view',
            name: 'pet_information_view',
            component: () => import('../views/pet_information/view.vue'),
            meta: {
                index: 0,
                title: '宠物信息详情'
            }
        },
						            // 领养申请路由
        {
            path: '/application_for_adoption/table',
            name: 'application_for_adoption_table',
            component: () => import('../views/application_for_adoption/table.vue'),
            meta: {
                index: 0,
                title: '领养申请列表'
            }
        },
        {
            path: '/application_for_adoption/view',
            name: 'application_for_adoption_view',
            component: () => import('../views/application_for_adoption/view.vue'),
            meta: {
                index: 0,
                title: '领养申请详情'
            }
        },
						    // 权限管理路由
						        {
						            path: '/auth/table',
						            name: 'auth_table',
						            component: () => import('../views/auth/table.vue'),
						            meta: {
						                index: 0,
						                title: '权限管理列表'
						            }
						        },
						        {
						            path: '/auth/view',
						            name: 'auth_view',
						            component: () => import('../views/auth/view.vue'),
						            meta: {
						                index: 0,
						                title: '权限管理详情'
						            }
						        },
						    				    // 物品分类路由
        {
            path: '/item_classification/table',
            name: 'item_classification_table',
            component: () => import('../views/item_classification/table.vue'),
            meta: {
                index: 0,
                title: '物品分类列表'
            }
        },
        {
            path: '/item_classification/view',
            name: 'item_classification_view',
            component: () => import('../views/item_classification/view.vue'),
            meta: {
                index: 0,
                title: '物品分类详情'
            }
        },
						            // 宠物物品路由
        {
            path: '/pet_items/table',
            name: 'pet_items_table',
            component: () => import('../views/pet_items/table.vue'),
            meta: {
                index: 0,
                title: '宠物物品列表'
            }
        },
        {
            path: '/pet_items/view',
            name: 'pet_items_view',
            component: () => import('../views/pet_items/view.vue'),
            meta: {
                index: 0,
                title: '宠物物品详情'
            }
        },
						            // 物品购买路由
        {
            path: '/item_purchase/table',
            name: 'item_purchase_table',
            component: () => import('../views/item_purchase/table.vue'),
            meta: {
                index: 0,
                title: '物品购买列表'
            }
        },
        {
            path: '/item_purchase/view',
            name: 'item_purchase_view',
            component: () => import('../views/item_purchase/view.vue'),
            meta: {
                index: 0,
                title: '物品购买详情'
            }
        },
					    	    // 用户路由
    {
        path: '/user/table',
        name: 'user_table',
        component: () => import('../views/user/table.vue'),
        meta: {
            index: 0,
            title: '用户列表'
        }
    },
    {
        path: '/user/view',
        name: 'user_view',
        component: () => import('../views/user/view.vue'),
        meta: {
            index: 0,
            title: '用户详情'
        }
    },
    {
        path: '/user/info',
        name: 'user_info',
        component: () => import('../views/user/info.vue'),
        meta: {
            index: 0,
            title: '个人信息'
        }
    },
    // 用户组路由
    {
        path: '/user_group/table',
        name: 'user_group_table',
        component: () => import('../views/user_group/table.vue'),
        meta: {
            index: 0,
            title: '用户组列表'
        }
    },
    {
        path: '/user_group/view',
        name: 'user_group_view',
        component: () => import('../views/user_group/view.vue'),
        meta: {
            index: 0,
            title: '用户组详情'
        }
    },
    // 店铺管理路由
    {
        path: '/shop_info/table',
        name: 'shop_info_table',
        component: () => import('../views/shop_info/table.vue'),
        meta: {
            index: 0,
            title: '店铺信息列表'
        }
    },
    {
        path: '/shop_info/view',
        name: 'shop_info_view',
        component: () => import('../views/shop_info/view.vue'),
        meta: {
            index: 0,
            title: '店铺信息详情'
        }
    }
]

const router = new VueRouter({
    mode: 'hash',
    base: process.env.BASE_URL,
    routes
})

router.beforeEach((to, from, next) => {
    let token = to.query.token;
    if (token) {
        $.db.set("token", token, 120);
    }
    next();
})

router.afterEach((to, from, next) => {
    let title = "基于小程序的宠物领养与寄养平台服务平台-admin";
    document.title = title;
})

export default router
