package com.zjwh.android_wh_physicalfitness.utils.sport.plugin;

import android.content.Context;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback;
import com.zjwh.android_wh_physicalfitness.utils.sport.LocationGeoFenceHelper;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DebugKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\bA\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u007f\u001a\u00020%2\u0007\u0010\u0080\u0001\u001a\u00020\"2\u0007\u0010\u0081\u0001\u001a\u00020\u0001J%\u0010\u0082\u0001\u001a\u00020%2\u0007\u0010\u0080\u0001\u001a\u00020\"2\u0013\u0010\u0083\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020%0$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR,\u0010 \u001a \u0012\u0004\u0012\u00020\"\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020%0$0#0!X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010,\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\u001a\u00103\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R\u001a\u00105\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R\u001a\u00107\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010.\"\u0004\b8\u00100R\u001a\u00109\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0010\"\u0004\b;\u0010\u0012R\u001a\u0010<\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0010\"\u0004\b>\u0010\u0012R\u001a\u0010?\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0016\"\u0004\bA\u0010\u0018R\u001a\u0010B\u001a\u00020CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001c\u0010H\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001a\u0010M\u001a\u00020CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010E\"\u0004\bO\u0010GR\u001a\u0010P\u001a\u00020CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010E\"\u0004\bR\u0010GR\u001c\u0010S\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010J\"\u0004\bU\u0010LR\u001a\u0010V\u001a\u00020CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010E\"\u0004\bX\u0010GR\u001a\u0010Y\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010.\"\u0004\b[\u00100R(\u0010\\\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0014\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001a\u0010a\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0016\"\u0004\bc\u0010\u0018R\u001a\u0010d\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0016\"\u0004\bf\u0010\u0018R\u001a\u0010g\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0010\"\u0004\bi\u0010\u0012R\u001a\u0010j\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0010\"\u0004\bl\u0010\u0012R\u001a\u0010m\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u0010\"\u0004\bo\u0010\u0012R\u001a\u0010p\u001a\u00020CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010E\"\u0004\br\u0010GR\u001a\u0010s\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u0010\"\u0004\bu\u0010\u0012R\u001a\u0010v\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010\u0016\"\u0004\bx\u0010\u0018R\u001a\u0010y\u001a\u00020CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010E\"\u0004\b{\u0010GR\u001a\u0010|\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010\u0016\"\u0004\b~\u0010\u0018¨\u0006\u0084\u0001"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/RunContext;", "", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getAppContext", "()Landroid/content/Context;", br.f.L, "Lcom/zjwh/android_wh_physicalfitness/listener/RunLocationCallback;", "getCallback", "()Lcom/zjwh/android_wh_physicalfitness/listener/RunLocationCallback;", "setCallback", "(Lcom/zjwh/android_wh_physicalfitness/listener/RunLocationCallback;)V", "currentLapElevationGain", "", "getCurrentLapElevationGain", "()D", "setCurrentLapElevationGain", "(D)V", "currentLapIndex", "", "getCurrentLapIndex", "()I", "setCurrentLapIndex", "(I)V", "distanceCalculator", "Lkotlin/Function2;", "Lcom/zjwh/sw/map/entity/SWLatLng;", "getDistanceCalculator", "()Lkotlin/jvm/functions/Function2;", "setDistanceCalculator", "(Lkotlin/jvm/functions/Function2;)V", "eventBus", "", "", "", "Lkotlin/Function1;", "", "geoFenceHelper", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationGeoFenceHelper;", "getGeoFenceHelper", "()Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationGeoFenceHelper;", "setGeoFenceHelper", "(Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationGeoFenceHelper;)V", "isAlive", "", "()Z", "setAlive", "(Z)V", "isFaceCheckPause", "setFaceCheckPause", "isPaused", "setPaused", "isRecovery", "setRecovery", "isValid", "setValid", "lastElevation", "getLastElevation", "setLastElevation", "lastLapEndDistance", "getLastLapEndDistance", "setLastLapEndDistance", "lastLapEndStep", "getLastLapEndStep", "setLastLapEndStep", "lastLapEndTotalTime", "", "getLastLapEndTotalTime", "()J", "setLastLapEndTotalTime", "(J)V", "lastLatLng", "getLastLatLng", "()Lcom/zjwh/sw/map/entity/SWLatLng;", "setLastLatLng", "(Lcom/zjwh/sw/map/entity/SWLatLng;)V", "lastLocationTime", "getLastLocationTime", "setLastLocationTime", "lastTotalTime", "getLastTotalTime", "setLastTotalTime", "lastValidLatLng", "getLastValidLatLng", "setLastValidLatLng", "lastValidTime", "getLastValidTime", "setLastValidTime", "noStartPoint", "getNoStartPoint", "setNoStartPoint", "pointTypeProvider", "getPointTypeProvider", "()Lkotlin/jvm/functions/Function1;", "setPointTypeProvider", "(Lkotlin/jvm/functions/Function1;)V", "queueNum", "getQueueNum", "setQueueNum", "screenState", "getScreenState", "setScreenState", "stepCompensation", "getStepCompensation", "setStepCompensation", "tempStepDistance", "getTempStepDistance", "setTempStepDistance", "tempStepDistance2", "getTempStepDistance2", "setTempStepDistance2", "timeOffset", "getTimeOffset", "setTimeOffset", "totalDistance", "getTotalDistance", "setTotalDistance", "totalSteps", "getTotalSteps", "setTotalSteps", "totalTime", "getTotalTime", "setTotalTime", "unValidCount", "getUnValidCount", "setUnValidCount", "emit", "event", "data", DebugKt.DEBUG_PROPERTY_VALUE_ON, br.f.s, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunContext.kt\ncom/zjwh/android_wh_physicalfitness/utils/sport/plugin/RunContext\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,71:1\n1855#2,2:72\n372#3,7:74\n*S KotlinDebug\n*F\n+ 1 RunContext.kt\ncom/zjwh/android_wh_physicalfitness/utils/sport/plugin/RunContext\n*L\n64#1:72,2\n68#1:74,7\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunContext {

    @NotNull
    private final Context appContext;

    @Nullable
    private RunLocationCallback callback;
    private double currentLapElevationGain;
    private int currentLapIndex;

    @Nullable
    private Function2<? super SWLatLng, ? super SWLatLng, Double> distanceCalculator;

    @NotNull
    private final Map<String, List<Function1<Object, Unit>>> eventBus;

    @Nullable
    private LocationGeoFenceHelper geoFenceHelper;
    private boolean isAlive;
    private boolean isFaceCheckPause;
    private boolean isPaused;
    private boolean isRecovery;
    private boolean isValid;
    private double lastElevation;
    private double lastLapEndDistance;
    private int lastLapEndStep;
    private long lastLapEndTotalTime;

    @Nullable
    private SWLatLng lastLatLng;
    private long lastLocationTime;
    private long lastTotalTime;

    @Nullable
    private SWLatLng lastValidLatLng;
    private long lastValidTime;
    private boolean noStartPoint;

    @Nullable
    private Function1<? super SWLatLng, Integer> pointTypeProvider;
    private int queueNum;
    private int screenState;
    private double stepCompensation;
    private double tempStepDistance;
    private double tempStepDistance2;
    private long timeOffset;
    private double totalDistance;
    private int totalSteps;
    private long totalTime;
    private int unValidCount;

    public RunContext(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.noStartPoint = true;
        this.screenState = 1;
        this.currentLapIndex = 1;
        this.eventBus = new LinkedHashMap();
    }

    public final void emit(@NotNull String event, @NotNull Object data) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        List<Function1<Object, Unit>> list = this.eventBus.get(event);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(data);
            }
        }
    }

    @NotNull
    public final Context getAppContext() {
        return this.appContext;
    }

    @Nullable
    public final RunLocationCallback getCallback() {
        return this.callback;
    }

    public final double getCurrentLapElevationGain() {
        return this.currentLapElevationGain;
    }

    public final int getCurrentLapIndex() {
        return this.currentLapIndex;
    }

    @Nullable
    public final Function2<SWLatLng, SWLatLng, Double> getDistanceCalculator() {
        return this.distanceCalculator;
    }

    @Nullable
    public final LocationGeoFenceHelper getGeoFenceHelper() {
        return this.geoFenceHelper;
    }

    public final double getLastElevation() {
        return this.lastElevation;
    }

    public final double getLastLapEndDistance() {
        return this.lastLapEndDistance;
    }

    public final int getLastLapEndStep() {
        return this.lastLapEndStep;
    }

    public final long getLastLapEndTotalTime() {
        return this.lastLapEndTotalTime;
    }

    @Nullable
    public final SWLatLng getLastLatLng() {
        return this.lastLatLng;
    }

    public final long getLastLocationTime() {
        return this.lastLocationTime;
    }

    public final long getLastTotalTime() {
        return this.lastTotalTime;
    }

    @Nullable
    public final SWLatLng getLastValidLatLng() {
        return this.lastValidLatLng;
    }

    public final long getLastValidTime() {
        return this.lastValidTime;
    }

    public final boolean getNoStartPoint() {
        return this.noStartPoint;
    }

    @Nullable
    public final Function1<SWLatLng, Integer> getPointTypeProvider() {
        return this.pointTypeProvider;
    }

    public final int getQueueNum() {
        return this.queueNum;
    }

    public final int getScreenState() {
        return this.screenState;
    }

    public final double getStepCompensation() {
        return this.stepCompensation;
    }

    public final double getTempStepDistance() {
        return this.tempStepDistance;
    }

    public final double getTempStepDistance2() {
        return this.tempStepDistance2;
    }

    public final long getTimeOffset() {
        return this.timeOffset;
    }

    public final double getTotalDistance() {
        return this.totalDistance;
    }

    public final int getTotalSteps() {
        return this.totalSteps;
    }

    public final long getTotalTime() {
        return this.totalTime;
    }

    public final int getUnValidCount() {
        return this.unValidCount;
    }

    /* renamed from: isAlive, reason: from getter */
    public final boolean getIsAlive() {
        return this.isAlive;
    }

    /* renamed from: isFaceCheckPause, reason: from getter */
    public final boolean getIsFaceCheckPause() {
        return this.isFaceCheckPause;
    }

    /* renamed from: isPaused, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    /* renamed from: isRecovery, reason: from getter */
    public final boolean getIsRecovery() {
        return this.isRecovery;
    }

    /* renamed from: isValid, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }

    public final void on(@NotNull String event, @NotNull Function1<Object, Unit> listener) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Map<String, List<Function1<Object, Unit>>> map = this.eventBus;
        List<Function1<Object, Unit>> list = map.get(event);
        if (list == null) {
            list = new ArrayList<>();
            map.put(event, list);
        }
        list.add(listener);
    }

    public final void setAlive(boolean z) {
        this.isAlive = z;
    }

    public final void setCallback(@Nullable RunLocationCallback runLocationCallback) {
        this.callback = runLocationCallback;
    }

    public final void setCurrentLapElevationGain(double d) {
        this.currentLapElevationGain = d;
    }

    public final void setCurrentLapIndex(int i) {
        this.currentLapIndex = i;
    }

    public final void setDistanceCalculator(@Nullable Function2<? super SWLatLng, ? super SWLatLng, Double> function2) {
        this.distanceCalculator = function2;
    }

    public final void setFaceCheckPause(boolean z) {
        this.isFaceCheckPause = z;
    }

    public final void setGeoFenceHelper(@Nullable LocationGeoFenceHelper locationGeoFenceHelper) {
        this.geoFenceHelper = locationGeoFenceHelper;
    }

    public final void setLastElevation(double d) {
        this.lastElevation = d;
    }

    public final void setLastLapEndDistance(double d) {
        this.lastLapEndDistance = d;
    }

    public final void setLastLapEndStep(int i) {
        this.lastLapEndStep = i;
    }

    public final void setLastLapEndTotalTime(long j) {
        this.lastLapEndTotalTime = j;
    }

    public final void setLastLatLng(@Nullable SWLatLng sWLatLng) {
        this.lastLatLng = sWLatLng;
    }

    public final void setLastLocationTime(long j) {
        this.lastLocationTime = j;
    }

    public final void setLastTotalTime(long j) {
        this.lastTotalTime = j;
    }

    public final void setLastValidLatLng(@Nullable SWLatLng sWLatLng) {
        this.lastValidLatLng = sWLatLng;
    }

    public final void setLastValidTime(long j) {
        this.lastValidTime = j;
    }

    public final void setNoStartPoint(boolean z) {
        this.noStartPoint = z;
    }

    public final void setPaused(boolean z) {
        this.isPaused = z;
    }

    public final void setPointTypeProvider(@Nullable Function1<? super SWLatLng, Integer> function1) {
        this.pointTypeProvider = function1;
    }

    public final void setQueueNum(int i) {
        this.queueNum = i;
    }

    public final void setRecovery(boolean z) {
        this.isRecovery = z;
    }

    public final void setScreenState(int i) {
        this.screenState = i;
    }

    public final void setStepCompensation(double d) {
        this.stepCompensation = d;
    }

    public final void setTempStepDistance(double d) {
        this.tempStepDistance = d;
    }

    public final void setTempStepDistance2(double d) {
        this.tempStepDistance2 = d;
    }

    public final void setTimeOffset(long j) {
        this.timeOffset = j;
    }

    public final void setTotalDistance(double d) {
        this.totalDistance = d;
    }

    public final void setTotalSteps(int i) {
        this.totalSteps = i;
    }

    public final void setTotalTime(long j) {
        this.totalTime = j;
    }

    public final void setUnValidCount(int i) {
        this.unValidCount = i;
    }

    public final void setValid(boolean z) {
        this.isValid = z;
    }
}
