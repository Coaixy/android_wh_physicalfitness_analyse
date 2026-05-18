package com.zjwh.android_wh_physicalfitness.service;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback;
import com.zjwh.android_wh_physicalfitness.service.ServiceEvent;
import com.zjwh.sw.map.entity.SWLatLng;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0005H\u0016J\u0010\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020\u0011H\u0016J\u0018\u00100\u001a\u00020,2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u00101\u001a\u00020\u0005H\u0016J\u0012\u00102\u001a\u00020,2\b\u00103\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u00104\u001a\u00020,2\b\u00105\u001a\u0004\u0018\u0001062\u0006\u00107\u001a\u000208H\u0016J\u0010\u00109\u001a\u00020,2\u0006\u0010:\u001a\u00020\u0011H\u0016J \u00109\u001a\u00020,2\u0006\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u0011H\u0016J\u0010\u0010=\u001a\u00020,2\u0006\u0010>\u001a\u00020\u0011H\u0016J\u0018\u0010?\u001a\u00020,2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u0005H\u0016J\u0018\u0010B\u001a\u00020,2\u0006\u0010'\u001a\u00020\b2\u0006\u0010C\u001a\u00020\u0015H\u0016J\u0010\u0010D\u001a\u00020,2\u0006\u0010E\u001a\u00020\u0011H\u0016J\u0010\u0010F\u001a\u00020,2\u0006\u0010)\u001a\u00020\u0015H\u0016J\b\u0010G\u001a\u00020,H\u0016J\u0018\u0010H\u001a\u00020,2\u0006\u0010I\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u0005H\u0016J\u0010\u0010K\u001a\u00020,2\u0006\u0010L\u001a\u000208H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0017¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110\u001b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00150\u001b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001d¨\u0006M"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/RunLocationBridge;", "Lcom/zjwh/android_wh_physicalfitness/listener/RunLocationCallback;", "()V", "_changeInAreaEvents", "Lkotlinx/coroutines/channels/Channel;", "", "_distance", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_locationUpdates", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "_passFivePointEvents", "Lcom/zjwh/android_wh_physicalfitness/service/PassFivePointEvent;", "_serviceEvents", "Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent;", "_signal", "", "_speed", "Lcom/zjwh/android_wh_physicalfitness/service/SpeedData;", "_time", "", "changeInAreaEvents", "Lkotlinx/coroutines/flow/Flow;", "getChangeInAreaEvents", "()Lkotlinx/coroutines/flow/Flow;", "distance", "Lkotlinx/coroutines/flow/StateFlow;", "getDistance", "()Lkotlinx/coroutines/flow/StateFlow;", "locationUpdates", "getLocationUpdates", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "passFivePointEvents", "getPassFivePointEvents", "serviceEvents", "getServiceEvents", "signal", "getSignal", "speed", "getSpeed", CrashHianalyticsData.TIME, "getTime", "changeInArea", "", "inArea", "changeSignal", "level", "distanceChanged", "isForce", "latLngChanged", "location", "locDataChanged", "latLng", "Lcom/zjwh/sw/map/entity/SWLatLng;", HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "", "passFivePoint", "fivePointId", "isComplete", "passCount", "satelliteChanged", "satelliteNum", "showSpaceTip", "isOpenSpace", "showRebootTip", "speedChanged", "avgStep", "stepChanged", "step", "timeChanged", "tipForceLocation", "tipPauseTime", "pauseTime", "showDialog", "zoomTo", "zoom", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunLocationBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunLocationBridge.kt\ncom/zjwh/android_wh_physicalfitness/service/RunLocationBridge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunLocationBridge implements RunLocationCallback {

    @NotNull
    private final Channel<Boolean> _changeInAreaEvents;

    @NotNull
    private final MutableStateFlow<Double> _distance;

    @NotNull
    private final MutableSharedFlow<MyLocation> _locationUpdates;

    @NotNull
    private final Channel<PassFivePointEvent> _passFivePointEvents;

    @NotNull
    private final Channel<ServiceEvent> _serviceEvents;

    @NotNull
    private final MutableStateFlow<Integer> _signal;

    @NotNull
    private final MutableStateFlow<SpeedData> _speed;

    @NotNull
    private final MutableStateFlow<Long> _time;

    @NotNull
    private final Flow<Boolean> changeInAreaEvents;

    @NotNull
    private final StateFlow<Double> distance;

    @NotNull
    private final MutableSharedFlow<MyLocation> locationUpdates;

    @NotNull
    private final Flow<PassFivePointEvent> passFivePointEvents;

    @NotNull
    private final Flow<ServiceEvent> serviceEvents;

    @NotNull
    private final StateFlow<Integer> signal;

    @NotNull
    private final StateFlow<SpeedData> speed;

    @NotNull
    private final StateFlow<Long> time;

    public RunLocationBridge() {
        MutableStateFlow<Double> MutableStateFlow = StateFlowKt.MutableStateFlow(Double.valueOf(0.0d));
        this._distance = MutableStateFlow;
        this.distance = MutableStateFlow;
        MutableStateFlow<Long> MutableStateFlow2 = StateFlowKt.MutableStateFlow(0L);
        this._time = MutableStateFlow2;
        this.time = MutableStateFlow2;
        MutableStateFlow<SpeedData> MutableStateFlow3 = StateFlowKt.MutableStateFlow(new SpeedData(0.0d, 0L));
        this._speed = MutableStateFlow3;
        this.speed = MutableStateFlow3;
        MutableStateFlow<Integer> MutableStateFlow4 = StateFlowKt.MutableStateFlow(2);
        this._signal = MutableStateFlow4;
        this.signal = MutableStateFlow4;
        MutableSharedFlow<MyLocation> MutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        this._locationUpdates = MutableSharedFlow$default;
        this.locationUpdates = MutableSharedFlow$default;
        Channel<ServiceEvent> Channel$default = ChannelKt.Channel$default(-2, null, null, 6, null);
        this._serviceEvents = Channel$default;
        this.serviceEvents = FlowKt.receiveAsFlow(Channel$default);
        Channel<PassFivePointEvent> Channel$default2 = ChannelKt.Channel$default(-2, null, null, 6, null);
        this._passFivePointEvents = Channel$default2;
        this.passFivePointEvents = FlowKt.receiveAsFlow(Channel$default2);
        Channel<Boolean> Channel$default3 = ChannelKt.Channel$default(-2, null, null, 6, null);
        this._changeInAreaEvents = Channel$default3;
        this.changeInAreaEvents = FlowKt.receiveAsFlow(Channel$default3);
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void changeInArea(boolean inArea) {
        this._changeInAreaEvents.mo14trySendJP2dKIU(Boolean.valueOf(inArea));
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void changeSignal(int level) {
        this._signal.setValue(Integer.valueOf(level));
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void distanceChanged(double distance, boolean isForce) {
        this._distance.setValue(Double.valueOf(distance));
    }

    @NotNull
    public final Flow<Boolean> getChangeInAreaEvents() {
        return this.changeInAreaEvents;
    }

    @NotNull
    public final StateFlow<Double> getDistance() {
        return this.distance;
    }

    @NotNull
    public final MutableSharedFlow<MyLocation> getLocationUpdates() {
        return this.locationUpdates;
    }

    @NotNull
    public final Flow<PassFivePointEvent> getPassFivePointEvents() {
        return this.passFivePointEvents;
    }

    @NotNull
    public final Flow<ServiceEvent> getServiceEvents() {
        return this.serviceEvents;
    }

    @NotNull
    public final StateFlow<Integer> getSignal() {
        return this.signal;
    }

    @NotNull
    public final StateFlow<SpeedData> getSpeed() {
        return this.speed;
    }

    @NotNull
    public final StateFlow<Long> getTime() {
        return this.time;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void latLngChanged(@Nullable MyLocation location) {
        if (location != null) {
            this._locationUpdates.tryEmit(location);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.LocationCallback
    public void locDataChanged(@Nullable SWLatLng latLng, float direction) {
        if (latLng != null) {
            this._serviceEvents.mo14trySendJP2dKIU(new ServiceEvent.MyLocationUpdate(latLng, direction));
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void passFivePoint(int fivePointId) {
        this._passFivePointEvents.mo14trySendJP2dKIU(new PassFivePointEvent(fivePointId, false, 0));
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void satelliteChanged(int satelliteNum) {
        this._serviceEvents.mo14trySendJP2dKIU(new ServiceEvent.SatelliteChanged(satelliteNum));
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void showSpaceTip(boolean isOpenSpace, boolean showRebootTip) {
        this._serviceEvents.mo14trySendJP2dKIU(new ServiceEvent.SpaceTip(isOpenSpace, showRebootTip));
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void speedChanged(double speed, long avgStep) {
        this._speed.setValue(new SpeedData(speed, avgStep));
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void stepChanged(int step) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.LocationWithTimeCallback
    public void timeChanged(long time) {
        this._time.setValue(Long.valueOf(time));
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void tipForceLocation() {
        this._serviceEvents.mo14trySendJP2dKIU(ServiceEvent.FreezeDetected.INSTANCE);
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void tipPauseTime(long pauseTime, boolean showDialog) {
        this._serviceEvents.mo14trySendJP2dKIU(new ServiceEvent.PauseTimeUpdate(pauseTime, showDialog));
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void zoomTo(float zoom) {
        this._serviceEvents.mo14trySendJP2dKIU(new ServiceEvent.ZoomTo(zoom));
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void passFivePoint(int fivePointId, boolean isComplete, int passCount) {
        this._passFivePointEvents.mo14trySendJP2dKIU(new PassFivePointEvent(fivePointId, isComplete, passCount));
    }
}
