package com.zjwh.android_wh_physicalfitness.mvi.run;

import com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunFaceCheckDatabase;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$initData$2$1$onError$2", f = "RunHistoryDetailActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$initData$2$1$onError$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $alipayUuid;
    final /* synthetic */ int $failureReason;
    final /* synthetic */ boolean $isAlipayFaceVerify;
    final /* synthetic */ boolean $serverCheckStatus;
    int label;
    final /* synthetic */ RunHistoryDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryDetailActivity$initData$2$1$onError$2(RunHistoryDetailActivity runHistoryDetailActivity, int i, boolean z, boolean z2, String str, Continuation<? super RunHistoryDetailActivity$initData$2$1$onError$2> continuation) {
        super(2, continuation);
        this.this$0 = runHistoryDetailActivity;
        this.$failureReason = i;
        this.$serverCheckStatus = z;
        this.$isAlipayFaceVerify = z2;
        this.$alipayUuid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunHistoryDetailActivity$initData$2$1$onError$2(this.this$0, this.$failureReason, this.$serverCheckStatus, this.$isAlipayFaceVerify, this.$alipayUuid, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        RunFaceCheckDao runFaceCheckDao = RunFaceCheckDatabase.INSTANCE.getDatabase(this.this$0).runFaceCheckDao();
        long flag = this.this$0.getPresenter().getRunHistoryDetailBean().getFlag();
        long currentTimeMillis = System.currentTimeMillis();
        float totalDis = this.this$0.getPresenter().getRunHistoryDetailBean().getTotalDis();
        int uId = UserManager.getInstance().getUId();
        int i = this.$failureReason;
        boolean z = this.$serverCheckStatus;
        boolean z2 = this.$isAlipayFaceVerify;
        runFaceCheckDao.addRecord(new RunFaceCheckEntity(0, flag, "", currentTimeMillis, totalDis, "终点信息", false, uId, 3, i, z, z2 ? 2 : 1, (!z2 || (str = this.$alipayUuid) == null) ? "" : str, 1, null));
        AppExtendKt.log("查看数据是否存在 error 添加的flag " + this.this$0.getPresenter().getRunHistoryDetailBean().getFlag());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunHistoryDetailActivity$initData$2$1$onError$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
