package com.dream.service;

import com.dream.po.MovieComment;
import java.util.List;

public interface MovieCommentService {

    List<MovieComment> getCommentsByMovieId(Integer movieId);

    boolean addComment(Integer movieId, Integer userId, String content);

    int getCommentCount(Integer movieId);
}
