package com.zjwh.android_wh_physicalfitness.entity;

import androidx.collection.ArrayMap;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class UploadSignEntity {
    private String address;
    private int avgPower;
    private int avgStepFreq;
    private int calorie;
    private boolean complete;
    private int errorCode;
    private int faceCheck;
    private String geeToken;
    private boolean getPrize;
    private Integer goalId;
    private int policy;
    private int selDistance;
    private int selRunTime;
    private int selectedUnid;
    private long speed;
    private int sportType;
    private long startTime;
    private int status;
    private long stopTime;
    private int themeId;
    private int totalAscent;
    private long totalDis;
    private int totalSteps;
    private long totalTime;
    private int uid;
    private int unCompleteReason;
    private int unauthorized;
    private int useMobilityTools;
    private String uuid;
    private long validDis;
    private long validTime;

    public UploadSignEntity() {
    }

    public Map<String, Object> getMapParams() {
        Field[] declaredFields = getClass().getDeclaredFields();
        if (declaredFields == null || declaredFields.length == 0) {
            return Collections.emptyMap();
        }
        ArrayMap arrayMap = new ArrayMap();
        try {
            for (Field field : declaredFields) {
                field.setAccessible(true);
                Object obj = field.get(this);
                if (obj instanceof String) {
                    arrayMap.put(field.getName(), (String) obj);
                } else {
                    arrayMap.put(field.getName(), String.valueOf(obj));
                }
            }
        } catch (IllegalAccessException e) {
            e = e;
            e.printStackTrace();
            StringBuilder sb = new StringBuilder();
            sb.append("getMapParams: ");
            sb.append(arrayMap.toString());
            return arrayMap;
        } catch (IllegalArgumentException e2) {
            e = e2;
            e.printStackTrace();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getMapParams: ");
            sb2.append(arrayMap.toString());
            return arrayMap;
        }
        StringBuilder sb22 = new StringBuilder();
        sb22.append("getMapParams: ");
        sb22.append(arrayMap.toString());
        return arrayMap;
    }

    public UploadSignEntity(UploadFormatEntity entity) {
        this.sportType = entity.getSportType();
        this.totalTime = entity.getTotalTime();
        this.totalDis = entity.getTotalDis();
        this.speed = entity.getSpeed();
        this.startTime = entity.getStartTime();
        this.stopTime = entity.getStopTime();
        this.complete = entity.getComplete();
        this.selDistance = entity.getSelDistance();
        this.unCompleteReason = entity.getUnCompleteReason();
        this.getPrize = entity.isGetPrize();
        this.status = entity.getStatus();
        this.uuid = entity.getUuid();
        this.uid = entity.getUid();
        this.avgStepFreq = entity.getAvgStepFreq();
        this.totalSteps = entity.getTotalSteps();
        this.selectedUnid = entity.getSelectedUnid();
        this.calorie = entity.getCalorie();
        this.policy = entity.getPolicy();
        this.selRunTime = entity.getSelRunTime();
        this.validDis = entity.getValidDis();
        this.validTime = entity.getValidTime();
        this.useMobilityTools = entity.getUseMobilityTools();
        this.errorCode = entity.getErrorCode();
        this.geeToken = entity.getGeeToken();
        this.unauthorized = entity.getUnauthorized();
        this.themeId = entity.getThemeId();
        this.faceCheck = entity.getFaceCheck();
        this.goalId = entity.getGoalId();
        this.address = entity.getAddress();
        this.avgPower = entity.getAvgPower();
        this.totalAscent = entity.getTotalAscent();
    }
}
