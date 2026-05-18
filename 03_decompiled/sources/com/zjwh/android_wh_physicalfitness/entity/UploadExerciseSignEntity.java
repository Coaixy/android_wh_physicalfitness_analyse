package com.zjwh.android_wh_physicalfitness.entity;

import androidx.collection.ArrayMap;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class UploadExerciseSignEntity {
    private int avgStepFreq;
    private boolean complete;
    private double latitude;
    private double longitude;
    private int maxRunTime;
    private int minSteps;
    private int policy;
    private int selRunTime;
    private int selectedUnid;
    private int sportType;
    private long startTime;
    private long stopTime;
    private int totalSteps;
    private long totalTime;
    private int unCompleteReason;
    private String uuid;

    public UploadExerciseSignEntity() {
    }

    public Map<String, Object> getMapParams() {
        Field[] declaredFields = getClass().getDeclaredFields();
        if (declaredFields.length == 0) {
            return Collections.emptyMap();
        }
        ArrayMap arrayMap = new ArrayMap();
        try {
            for (Field field : declaredFields) {
                field.setAccessible(true);
                arrayMap.put(field.getName(), String.valueOf(field.get(this)));
            }
        } catch (IllegalAccessException | IllegalArgumentException e) {
            e.printStackTrace();
        }
        return arrayMap;
    }

    public String toString() {
        return "UploadExerciseSignEntity{avgStepFreq=" + this.avgStepFreq + ", complete=" + this.complete + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", policy=" + this.policy + ", selectedUnid=" + this.selectedUnid + ", sportType=" + this.sportType + ", startTime=" + this.startTime + ", stopTime=" + this.stopTime + ", totalSteps=" + this.totalSteps + ", totalTime=" + this.totalTime + ", unCompleteReason=" + this.unCompleteReason + ", uuid='" + this.uuid + "', maxRunTime=" + this.maxRunTime + ", selRunTime=" + this.selRunTime + ", minSteps=" + this.minSteps + '}';
    }

    public UploadExerciseSignEntity(UploadFormatEntity entity) {
        this.sportType = entity.getSportType();
        this.totalTime = entity.getTotalTime();
        this.startTime = entity.getStartTime();
        this.stopTime = entity.getStopTime();
        this.complete = entity.getComplete();
        this.unCompleteReason = entity.getUnCompleteReason();
        this.uuid = entity.getUuid();
        this.avgStepFreq = entity.getAvgStepFreq();
        this.totalSteps = entity.getTotalSteps();
        this.selectedUnid = entity.getSelectedUnid();
        this.policy = entity.getPolicy();
        this.latitude = entity.getLatitude();
        this.longitude = entity.getLongitude();
        this.maxRunTime = entity.getMaxRunTime();
        this.selRunTime = entity.getSelRunTime();
        this.minSteps = entity.getMinSteps();
    }
}
