package com.dream.po;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户浏览记录实体类
 * <p>记录用户浏览电影的历史信息，支持序列化传输</p>
 * 
 * @author Movie System Team
 * @version 3.0
 */
public class Browse implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /** 浏览记录ID */
    private Integer browseid;

    /** 用户ID */
    private Integer userid;

    /** 电影ID列表（逗号分隔格式） */
    private String movieids;

    /** 浏览时间 */
    private Date browsetime;

    /** 默认构造函数 */
    public Browse() {
    }

    /**
     * 构造完整的浏览记录
     * @param browseid 记录ID
     * @param userid 用户ID
     * @param movieids 电影ID列表
     * @param browsetime 浏览时间
     */
    @SuppressWarnings("unused")
    public Browse(Integer browseid, Integer userid, String movieids, Date browsetime) {
        this.browseid = browseid;
        this.userid = userid;
        this.movieids = movieids;
        this.browsetime = browsetime;
    }

    /**
     * 构造简化的浏览记录（自动生成时间）
     * @param userid 用户ID
     * @param movieids 电影ID列表
     */
    @SuppressWarnings("unused")
    public Browse(Integer userid, String movieids) {
        this.userid = userid;
        this.movieids = movieids;
        this.browsetime = new Date();
    }

    /**
     * 获取浏览记录ID
     * @return 记录ID
     */
    public Integer getBrowseid() {
        return this.browseid;
    }

    /**
     * 设置浏览记录ID
     * @param recordId 记录ID
     */
    public void setBrowseid(Integer recordId) {
        this.browseid = recordId;
    }

    /**
     * 获取用户ID
     * @return 用户ID
     */
    public Integer getUserid() {
        return this.userid;
    }

    /**
     * 设置用户ID
     * @param userId 用户ID
     */
    public void setUserid(Integer userId) {
        this.userid = userId;
    }

    /**
     * 获取电影ID列表
     * @return 电影ID字符串
     */
    public String getmovieids() {
        return this.movieids;
    }

    /**
     * 设置电影ID列表
     * @param movieIdList 电影ID列表字符串
     */
    public void setmovieids(String movieIdList) {
        this.movieids = movieIdList;
    }

    /**
     * 获取浏览时间
     * @return 浏览发生时间
     */
    public Date getBrowsetime() {
        return this.browsetime;
    }

    /**
     * 设置浏览时间
     * @param viewTime 浏览时间
     */
    public void setBrowsetime(Date viewTime) {
        this.browsetime = viewTime;
    }

    // ==================== 业务增强方法 ====================

    /**
     * 获取电影ID列表（转换为List<Integer>）
     * @return 电影ID列表
     */
    public List<Integer> getMovieIdList() {
        if (this.movieids == null || this.movieids.trim().isEmpty()) {
            return Arrays.asList();
        }
        try {
            return Arrays.stream(this.movieids.split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            return Arrays.asList();
        }
    }

    /**
     * 设置电影ID列表（从List<Integer>转换）
     * @param movieIdList 电影ID列表
     */
    public void setMovieIdList(List<Integer> movieIdList) {
        if (movieIdList == null || movieIdList.isEmpty()) {
            this.movieids = null;
        } else {
            this.movieids = movieIdList.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(","));
        }
    }

    /**
     * 添加单个电影ID到列表
     * @param movieId 电影ID
     */
    @SuppressWarnings("unused")
    public void addMovieId(Integer movieId) {
        if (movieId == null) return;
        
        List<Integer> currentList = getMovieIdList();
        if (!currentList.contains(movieId)) {
            currentList.add(movieId);
            setMovieIdList(currentList);
        }
    }

    /**
     * 移除单个电影ID
     * @param movieId 电影ID
     * @return 是否成功移除
     */
    @SuppressWarnings("unused")
    public boolean removeMovieId(Integer movieId) {
        if (movieId == null) return false;
        
        List<Integer> currentList = getMovieIdList();
        boolean removed = currentList.remove(movieId);
        if (removed) {
            setMovieIdList(currentList);
        }
        return removed;
    }

    /**
     * 检查是否包含指定电影
     * @param movieId 电影ID
     * @return 是否包含
     */
    @SuppressWarnings("unused")
    public boolean containsMovie(Integer movieId) {
        if (movieId == null) return false;
        return getMovieIdList().contains(movieId);
    }

    /**
     * 获取电影数量
     * @return 电影ID数量
     */
    @SuppressWarnings("unused")
    public int getMovieCount() {
        return getMovieIdList().size();
    }

    /**
     * 判断是否为单次浏览（只包含一个电影）
     * @return true表示单次浏览
     */
    @SuppressWarnings("unused")
    public boolean isSingleBrowse() {
        return getMovieCount() == 1;
    }

    /**
     * 判断是否为批量浏览（包含多个电影）
     * @return true表示批量浏览
     */
    @SuppressWarnings("unused")
    public boolean isBatchBrowse() {
        return getMovieCount() > 1;
    }

    /**
     * 获取第一个电影ID
     * @return 第一个电影ID，如果没有则返回null
     */
    @SuppressWarnings("unused")
    public Integer getFirstMovieId() {
        List<Integer> movieList = getMovieIdList();
        return movieList.isEmpty() ? null : movieList.get(0);
    }

    /**
     * 合并另一个浏览记录的电影ID
     * @param other 另一个浏览记录
     */
    @SuppressWarnings("unused")
    public void mergeFrom(Browse other) {
        if (other == null) return;
        
        List<Integer> currentList = getMovieIdList();
        List<Integer> otherList = other.getMovieIdList();
        
        for (Integer movieId : otherList) {
            if (!currentList.contains(movieId)) {
                currentList.add(movieId);
            }
        }
        setMovieIdList(currentList);
        
        // 更新时间为较新的那个
        if (other.browsetime != null && 
            (this.browsetime == null || other.browsetime.after(this.browsetime))) {
            this.browsetime = other.browsetime;
        }
    }

    /**
     * 计算浏览时长（如果提供了结束时间）
     * @param endTime 结束时间
     * @return 浏览时长（毫秒），如果无法计算则返回-1
     */
    @SuppressWarnings("unused")
    public long calculateDuration(Date endTime) {
        if (this.browsetime == null || endTime == null) {
            return -1;
        }
        return endTime.getTime() - this.browsetime.getTime();
    }

    /**
     * 判断是否是最近的浏览记录
     * @param thresholdMinutes 阈值分钟数
     * @return true表示在阈值时间内
     */
    @SuppressWarnings("unused")
    public boolean isRecent(int thresholdMinutes) {
        if (this.browsetime == null) return false;
        long elapsed = System.currentTimeMillis() - this.browsetime.getTime();
        return elapsed < (thresholdMinutes * 60 * 1000L);
    }

    /**
     * 格式化浏览时间为字符串
     * @return 格式化的时间字符串，如 "2026-04-14 15:30:00"
     */
    @SuppressWarnings("unused")
    public String getFormattedBrowseTime() {
        if (this.browsetime == null) return "";
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(this.browsetime);
    }

    /**
     * 获取浏览时间段描述
     * @return 时间段描述，如 "上午"、"下午"、"晚上"
     */
    @SuppressWarnings("unused")
    public String getTimeOfDayDescription() {
        if (this.browsetime == null) return "";
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.setTime(this.browsetime);
        int hour = cal.get(java.util.Calendar.HOUR_OF_DAY);
        
        if (hour >= 6 && hour < 12) {
            return "上午";
        } else if (hour >= 12 && hour < 18) {
            return "下午";
        } else if (hour >= 18 && hour < 24) {
            return "晚上";
        } else {
            return "凌晨";
        }
    }

    /**
     * 验证浏览记录的有效性
     * @return true表示记录有效
     */
    @SuppressWarnings("unused")
    public boolean isValid() {
        return this.userid != null && 
               this.userid > 0 && 
               this.movieids != null && 
               !this.movieids.trim().isEmpty();
    }

    /**
     * 创建浏览记录的副本
     * @return 新的Browse对象
     */
    @SuppressWarnings("unused")
    public Browse clone() {
        Browse copy = new Browse();
        copy.setBrowseid(this.browseid);
        copy.setUserid(this.userid);
        copy.setmovieids(this.movieids);
        copy.setBrowsetime(this.browsetime != null ? new Date(this.browsetime.getTime()) : null);
        return copy;
    }

    @Override
    public String toString() {
        return "Browse{" +
               "browseid=" + browseid +
               ", userid=" + userid +
               ", movieids='" + movieids + '\'' +
               ", browsetime=" + browsetime +
               ", movieCount=" + getMovieCount() +
               '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Browse other = (Browse) obj;
        if (this.browseid == null || other.browseid == null) {
            return false;
        }
        return this.browseid.equals(other.browseid);
    }

    @Override
    public int hashCode() {
        return this.browseid != null ? this.browseid.hashCode() : 0;
    }
}
