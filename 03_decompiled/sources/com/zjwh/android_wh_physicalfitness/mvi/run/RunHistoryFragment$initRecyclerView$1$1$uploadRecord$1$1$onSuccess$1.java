package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunFaceCheckDatabase;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$1$onSuccess$1", f = "RunHistoryFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$1$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $alipayUuid;
    final /* synthetic */ boolean $checkStatus;
    final /* synthetic */ int $failureReason;
    final /* synthetic */ long $flag;
    final /* synthetic */ String $imageUrl;
    final /* synthetic */ boolean $isAlipayFaceVerify;
    final /* synthetic */ boolean $serverCheckStatus;
    final /* synthetic */ Triple<UploadFormatEntity, Pair<Boolean, Boolean>, Integer> $uploadFormatEntity;
    int label;
    final /* synthetic */ RunHistoryFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$1$onSuccess$1(RunHistoryFragment runHistoryFragment, long j, String str, Triple<? extends UploadFormatEntity, Pair<Boolean, Boolean>, Integer> triple, boolean z, int i, boolean z2, boolean z3, String str2, Continuation<? super RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = runHistoryFragment;
        this.$flag = j;
        this.$imageUrl = str;
        this.$uploadFormatEntity = triple;
        this.$checkStatus = z;
        this.$failureReason = i;
        this.$serverCheckStatus = z2;
        this.$isAlipayFaceVerify = z3;
        this.$alipayUuid = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$1$onSuccess$1(this.this$0, this.$flag, this.$imageUrl, this.$uploadFormatEntity, this.$checkStatus, this.$failureReason, this.$serverCheckStatus, this.$isAlipayFaceVerify, this.$alipayUuid, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        RunFaceCheckDatabase.Companion companion = RunFaceCheckDatabase.INSTANCE;
        Context requireContext = this.this$0.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        RunFaceCheckDao runFaceCheckDao = companion.getDatabase(requireContext).runFaceCheckDao();
        long j = this.$flag;
        String str = this.$imageUrl;
        long currentTimeMillis = System.currentTimeMillis();
        float totalDis = this.$uploadFormatEntity.getFirst() != null ? r2.getTotalDis() : 0.0f;
        boolean z = this.$checkStatus;
        int uId = UserManager.getInstance().getUId();
        int i = this.$failureReason;
        boolean z2 = this.$serverCheckStatus;
        int i2 = this.$isAlipayFaceVerify ? 2 : 1;
        String str2 = this.$alipayUuid;
        if (str2 == null) {
            str2 = "";
        }
        runFaceCheckDao.addRecord(new RunFaceCheckEntity(0, j, str, currentTimeMillis, totalDis, "终点信息", z, uId, 3, i, z2, i2, str2, 1, null));
        AppExtendKt.log("查看数据是否存在 添加的flag " + this.$flag);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$1$onSuccess$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
