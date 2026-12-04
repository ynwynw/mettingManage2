<template>
	<div>
		<div class="home_box">
			<!-- 会议室信息推荐 -->
			<div class="recomList_view">
				<div class="recomList_title">
                    <span>会议室信息推荐</span>
                </div>
				<div class="recommend_list_one">
					<div class="recommend_item animation_box" v-for="(item,index) in huiyishixinxiRecomList" :key="index" @click="detailClick('huiyishixinxi',item.id)">
						<div class="recommend_img_box">
							<img class="recommend_img" v-if="isHttp(item.huiyishitupian)" :src="item.huiyishitupian.split(',')[0]" alt="">
							<img class="recommend_img" v-else :src="item.huiyishitupian?$config.url + item.huiyishitupian.split(',')[0]:''" alt="">
						</div>
						<div class="recommend_content">
							<div class="recommend_title">
								会议室名称：{{item.huiyishimingcheng}}
							</div>
							<div class="recommend_title">
								会议室位置：{{item.huiyishiweizhi}}
							</div>
							<div class="recommend_bottom">
								<div class="recommend_like" v-if="item.thumbsupNumber">
									<span class="iconfont icon-thumb-up-line1 like_icon"></span>
									<div class="num">{{item.thumbsupNumber}}</div>
								</div>
								<div class="recommend_collect" v-if="item.storeupNumber">
									<el-icon><StarFilled /></el-icon>
									<div class="num">{{item.storeupNumber}}</div>
								</div>
								<div class="recommend_clickNum" v-if="item.clickNumber">
									<el-icon><View /></el-icon>
									<div class="num">{{item.clickNumber}}</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="recommend_more_view" @click="moreClick('huiyishixinxi')">
					<span class="recommend_more_text">更多 +</span>
				</div>
			</div>
			<!-- 会议室资讯 -->
			<div class="newsList_view">
				<div class="ntitle"> <div class="n1">会议室资讯</div> </div>
				
				    <div class="nlist">
				         <ul> 
				        <li v-for="(item,index) in newsList" :key="index" @click="newsDetailClick(item)">
				          
				          <div class="imgbox">
				                <img :src="item.imgUrl" >
				            </div>
				          
				          <div class="infobox">
				            <div class="nam">{{item.title}}</div>
				            <div class="info">{{item.introduction}}</div>
				          </div>
				          
				          <div class="tim"><div class="t2">{{moment(item.addtime).format('YYYY-MM-DD')}}</div></div>
				          
				        </li>
				         </ul> 
				    </div>
				
				<div class="nmore" @click="moreClick('news')" style="cursor: pointer">更多 +</div>
			</div>

		</div>
		<formModel ref="newsFormModelRef"></formModel>
	</div>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	import moment from 'moment'
	import {
		useRouter
	} from 'vue-router';
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const router = useRouter()
	//会议室信息推荐
	const huiyishixinxiRecomList = ref([])
	const gethuiyishixinxiRecomList = () => {
		let autoSortUrl = 'huiyishixinxi/autoSort'
		let params = {
			page: 1,
			limit: 3
		}
		context?.$http({
			url: autoSortUrl,
			method: 'get',
			params: params
		}).then(res => {
			huiyishixinxiRecomList.value = res.data.data.list
			huiyishixinxiRecomList.value.forEach(item=>{
				if(!isHttp(item.huiyishitupian)){
					item.imgUrls = item.huiyishitupian.split(',').map(item=>context.$config.url+item)
				}
			})
		})
	}
	//会议室资讯弹窗
	import formModel from './news/formModel'
	const newsFormModelRef = ref(null)
	//会议室资讯
	const newsList = ref([])
	const getNewsList = () => {
		context?.$http({
			url: 'news/list',
			method: 'get',
			params:{
				page:1,
				limit: 6,
                sort:'id',
                order:'desc',
			}
		}).then(res=>{
			newsList.value = res.data.data.list
			newsList.value.forEach(item=>{
				if(!isHttp(item.picture)){
					item.imgUrl=context.$config.url+item.picture.split(',')[0]
				}
			})
		})
	}
	const newsDetailClick = (item) => {
		if (item && item.id){
			newsFormModelRef.value.init(item.id)
		}
	}
	//判断图片链接是否带http
	const isHttp = (str) => {
        return str && str.substr(0,4)=='http';
    }
	//跳转详情
	const detailClick = (table,id) => {
		router.push(`/index/${table}Detail?id=${id}`)
	}
	const moreClick = (table) => {
		router.push(`/index/${table}List`)
	}
	const init = () => {
		//会议室信息推荐
		gethuiyishixinxiRecomList()
		//会议室资讯
		getNewsList()
	}
	init()
