package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.HuiyishileixingDao;
import com.cl.entity.HuiyishileixingEntity;
import com.cl.service.HuiyishileixingService;
import com.cl.entity.view.HuiyishileixingView;

@Service("huiyishileixingService")
public class HuiyishileixingServiceImpl extends ServiceImpl<HuiyishileixingDao, HuiyishileixingEntity> implements HuiyishileixingService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HuiyishileixingEntity> page = this.selectPage(
                new Query<HuiyishileixingEntity>(params).getPage(),
                new EntityWrapper<HuiyishileixingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<HuiyishileixingEntity> wrapper) {
		  Page<HuiyishileixingView> page =new Query<HuiyishileixingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<HuiyishileixingView> selectListView(Wrapper<HuiyishileixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HuiyishileixingView selectView(Wrapper<HuiyishileixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<HuiyishileixingEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<HuiyishileixingEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<HuiyishileixingEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
