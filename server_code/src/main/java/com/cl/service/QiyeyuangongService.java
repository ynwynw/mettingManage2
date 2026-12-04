package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.QiyeyuangongEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.QiyeyuangongView;


/**
 * 企业员工
 *
 * @author 
 * @email 
 * @date 2025-05-14 19:28:59
 */
public interface QiyeyuangongService extends IService<QiyeyuangongEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<QiyeyuangongView> selectListView(Wrapper<QiyeyuangongEntity> wrapper);
   	
   	QiyeyuangongView selectView(@Param("ew") Wrapper<QiyeyuangongEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<QiyeyuangongEntity> wrapper);
   	
   
}

