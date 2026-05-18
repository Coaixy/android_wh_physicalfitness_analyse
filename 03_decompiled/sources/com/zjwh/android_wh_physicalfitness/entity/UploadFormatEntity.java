package com.zjwh.android_wh_physicalfitness.entity;

import com.zjwh.android_wh_physicalfitness.entity.database.AnalysisStateDB;
import com.zjwh.android_wh_physicalfitness.entity.database.SpeedPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.database.StepsPerTenSec;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import java.io.Serializable;
import java.util.List;
import org.xutils.common.util.LogUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class UploadFormatEntity implements Serializable, Comparable<UploadFormatEntity>, CursorModel {
    private String address;
    private String allLocJson;
    private int avgPower;
    private int avgStepFreq;
    private int calorie;
    private boolean complete;
    private int errorCode;
    private int faceCheck;
    private String fivePointJson;
    private String geeToken;
    private boolean getPrize;
    private Integer goalId;
    private boolean isUpload;
    private double latitude;
    private double longitude;
    private int maxRunTime;
    private int minSteps;
    private boolean more = true;
    private String originalSign;
    private int policy;
    private String prizeName;
    private String recordUrl;
    private int roomId;
    private String segmentJson;
    private int selDistance;
    private int selRunTime;
    private int selectedUnid;
    private String signature;
    private long speed;
    private List<SpeedPerTenSec> speedPerTenSec;
    private int sportType;
    private long startTime;
    private int status;
    private List<StepsPerTenSec> stepsPerTenSec;
    private long stopTime;
    private int themeId;
    private int totalAscent;
    private int totalDis;
    private int totalSteps;
    private long totalTime;
    private int uid;
    private int unCompleteReason;
    private int unauthorized;
    private int useMobilityTools;
    private String uuid;
    private int validDis;
    private long validTime;

    public String getAddress() {
        return this.address;
    }

    public String getAllLocJson() {
        return this.allLocJson;
    }

    public int getAvgPower() {
        return this.avgPower;
    }

    public int getAvgStepFreq() {
        return this.avgStepFreq;
    }

    public int getCalorie() {
        return this.calorie;
    }

    public boolean getComplete() {
        return this.complete;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public int getFaceCheck() {
        return this.faceCheck;
    }

    public String getFivePointJson() {
        return this.fivePointJson;
    }

    public String getGeeToken() {
        return this.geeToken;
    }

    public Integer getGoalId() {
        return this.goalId;
    }

    public boolean getIsUpload() {
        return this.isUpload;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public int getMaxRunTime() {
        return this.maxRunTime;
    }

    public int getMinSteps() {
        return this.minSteps;
    }

    public String getOriginalSign() {
        return this.originalSign;
    }

    public int getPolicy() {
        return this.policy;
    }

    public String getPrizeName() {
        return this.prizeName;
    }

    public String getRecordUrl() {
        return this.recordUrl;
    }

    public int getRoomId() {
        return this.roomId;
    }

    public String getSegmentJson() {
        return this.segmentJson;
    }

    public int getSelDistance() {
        return this.selDistance;
    }

    public int getSelRunTime() {
        return this.selRunTime;
    }

    public int getSelectedUnid() {
        return this.selectedUnid;
    }

    public String getSignature() {
        return this.signature;
    }

    public long getSpeed() {
        return this.speed;
    }

    public List<SpeedPerTenSec> getSpeedPerTenSec() {
        return this.speedPerTenSec;
    }

    public int getSportType() {
        return this.sportType;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public int getStatus() {
        return this.status;
    }

    public List<StepsPerTenSec> getStepsPerTenSec() {
        return this.stepsPerTenSec;
    }

    public long getStopTime() {
        return this.stopTime;
    }

    public int getThemeId() {
        return this.themeId;
    }

    public int getTotalAscent() {
        return this.totalAscent;
    }

    public int getTotalDis() {
        return this.totalDis;
    }

    public int getTotalSteps() {
        return this.totalSteps;
    }

    public long getTotalTime() {
        return this.totalTime;
    }

    public int getUid() {
        return this.uid;
    }

    public int getUnCompleteReason() {
        return this.unCompleteReason;
    }

    public int getUnauthorized() {
        return this.unauthorized;
    }

    public int getUseMobilityTools() {
        return this.useMobilityTools;
    }

    public String getUuid() {
        return this.uuid;
    }

    public int getValidDis() {
        return this.totalDis;
    }

    public long getValidTime() {
        return this.totalTime;
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.CursorModel
    public boolean hasMore() {
        return this.more;
    }

    public boolean isComplete() {
        return this.complete;
    }

    public boolean isGetPrize() {
        return this.getPrize;
    }

    public boolean isMore() {
        return this.more;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setAllLocJson(String allLocJson) {
        this.allLocJson = allLocJson;
    }

    public void setAvgPower(int avgPower) {
        this.avgPower = avgPower;
    }

    public void setAvgStepFreq(int avgStepFreq) {
        this.avgStepFreq = avgStepFreq;
    }

    public void setCalorie(int calorie) {
        this.calorie = calorie;
    }

    public void setComplete(boolean complete) {
        this.complete = complete;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public void setFaceCheck(int faceCheck) {
        this.faceCheck = faceCheck;
    }

    public void setFivePointJson(String fivePointJson) {
        this.fivePointJson = fivePointJson;
    }

    public void setGeeToken(String geeToken) {
        this.geeToken = geeToken;
    }

    public void setGetPrize(boolean getPrize) {
        this.getPrize = getPrize;
    }

    public void setGoalId(Integer goalId) {
        this.goalId = goalId;
    }

    public void setIsUpload(boolean isUpload) {
        this.isUpload = isUpload;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public void setMaxRunTime(int maxRunTime) {
        this.maxRunTime = maxRunTime;
    }

    public void setMinSteps(int minSteps) {
        this.minSteps = minSteps;
    }

    public void setMore(boolean more) {
        this.more = more;
    }

    public void setOriginalSign(String originalSign) {
        this.originalSign = originalSign;
    }

    public void setPolicy(int policy) {
        this.policy = policy;
    }

    public void setPrizeName(String prizeName) {
        this.prizeName = prizeName;
    }

    public void setRecordUrl(String recordUrl) {
        this.recordUrl = recordUrl;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public void setSegmentJson(String segmentJson) {
        if (segmentJson == null) {
            segmentJson = "";
        }
        this.segmentJson = segmentJson;
    }

    public void setSelDistance(int selDistance) {
        this.selDistance = selDistance;
    }

    public void setSelRunTime(int selRunTime) {
        this.selRunTime = selRunTime;
    }

    public void setSelectedUnid(int selectedUnid) {
        this.selectedUnid = selectedUnid;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public void setSpeed(double speed) {
        this.speed = (long) (AppExtendKt.scaleSS(speed, 2) * 1000.0d);
    }

    public void setSpeedPerTenSec(List<SpeedPerTenSec> speedPerTenSec) {
        this.speedPerTenSec = speedPerTenSec;
    }

    public void setSportType(int sportType) {
        this.sportType = sportType;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setStepsPerTenSec(List<StepsPerTenSec> stepsPerTenSec) {
        this.stepsPerTenSec = stepsPerTenSec;
    }

    public void setStopTime(long stopTime) {
        this.stopTime = stopTime;
    }

    public void setThemeId(int themeId) {
        this.themeId = themeId;
    }

    public void setTotalAscent(int totalAscent) {
        this.totalAscent = totalAscent;
    }

    public void setTotalDis(int totalDis) {
        this.totalDis = totalDis;
    }

    public void setTotalSteps(int totalSteps) {
        this.totalSteps = totalSteps;
    }

    public void setTotalTime(long totalTime) {
        this.totalTime = totalTime;
        this.validTime = totalTime;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUnCompleteReason(int unCompleteReason) {
        this.unCompleteReason = unCompleteReason;
    }

    public void setUnauthorized(int unauthorized) {
        this.unauthorized = unauthorized;
    }

    public void setUseMobilityTools(int useMobilityTools) {
        this.useMobilityTools = useMobilityTools;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setValidDis(int validDis) {
        this.validDis = validDis;
    }

    public void setValidTime(long validTime) {
    }

    public String toString() {
        return "UploadFormatEntity{status=" + this.status + ", uuid='" + this.uuid + "', uid=" + this.uid + ", signature='" + this.signature + "', allLocJson='" + this.allLocJson + "', sportType=" + this.sportType + ", totalTime=" + this.totalTime + ", speed=" + this.speed + ", startTime=" + this.startTime + ", stopTime=" + this.stopTime + ", fivePointJson='" + this.fivePointJson + "', complete=" + this.complete + ", selectedUnid=" + this.selectedUnid + ", selDistance=" + this.selDistance + ", unCompleteReason=" + this.unCompleteReason + ", getPrize=" + this.getPrize + ", totalSteps=" + this.totalSteps + ", avgStepFreq=" + this.avgStepFreq + ", roomId=" + this.roomId + ", calorie=" + this.calorie + ", recordUrl='" + this.recordUrl + "', isUpload=" + this.isUpload + ", prizeName='" + this.prizeName + "', more=" + this.more + ", policy=" + this.policy + ", selRunTime=" + this.selRunTime + ", validTime=" + this.validTime + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", minSteps=" + this.minSteps + ", maxRunTime=" + this.maxRunTime + ", totalDis=" + this.totalDis + ", validDis=" + this.validDis + ", segmentJson='" + this.segmentJson + "', useMobilityTools=" + this.useMobilityTools + ", errorCode=" + this.errorCode + ", geeToken=" + this.geeToken + ", goalId=" + this.goalId + ", address='" + this.address + "', avgPower=" + this.avgPower + ", totalAscent=" + this.totalAscent + '}';
    }

    @Override // java.lang.Comparable
    public int compareTo(UploadFormatEntity other) {
        if (getStartTime() > other.getStartTime()) {
            return -1;
        }
        return getStartTime() < other.getStartTime() ? 1 : 0;
    }

    public void setSegmentJson(String segmentJson, int unqualifiedRate, boolean isOpenTimeInterval) {
        String str = segmentJson == null ? "" : segmentJson;
        this.segmentJson = str;
        if (str.isEmpty()) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (AnalysisStateDB analysisStateDB : GsonUtil.GsonToList(segmentJson, AnalysisStateDB.class)) {
            if (analysisStateDB.getIntervalStepModel() == 1) {
                if (analysisStateDB.is256()) {
                    i2++;
                } else if (analysisStateDB.is131017()) {
                    LogUtil.d("进入131017");
                    if (analysisStateDB.getAvgSpeed().doubleValue() < analysisStateDB.getSpeedStandard() / 60.0f) {
                        i2++;
                        LogUtil.d(i2 + "：获取 item.getAvgSpeed() < (item.getSpeedStandard() / 60F)");
                    }
                }
            } else if (!analysisStateDB.isValid() && !analysisStateDB.is512() && !analysisStateDB.is65536()) {
                i2++;
                LogUtil.d("进入三个判断");
            }
            LogUtil.d(analysisStateDB.getIntervalStepModel() + "：获取intervervalStepMode");
        }
        if (((int) ((i2 / r10.size()) * 100.0f)) >= unqualifiedRate && isOpenTimeInterval) {
            i = 1;
        }
        this.useMobilityTools = i;
        if (i == 1) {
            setStatus(1);
        }
        this.segmentJson = "";
        LogUtil.d(i2 + "：未达标数量");
    }
}
