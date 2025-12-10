package com.example.springdemo.service;

import com.example.springdemo.domain.Specialized;
import com.example.springdemo.mapper.SpecializedMapper;
import com.github.pagehelper.PageHelper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户业务服务层
 * 说明：
 * - 负责承载业务逻辑（此处为简化示例，直接调用 Mapper）
 */
@Service
public class    SpecializedService {
    private final SpecializedMapper specializedMapper;

    public SpecializedService(SpecializedMapper specializedMapper) {
        this.specializedMapper = specializedMapper;
    }

    /**
     * 查询所有用户
     */
    public List<Specialized> listSpecializeds() {
        return specializedMapper.findAll();
    }

    /**
     * 新增用户
     */
    public Specialized createSpecialized(Specialized specialized) {
        specializedMapper.insert(specialized);
        return specialized; // 主键 id 已通过 useGeneratedKeys 自动回填
    }

    /**
     * 删除用户（按主键）
     */
    public boolean deleteSpecialized(Long specialized) {
        return specializedMapper.deleteById(specialized) > 0;
    }

    /**
     * 条件查询用户（id 精确；specializedname/email 模糊）
     */
    public Specialized findSpecializeds(Specialized specialized) {
        boolean noId = specialized.getId() == null;
        boolean noName = specialized.getName() == null || specialized.getName().isEmpty();
        boolean noNum = specialized.getNum() == null || specialized.getNum().isEmpty();
        if (noId && noName && noNum) {
            List<Specialized> list = specializedMapper.getSpecializeds(specialized);
            return list.isEmpty() ? null : list.get(0);
        }
        return specializedMapper.findBySpecializedname(specialized);
    }
    /**
     * 条件修改用户（id 精确；specializedname/email 模糊）
     */
    public int modify(Specialized specialized) {
        return specializedMapper.modify(specialized);
    }

    public List<Specialized> getSpecialized(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum,pageSize);
        return specializedMapper.findAll();
    }
}


