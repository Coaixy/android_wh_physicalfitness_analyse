package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.app.Activity;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.databinding.BaseRunFragmentBinding;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.RunEvent;
import com.zjwh.android_wh_physicalfitness.othe.VibratorManage;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.music.VoiceManager;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import com.zjwh.sw.map.interfaces.IRunMapControl;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunActivity$observeEvents$1", f = "CreditRunActivity.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_AV_NO_SYNC_THRESHOLD}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CreditRunActivity$observeEvents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CreditRunActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunActivity$observeEvents$1$1", f = "CreditRunActivity.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_ALWAYS_DO_AV_SYNC}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunActivity$observeEvents$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ CreditRunActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CreditRunActivity creditRunActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = creditRunActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CreditRunViewModel viewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                viewModel = this.this$0.getViewModel();
                Flow<RunEvent> events = viewModel.getEvents();
                final CreditRunActivity creditRunActivity = this.this$0;
                FlowCollector<? super RunEvent> flowCollector = new FlowCollector() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunActivity.observeEvents.1.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((RunEvent) obj2, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Nullable
                    public final Object emit(@NotNull RunEvent runEvent, @NotNull Continuation<? super Unit> continuation) {
                        VoiceManager voiceManager;
                        IRunMapControl iRunMapControl;
                        BaseRunFragmentBinding binding;
                        VibratorManage vibratorManage;
                        if (runEvent instanceof RunEvent.ShowFinishConfirm) {
                            CreditRunActivity.this.showFinishConfirmDialog((RunEvent.ShowFinishConfirm) runEvent);
                        } else if (runEvent instanceof RunEvent.ShowUploadDialog) {
                            CreditRunActivity.this.showUploadDialog(((RunEvent.ShowUploadDialog) runEvent).getStyle());
                        } else if (runEvent instanceof RunEvent.ShowUploadFailed) {
                            RunEvent.ShowUploadFailed showUploadFailed = (RunEvent.ShowUploadFailed) runEvent;
                            CreditRunActivity.this.showUploadFailed(showUploadFailed.getTitle(), showUploadFailed.getMessage());
                        } else if (runEvent instanceof RunEvent.DismissUploadDialog) {
                            CreditRunActivity.this.dismissUploadDialog();
                        } else {
                            if (runEvent instanceof RunEvent.ShowPauseTimeDialog) {
                                MessageDialog.Builder confirm = ((MessageDialog.Builder) new MessageDialog.Builder(CreditRunActivity.this).setTitle("暂停时长提醒").setMessage(((RunEvent.ShowPauseTimeDialog) runEvent).getMsg()).setCancelable(false)).setConfirm("确定");
                                final CreditRunActivity creditRunActivity2 = CreditRunActivity.this;
                                confirm.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunActivity.observeEvents.1.1.1.1
                                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                                    public void onCancel(@Nullable BaseDialog baseDialog) {
                                        MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                                    }

                                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                                    public void onConfirm(@Nullable BaseDialog dialog) {
                                        RunHistoryActivity.INSTANCE.start(CreditRunActivity.this);
                                        CreditRunActivity.this.finish();
                                    }
                                }).show();
                            } else if (runEvent instanceof RunEvent.ShowFreezeTip) {
                                ((MessageDialog.Builder) new MessageDialog.Builder(CreditRunActivity.this).setTitle("后台冻结提示").setMessage(((RunEvent.ShowFreezeTip) runEvent).getMsg()).setCancelable(true)).setConfirm(CreditRunActivity.this.getString(R.string.sure)).show();
                            } else if (runEvent instanceof RunEvent.ShowNetworkTimeError) {
                                MessageDialog.Builder confirm2 = ((MessageDialog.Builder) new MessageDialog.Builder(CreditRunActivity.this).setTitle("提示").setMessage(((RunEvent.ShowNetworkTimeError) runEvent).getMsg()).setCancelable(false)).setConfirm("好的");
                                final CreditRunActivity creditRunActivity3 = CreditRunActivity.this;
                                confirm2.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunActivity.observeEvents.1.1.1.2
                                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                                    public void onCancel(@Nullable BaseDialog baseDialog) {
                                        MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                                    }

                                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                                    public void onConfirm(@Nullable BaseDialog dialog) {
                                        RunHistoryActivity.INSTANCE.start(CreditRunActivity.this);
                                        CreditRunActivity.this.finish();
                                    }
                                }).show();
                            } else if (runEvent instanceof RunEvent.ShowWarning) {
                                MessageDialog.Builder confirm3 = ((MessageDialog.Builder) new MessageDialog.Builder(CreditRunActivity.this).setTitle("提示").setMessage(((RunEvent.ShowWarning) runEvent).getMsg()).setCancelable(false)).setConfirm("确定");
                                final CreditRunActivity creditRunActivity4 = CreditRunActivity.this;
                                confirm3.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunActivity.observeEvents.1.1.1.3
                                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                                    public void onCancel(@Nullable BaseDialog baseDialog) {
                                        MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                                    }

                                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                                    public void onConfirm(@Nullable BaseDialog dialog) {
                                        CreditRunActivity.this.finish();
                                    }
                                }).show();
                            } else if (runEvent instanceof RunEvent.ShowCountdown) {
                                CreditRunActivity.this.showCountdown();
                            } else {
                                if (runEvent instanceof RunEvent.CheckGPS ? true : runEvent instanceof RunEvent.ShowGpsDialog) {
                                    CreditRunActivity.this.checkGPS();
                                } else if (runEvent instanceof RunEvent.NavigateToDetail) {
                                    RunEvent.NavigateToDetail navigateToDetail = (RunEvent.NavigateToDetail) runEvent;
                                    GetDrawChanceBean bean = navigateToDetail.getBean();
                                    if (bean == null) {
                                        RunHistoryDetailActivity.INSTANCE.start((Activity) CreditRunActivity.this, navigateToDetail.getSportType(), navigateToDetail.getUuid(), false, true);
                                    } else if (bean.getRrid() <= 0) {
                                        RunHistoryDetailActivity.INSTANCE.start(CreditRunActivity.this, navigateToDetail.getRecordId(), bean, false, -1, false);
                                    } else {
                                        RunHistoryDetailActivity.INSTANCE.start(CreditRunActivity.this, -1, bean, true, navigateToDetail.getSportType(), bean.getUuid(), bean.getRrid(), true);
                                    }
                                } else if (runEvent instanceof RunEvent.NavigateToHistory) {
                                    RunHistoryActivity.INSTANCE.start(CreditRunActivity.this);
                                } else if (runEvent instanceof RunEvent.FinishActivity) {
                                    CreditRunActivity.this.finish();
                                } else if (runEvent instanceof RunEvent.Vibrate) {
                                    vibratorManage = CreditRunActivity.this.vibratorManage;
                                    if (vibratorManage != null) {
                                        vibratorManage.vibratorPhone(((RunEvent.Vibrate) runEvent).getRepeat());
                                    }
                                } else if (runEvent instanceof RunEvent.PlaySound) {
                                    Utils.playSound(CreditRunActivity.this, ((RunEvent.PlaySound) runEvent).getSoundId());
                                } else if (runEvent instanceof RunEvent.PassFivePoint) {
                                    CreditRunActivity.this.handlePassFivePoint((RunEvent.PassFivePoint) runEvent);
                                } else if (runEvent instanceof RunEvent.ChangeInArea) {
                                    binding = CreditRunActivity.this.getBinding();
                                    TextView layoutOutArea = binding.layoutOutArea;
                                    Intrinsics.checkNotNullExpressionValue(layoutOutArea, "layoutOutArea");
                                    layoutOutArea.setVisibility(((RunEvent.ChangeInArea) runEvent).getInArea() ^ true ? 0 : 8);
                                } else if (runEvent instanceof RunEvent.ZoomTo) {
                                    iRunMapControl = CreditRunActivity.this.mapControl;
                                    if (iRunMapControl != null) {
                                        iRunMapControl.zoomTo(((RunEvent.ZoomTo) runEvent).getZoom());
                                    }
                                } else if (runEvent instanceof RunEvent.Voice) {
                                    voiceManager = CreditRunActivity.this.getVoiceManager();
                                    voiceManager.dispatch(((RunEvent.Voice) runEvent).getAction());
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (events.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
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
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreditRunActivity$observeEvents$1(CreditRunActivity creditRunActivity, Continuation<? super CreditRunActivity$observeEvents$1> continuation) {
        super(2, continuation);
        this.this$0 = creditRunActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CreditRunActivity$observeEvents$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CreditRunActivity creditRunActivity = this.this$0;
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(creditRunActivity, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(creditRunActivity, state, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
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
        return ((CreditRunActivity$observeEvents$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
