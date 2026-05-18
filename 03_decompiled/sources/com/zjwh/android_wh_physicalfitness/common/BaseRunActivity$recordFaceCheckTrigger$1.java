package com.zjwh.android_wh_physicalfitness.common;

import androidx.exifinterface.media.ExifInterface;
import com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunFaceCheckDatabase;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IPresenter;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.common.BaseRunActivity$recordFaceCheckTrigger$1", f = "BaseRunActivity.kt", i = {}, l = {1127}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class BaseRunActivity$recordFaceCheckTrigger$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $alipayUuid;
    final /* synthetic */ boolean $baseDistance;
    final /* synthetic */ int $currentDistance;
    final /* synthetic */ int $failureReason;
    final /* synthetic */ String $imageUrl;
    final /* synthetic */ boolean $isAlipayFaceVerify;
    final /* synthetic */ int $nextBaseDistance;
    final /* synthetic */ boolean $serverCheckStatus;
    int label;
    final /* synthetic */ BaseRunActivity<T> this$0;

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IPresenter;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.common.BaseRunActivity$recordFaceCheckTrigger$1$1", f = "BaseRunActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.zjwh.android_wh_physicalfitness.common.BaseRunActivity$recordFaceCheckTrigger$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $nextBaseDistance;
        int label;
        final /* synthetic */ BaseRunActivity<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseRunActivity<T> baseRunActivity, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = baseRunActivity;
            this.$nextBaseDistance = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$nextBaseDistance, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Map map;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            map = ((BaseRunActivity) this.this$0).faceCheckTriggerStatusCache;
            map.put(Boxing.boxInt(this.$nextBaseDistance), Boxing.boxBoolean(true));
            AppExtendKt.log("人脸识别记录已保存，更新缓存状态: 基准距离" + this.$nextBaseDistance + "m = true");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRunActivity$recordFaceCheckTrigger$1(BaseRunActivity<T> baseRunActivity, String str, int i, boolean z, int i2, boolean z2, boolean z3, String str2, int i3, Continuation<? super BaseRunActivity$recordFaceCheckTrigger$1> continuation) {
        super(2, continuation);
        this.this$0 = baseRunActivity;
        this.$imageUrl = str;
        this.$currentDistance = i;
        this.$baseDistance = z;
        this.$failureReason = i2;
        this.$serverCheckStatus = z2;
        this.$isAlipayFaceVerify = z3;
        this.$alipayUuid = str2;
        this.$nextBaseDistance = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new BaseRunActivity$recordFaceCheckTrigger$1(this.this$0, this.$imageUrl, this.$currentDistance, this.$baseDistance, this.$failureReason, this.$serverCheckStatus, this.$isAlipayFaceVerify, this.$alipayUuid, this.$nextBaseDistance, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RunFaceCheckDao runFaceCheckDao = RunFaceCheckDatabase.INSTANCE.getDatabase(this.this$0).runFaceCheckDao();
            long timestamp = SportRecordManager.getInstance().getTimestamp();
            String str = this.$imageUrl;
            long currentTimeMillis = System.currentTimeMillis();
            int i2 = this.$currentDistance;
            float f = i2;
            String str2 = "跑步中验证" + i2;
            boolean z = this.$baseDistance;
            int uId = UserManager.getInstance().getUId();
            int i3 = this.$failureReason;
            boolean z2 = this.$serverCheckStatus;
            int i4 = this.$isAlipayFaceVerify ? 2 : 1;
            String str3 = this.$alipayUuid;
            if (str3 == null) {
                str3 = "";
            }
            runFaceCheckDao.addRecord(new RunFaceCheckEntity(0, timestamp, str, currentTimeMillis, f, str2, z, uId, 2, i3, z2, i4, str3, 1, null));
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$nextBaseDistance, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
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
        return ((BaseRunActivity$recordFaceCheckTrigger$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
