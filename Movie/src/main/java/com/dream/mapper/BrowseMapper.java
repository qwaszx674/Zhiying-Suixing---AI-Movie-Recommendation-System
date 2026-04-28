package com.dream.mapper;

import com.dream.po.Browse;
import com.dream.po.Selectquery;
import com.dream.po.BrowseExample;
import java.util.List;
import java.util.Map;

import com.dream.po.Selectquery;
import org.apache.ibatis.annotations.Param;

public interface BrowseMapper {
    int countByExample(BrowseExample example);

    int deleteByExample(BrowseExample example);

    int deleteByPrimaryKey(Integer browseid);

    int insert(Browse record);

    int insertSelective(Browse record);

    List<Browse> selectByExample(BrowseExample example);

    Browse selectByPrimaryKey(Integer browseid);

    int updateByExampleSelective(@Param("record") Browse record, @Param("example") BrowseExample example);

    int updateByExample(@Param("record") Browse record, @Param("example") BrowseExample example);

    int updateByPrimaryKeySelective(Browse record);

    int updateByPrimaryKey(Browse record);

    /**
     * 插入用户收藏电影记录
     * @param selectquery 查询参数对象
     * @return 影响的行数
     */
    int insertuserfavourtemovie(Selectquery selectquery);

    /**
     * 取消用户喜欢某电影
     * @param userid 用户ID
     * @param movieid 电影ID
     * @return 影响的行数
     */
    int booluserunlikedmovie(@Param("userid") int userid, @Param("movieid") String movieid);

    /**
     * 获取用户浏览历史用于推荐系统
     * @param userId 用户ID
     * @param limit 返回数量限制
     * @return 浏览历史记录（包含电影信息）
     */
    List<Map<String, Object>> selectUserBrowseHistory(@Param("userId") Integer userId, @Param("limit") int limit);
}