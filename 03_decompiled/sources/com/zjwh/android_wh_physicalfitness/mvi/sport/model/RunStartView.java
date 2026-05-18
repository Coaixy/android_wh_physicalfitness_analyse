package com.zjwh.android_wh_physicalfitness.mvi.sport.model;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.bm;
import com.umeng.analytics.pro.f;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001Jd\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H&J \u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0003H&J&\u0010\u0019\u001a\u00020\u00032\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0005H&J\u0018\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\fH&J\u001c\u0010#\u001a\u00020\u00032\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001b0\u001bH&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0005H&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0005H&¨\u0006("}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunStartView;", "", "jump2Sport", "", bm.bw, "", "runes", "", "startPoint", "fivePoints", "imageUrl", "checkStatus", "", "failureReason", "serverCheckStatus", "faceEnable", "faceVerifyType", "alipayUuid", "setMyLocation", f.C, "", f.D, HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "", "showExtraError", "showFivePoint", "points", "", "Lcom/zjwh/sw/map/entity/SWFixedPoint;", "curLocation", "Lcom/zjwh/sw/map/entity/SWLatLng;", "type", "showFivePointError", "message", "needFinish", "showGeoFence", "fences", "showGpsState", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "showTopState", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface RunStartView {
    void jump2Sport(int policy, @NotNull String runes, @NotNull String startPoint, @NotNull String fivePoints, @Nullable String imageUrl, boolean checkStatus, int failureReason, boolean serverCheckStatus, boolean faceEnable, int faceVerifyType, @Nullable String alipayUuid);

    void setMyLocation(double lat, double lng, float direction);

    void showExtraError();

    void showFivePoint(@NotNull List<? extends SWFixedPoint> points, @NotNull SWLatLng curLocation, int type);

    void showFivePointError(@NotNull String message, boolean needFinish);

    void showGeoFence(@NotNull List<? extends List<? extends SWLatLng>> fences);

    void showGpsState(int state);

    void showTopState(int state);
}
