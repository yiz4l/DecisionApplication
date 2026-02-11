package com.yizl.decisionapplication.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yizl.decisionapplication.domain.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
