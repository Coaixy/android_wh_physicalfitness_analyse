package com.zjwh.android_wh_physicalfitness.mvi.sport.helper;

import com.umeng.analytics.pro.bm;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.RunRuleModel;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DbUtils;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JK\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u000e¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/helper/RunRecordHelper;", "", "()V", "init", "", WebViewActivity.SPORT_TYPE, MyKey.ROOM_ID, "selDistance", "selMinRunTime", bm.bw, "runes", "", "(IILjava/lang/Integer;Ljava/lang/Integer;ILjava/lang/String;)I", "removeSportRecord", "", "updateLastValidPoint", "totalTimePoint", "", "totalDisPoint", "", "updateStopTime", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunRecordHelper {
    public static /* synthetic */ int init$default(RunRecordHelper runRecordHelper, int i, int i2, Integer num, Integer num2, int i3, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = 6;
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        int i5 = i2;
        Integer num3 = (i4 & 4) != 0 ? null : num;
        Integer num4 = (i4 & 8) == 0 ? num2 : null;
        if ((i4 & 16) != 0) {
            i3 = -1;
        }
        int i6 = i3;
        if ((i4 & 32) != 0) {
            str = "";
        }
        return runRecordHelper.init(i, i5, num3, num4, i6, str);
    }

    public final int init(int sportType, int roomId, @Nullable Integer selDistance, @Nullable Integer selMinRunTime, int policy, @NotNull String runes) {
        int intValue;
        int intValue2;
        Intrinsics.checkNotNullParameter(runes, "runes");
        RunRuleModel runRuleModel = CacheDataUtils.getRunRuleModel();
        if (selDistance != null) {
            intValue = selDistance.intValue();
        } else {
            Integer valueOf = runRuleModel != null ? Integer.valueOf(runRuleModel.getMinDistance()) : null;
            intValue = valueOf != null ? valueOf.intValue() : 2;
        }
        int i = intValue;
        if (selMinRunTime != null) {
            intValue2 = selMinRunTime.intValue();
        } else {
            Integer valueOf2 = runRuleModel != null ? Integer.valueOf(runRuleModel.getMinRunTime()) : null;
            intValue2 = valueOf2 != null ? valueOf2.intValue() : 0;
        }
        return SportRecordManager.getInstance().init(sportType, roomId, UserManager.getInstance().getUId(), i, intValue2, policy, runes);
    }

    public final void removeSportRecord() {
        SPUtils.removeParam(MyKey.RUN_RESTART_COUNT);
        DbUtils.removeSportRecord(SportRecordManager.getInstance().getTimestamp());
    }

    public final void updateLastValidPoint(long totalTimePoint, double totalDisPoint) {
        try {
            MyLocation location = SportRecordManager.getInstance().getLocation(-1, true);
            if (location == null) {
                return;
            }
            location.setType(6);
            Utils.getDb().update(location, new String[0]);
            if (location.getTotalDis() != totalDisPoint && totalDisPoint != 0.0d) {
                MyLocation myLocation = new MyLocation();
                myLocation.setLng(location.getLng());
                myLocation.setLat(location.getLat());
                myLocation.setGainTime(location.getGainTime());
                myLocation.setType(-1);
                myLocation.setAvgSpeed(location.getAvgSpeed());
                myLocation.setSpeed(location.getSpeed());
                myLocation.setLocType(location.getLocType());
                myLocation.setRadius(location.getRadius());
                myLocation.setTotalTime(totalTimePoint);
                myLocation.setTotalDis(totalDisPoint);
                myLocation.setFlag(location.getFlag());
                myLocation.setCount(-999);
                myLocation.setBdA(location.getBdA());
                myLocation.setBdD(location.getBdD());
                myLocation.setBdG(location.getBdG());
                myLocation.setBdS(location.getBdS());
                myLocation.setState(location.getState());
                myLocation.setStepDistance(location.getStepDistance());
                myLocation.setgLng(location.getgLng());
                myLocation.setgLat(location.getgLat());
                myLocation.setValidTime(myLocation.getTotalTime());
                myLocation.setValidDis(myLocation.getTotalDis());
                myLocation.setQueueNum(location.getQueueNum());
                myLocation.setRa(location.getRa());
                myLocation.setIm(location.getIm());
                myLocation.setLocationId(location.getLocationId());
                myLocation.setCoorType(location.getCoorType());
                myLocation.setMp(location.getMp());
                myLocation.setDtr(location.getDtr());
                Utils.getDb().saveBindingId(myLocation);
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public final void updateStopTime() {
        SportRecordManager.getInstance().updateStopTime();
    }
}
