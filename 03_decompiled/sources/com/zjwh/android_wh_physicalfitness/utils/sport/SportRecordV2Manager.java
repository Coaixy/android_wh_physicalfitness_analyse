package com.zjwh.android_wh_physicalfitness.utils.sport;

import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.database.SpeedPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecordV2;
import com.zjwh.android_wh_physicalfitness.entity.database.StepsPerTenSec;
import com.zjwh.android_wh_physicalfitness.utils.DbUtils;
import com.zjwh.android_wh_physicalfitness.utils.SportLogUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.xutils.ex.DbException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SportRecordV2Manager {
    public static final int INIT_FAILED = 3;
    public static final int INIT_SUCCESS = 1;
    public static final int INIT_SUCCESS_SHOW = 2;
    private static SportRecordV2Manager manager;
    private SportRecordV2 mSportRecord;

    private SportRecordV2 getExceptionSportRecord() {
        return DbUtils.getAbnormalSportRecordV2(0, 0, UserManager.getInstance().getUId());
    }

    public static SportRecordV2Manager getInstance() {
        if (manager == null) {
            synchronized (SportRecordV2Manager.class) {
                manager = new SportRecordV2Manager();
            }
        }
        return manager;
    }

    public List<FivePoint> getFivePoint() {
        ArrayList arrayList = new ArrayList();
        if (getSportRecord() == null) {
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

    public int getId() {
        if (getSportRecord() != null) {
            return getSportRecord().getId();
        }
        Utils.reportError("跑步记录为空 ID获取错误");
        return -1;
    }

    public int getLimitStep() {
        if (getSportRecord() != null) {
            return getSportRecord().getLimitStep();
        }
        Utils.reportError("跑步记录为空 最低步数获取错误");
        return -1;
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

    public int getMaxRunTime() {
        if (getSportRecord() != null) {
            return getSportRecord().getMaxRunTime();
        }
        Utils.reportError("跑步记录为空 最大跑步时长获取错误");
        return -1;
    }

    public int getRoomId() {
        if (getSportRecord() != null) {
            return getSportRecord().getRoomId();
        }
        Utils.reportError("跑步记录为空 roomId获取错误");
        return -1;
    }

    public Map<String, String> getRunMap() {
        ArrayMap arrayMap = new ArrayMap();
        if (getSportRecord() != null) {
            if (!TextUtils.isEmpty(getSportRecord().getRunes())) {
                arrayMap.put("runes", getSportRecord().getRunes());
            }
            if (!TextUtils.isEmpty(getSportRecord().getRunef())) {
                arrayMap.put("runef", getSportRecord().getRunef());
            }
            if (!TextUtils.isEmpty(getSportRecord().getRunec())) {
                arrayMap.put("runec", getSportRecord().getRunec());
            }
        } else {
            Utils.reportError("跑步记录为空 runMap获取错误");
        }
        return arrayMap;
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
        return -1;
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

    public SportRecordV2 getSportRecord(int sportType, int roomId) {
        if (this.mSportRecord == null) {
            this.mSportRecord = getExceptionSportRecord(sportType, roomId);
        }
        return this.mSportRecord;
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

    public List<FivePoint> getTempFivePoint(SportRecordV2 record) {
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

    public List<MyLocation> getTempLocations(SportRecordV2 record, int queueNum) {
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

    public List<SpeedPerTenSec> getTempSpeeds(SportRecordV2 record) {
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

    public List<StepsPerTenSec> getTempSteps(SportRecordV2 record) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public int init(int i, int i2, int i3, int i4, int i5, int i6, String str, long j) {
        int i7;
        int i8;
        SportRecordV2 exceptionSportRecord = getExceptionSportRecord(i, i2);
        this.mSportRecord = exceptionSportRecord;
        int i9 = 1;
        if (exceptionSportRecord == null) {
            long currentTimeMillis = System.currentTimeMillis();
            SportRecordV2 sportRecordV2 = new SportRecordV2();
            this.mSportRecord = sportRecordV2;
            sportRecordV2.setUid(UserManager.getInstance().getUId());
            this.mSportRecord.setUnid(i3);
            this.mSportRecord.setTimestamp(currentTimeMillis);
            SportRecordV2 sportRecordV22 = this.mSportRecord;
            if (j != -1) {
                currentTimeMillis = j;
            }
            sportRecordV22.setCreateTime(currentTimeMillis);
            this.mSportRecord.setSelDistance(i4);
            this.mSportRecord.setSportType(i);
            this.mSportRecord.setUuid(Utils.getUUID());
            this.mSportRecord.setPolicy(i6);
            this.mSportRecord.setRoomId(i2);
            this.mSportRecord.setRunes(str);
            this.mSportRecord.setSelMinRunTime(i5);
            try {
                boolean saveBindingId = Utils.getDb().saveBindingId(this.mSportRecord);
                i8 = saveBindingId;
                if (saveBindingId != 0) {
                    i9 = 2;
                    i8 = saveBindingId;
                }
            } catch (Exception e) {
                e.printStackTrace();
                i8 = 0;
            }
            int i10 = i9;
            i9 = i8;
            i7 = i10;
        } else {
            i7 = 1;
        }
        if (this.mSportRecord != null) {
            SportLogUtils.getInstanceLog().writeLogToSDCard("初始化跑步记录 ID为: " + this.mSportRecord.getId() + " 标示为: " + this.mSportRecord.getTimestamp());
        } else {
            SportLogUtils.getInstanceLog().writeLogToSDCard("初始化跑步记录异常");
        }
        if (i9 == 0 || this.mSportRecord == null) {
            return 3;
        }
        return i7;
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

    public void setRunec(String runec) {
        if (getSportRecord() != null) {
            getSportRecord().setRunec(runec);
            try {
                Utils.getDb().saveOrUpdate(getSportRecord());
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    public void setRunef(long startTime) {
        if (getSportRecord() != null) {
            getSportRecord().setCreateTime(startTime);
            getSportRecord().setRunef(getSportRecord().getUuid() + startTime);
            try {
                Utils.getDb().saveOrUpdate(getSportRecord());
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    public void updateStopTime() {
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

    private SportRecordV2 getExceptionSportRecord(int sportType, int roomId) {
        if (roomId == -1) {
            roomId = 0;
        }
        return DbUtils.getAbnormalSportRecordV2(sportType, roomId, UserManager.getInstance().getUId());
    }

    private SportRecordV2 getSportRecord() {
        if (this.mSportRecord == null) {
            synchronized (SportRecordV2Manager.class) {
                this.mSportRecord = getExceptionSportRecord();
            }
        }
        return this.mSportRecord;
    }

    public int init(int i, int i2, int i3, long j, int i4) {
        int i5;
        this.mSportRecord = getExceptionSportRecord(5, -1);
        Log.d("TAG", "init() called with: mSportRecord" + this.mSportRecord);
        if (this.mSportRecord == null) {
            long currentTimeMillis = System.currentTimeMillis();
            SportRecordV2 sportRecordV2 = new SportRecordV2();
            this.mSportRecord = sportRecordV2;
            sportRecordV2.setUid(UserManager.getInstance().getUId());
            this.mSportRecord.setUnid(i);
            this.mSportRecord.setTimestamp(currentTimeMillis);
            this.mSportRecord.setCreateTime(j);
            this.mSportRecord.setSportType(5);
            this.mSportRecord.setPolicy(0);
            this.mSportRecord.setUuid(Utils.getUUID());
            this.mSportRecord.setSelMinRunTime(i2);
            this.mSportRecord.setMaxRunTime(i3);
            this.mSportRecord.setLimitStep(i4);
            try {
                boolean saveBindingId = Utils.getDb().saveBindingId(this.mSportRecord);
                int i6 = saveBindingId ? 2 : 1;
                r2 = saveBindingId ? 1 : 0;
                i5 = i6;
            } catch (Exception e) {
                e.printStackTrace();
                i5 = 1;
                r2 = 0;
            }
        } else {
            i5 = 1;
        }
        if (this.mSportRecord != null) {
            SportLogUtils.getInstanceLog().writeLogToSDCard("初始化跑步记录 ID为: " + this.mSportRecord.getId() + " 标示为: " + this.mSportRecord.getTimestamp());
        } else {
            SportLogUtils.getInstanceLog().writeLogToSDCard("初始化跑步记录异常");
        }
        if (r2 == 0 || this.mSportRecord == null) {
            return 3;
        }
        return i5;
    }
}
