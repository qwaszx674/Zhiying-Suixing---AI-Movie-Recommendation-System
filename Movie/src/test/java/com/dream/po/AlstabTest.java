package com.dream.po;

import org.junit.Test;
import static org.junit.Assert.*;

import java.io.*;
import java.util.Date;

public class AlstabTest {

    @Test
    public void testConstructorAndGetters() {
        // 测试无参构造方法
        Alstab alstab1 = new Alstab();
        assertNotNull(alstab1.getCreateTime());
        assertEquals(Alstab.ScoreStatus.PREDICTED.toString(), alstab1.getStatus());

        // 测试带参数构造方法
        Alstab alstab2 = new Alstab(1, 101, 4.5);
        assertEquals(Integer.valueOf(1), alstab2.getUserId());
        assertEquals(Integer.valueOf(101), alstab2.getMovieId());
        assertEquals(Double.valueOf(4.5), alstab2.getPredictedScore());
        assertEquals(Alstab.ScoreStatus.PREDICTED.toString(), alstab2.getStatus());
        assertNotNull(alstab2.getCreateTime());

        // 测试带全部参数构造方法
        Alstab alstab3 = new Alstab(2, 102, 3.5, Alstab.ScoreStatus.ACTUAL);
        assertEquals(Integer.valueOf(2), alstab3.getUserId());
        assertEquals(Integer.valueOf(102), alstab3.getMovieId());
        assertEquals(Double.valueOf(3.5), alstab3.getPredictedScore());
        assertEquals(Alstab.ScoreStatus.ACTUAL.toString(), alstab3.getStatus());
        assertNotNull(alstab3.getCreateTime());
    }

    @Test
    public void testDataValidation() {
        Alstab alstab = new Alstab();

        // 测试负评分
        alstab.setPredictedScore(-1.0);
        assertEquals(Double.valueOf(0.0), alstab.getPredictedScore());

        // 测试超范围评分
        alstab.setPredictedScore(6.0);
        assertEquals(Double.valueOf(5.0), alstab.getPredictedScore());

        // 测试正常评分
        alstab.setPredictedScore(3.5);
        assertEquals(Double.valueOf(3.5), alstab.getPredictedScore());

        // 测试null评分
        alstab.setPredictedScore(null);
        assertEquals(Double.valueOf(0.0), alstab.getPredictedScore());
    }

    @Test
    public void testNormalizedScore() {
        Alstab alstab = new Alstab();

        // 测试0分
        alstab.setPredictedScore(0.0);
        assertEquals(Double.valueOf(0.0), alstab.getNormalizedScore());

        // 测试满分
        alstab.setPredictedScore(5.0);
        assertEquals(Double.valueOf(1.0), alstab.getNormalizedScore());

        // 测试中间值
        alstab.setPredictedScore(2.5);
        assertEquals(Double.valueOf(0.5), alstab.getNormalizedScore());

        // 测试null值
        alstab.setPredictedScore(null);
        assertEquals(Double.valueOf(0.0), alstab.getNormalizedScore());
    }

    @Test
    public void testEqualsAndHashCode() {
        Alstab alstab1 = new Alstab(1, 101, 4.5);
        Alstab alstab2 = new Alstab(1, 101, 3.5); // 不同评分，相同用户和电影
        Alstab alstab3 = new Alstab(2, 101, 4.5); // 不同用户
        Alstab alstab4 = new Alstab(1, 102, 4.5); // 不同电影

        // 测试相同对象
        assertEquals(alstab1, alstab1);

        // 测试相同用户和电影，不同评分
        assertEquals(alstab1, alstab2);
        assertEquals(alstab1.hashCode(), alstab2.hashCode());

        // 测试不同用户
        assertNotEquals(alstab1, alstab3);

        // 测试不同电影
        assertNotEquals(alstab1, alstab4);

        // 测试null
        assertNotEquals(alstab1, null);

        // 测试不同类型
        assertNotEquals(alstab1, new Object());
    }

    @Test
    public void testStaticFactoryMethods() {
        // 测试预测评分工厂方法
        Alstab predictedScore = Alstab.createPredictedScore(1, 101, 4.5);
        assertEquals(Integer.valueOf(1), predictedScore.getUserId());
        assertEquals(Integer.valueOf(101), predictedScore.getMovieId());
        assertEquals(Double.valueOf(4.5), predictedScore.getPredictedScore());
        assertEquals(Alstab.ScoreStatus.PREDICTED.toString(), predictedScore.getStatus());

        // 测试实际评分工厂方法
        Alstab actualScore = Alstab.createActualScore(2, 102, 3.5);
        assertEquals(Integer.valueOf(2), actualScore.getUserId());
        assertEquals(Integer.valueOf(102), actualScore.getMovieId());
        assertEquals(Double.valueOf(3.5), actualScore.getPredictedScore());
        assertEquals(Alstab.ScoreStatus.ACTUAL.toString(), actualScore.getStatus());
    }

    @Test
    public void testBuilderPattern() {
        // 测试Builder模式
        Alstab alstab = new Alstab.Builder()
                .userId(1)
                .movieId(101)
                .score(4.5)
                .status(Alstab.ScoreStatus.ADJUSTED)
                .build();

        assertEquals(Integer.valueOf(1), alstab.getUserId());
        assertEquals(Integer.valueOf(101), alstab.getMovieId());
        assertEquals(Double.valueOf(4.5), alstab.getPredictedScore());
        assertEquals(Alstab.ScoreStatus.ADJUSTED.toString(), alstab.getStatus());
        assertNotNull(alstab.getCreateTime());
    }

    @Test
    public void testSerialization() throws IOException, ClassNotFoundException {
        // 创建对象
        Alstab original = new Alstab(1, 101, 4.5, Alstab.ScoreStatus.PREDICTED);
        Date originalDate = original.getCreateTime();

        // 序列化
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(bos);
        oos.writeObject(original);
        oos.close();

        // 反序列化
        ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bis);
        Alstab deserialized = (Alstab) ois.readObject();
        ois.close();

        // 验证反序列化后的对象
        assertEquals(original.getUserId(), deserialized.getUserId());
        assertEquals(original.getMovieId(), deserialized.getMovieId());
        assertEquals(original.getPredictedScore(), deserialized.getPredictedScore());
        assertEquals(original.getStatus(), deserialized.getStatus());
        assertEquals(originalDate, deserialized.getCreateTime());
    }

    @Test
    public void testToString() {
        Alstab alstab = new Alstab(1, 101, 4.5);
        String toString = alstab.toString();
        assertTrue(toString.contains("userId=1"));
        assertTrue(toString.contains("movieId=101"));
        assertTrue(toString.contains("predictedScore=4.5"));
        assertTrue(toString.contains("status=PREDICTED"));
    }
}
