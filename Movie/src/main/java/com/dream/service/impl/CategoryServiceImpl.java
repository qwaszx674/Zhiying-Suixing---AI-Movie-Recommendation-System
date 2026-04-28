package com.dream.service.impl;

import com.dream.common.E3Result;
import com.dream.mapper.CategoryMapper;
import com.dream.po.Category;
import com.dream.po.CategoryExample;
import com.dream.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 电影分类服务实现类
 * <p>处理分类标签的数据库查询操作</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
@Service
public class CategoryServiceImpl implements CategoryService {
    
    @Autowired
    private CategoryMapper categoryDataMapper;
    
    /**
     * 查询所有分类标签
     * @return 完整的分类列表
     */
    @Override
    public E3Result GetAllCategory() {
        CategoryExample allCategoriesQuery = new CategoryExample();
        allCategoriesQuery.createCriteria();
        
        // 执行全量查询
        List<Category> categoryList = categoryDataMapper.selectByExample(allCategoriesQuery);
        
        if (categoryList == null || categoryList.isEmpty()) {
            return E3Result.build(400, "分类数据获取失败");
        }
        
        return E3Result.ok(categoryList);
    }
}
