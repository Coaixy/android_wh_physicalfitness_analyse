package com.zjwh.android_wh_physicalfitness.mvi.home;

import androidx.lifecycle.LifecycleOwnerKt;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryActivity;
import com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "unverifiedRecords", "", "Lcom/zjwh/android_wh_physicalfitness/entity/database/SportRecord;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeActivity$initData$6 extends Lambda implements Function1<List<? extends SportRecord>, Unit> {
    final /* synthetic */ HomeActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$initData$6$1", f = "HomeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$initData$6$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<SportRecord> $unverifiedRecords;
        int label;
        final /* synthetic */ HomeActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(HomeActivity homeActivity, List<? extends SportRecord> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = homeActivity;
            this.$unverifiedRecords = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$unverifiedRecords, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MessageDialog.Builder builder = (MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(this.this$0).setTitle("提示").setMessage("检测到有未上传的跑步记录，是否进行人脸验证并上传").setConfirm("确定").setCancel("取消").setCancelable(false)).setCanceledOnTouchOutside(false);
            final HomeActivity homeActivity = this.this$0;
            final List<SportRecord> list = this.$unverifiedRecords;
            builder.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity.initData.6.1.1
                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onCancel(@Nullable BaseDialog dialog) {
                    RunHistoryActivity.INSTANCE.start(HomeActivity.this);
                    Intrinsics.checkNotNull(dialog);
                    dialog.dismiss();
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onConfirm(@Nullable BaseDialog dialog) {
                    FaceContractActivity.Companion companion = FaceContractActivity.INSTANCE;
                    HomeActivity homeActivity2 = HomeActivity.this;
                    final List<SportRecord> list2 = list;
                    companion.start(homeActivity2, 3, 0, false, true, new FaceContractActivity.OnFaceContractListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$initData$6$1$1$onConfirm$1
                        @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                        public void onContinue(@NotNull String str, boolean z, boolean z2, int i, boolean z3, boolean z4, @Nullable String str2) {
                            FaceContractActivity.OnFaceContractListener.DefaultImpls.onContinue(this, str, z, z2, i, z3, z4, str2);
                        }

                        @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                        public void onError(boolean isContinue, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                            for (SportRecord sportRecord : list2) {
                                Utils.getDb().saveOrUpdate(sportRecord);
                                RunSportUploadManger.addFaceCheckDataAndUpload$default(RunSportUploadManger.INSTANCE, sportRecord, new RunFaceCheckEntity(0, sportRecord.getTimestamp(), "", System.currentTimeMillis(), 0.0f, "终点信息", false, UserManager.getInstance().getUId(), 3, failureReason, serverCheckStatus, isAlipayFaceVerify ? 2 : 1, alipayUuid == null ? "" : alipayUuid, 1, null), null, 4, null);
                            }
                        }

                        @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                        public void onNetworkError(int i, boolean z, boolean z2, @Nullable String str) {
                            FaceContractActivity.OnFaceContractListener.DefaultImpls.onNetworkError(this, i, z, z2, str);
                        }

                        @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                        public void onSuccess(@NotNull String imageUrl, boolean checkStatus, boolean isFinish, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                            for (SportRecord sportRecord : list2) {
                                Utils.getDb().saveOrUpdate(sportRecord);
                                RunSportUploadManger.addFaceCheckDataAndUpload$default(RunSportUploadManger.INSTANCE, sportRecord, new RunFaceCheckEntity(0, sportRecord.getTimestamp(), imageUrl, System.currentTimeMillis(), 0.0f, "终点信息", checkStatus, UserManager.getInstance().getUId(), 3, failureReason, serverCheckStatus, isAlipayFaceVerify ? 2 : 1, alipayUuid == null ? "" : alipayUuid, 1, null), null, 4, null);
                            }
                        }
                    });
                }
            }).show();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$initData$6(HomeActivity homeActivity) {
        super(1);
        this.this$0 = homeActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends SportRecord> list) {
        invoke2(list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull List<? extends SportRecord> unverifiedRecords) {
        Intrinsics.checkNotNullParameter(unverifiedRecords, "unverifiedRecords");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), Dispatchers.getMain(), null, new AnonymousClass1(this.this$0, unverifiedRecords, null), 2, null);
    }
}
