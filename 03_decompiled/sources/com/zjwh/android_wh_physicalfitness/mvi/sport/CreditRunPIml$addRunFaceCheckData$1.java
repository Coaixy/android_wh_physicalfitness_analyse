package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunFaceCheckDatabase;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/mvi/run/CreditRunContract$IView;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml$addRunFaceCheckData$1", f = "CreditRunPIml.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CreditRunPIml$addRunFaceCheckData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $alipayUuid;
    final /* synthetic */ boolean $checkStatus;
    final /* synthetic */ int $failureReason;
    final /* synthetic */ String $imageUrl;
    final /* synthetic */ boolean $isAlipayFaceVerify;
    final /* synthetic */ boolean $serverCheckStatus;
    int label;
    final /* synthetic */ CreditRunPIml<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreditRunPIml$addRunFaceCheckData$1(CreditRunPIml<T> creditRunPIml, String str, boolean z, int i, boolean z2, boolean z3, String str2, Continuation<? super CreditRunPIml$addRunFaceCheckData$1> continuation) {
        super(2, continuation);
        this.this$0 = creditRunPIml;
        this.$imageUrl = str;
        this.$checkStatus = z;
        this.$failureReason = i;
        this.$serverCheckStatus = z2;
        this.$isAlipayFaceVerify = z3;
        this.$alipayUuid = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CreditRunPIml$addRunFaceCheckData$1(this.this$0, this.$imageUrl, this.$checkStatus, this.$failureReason, this.$serverCheckStatus, this.$isAlipayFaceVerify, this.$alipayUuid, continuation);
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
        Context context = this.this$0.getMContext().get();
        Intrinsics.checkNotNull(context);
        RunFaceCheckDao runFaceCheckDao = companion.getDatabase(context).runFaceCheckDao();
        long timestamp = SportRecordManager.getInstance().getTimestamp();
        String str = this.$imageUrl;
        long currentTimeMillis = System.currentTimeMillis();
        float f = (float) this.this$0.mTotalDis;
        boolean z = this.$checkStatus;
        int uId = UserManager.getInstance().getUId();
        int i = this.$failureReason;
        boolean z2 = this.$serverCheckStatus;
        int i2 = this.$isAlipayFaceVerify ? 2 : 1;
        String str2 = this.$alipayUuid;
        if (str2 == null) {
            str2 = "";
        }
        runFaceCheckDao.addRecord(new RunFaceCheckEntity(0, timestamp, str, currentTimeMillis, f, "终点信息", z, uId, 3, i, z2, i2, str2, 1, null));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((CreditRunPIml$addRunFaceCheckData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
