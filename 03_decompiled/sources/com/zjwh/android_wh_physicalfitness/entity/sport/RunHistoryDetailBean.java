package com.zjwh.android_wh_physicalfitness.entity.sport;

import com.zjwh.android_wh_physicalfitness.entity.CursorModel;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RunHistoryDetailBean extends RunHistoryBean implements CursorModel {
    public static final int APPEAL_STATUS_FAILED = 4;
    public static final int APPEAL_STATUS_NO = 1;
    public static final int APPEAL_STATUS_PASS = 3;
    public static final int APPEAL_STATUS_UNDER = 2;
    private String address;
    private String allLocJson;
    private String appealStatusInfo;
    private int avgPower;
    private int avgStepFreq;
    private String badgeId;
    private String badgeURL;
    private int calorie;
    private int canAppeal;
    private Integer checkInterval;
    private String clickLinkNew;
    private int errorCode;
    private int faceCheck;
    private String fivePointJson;
    private String geeToken;
    private boolean getPrize;
    private Integer goalId;
    private Integer goalType;
    private Integer goalValue;
    private String homeAirdropImage;
    private int isCheat;
    private int jsonFromObs;
    private boolean more = true;
    private int policy;
    private List<PrizeListBean> prizeList;
    private List<CompleteConditionBean> reasonList;
    private int roomId;
    private String segmentJson;
    private int selDistance;
    private int selMinRunTime;
    private int selectedUnid;
    private String signature;
    private double speedBottom;
    private double speedTop;
    private String statusInfo;
    private int stepBottom;
    private int stepFreqStatus;
    private int stepTop;
    private int timeInterval;
    private int totalAscent;
    private int totalSteps;
    private int uid;
    private int unCompleteReason;
    private int unauthorized;
    private int unqualifiedRate;
    private int useMobilityTools;

    public String getAddress() {
        return this.address;
    }

    public String getAllLocJson() {
        return this.allLocJson;
    }

    public String getAppealStatusInfo() {
        return this.appealStatusInfo;
    }

    public int getAvgPower() {
        return this.avgPower;
    }

    public int getAvgStepFreq() {
        return this.avgStepFreq;
    }

    public String getBadgeId() {
        return this.badgeId;
    }

    public String getBadgeURL() {
        return this.badgeURL;
    }

    public int getCalorie() {
        return this.calorie;
    }

    public int getCanAppeal() {
        return this.canAppeal;
    }

    public Integer getCheckInterval() {
        return this.checkInterval;
    }

    public String getClickLinkNew() {
        return this.clickLinkNew;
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

    public Integer getGoalType() {
        return this.goalType;
    }

    public Integer getGoalValue() {
        return this.goalValue;
    }

    public String getHomeAirdropImage() {
        return this.homeAirdropImage;
    }

    public int getIsCheat() {
        return this.isCheat;
    }

    public int getJsonFromObs() {
        return this.jsonFromObs;
    }

    public int getPolicy() {
        return this.policy;
    }

    public List<PrizeListBean> getPrizeList() {
        return this.prizeList;
    }

    public List<CompleteConditionBean> getReasonList() {
        return this.reasonList;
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

    public int getSelMinRunTime() {
        return this.selMinRunTime;
    }

    public int getSelectedUnid() {
        return this.selectedUnid;
    }

    public String getSignature() {
        return this.signature;
    }

    public double getSpeedBottom() {
        return this.speedBottom;
    }

    public double getSpeedTop() {
        return this.speedTop;
    }

    public String getStatusInfo() {
        return this.statusInfo;
    }

    public int getStepBottom() {
        return this.stepBottom;
    }

    public int getStepFreqStatus() {
        return this.stepFreqStatus;
    }

    public int getStepTop() {
        return this.stepTop;
    }

    public int getTimeInterval() {
        return this.timeInterval;
    }

    public int getTotalAscent() {
        return this.totalAscent;
    }

    public int getTotalSteps() {
        return this.totalSteps;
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

    public int getUnqualifiedRate() {
        return this.unqualifiedRate;
    }

    public int getUseMobilityTools() {
        return this.useMobilityTools;
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.CursorModel
    public boolean hasMore() {
        return this.more;
    }

    public boolean isCheckInterval() {
        Integer num = this.checkInterval;
        return (num == null || num.intValue() == -1) ? false : true;
    }

    public boolean isGetPrize() {
        return this.getPrize;
    }

    public boolean isMore() {
        return this.more;
    }

    public boolean isOpenTimeInterval() {
        return this.timeInterval >= 10;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setAllLocJson(String allLocJson) {
        this.allLocJson = allLocJson;
    }

    public void setAppealStatusInfo(String appealStatusInfo) {
        this.appealStatusInfo = appealStatusInfo;
    }

    public void setAvgPower(int avgPower) {
        this.avgPower = avgPower;
    }

    public void setAvgStepFreq(int avgStepFreq) {
        this.avgStepFreq = avgStepFreq;
    }

    public void setBadgeId(String badgeId) {
        this.badgeId = badgeId;
    }

    public void setBadgeURL(String badgeURL) {
        this.badgeURL = badgeURL;
    }

    public void setCalorie(int calorie) {
        this.calorie = calorie;
    }

    public void setCanAppeal(int canAppeal) {
        this.canAppeal = canAppeal;
    }

    public void setCheckInterval(Integer checkInterval) {
        this.checkInterval = checkInterval;
    }

    public void setClickLinkNew(String clickLinkNew) {
        this.clickLinkNew = clickLinkNew;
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

    public void setGoalType(Integer goalType) {
        this.goalType = goalType;
    }

    public void setGoalValue(Integer goalValue) {
        this.goalValue = goalValue;
    }

    public void setHomeAirdropImage(String homeAirdropImage) {
        this.homeAirdropImage = homeAirdropImage;
    }

    public void setIsCheat(int isCheat) {
        this.isCheat = isCheat;
    }

    public void setJsonFromObs(int json) {
        this.jsonFromObs = json;
    }

    public void setMore(boolean more) {
        this.more = more;
    }

    public void setPolicy(int policy) {
        this.policy = policy;
    }

    public void setPrizeList(List<PrizeListBean> prizeList) {
        this.prizeList = prizeList;
    }

    public void setReasonList(List<CompleteConditionBean> reasonList) {
        this.reasonList = reasonList;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public void setSegmentJson(String segmentJson) {
        this.segmentJson = segmentJson;
    }

    public void setSelDistance(int selDistance) {
        this.selDistance = selDistance;
    }

    public void setSelMinRunTime(int selMinRunTime) {
        this.selMinRunTime = selMinRunTime;
    }

    public void setSelectedUnid(int selectedUnid) {
        this.selectedUnid = selectedUnid;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public void setSpeedBottom(double speedBottom) {
        this.speedBottom = speedBottom;
    }

    public void setSpeedTop(double speedTop) {
        this.speedTop = speedTop;
    }

    public void setStatusInfo(String statusInfo) {
        this.statusInfo = statusInfo;
    }

    public void setStepBottom(int stepBottom) {
        this.stepBottom = stepBottom;
    }

    public void setStepFreqStatus(int stepFreqStatus) {
        this.stepFreqStatus = stepFreqStatus;
    }

    public void setStepTop(int stepTop) {
        this.stepTop = stepTop;
    }

    public void setTimeInterval(int timeInterval) {
        this.timeInterval = timeInterval;
    }

    public void setTotalAscent(int totalAscent) {
        this.totalAscent = totalAscent;
    }

    public void setTotalSteps(int totalSteps) {
        this.totalSteps = totalSteps;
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

    public void setUnqualifiedRate(int unqualifiedRate) {
        this.unqualifiedRate = unqualifiedRate;
    }

    public void setUseMobilityTools(int useMobilityTools) {
        this.useMobilityTools = useMobilityTools;
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryBean
    public String toString() {
        return "RunHistoryDetailBean{allLocJson='" + this.allLocJson + "', fivePointJson='" + this.fivePointJson + "', selDistance=" + this.selDistance + ", selMinRunTime=" + this.selMinRunTime + ", unCompleteReason=" + this.unCompleteReason + ", avgStepFreq=" + this.avgStepFreq + ", getPrize=" + this.getPrize + ", uid=" + this.uid + ", signature='" + this.signature + "', roomId=" + this.roomId + ", more=" + this.more + ", appealStatusInfo='" + this.appealStatusInfo + "', canAppeal=" + this.canAppeal + ", stepFreqStatus=" + this.stepFreqStatus + ", statusInfo='" + this.statusInfo + "', selectedUnid=" + this.selectedUnid + ", calorie=" + this.calorie + ", isCheat=" + this.isCheat + ", policy=" + this.policy + ", reasonList=" + this.reasonList + ", speedTop=" + this.speedTop + ", speedBottom=" + this.speedBottom + ", stepTop=" + this.stepTop + ", stepBottom=" + this.stepBottom + ", prizeList=" + this.prizeList + ", segmentJson='" + this.segmentJson + "', checkInterval=" + this.checkInterval + ", useMobilityTools=" + this.useMobilityTools + ", unqualifiedRate=" + this.unqualifiedRate + ", timeInterval=" + this.timeInterval + ", jsonFromObs=" + this.jsonFromObs + ", badgeId='" + this.badgeId + "', badgeURL='" + this.badgeURL + "', homeAirdropImage='" + this.homeAirdropImage + "'}";
    }
}