</script>

<style lang="scss">
	.home_box {
	}

	// 推荐
	.recomList_view {
		.recomList_title {
		}
		// list
		.recommend_list_one {
			.recommend_item {
			}
			.recommend_img_box {
				.recommend_img {
				}
			}
			.recommend_content {
				.recommend_title {
				}
				.recommend_price {
				}
				.recommend_bottom {
					.recommend_like {
						.like_icon {
						}
						.num {
						}
					}
					.recommend_collect {
						.el-icon {
						}
						.num {
						}
					}
					.recommend_clickNum {
						color: #999;
						display: flex;
						font-size: 16px;
						align-items: center;
						.el-icon {
							margin: 0 4px 0 0;
							color: inherit;
						}
						.num {
							color: inherit;
						}
					}
				}
			}
		}
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1.05) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.recommend_more_view {
			.recommend_more_text {
			}
		}
	}
	// 推荐
	// 新闻资讯
	.newsList_view {

		.newsList_title {
		}
		// list
		.news_list_one {
			display: flex;
			flex-wrap: wrap;
			.news_item {
				box-shadow: 0 4px 6px rgba(0,0,0,.3);
				margin: 0 10px 10px;
				background: #fff;
				display: flex;
				width: calc(33% - 20px);
				align-items: center;
				.news_img_box {
					width: 40%;
					font-size: 0;
					.news_img {
						object-fit: cover;
						width: 100%;
						height: 200px;
					}
				}
				.news_content {
					margin: 0 0 0 20px;
					width: calc(60% - 20px);
					.news_title {
						font-weight: bold;
						font-size: 20px;
					}
					.news_text {
						font-size: 14px;
						line-height: 1.5;
					}
					.news_time {
						color: #999;
						width: 100%;
						text-align: right;
					}
				}
			}
		}
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.news_more_view {
			.news_more_text {
			}
			.el-icon {
			}
		}
	}
	// 新闻资讯
	// 首页展示
	.homeList_view {

		.homeList_title {
		}
		// list
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.homeList_more_view {
			cursor: pointer;
			.homeList_more_text {
			}
		}
	}
	// 首页展示
</style>
<style lang="scss">
.home_box{
    width: 100%;
    margin: 0px auto;
    display: flex;
    flex-wrap: wrap;
    justify-content: space-between;
    background: #fff;
}
/* 总盒子 */
.recomList_view {
    width: 100%;
    order: 1;
    padding: 20px calc((100% - 1200px)/2) 60px;
    background: url() center top / cover no-repeat;
    text-align: center;
    position:relative;
    order:4;
}
/* 标题 */
.recomList_view .recomList_title{
    width: 100%;
    text-align: left;
    font-size: 22px;
    color: #333;
    margin: 0px 0px 20px;
    border-left:4px solid #d00;
    padding-left:10px;
}
/* 样式一 总盒子 */
.recomList_view .recommend_list_one{
    width: 1200px;
    display: flex;
    flex-wrap: wrap;
    margin: 0px auto;
}
/* item */
.recomList_view .recommend_list_one .recommend_item{
    width: calc(32% - 0px);
    margin: 0px 2% 20px 0;
    background: rgb(255, 255, 255);
    cursor: pointer;
}
.recomList_view .recommend_list_one .recommend_item:nth-child(3n){
    margin-right:0px; 
}

/* 图片 盒子 */
.recomList_view .recommend_list_one .recommend_item .recommend_img_box{
    width: 100%;
    height: 280px;
    overflow: hidden;
    margin: 0px 0px 5px;
}
/* 图片 */
.recomList_view .recommend_list_one .recommend_item .recommend_img_box .recommend_img{
    width: 100%;
    height: 100%;
    object-fit: cover;
}

