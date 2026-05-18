package com.zjwh.android_wh_physicalfitness.mvi.sport.credit;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.mvi.sport.helper.PluginServiceHelper;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.LocationData;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.RunEvent;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.RunUiState;
import com.zjwh.android_wh_physicalfitness.service.ServiceEvent;
import com.zjwh.sw.map.entity.SWLatLng;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$collectServiceFlows$8", f = "CreditRunViewModel.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CreditRunViewModel$collectServiceFlows$8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CreditRunViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreditRunViewModel$collectServiceFlows$8(CreditRunViewModel creditRunViewModel, Continuation<? super CreditRunViewModel$collectServiceFlows$8> continuation) {
        super(2, continuation);
        this.this$0 = creditRunViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CreditRunViewModel$collectServiceFlows$8(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        PluginServiceHelper pluginServiceHelper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            pluginServiceHelper = this.this$0.serviceHelper;
            Flow<ServiceEvent> serviceEvents = pluginServiceHelper.getServiceEvents();
            if (serviceEvents != null) {
                final CreditRunViewModel creditRunViewModel = this.this$0;
                FlowCollector<? super ServiceEvent> flowCollector = new FlowCollector() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$collectServiceFlows$8.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((ServiceEvent) obj2, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Nullable
                    public final Object emit(@NotNull ServiceEvent serviceEvent, @NotNull Continuation<? super Unit> continuation) {
                        MutableStateFlow mutableStateFlow;
                        Object value;
                        RunUiState copy;
                        String formatPauseTime;
                        MutableStateFlow mutableStateFlow2;
                        Object value2;
                        RunUiState copy2;
                        if (serviceEvent instanceof ServiceEvent.FreezeDetected) {
                            CreditRunViewModel.this.sendEvent(new RunEvent.Vibrate(2));
                            CreditRunViewModel.this.sendEvent(new RunEvent.ShowFreezeTip("定位服务可能被手机系统后台冻结，本次跑步请亮屏进行！"));
                        } else if (serviceEvent instanceof ServiceEvent.PauseTimeUpdate) {
                            ServiceEvent.PauseTimeUpdate pauseTimeUpdate = (ServiceEvent.PauseTimeUpdate) serviceEvent;
                            if (pauseTimeUpdate.getRemaining() <= 0) {
                                CreditRunViewModel.this.finishRun(false);
                            } else {
                                formatPauseTime = CreditRunViewModel.this.formatPauseTime(pauseTimeUpdate.getRemaining());
                                mutableStateFlow2 = CreditRunViewModel.this._uiState;
                                do {
                                    value2 = mutableStateFlow2.getValue();
                                    copy2 = r5.copy((r38 & 1) != 0 ? r5.distance : null, (r38 & 2) != 0 ? r5.time : null, (r38 & 4) != 0 ? r5.pace : null, (r38 & 8) != 0 ? r5.avgStep : 0L, (r38 & 16) != 0 ? r5.paceState : 0, (r38 & 32) != 0 ? r5.stepState : 0, (r38 & 64) != 0 ? r5.gpsLevel : 0, (r38 & 128) != 0 ? r5.pauseRemaining : formatPauseTime, (r38 & 256) != 0 ? r5.isRunning : false, (r38 & 512) != 0 ? r5.isPaused : false, (r38 & 1024) != 0 ? r5.isFinished : false, (r38 & 2048) != 0 ? r5.startPoint : null, (r38 & 4096) != 0 ? r5.myLocation : null, (r38 & 8192) != 0 ? r5.inArea : false, (r38 & 16384) != 0 ? r5.goalProgressPercent : 0, (r38 & 32768) != 0 ? r5.goalAvgPaceStr : null, (r38 & 65536) != 0 ? r5.goalFastestPaceStr : null, (r38 & 131072) != 0 ? r5.goalRemainingStr : null, (r38 & 262144) != 0 ? ((RunUiState) value2).consumptionKcal : 0);
                                } while (!mutableStateFlow2.compareAndSet(value2, copy2));
                                if (pauseTimeUpdate.getShowDialog()) {
                                    CreditRunViewModel.this.sendEvent(new RunEvent.ShowPauseTimeDialog("暂停时间已达到，系统将自动结束跑步"));
                                }
                            }
                        } else if (serviceEvent instanceof ServiceEvent.MyLocationUpdate) {
                            ServiceEvent.MyLocationUpdate myLocationUpdate = (ServiceEvent.MyLocationUpdate) serviceEvent;
                            SWLatLng latLng = myLocationUpdate.getLatLng();
                            if (latLng.getBLat() > 1.0d && latLng.getBLon() > 1.0d) {
                                mutableStateFlow = CreditRunViewModel.this._uiState;
                                do {
                                    value = mutableStateFlow.getValue();
                                    copy = r5.copy((r38 & 1) != 0 ? r5.distance : null, (r38 & 2) != 0 ? r5.time : null, (r38 & 4) != 0 ? r5.pace : null, (r38 & 8) != 0 ? r5.avgStep : 0L, (r38 & 16) != 0 ? r5.paceState : 0, (r38 & 32) != 0 ? r5.stepState : 0, (r38 & 64) != 0 ? r5.gpsLevel : 0, (r38 & 128) != 0 ? r5.pauseRemaining : null, (r38 & 256) != 0 ? r5.isRunning : false, (r38 & 512) != 0 ? r5.isPaused : false, (r38 & 1024) != 0 ? r5.isFinished : false, (r38 & 2048) != 0 ? r5.startPoint : null, (r38 & 4096) != 0 ? r5.myLocation : new LocationData(latLng.getBLat(), latLng.getBLon(), myLocationUpdate.getDirection()), (r38 & 8192) != 0 ? r5.inArea : false, (r38 & 16384) != 0 ? r5.goalProgressPercent : 0, (r38 & 32768) != 0 ? r5.goalAvgPaceStr : null, (r38 & 65536) != 0 ? r5.goalFastestPaceStr : null, (r38 & 131072) != 0 ? r5.goalRemainingStr : null, (r38 & 262144) != 0 ? ((RunUiState) value).consumptionKcal : 0);
                                } while (!mutableStateFlow.compareAndSet(value, copy));
                            }
                        } else if (serviceEvent instanceof ServiceEvent.ZoomTo) {
                            CreditRunViewModel.this.sendEvent(new RunEvent.ZoomTo(((ServiceEvent.ZoomTo) serviceEvent).getZoom()));
                        } else if (!(serviceEvent instanceof ServiceEvent.SatelliteChanged)) {
                            boolean z = serviceEvent instanceof ServiceEvent.SpaceTip;
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (serviceEvents.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((CreditRunViewModel$collectServiceFlows$8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
