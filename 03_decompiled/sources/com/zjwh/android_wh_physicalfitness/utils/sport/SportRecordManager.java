package com.zjwh.android_wh_physicalfitness.utils.sport;

import android.text.TextUtils;
import com.gyf.immersionbar.OSUtils;
import com.hjq.permissions.Permission;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.igexin.assist.util.AssistUtils;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.database.LapsBean;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.database.SpeedPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import com.zjwh.android_wh_physicalfitness.entity.database.StepsPerTenSec;
import com.zjwh.android_wh_physicalfitness.utils.AppDiagLogStore;
import com.zjwh.android_wh_physicalfitness.utils.DbUtils;
import com.zjwh.android_wh_physicalfitness.utils.DeviceInfo;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.util.ArrayList;
import java.util.List;
import org.xutils.ex.DbException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SportRecordManager {
    public static final int INIT_FAILED = 3;
    public static final int INIT_SUCCESS = 1;
    public static final int INIT_SUCCESS_SHOW = 2;
    private static SportRecordManager manager;
    private SportRecord mSportRecord;

    private SportRecord getExceptionSportRecord() {
        return DbUtils.getAbnormalSportRecord(0, 0, UserManager.getInstance().getUId());
    }

    public static SportRecordManager getInstance() {
        if (manager == null) {
            synchronized (SportRecordManager.class) {
                manager = new SportRecordManager();
            }
        }
        return manager;
    }

    private static String[] getStrings(boolean isOpen) {
        return (OSUtils.isFlymeOS() || DeviceInfo.getDeviceName().toLowerCase().contains(AssistUtils.BRAND_MZ) || isOpen) ? new String[]{Permission.BODY_SENSORS, Permission.MANAGE_EXTERNAL_STORAGE, Permission.ACTIVITY_RECOGNITION} : new String[]{Permission.BODY_SENSORS, Permission.BODY_SENSORS_BACKGROUND, Permission.MANAGE_EXTERNAL_STORAGE, Permission.ACTIVITY_RECOGNITION};
    }

    public String getAddress() {
        String address;
        return (getSportRecord() == null || (address = getSportRecord().getAddress()) == null) ? "" : address;
    }

    public List<FivePoint> getFivePoint() {
        ArrayList arrayList = new ArrayList();
        if (getSportRecord() == null) {
            AppDiagLogStore.INSTANCE.appendTextLine(MyApplication.getMInstance(), "跑步记录为空 fivePoint获取错误");
            Utils.reportError("跑步记录为空 fivePoint获取错误");
            return arrayList;
        }
        try {
            return getSportRecord().getFivePoint(Utils.getDb());
        } catch (DbException e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    public Integer getFreedomElectronicFence() {
        int i;
        if (getSportRecord() != null) {
            i = getSportRecord().getFreedomElectronicFence();
        } else {
            Utils.reportError("跑步记录为空 freedomElectronicFence获取错误");
            i = 0;
        }
        return Integer.valueOf(i);
    }

    public String getGeoFencesJson() {
        if (getSportRecord() != null) {
            return getSportRecord().getGeoFencesJson();
        }
        Utils.reportError("跑步记录为空 geoFencesJson获取错误");
        return "";
    }

    public Integer getGoalId() {
        if (getSportRecord() == null) {
            return 0;
        }
        Integer goalId = getSportRecord().getGoalId();
        return Integer.valueOf(goalId != null ? goalId.intValue() : 0);
    }

    public int getId() {
        if (getSportRecord() != null) {
            return getSportRecord().getId();
        }
        Utils.reportError("跑步记录为空 ID获取错误");
        return -1;
    }

    public LapsBean getLastLap(long flag) {
        try {
            return (LapsBean) Utils.getDb().selector(LapsBean.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(flag)).orderBy("lap_index", true).findFirst();
        } catch (DbException e) {
            e.printStackTrace();
            return null;
        }
    }

    public MyLocation getLocation(Integer type, boolean desc) {
        if (getSportRecord() != null) {
            try {
                return getSportRecord().getLocation(Utils.getDb(), type, desc);
            } catch (DbException e) {
                e.printStackTrace();
            }
        } else {
            Utils.reportError("跑步记录为空 last point获取错误");
        }
        return null;
    }

    public List<MyLocation> getLocationList() {
        ArrayList arrayList = new ArrayList();
        if (getSportRecord() == null) {
            Utils.reportError("跑步记录为空 pointList获取错误");
            return arrayList;
        }
        try {
            return getSportRecord().getLocList(Utils.getDb());
        } catch (DbException e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    public int getRoomId() {
        if (getSportRecord() != null) {
            return getSportRecord().getRoomId();
        }
        Utils.reportError("跑步记录为空 roomId获取错误");
        return -1;
    }

    public Integer getRunAreaId() {
        if (getSportRecord() != null) {
            return getSportRecord().getRunAreaId();
        }
        Utils.reportError("跑步记录为空 runAreaId获取错误");
        return -1;
    }

    public String getRunFaceCheckConfigDTO() {
        if (getSportRecord() != null) {
            return getSportRecord().getRunFaceCheckConfigDTO();
        }
        Utils.reportError("跑步记录为空 人脸验证获取错误");
        return "";
    }

    public int getSelDistance() {
        if (getSportRecord() != null) {
            return getSportRecord().getSelDistance();
        }
        Utils.reportError("跑步记录为空 selDistance获取错误");
        return 0;
    }

    public int getSelMinRunTime() {
        if (getSportRecord() != null) {
            return getSportRecord().getSelMinRunTime();
        }
        Utils.reportError("跑步记录为空 minRunTime获取错误");
        return 0;
    }

    public List<SpeedPerTenSec> getSpeedList() {
        ArrayList arrayList = new ArrayList();
        if (getSportRecord() == null) {
            Utils.reportError("跑步记录为空 speedList获取错误");
            return arrayList;
        }
        try {
            return getSportRecord().getSpeeds(Utils.getDb());
        } catch (DbException e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    public SportRecord getSportRecord(int sportType, int roomId) {
        if (this.mSportRecord == null) {
            this.mSportRecord = getExceptionSportRecord(sportType, roomId);
        }
        return this.mSportRecord;
    }

    public double getStartAlt() {
        if (getSportRecord() != null) {
            return getSportRecord().getStartAlt();
        }
        Utils.reportError("跑步记录为空 startAlt");
        return 0.0d;
    }

    public MyLocation getStartPoint() {
        if (getSportRecord() != null) {
            try {
                return (MyLocation) Utils.getDb().selector(MyLocation.class).where("type", ContainerUtils.KEY_VALUE_DELIMITER, 5).findFirst();
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public List<StepsPerTenSec> getStepList() {
        ArrayList arrayList = new ArrayList();
        if (getSportRecord() == null) {
            Utils.reportError("跑步记录为空 stepList获取错误");
            return arrayList;
        }
        try {
            return getSportRecord().getSteps(Utils.getDb());
        } catch (DbException e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    public List<FivePoint> getTempFivePoint(SportRecord record) {
        ArrayList arrayList = new ArrayList();
        if (record == null) {
            record = getSportRecord();
        }
        if (record == null) {
            Utils.reportError("跑步记录为空 temp fivePoint获取错误");
            return arrayList;
        }
        try {
            return Utils.getDb().selector(FivePoint.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(record.getTimestamp())).and(CommonConstant.ReqAccessTokenParam.STATE_LABEL, ContainerUtils.KEY_VALUE_DELIMITER, 1).orderBy("id").findAll();
        } catch (DbException e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    public List<MyLocation> getTempLocations(SportRecord record, int queueNum) {
        ArrayList arrayList = new ArrayList();
        if (record == null) {
            record = getSportRecord();
        }
        if (record == null) {
            Utils.reportError("跑步记录为空 temp pointList获取错误");
            return arrayList;
        }
        try {
            return Utils.getDb().selector(MyLocation.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(record.getTimestamp())).and("queueNum", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(queueNum)).orderBy("id").findAll();
        } catch (DbException e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    public List<SpeedPerTenSec> getTempSpeeds(SportRecord record) {
        ArrayList arrayList = new ArrayList();
        if (record == null) {
            record = getSportRecord();
        }
        if (record == null) {
            Utils.reportError("跑步记录为空 temp stepList获取错误");
            return arrayList;
        }
        try {
            return Utils.getDb().selector(SpeedPerTenSec.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(record.getTimestamp())).and(CommonConstant.ReqAccessTokenParam.STATE_LABEL, ContainerUtils.KEY_VALUE_DELIMITER, 1).orderBy("id").findAll();
        } catch (DbException e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    public List<StepsPerTenSec> getTempSteps(SportRecord record) {
        ArrayList arrayList = new ArrayList();
        if (record == null) {
            record = getSportRecord();
        }
        if (record == null) {
            Utils.reportError("跑步记录为空 temp stepList获取错误");
            return arrayList;
        }
        try {
            return Utils.getDb().selector(StepsPerTenSec.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(record.getTimestamp())).orderBy("id").findAll();
        } catch (DbException e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    public int getThemeId() {
        if (getSportRecord() != null) {
            return getSportRecord().getThemeId();
        }
        Utils.reportError("跑步记录为空 getThemeId");
        return 0;
    }

    public long getTimestamp() {
        if (getSportRecord() != null) {
            return getSportRecord().getTimestamp();
        }
        Utils.reportError("跑步记录为空 timestamp获取错误");
        return -1L;
    }

    public long getTotalPauseTime() {
        if (getSportRecord() != null) {
            return getSportRecord().getTotalPauseTime();
        }
        Utils.reportError("跑步记录为空 totalPauseTime获取错误");
        return 0L;
    }

    public String getUUID() {
        if (getSportRecord() != null) {
            return getSportRecord().getUuid();
        }
        Utils.reportError("跑步记录为空 uuid获取错误");
        return "";
    }

    public int getUnauthorized() {
        if (getSportRecord() != null) {
            return getSportRecord().getUnauthorized();
        }
        Utils.reportError("跑步记录为空 unauthorized");
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0265 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0308  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int init(int r22, int r23, int r24, int r25, int r26, int r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 917
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager.init(int, int, int, int, int, int, java.lang.String):int");
    }

    public boolean isNotUpload() {
        return (getSportRecord() == null || getSportRecord().isUpload()) ? false : true;
    }

    public boolean isUnFinish() {
        return getSportRecord() != null && getSportRecord().getStopTime() < 1000;
    }

    public void onDestroy() {
        this.mSportRecord = null;
        manager = null;
    }

    public void setAddress(String address) {
        if (getSportRecord() == null) {
            return;
        }
        SportRecord sportRecord = getSportRecord();
        if (address == null) {
            address = "";
        }
        sportRecord.setAddress(address);
        try {
            Utils.getDb().saveOrUpdate(getSportRecord());
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public void setFaceCheck(int faceCheckState) {
        if (getSportRecord() != null) {
            getSportRecord().getFaceCheck();
        }
        getSportRecord().setFaceCheck(faceCheckState);
        try {
            Utils.getDb().saveOrUpdate(getSportRecord());
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public void setStartAlt(double startAlt) {
        if (getSportRecord() != null) {
            getSportRecord().setStartAlt(startAlt);
            try {
                Utils.getDb().saveOrUpdate(getSportRecord());
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    public void updateStartTime(long startTime) {
        if (getSportRecord() != null) {
            getSportRecord().setCreateTime(startTime);
            try {
                Utils.getDb().saveOrUpdate(getSportRecord());
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    public void updateStopTime() {
        Log.d("日志", "更新了结束时间");
        if (getSportRecord() != null) {
            getSportRecord().setStopTime(System.currentTimeMillis());
            try {
                Utils.getDb().saveOrUpdate(getSportRecord());
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    public long updateTotalPauseTime(long pauseTime) {
        if (getSportRecord() != null) {
            pauseTime += getSportRecord().getTotalPauseTime();
            getSportRecord().setTotalPauseTime(pauseTime);
            try {
                Utils.getDb().saveOrUpdate(getSportRecord());
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
        return pauseTime;
    }

    public void updateUUID() {
        if (TextUtils.isEmpty(getSportRecord() != null ? getSportRecord().getUuid() : null)) {
            getSportRecord().setUuid(Utils.getUUID());
            try {
                Utils.getDb().saveOrUpdate(getSportRecord());
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    private SportRecord getExceptionSportRecord(int sportType, int roomId) {
        if (roomId == -1) {
            roomId = 0;
        }
        return DbUtils.getAbnormalSportRecord(sportType, roomId, UserManager.getInstance().getUId());
    }

    private SportRecord getSportRecord() {
        if (this.mSportRecord == null) {
            synchronized (SportRecordManager.class) {
                this.mSportRecord = getExceptionSportRecord();
            }
        }
        return this.mSportRecord;
    }
}
