package com.zjwh.android_wh_physicalfitness.entity.eventbus;

import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.ExerciseRecordBean;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RecordOperateEvt {
    public static final int OPERATE_TYPE_CHANGE_CAMPUS = 4;
    public static final int OPERATE_TYPE_CLOSE = 2;
    public static final int OPERATE_TYPE_CLOSE_RETRY = 3;
    public static final int OPERATE_TYPE_PUNCHED = 1;
    private ExerciseRecordBean bean;
    private int fromType;
    private boolean isAfterUpload;
    private int operateType;
    private ArrayList<PrizeListBean> prizeList;

    public RecordOperateEvt(ExerciseRecordBean bean, boolean isAfterUpload, int fromType, int operateType) {
        this.bean = bean;
        this.isAfterUpload = isAfterUpload;
        this.fromType = fromType;
        this.operateType = operateType;
    }

    public ExerciseRecordBean getBean() {
        return this.bean;
    }

    public int getFromType() {
        return this.fromType;
    }

    public int getOperateType() {
        return this.operateType;
    }

    public ArrayList<PrizeListBean> getPrizeList() {
        return this.prizeList;
    }

    public boolean isAfterUpload() {
        return this.isAfterUpload;
    }

    public void setAfterUpload(boolean afterUpload) {
        this.isAfterUpload = afterUpload;
    }

    public void setBean(ExerciseRecordBean bean) {
        this.bean = bean;
    }

    public void setFromType(int fromType) {
        this.fromType = fromType;
    }

    public void setOperateType(int operateType) {
        this.operateType = operateType;
    }

    public void setPrizeList(ArrayList<PrizeListBean> prizeList) {
        this.prizeList = prizeList;
    }

    public RecordOperateEvt(ExerciseRecordBean bean, boolean isAfterUpload, int fromType, int operateType, ArrayList<PrizeListBean> prizeList) {
        this.bean = bean;
        this.isAfterUpload = isAfterUpload;
        this.fromType = fromType;
        this.operateType = operateType;
        this.prizeList = prizeList;
    }
}
