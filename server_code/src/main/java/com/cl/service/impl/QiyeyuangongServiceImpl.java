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


import com.cl.dao.QiyeyuangongDao;
import com.cl.entity.QiyeyuangongEntity;
import com.cl.service.QiyeyuangongService;
import com.cl.entity.view.QiyeyuangongView;

@Service("qiyeyuangongService")
public class QiyeyuangongServiceImpl extends ServiceImpl<QiyeyuangongDao, QiyeyuangongEntity> implements QiyeyuangongService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<QiyeyuangongEntity> page = this.selectPage(
                new Query<QiyeyuangongEntity>(params).getPage(),
                new EntityWrapper<QiyeyuangongEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<QiyeyuangongEntity> wrapper) {
		  Page<QiyeyuangongView> page =new Query<QiyeyuangongView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<QiyeyuangongView> selectListView(Wrapper<QiyeyuangongEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public QiyeyuangongView selectView(Wrapper<QiyeyuangongEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
