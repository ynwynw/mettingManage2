package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.HuiyishiyuyueEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.HuiyishiyuyueView;


/**
 * 会议室预约
 *
 * @author 
 * @email 
 * @date 2025-05-14 19:28:59
 */
public interface HuiyishiyuyueService extends IService<HuiyishiyuyueEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HuiyishiyuyueView> selectListView(Wrapper<HuiyishiyuyueEntity> wrapper);
   	
   	HuiyishiyuyueView selectView(@Param("ew") Wrapper<HuiyishiyuyueEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<HuiyishiyuyueEntity> wrapper);
   	
   
}

