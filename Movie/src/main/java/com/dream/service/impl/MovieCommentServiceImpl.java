package com.dream.service.impl;

import com.dream.mapper.MovieCommentMapper;
import com.dream.po.MovieComment;
import com.dream.po.MovieCommentExample;
import com.dream.service.MovieCommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieCommentServiceImpl implements MovieCommentService {

    @Autowired
    private MovieCommentMapper movieCommentMapper;

    @Override
    public List<MovieComment> getCommentsByMovieId(Integer movieId) {
        return movieCommentMapper.selectCommentsWithUsername(movieId);
    }

    @Override
    public boolean addComment(Integer movieId, Integer userId, String content) {
        if (movieId == null || userId == null || content == null || content.trim().isEmpty()) {
            return false;
        }
        MovieComment comment = new MovieComment(movieId, userId, content.trim());
        return movieCommentMapper.insert(comment) > 0;
    }

    @Override
    public int getCommentCount(Integer movieId) {
        MovieCommentExample example = new MovieCommentExample();
        example.createCriteria().andMovieIdEqualTo(movieId);
        return movieCommentMapper.countByExample(example);
    }
}
