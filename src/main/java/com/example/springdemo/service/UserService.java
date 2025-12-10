package com.example.springdemo.service;

import com.example.springdemo.domain.User;
import com.example.springdemo.mapper.UserMapper;
import com.github.pagehelper.PageHelper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户业务服务层
 * 说明：
 * - 负责承载业务逻辑（此处为简化示例，直接调用 Mapper）
 */
@Service
public class    UserService {
    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    /**
     * 查询所有用户
     */
    public List<User> listUsers() {
        return userMapper.findAll();
    }

    /**
     * 新增用户
     */
    public User createUser(User user) {
        userMapper.insert(user);
        return user; // 主键 id 已通过 useGeneratedKeys 自动回填
    }

    /**
     * 删除用户（按主键）
     */
    public boolean deleteUser(Long user) {
        return userMapper.deleteById(user) > 0;
    }
    
    /**
     * 条件查询用户（id 精确；username/email 模糊）
     */
    public User findUsers(User user) {
        return userMapper.findByUsername(user);
    }
    /**
     * 条件修改用户（id 精确；username/email 模糊）
     */
    public int modify(User user) {
        return userMapper.modify(user);
    }

    public List<User> getUser(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum,pageSize);
        return userMapper.findAll();
    }
}


