import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import newsList from '@/views/pages/news/list'
import yonghuList from '@/views/pages/yonghu/list'
import yonghuDetail from '@/views/pages/yonghu/formModel'
import yonghuAdd from '@/views/pages/yonghu/formAdd'
import yonghuRegister from '@/views/pages/yonghu/register'
import yonghuCenter from '@/views/pages/yonghu/center'
import qiyeyuangongList from '@/views/pages/qiyeyuangong/list'
import qiyeyuangongDetail from '@/views/pages/qiyeyuangong/formModel'
import qiyeyuangongAdd from '@/views/pages/qiyeyuangong/formAdd'
import huiyishileixingList from '@/views/pages/huiyishileixing/list'
import huiyishileixingDetail from '@/views/pages/huiyishileixing/formModel'
import huiyishileixingAdd from '@/views/pages/huiyishileixing/formAdd'
import huiyishixinxiList from '@/views/pages/huiyishixinxi/list'
import huiyishixinxiDetail from '@/views/pages/huiyishixinxi/formModel'
import huiyishixinxiAdd from '@/views/pages/huiyishixinxi/formAdd'
import storeupList from '@/views/pages/storeup/list'
import huiyishiyuyueList from '@/views/pages/huiyishiyuyue/list'
import huiyishiyuyueDetail from '@/views/pages/huiyishiyuyue/formModel'
import huiyishiyuyueAdd from '@/views/pages/huiyishiyuyue/formAdd'
import quxiaoyuyueList from '@/views/pages/quxiaoyuyue/list'
import quxiaoyuyueDetail from '@/views/pages/quxiaoyuyue/formModel'
import quxiaoyuyueAdd from '@/views/pages/quxiaoyuyue/formAdd'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'newsList',
			component: newsList
		}
		, {
			path: 'yonghuList',
			component: yonghuList
		}, {
			path: 'yonghuDetail',
			component: yonghuDetail
		}, {
			path: 'yonghuAdd',
			component: yonghuAdd
		}
		, {
			path: 'yonghuCenter',
			component: yonghuCenter
		}
		, {
			path: 'qiyeyuangongList',
			component: qiyeyuangongList
		}, {
			path: 'qiyeyuangongDetail',
			component: qiyeyuangongDetail
		}, {
			path: 'qiyeyuangongAdd',
			component: qiyeyuangongAdd
		}
		, {
			path: 'huiyishileixingList',
			component: huiyishileixingList
		}, {
			path: 'huiyishileixingDetail',
			component: huiyishileixingDetail
		}, {
			path: 'huiyishileixingAdd',
			component: huiyishileixingAdd
		}
		, {
			path: 'huiyishixinxiList',
			component: huiyishixinxiList
		}, {
			path: 'huiyishixinxiDetail',
			component: huiyishixinxiDetail
		}, {
			path: 'huiyishixinxiAdd',
			component: huiyishixinxiAdd
		}
        , {
            path: 'storeupList',
            component: storeupList
        }
		, {
			path: 'huiyishiyuyueList',
			component: huiyishiyuyueList
		}, {
			path: 'huiyishiyuyueDetail',
			component: huiyishiyuyueDetail
		}, {
			path: 'huiyishiyuyueAdd',
			component: huiyishiyuyueAdd
		}
		, {
			path: 'quxiaoyuyueList',
			component: quxiaoyuyueList
		}, {
			path: 'quxiaoyuyueDetail',
			component: quxiaoyuyueDetail
		}, {
			path: 'quxiaoyuyueAdd',
			component: quxiaoyuyueAdd
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/yonghuRegister',
		component: yonghuRegister
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
