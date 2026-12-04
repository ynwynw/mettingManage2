package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.entity.TokenEntity;
import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.QiyeyuangongEntity;
import com.cl.entity.view.QiyeyuangongView;

import com.cl.service.QiyeyuangongService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 企业员工
 * 后端接口
 * @author 
 * @email 
 * @date 2025-05-14 19:28:59
 */
@RestController
@RequestMapping("/qiyeyuangong")
public class QiyeyuangongController {
    @Autowired
    private QiyeyuangongService qiyeyuangongService;



	@Autowired
	private TokenService tokenService;
	
	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		QiyeyuangongEntity u = qiyeyuangongService.selectOne(new EntityWrapper<QiyeyuangongEntity>().eq("yuangongzhanghao", username));
        if(u==null || !u.getMima().equals(password)) {
            return R.error("账号或密码不正确");
        }
		String token = tokenService.generateToken(u.getId(), username,"qiyeyuangong",  "企业员工" );
		return R.ok().put("token", token);
	}


	
	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody QiyeyuangongEntity qiyeyuangong){
    	//ValidatorUtils.validateEntity(qiyeyuangong);
                            QiyeyuangongEntity u = qiyeyuangongService.selectOne(new EntityWrapper<QiyeyuangongEntity>().eq("yuangongzhanghao", qiyeyuangong.getYuangongzhanghao()));
                                                                        		if(u!=null) {
			return R.error("注册用户已存在");
		}
		Long uId = new Date().getTime();
		qiyeyuangong.setId(uId);
        qiyeyuangongService.insert(qiyeyuangong);
        return R.ok();
    }

	
	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}
	
	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        return R.ok().put("data", qiyeyuangongService.selectView(new EntityWrapper<QiyeyuangongEntity>().eq("id", id)));
    }
    
    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	QiyeyuangongEntity u = qiyeyuangongService.selectOne(new EntityWrapper<QiyeyuangongEntity>().eq("yuangongzhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        u.setMima("123456");
        qiyeyuangongService.updateById(u);
        return R.ok("密码已重置为：123456");
    }






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,QiyeyuangongEntity qiyeyuangong,
                                                                                                        HttpServletRequest request){
                                    EntityWrapper<QiyeyuangongEntity> ew = new EntityWrapper<QiyeyuangongEntity>();
                                                                                                                                                            
        
        
        PageUtils page = qiyeyuangongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qiyeyuangong), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,QiyeyuangongEntity qiyeyuangong,
		HttpServletRequest request){
        EntityWrapper<QiyeyuangongEntity> ew = new EntityWrapper<QiyeyuangongEntity>();

		PageUtils page = qiyeyuangongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qiyeyuangong), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( QiyeyuangongEntity qiyeyuangong){
       	EntityWrapper<QiyeyuangongEntity> ew = new EntityWrapper<QiyeyuangongEntity>();
      	ew.allEq(MPUtil.allEQMapPre( qiyeyuangong, "qiyeyuangong")); 
        return R.ok().put("data", qiyeyuangongService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(QiyeyuangongEntity qiyeyuangong){
        EntityWrapper< QiyeyuangongEntity> ew = new EntityWrapper< QiyeyuangongEntity>();
 		ew.allEq(MPUtil.allEQMapPre( qiyeyuangong, "qiyeyuangong")); 
		QiyeyuangongView qiyeyuangongView =  qiyeyuangongService.selectView(ew);
		return R.ok("查询企业员工成功").put("data", qiyeyuangongView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        QiyeyuangongEntity qiyeyuangong = qiyeyuangongService.selectById(id);
		qiyeyuangong = qiyeyuangongService.selectView(new EntityWrapper<QiyeyuangongEntity>().eq("id", id));
        return R.ok().put("data", qiyeyuangong);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        QiyeyuangongEntity qiyeyuangong = qiyeyuangongService.selectById(id);
		qiyeyuangong = qiyeyuangongService.selectView(new EntityWrapper<QiyeyuangongEntity>().eq("id", id));
        return R.ok().put("data", qiyeyuangong);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody QiyeyuangongEntity qiyeyuangong, HttpServletRequest request){
        if(qiyeyuangongService.selectCount(new EntityWrapper<QiyeyuangongEntity>().eq("yuangongzhanghao", qiyeyuangong.getYuangongzhanghao()))>0) {
            return R.error("员工账号已存在");
        }
    	qiyeyuangong.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(qiyeyuangong);
        QiyeyuangongEntity u = qiyeyuangongService.selectOne(new EntityWrapper<QiyeyuangongEntity>().eq("yuangongzhanghao", qiyeyuangong.getYuangongzhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		qiyeyuangong.setId(new Date().getTime());
        qiyeyuangongService.insert(qiyeyuangong);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody QiyeyuangongEntity qiyeyuangong, HttpServletRequest request){
        if(qiyeyuangongService.selectCount(new EntityWrapper<QiyeyuangongEntity>().eq("yuangongzhanghao", qiyeyuangong.getYuangongzhanghao()))>0) {
            return R.error("员工账号已存在");
        }
    	qiyeyuangong.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(qiyeyuangong);
        QiyeyuangongEntity u = qiyeyuangongService.selectOne(new EntityWrapper<QiyeyuangongEntity>().eq("yuangongzhanghao", qiyeyuangong.getYuangongzhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		qiyeyuangong.setId(new Date().getTime());
        qiyeyuangongService.insert(qiyeyuangong);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody QiyeyuangongEntity qiyeyuangong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(qiyeyuangong);
        qiyeyuangongService.updateById(qiyeyuangong);//全部更新
        if(null!=qiyeyuangong.getYuangongzhanghao())
        {
            // 修改token
            TokenEntity tokenEntity = new TokenEntity();
            tokenEntity.setUsername(qiyeyuangong.getYuangongzhanghao());
            tokenService.update(tokenEntity, new EntityWrapper<TokenEntity>().eq("userid", qiyeyuangong.getId()));
        }
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        qiyeyuangongService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
