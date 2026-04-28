package com.dream.service.impl;

import com.dream.mapper.BrowseMapper;
import com.dream.po.Browse;
import com.dream.po.BrowseExample;
import com.dream.service.BrowseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BrowseServiceImpl implements BrowseService {

    @Autowired
    private BrowseMapper browseMapper;

    @Override
    public Browse getBrowseByUserId(Integer userId) {
        // 按用户ID查询（主键查询，更高效）
        return browseMapper.selectByPrimaryKey(userId);
    }

    @Override
    public void insert(Browse browse) {
        // 使用选择性插入，避免空字段问题
        browseMapper.insertSelective(browse);
    }

    @Override
    public void update(Browse browse) {
        // 推荐：使用主键更新（更简单，避免Example复杂逻辑）
        browseMapper.updateByPrimaryKeySelective(browse);

        // 如果必须用Example更新，保留以下代码（需确保参数正确）
        /*
        BrowseExample example = new BrowseExample();
        example.createCriteria().andUseridEqualTo(browse.getUserid());
        browseMapper.updateByExampleSelective(browse, example);
        */
    }
}