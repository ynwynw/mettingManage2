package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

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

import com.cl.entity.HuiyishiyuyueEntity;
import com.cl.entity.view.HuiyishiyuyueView;

import com.cl.service.HuiyishiyuyueService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 会议室预约
 * 后端接口
 * @author 
 * @email 
 * @date 2025-05-14 19:28:59
 */
@RestController
@RequestMapping("/huiyishiyuyue")
public class HuiyishiyuyueController {
    @Autowired
    private HuiyishiyuyueService huiyishiyuyueService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,HuiyishiyuyueEntity huiyishiyuyue,
                                                                                                                                                                                                                    HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                    if(tableName.equals("qiyeyuangong")) {
                    huiyishiyuyue.setYuangongzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                if(tableName.equals("yonghu")) {
                    huiyishiyuyue.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                    EntityWrapper<HuiyishiyuyueEntity> ew = new EntityWrapper<HuiyishiyuyueEntity>();
                                                                                                                                                                                                                                                                                                                                                
        
        
        PageUtils page = huiyishiyuyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huiyishiyuyue), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,HuiyishiyuyueEntity huiyishiyuyue,
		HttpServletRequest request){
        EntityWrapper<HuiyishiyuyueEntity> ew = new EntityWrapper<HuiyishiyuyueEntity>();

		PageUtils page = huiyishiyuyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huiyishiyuyue), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( HuiyishiyuyueEntity huiyishiyuyue){
       	EntityWrapper<HuiyishiyuyueEntity> ew = new EntityWrapper<HuiyishiyuyueEntity>();
      	ew.allEq(MPUtil.allEQMapPre( huiyishiyuyue, "huiyishiyuyue")); 
        return R.ok().put("data", huiyishiyuyueService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(HuiyishiyuyueEntity huiyishiyuyue){
        EntityWrapper< HuiyishiyuyueEntity> ew = new EntityWrapper< HuiyishiyuyueEntity>();
 		ew.allEq(MPUtil.allEQMapPre( huiyishiyuyue, "huiyishiyuyue")); 
		HuiyishiyuyueView huiyishiyuyueView =  huiyishiyuyueService.selectView(ew);
		return R.ok("查询会议室预约成功").put("data", huiyishiyuyueView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        HuiyishiyuyueEntity huiyishiyuyue = huiyishiyuyueService.selectById(id);
		huiyishiyuyue = huiyishiyuyueService.selectView(new EntityWrapper<HuiyishiyuyueEntity>().eq("id", id));
        return R.ok().put("data", huiyishiyuyue);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        HuiyishiyuyueEntity huiyishiyuyue = huiyishiyuyueService.selectById(id);
		huiyishiyuyue = huiyishiyuyueService.selectView(new EntityWrapper<HuiyishiyuyueEntity>().eq("id", id));
        return R.ok().put("data", huiyishiyuyue);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody HuiyishiyuyueEntity huiyishiyuyue, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(huiyishiyuyue);
        huiyishiyuyueService.insert(huiyishiyuyue);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody HuiyishiyuyueEntity huiyishiyuyue, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(huiyishiyuyue);
        huiyishiyuyueService.insert(huiyishiyuyue);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody HuiyishiyuyueEntity huiyishiyuyue, HttpServletRequest request){
        //ValidatorUtils.validateEntity(huiyishiyuyue);
        huiyishiyuyueService.updateById(huiyishiyuyue);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<HuiyishiyuyueEntity> list = new ArrayList<HuiyishiyuyueEntity>();
        for(Long id : ids) {
            HuiyishiyuyueEntity huiyishiyuyue = huiyishiyuyueService.selectById(id);
            huiyishiyuyue.setSfsh(sfsh);
            huiyishiyuyue.setShhf(shhf);
            list.add(huiyishiyuyue);
        }
        huiyishiyuyueService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        huiyishiyuyueService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
