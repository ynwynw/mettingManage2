	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import news from '@/views/news/list'
	import huiyishileixing from '@/views/huiyishileixing/list'
	import quxiaoyuyue from '@/views/quxiaoyuyue/list'
	import yonghu from '@/views/yonghu/list'
	import qiyeyuangong from '@/views/qiyeyuangong/list'
	import huiyishiyuyue from '@/views/huiyishiyuyue/list'
	import storeup from '@/views/storeup/list'
	import config from '@/views/config/list'
	import users from '@/views/users/list'
	import huiyishixinxi from '@/views/huiyishixinxi/list'
	import usersCenter from '@/views/users/center'
	import qiyeyuangongRegister from '@/views/qiyeyuangong/register'
	import qiyeyuangongCenter from '@/views/qiyeyuangong/center'

export const routes = [{
		path: '/login',
		name: 'login',
        meta: { title: '登录' },
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
        meta: { title: '首页' },
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: 'home',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true,
                title: '首页'
			}
		}, {
			path: '/updatepassword',
			name: 'updatepassword',
            meta: { title: '修改密码' },
			component: () => import('../views/updatepassword.vue')
		}

		,{
			path: '/usersCenter',
			name: 'usersCenter',
            meta: { title: '管理员个人中心' },
			component: usersCenter
		}
		,{
			path: '/qiyeyuangongCenter',
			name: 'qiyeyuangongCenter',
            meta: { title: '企业员工个人中心' },
			component: qiyeyuangongCenter
		}
		,{
			path: '/news',
			name: 'news',
            meta: { title: '会议室资讯' },
			component: news
		}
		,{
			path: '/huiyishileixing',
			name: 'huiyishileixing',
            meta: { title: '会议室类型' },
			component: huiyishileixing
		}
		,{
			path: '/quxiaoyuyue',
			name: 'quxiaoyuyue',
            meta: { title: '取消预约' },
			component: quxiaoyuyue
		}
		,{
			path: '/yonghu',
			name: 'yonghu',
            meta: { title: '用户' },
			component: yonghu
		}
		,{
			path: '/qiyeyuangong',
			name: 'qiyeyuangong',
            meta: { title: '企业员工' },
			component: qiyeyuangong
		}
		,{
			path: '/huiyishiyuyue',
			name: 'huiyishiyuyue',
            meta: { title: '会议室预约' },
			component: huiyishiyuyue
		}
		,{
			path: '/storeup',
			name: 'storeup',
            meta: { title: '我的收藏' },
			component: storeup
		}
		,{
			path: '/config',
			name: 'config',
            meta: { title: '轮播图' },
			component: config
		}
		,{
			path: '/users',
			name: 'users',
            meta: { title: '管理员' },
			component: users
		}
		,{
			path: '/huiyishixinxi',
			name: 'huiyishixinxi',
            meta: { title: '会议室信息' },
			component: huiyishixinxi
		}
		]
	},
	{
		path: '/qiyeyuangongRegister',
		name: 'qiyeyuangongRegister',
        meta: { title: '企业员工注册' },
		component: qiyeyuangongRegister
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
