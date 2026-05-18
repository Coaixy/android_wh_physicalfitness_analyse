package com.zjwh.sw.map.interfaces;

import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.LineBean;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface IRunPointControl {
    public static final String POINT_ASSIGN_END_NORMAL = "img_point_assign_end_normal";
    public static final String POINT_ASSIGN_END_PASS = "img_point_assign_end_pass";
    public static final String POINT_END = "img_point_end";
    public static final String POINT_FIFTH = "run_point_fifth";
    public static final String POINT_FIFTH_LOCK = "run_point_fifth_lock";
    public static final String POINT_FIRST = "run_point_first";
    public static final String POINT_FIRST_LOCK = "run_point_first_lock";
    public static final String POINT_FOURTH = "run_point_fourth";
    public static final String POINT_FOURTH_LOCK = "run_point_fourth_lock";
    public static final String POINT_MUST_NORMAL = "img_point_must_normal";
    public static final String POINT_MUST_PASS = "img_point_must_pass";
    public static final String POINT_NORMAL = "img_point_normal";
    public static final String POINT_NORMAL_PASS = "img_point_normal_pass";
    public static final String POINT_SECOND = "run_point_second";
    public static final String POINT_SECOND_LOCK = "run_point_second_lock";
    public static final String POINT_START = "img_point_start";
    public static final String POINT_THIRD = "run_point_third";
    public static final String POINT_THIRD_LOCK = "run_point_third_lock";
    public static final String VIDEO_PASS_ASSES = "run_fixed";
    public static final String VIDEO_PASS_END_POINT = "run_destination";
    public static final String VIDEO_PASS_FOUR = "run_ordinary4";
    public static final String VIDEO_PASS_ONE = "run_ordinary1";
    public static final String VIDEO_PASS_THREE = "run_ordinary3";
    public static final String VIDEO_PASS_TWO = "run_ordinary2";
    public static final String VIDEO_SPORT_FINISH = "run_finish";
    public static final String VIDEO_SPORT_PAUSE = "run_pause";
    public static final String VIDEO_SPORT_RESTART = "run_resume";
    public static final String VIDEO_SPORT_START = "run_start";

    void addGeoFence(List<SWLatLng> list);

    void addLine(LineBean lineBean, LineBean lineBean2) throws TypeErrorException;

    void addLine(List<LineBean> list) throws TypeErrorException;

    void setEndPoint(SWLatLng sWLatLng) throws TypeErrorException;

    void setStartPoint(SWLatLng sWLatLng) throws TypeErrorException;

    void updateLine(List<LineBean> list) throws TypeErrorException;
}
