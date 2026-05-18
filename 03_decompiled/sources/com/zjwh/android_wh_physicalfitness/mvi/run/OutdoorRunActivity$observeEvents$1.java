package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.RunEvent;
import com.zjwh.android_wh_physicalfitness.othe.VibratorManage;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.music.VoiceManager;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.OutdoorRunActivity$observeEvents$1", f = "OutdoorRunActivity.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_REQ_FINSIH_TIME}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class OutdoorRunActivity$observeEvents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ OutdoorRunActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.OutdoorRunActivity$observeEvents$1$1", f = "OutdoorRunActivity.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.OutdoorRunActivity$observeEvents$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ OutdoorRunActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OutdoorRunActivity outdoorRunActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = outdoorRunActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            OutdoorRunViewModel viewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                viewModel = this.this$0.getViewModel();
                Flow<RunEvent> events = viewModel.getEvents();
                final OutdoorRunActivity outdoorRunActivity = this.this$0;
                FlowCollector<? super RunEvent> flowCollector = new FlowCollector() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.OutdoorRunActivity.observeEvents.1.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((RunEvent) obj2, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Nullable
                    public final Object emit(@NotNull RunEvent runEvent, @NotNull Continuation<? super Unit> continuation) {
                        VoiceManager voiceManager;
                        VibratorManage vibratorManage;
                        if (runEvent instanceof RunEvent.ShowFinishConfirm) {
                            OutdoorRunActivity.this.showFinishConfirmDialog((RunEvent.ShowFinishConfirm) runEvent);
                        } else if (runEvent instanceof RunEvent.ShowUploadDialog) {
                            OutdoorRunActivity.this.showUploadDialog(((RunEvent.ShowUploadDialog) runEvent).getStyle());
                        } else if (runEvent instanceof RunEvent.ShowUploadFailed) {
                            RunEvent.ShowUploadFailed showUploadFailed = (RunEvent.ShowUploadFailed) runEvent;
                            OutdoorRunActivity.this.showUploadFailed(showUploadFailed.getTitle(), showUploadFailed.getMessage());
                        } else if (runEvent instanceof RunEvent.DismissUploadDialog) {
                            OutdoorRunActivity.this.dismissUploadDialog();
                        } else if (runEvent instanceof RunEvent.ShowPauseTimeDialog) {
                            MessageDialog.Builder confirm = ((MessageDialog.Builder) new MessageDialog.Builder(OutdoorRunActivity.this).setTitle("暂停时长提醒").setMessage(((RunEvent.ShowPauseTimeDialog) runEvent).getMsg()).setCancelable(false)).setConfirm("确定");
                            final OutdoorRunActivity outdoorRunActivity2 = OutdoorRunActivity.this;
                            confirm.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.OutdoorRunActivity.observeEvents.1.1.1.1
                                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                                public void onCancel(@Nullable BaseDialog baseDialog) {
                                    MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                                }

                                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                                public void onConfirm(@Nullable BaseDialog dialog) {
                                    RunHistoryActivity.INSTANCE.start(OutdoorRunActivity.this);
                                    OutdoorRunActivity.this.finish();
                                }
                            }).show();
                        } else {
                            if (runEvent instanceof RunEvent.ShowFreezeTip) {
                                ((MessageDialog.Builder) new MessageDialog.Builder(OutdoorRunActivity.this).setTitle("后台冻结提示").setMessage(((RunEvent.ShowFreezeTip) runEvent).getMsg()).setCancelable(true)).setConfirm(OutdoorRunActivity.this.getString(R.string.sure)).show();
                            } else if (runEvent instanceof RunEvent.ShowNetworkTimeError) {
                                MessageDialog.Builder confirm2 = ((MessageDialog.Builder) new MessageDialog.Builder(OutdoorRunActivity.this).setTitle("提示").setMessage(((RunEvent.ShowNetworkTimeError) runEvent).getMsg()).setCancelable(false)).setConfirm("好的");
                                final OutdoorRunActivity outdoorRunActivity3 = OutdoorRunActivity.this;
                                confirm2.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.OutdoorRunActivity.observeEvents.1.1.1.2
                                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                                    public void onCancel(@Nullable BaseDialog baseDialog) {
                                        MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                                    }

                                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                                    public void onConfirm(@Nullable BaseDialog dialog) {
                                        RunHistoryActivity.INSTANCE.start(OutdoorRunActivity.this);
                                        OutdoorRunActivity.this.finish();
                                    }
                                }).show();
                            } else if (runEvent instanceof RunEvent.ShowWarning) {
                                MessageDialog.Builder confirm3 = ((MessageDialog.Builder) new MessageDialog.Builder(OutdoorRunActivity.this).setTitle("提示").setMessage(((RunEvent.ShowWarning) runEvent).getMsg()).setCancelable(false)).setConfirm("确定");
                                final OutdoorRunActivity outdoorRunActivity4 = OutdoorRunActivity.this;
                                confirm3.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.OutdoorRunActivity.observeEvents.1.1.1.3
                                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                                    public void onCancel(@Nullable BaseDialog baseDialog) {
                                        MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                                    }

                                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                                    public void onConfirm(@Nullable BaseDialog dialog) {
                                        OutdoorRunActivity.this.finish();
                                    }
                                }).show();
                            } else if (runEvent instanceof RunEvent.ShowCountdown) {
                                OutdoorRunActivity.this.showCountdown();
                            } else {
                                if (runEvent instanceof RunEvent.CheckGPS ? true : runEvent instanceof RunEvent.ShowGpsDialog) {
                                    OutdoorRunActivity.this.checkGPS();
                                } else if (runEvent instanceof RunEvent.NavigateToDetail) {
                                    RunEvent.NavigateToDetail navigateToDetail = (RunEvent.NavigateToDetail) runEvent;
                                    GetDrawChanceBean bean = navigateToDetail.getBean();
                                    if (bean == null) {
                                        RunHistoryDetailActivity.INSTANCE.start((Activity) OutdoorRunActivity.this, navigateToDetail.getSportType(), navigateToDetail.getUuid(), false, true);
                                    } else if (bean.getRrid() <= 0) {
                                        RunHistoryDetailActivity.INSTANCE.start(OutdoorRunActivity.this, navigateToDetail.getRecordId(), bean, false, -1, false);
                                    } else {
                                        RunHistoryDetailActivity.INSTANCE.start(OutdoorRunActivity.this, -1, bean, true, navigateToDetail.getSportType(), bean.getUuid(), bean.getRrid(), true);
                                    }
                                } else if (runEvent instanceof RunEvent.NavigateToHistory) {
                                    RunHistoryActivity.INSTANCE.start(OutdoorRunActivity.this);
                                } else if (runEvent instanceof RunEvent.FinishActivity) {
                                    OutdoorRunActivity.this.finish();
                                } else if (runEvent instanceof RunEvent.Vibrate) {
                                    vibratorManage = OutdoorRunActivity.this.vibratorManage;
                                    if (vibratorManage != null) {
                                        vibratorManage.vibratorPhone(((RunEvent.Vibrate) runEvent).getRepeat());
                                    }
                                } else if (runEvent instanceof RunEvent.PlaySound) {
                                    Utils.playSound(OutdoorRunActivity.this, ((RunEvent.PlaySound) runEvent).getSoundId());
                                } else if (runEvent instanceof RunEvent.Voice) {
                                    voiceManager = OutdoorRunActivity.this.getVoiceManager();
                                    voiceManager.dispatch(((RunEvent.Voice) runEvent).getAction());
                                } else {
                                    if (!(runEvent instanceof RunEvent.PassFivePoint ? true : runEvent instanceof RunEvent.ChangeInArea)) {
                                        boolean z = runEvent instanceof RunEvent.ZoomTo;
                                    }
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
    public OutdoorRunActivity$observeEvents$1(OutdoorRunActivity outdoorRunActivity, Continuation<? super OutdoorRunActivity$observeEvents$1> continuation) {
        super(2, continuation);
        this.this$0 = outdoorRunActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new OutdoorRunActivity$observeEvents$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OutdoorRunActivity outdoorRunActivity = this.this$0;
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(outdoorRunActivity, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(outdoorRunActivity, state, anonymousClass1, this) == coroutine_suspended) {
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
        return ((OutdoorRunActivity$observeEvents$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
