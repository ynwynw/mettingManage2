package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.HuiyishileixingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.HuiyishileixingView;


/**
 * 会议室类型
 *
 * @author 
 * @email 
 * @date 2025-05-14 19:28:59
 */
public interface HuiyishileixingService extends IService<HuiyishileixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HuiyishileixingView> selectListView(Wrapper<HuiyishileixingEntity> wrapper);
   	
   	HuiyishileixingView selectView(@Param("ew") Wrapper<HuiyishileixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<HuiyishileixingEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<HuiyishileixingEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<HuiyishileixingEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<HuiyishileixingEntity> wrapper);



}