/* 内容区 盒子 */
.recomList_view .recommend_list_one .recommend_item .recommend_content{
    width: 100%;
}
/* 标题 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_title{
    font-size: 16px;
    text-align: left;
    font-weight: 600;
    color: rgb(0, 0, 0);
    width: 100%;
    line-height: 1.5;
    overflow: hidden;
    white-space: nowrap;
    text-overflow: ellipsis;
}
/* 价格 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_price{
    width: 100%;
    padding: 0 10px;
    color: rgb(255, 0, 0);
    text-align: right;
    font-size: 16px;
}

/* 底部 小元素 总盒子 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_bottom{
    width: 100%;
    display: flex;
    align-items: center;
    padding: 0 10px;
}
/* 点赞 盒子 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_bottom .recommend_like{
    display: flex;
    align-items: center;
    color: rgb(153, 153, 153);
    font-size: 16px;
    margin: 0px 10px 0px 0px;
}
/* 图标 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_bottom .like_icon{
    color: inherit;
    margin: 0px 4px 0px 0px;
}
/* 关注 盒子 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_bottom .recommend_collect{
    display: flex;
    align-items: center;
    color: rgb(153, 153, 153);
    font-size: 16px;
    margin: 0px 10px 0px 0px;
}
/* 图标 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_bottom .recommend_collect .el-icon-star-on{
    color: inherit;
    margin: 0px 4px 0px 0px;
}
/* 数量 */
.recomList_view .recommend_list_one .recommend_item .recommend_content .recommend_bottom .recommend_collect .num{
    color: inherit;
}

/* 更多 */
.recomList_view .recommend_more_view{
    width: auto;
    margin: 0px;
    cursor: pointer;
    font-size: 16px;
    color: rgb(51, 51, 51);
    text-align: center;
    background: none;
    display: inline-block;
    padding: 0px;
    position: absolute;
    top: 26px;
    right: calc((100% - 1220px) / 2);
}
.recomList_view .recommend_more_view .recommend_more_text{
    cursor: pointer;
    font-size: 16px;
    color: rgb(51, 51, 51);
    text-align: center;
}

/* 总盒子 */
.newsList_view {
    width: 100%;
    margin:0;
    padding: 0px 0;
    background: #fff;
    overflow: hidden;
    position:relative;
    order: 2;
    display:block;
}
/* 自定义 start*/
.newsList_view .ntitle{
    width: 1200px;
    margin: 0px auto 20px;
    border-left:4px solid #d00;
    padding-left:10px;
}
.newsList_view .ntitle .n1{
    display:block;
    text-align: left;
    font-size: 22px;
    color: #333;
}
.newsList_view .ntitle .n2{
    display:block;
    font-size: 18px;
    line-height:30px;
    color:#ccc;
    margin-left:5px;
}
.newsList_view .nlist{
    width: 1200px;
    margin:30px auto 0;
}
.newsList_view .nlist ul{
    margin:0;
    padding:0;
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    align-content: flex-start;
}
.newsList_view .nlist ul li{
    width: calc(32% - 0px);
    text-align: left;
    background: none;
    border: 0px dashed #aaa;
    cursor:pointer;
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    justify-content: space-between;
    margin:0 2% 30px 0;
}
.newsList_view .nlist ul li:nth-child(3n){
    margin-right:0px; 
}
.newsList_view .nlist ul li .imgbox{
    width: 100%;
    height: 220px;
    margin-bottom:5px; 
}
.newsList_view .nlist ul li .imgbox img{
    width: 100%;
    height: 100%;
    object-fit: cover;
}

.newsList_view .nlist ul li .tim {
    display: flex;
    flex-wrap: wrap;
    width: 100%;
}
.newsList_view .nlist ul li .tim .t1 {
    width: 100%;
    text-align: left;
    font-size: 48px;
    line-height: 1;
    border-bottom:1px solid #ddd;
    color: #ddd;
}
.newsList_view .nlist ul li .tim .t2 {
    width: 100%;
    text-align: left;
    line-height: 30px;
    color: #999;
}
.newsList_view .nlist ul li .infobox {
    width: calc(100% - 0px);
    padding:0;
}
.newsList_view .nlist ul li .infobox .nam {
    color: #333;
    font-size: 15px;
    font-weight: 600;
    line-height: 24px;
    width:100%; 
    white-space:nowrap;
    overflow:hidden;
    text-overflow:ellipsis;
}
.newsList_view .nlist ul li .infobox .info {
    color: #888;
    font-size: 15px;
    line-height: 24px;
    height:48px;
    overflow:hidden;
    margin-top: 5px;
}

/* 更多 */
.newsList_view .nmore{
    width: auto;
    margin: 0px;
    cursor: pointer;
    font-size: 16px;
    color:#333;
    text-align: center;
    background: none;
    display: inline-block;
    padding: 0px;
    position: absolute;
    top: 6px;
    right: calc((100% - 1220px) / 2);
}
/* 自定义 end*/

</style>