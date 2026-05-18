package com.zjwh.android_wh_physicalfitness.common;

import androidx.exifinterface.media.ExifInterface;
import com.zjwh.android_wh_physicalfitness.entity.RunFaceCheckConfigDTO;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IPresenter;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.common.BaseRunActivity$calculateRunningFaceCheck$1", f = "BaseRunActivity.kt", i = {}, l = {819}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class BaseRunActivity$calculateRunningFaceCheck$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $checkLength;
    final /* synthetic */ int $checkPointMax;
    final /* synthetic */ int $checkPointMin;
    final /* synthetic */ int $currentDistanceInMeters;
    final /* synthetic */ int $nextBaseDistance;
    final /* synthetic */ RunFaceCheckConfigDTO $runFaceCheckConfigDTO;
    int label;
    final /* synthetic */ BaseRunActivity<T> this$0;

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IPresenter;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.common.BaseRunActivity$calculateRunningFaceCheck$1$1", f = "BaseRunActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.zjwh.android_wh_physicalfitness.common.BaseRunActivity$calculateRunningFaceCheck$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $currentDistanceInMeters;
        final /* synthetic */ int $nextBaseDistance;
        final /* synthetic */ RunFaceCheckConfigDTO $runFaceCheckConfigDTO;
        int label;
        final /* synthetic */ BaseRunActivity<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseRunActivity<T> baseRunActivity, int i, int i2, RunFaceCheckConfigDTO runFaceCheckConfigDTO, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = baseRunActivity;
            this.$currentDistanceInMeters = i;
            this.$nextBaseDistance = i2;
            this.$runFaceCheckConfigDTO = runFaceCheckConfigDTO;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$currentDistanceInMeters, this.$nextBaseDistance, this.$runFaceCheckConfigDTO, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.vibratorPhone(1);
            this.this$0.getVoiceManager().onRunPauseFace();
            RunMapFragment mRunFragment = this.this$0.getMRunFragment();
            if (mRunFragment != null) {
                mRunFragment.runPause(true);
            }
            this.this$0.getPresenter().setFaceCheckPause(true);
            if (!this.this$0.isPause()) {
                this.this$0.getPresenter().changePause();
            }
            BaseRunActivity<T> baseRunActivity = this.this$0;
            int i = this.$currentDistanceInMeters;
            int i2 = this.$nextBaseDistance;
            Integer checkRunValidTime = this.$runFaceCheckConfigDTO.getCheckRunValidTime();
            baseRunActivity.triggerRunningFaceCheck(i, i2, checkRunValidTime != null ? checkRunValidTime.intValue() : 0);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRunActivity$calculateRunningFaceCheck$1(BaseRunActivity<T> baseRunActivity, int i, int i2, int i3, int i4, int i5, RunFaceCheckConfigDTO runFaceCheckConfigDTO, Continuation<? super BaseRunActivity$calculateRunningFaceCheck$1> continuation) {
        super(2, continuation);
        this.this$0 = baseRunActivity;
        this.$nextBaseDistance = i;
        this.$checkLength = i2;
        this.$checkPointMin = i3;
        this.$checkPointMax = i4;
        this.$currentDistanceInMeters = i5;
        this.$runFaceCheckConfigDTO = runFaceCheckConfigDTO;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new BaseRunActivity$calculateRunningFaceCheck$1(this.this$0, this.$nextBaseDistance, this.$checkLength, this.$checkPointMin, this.$checkPointMax, this.$currentDistanceInMeters, this.$runFaceCheckConfigDTO, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean z;
        boolean hasTriggeredFaceCheckAtDistance;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            z = ((BaseRunActivity) this.this$0).isFaceCheckInProgress;
            if (z) {
                AppExtendKt.log("人脸识别正在进行中，跳过触发检查");
                return Unit.INSTANCE;
            }
            hasTriggeredFaceCheckAtDistance = this.this$0.hasTriggeredFaceCheckAtDistance(this.$nextBaseDistance, this.$checkLength, this.$checkPointMin, this.$checkPointMax);
            if (hasTriggeredFaceCheckAtDistance) {
                return Unit.INSTANCE;
            }
            int rint = (int) Math.rint((this.$checkLength * this.$checkPointMin) / 100.0d);
            int rint2 = (int) Math.rint((this.$checkLength * this.$checkPointMax) / 100.0d);
            int i2 = this.$nextBaseDistance - this.$checkLength;
            int i3 = rint + i2;
            int i4 = i2 + rint2;
            int random = RangesKt.random(new IntRange(i3, i4), Random.INSTANCE);
            AppExtendKt.log("实时生成随机触发点: 基准距离=" + this.$nextBaseDistance + "m, 触发点=" + random + "m, 范围=" + i3 + "-" + i4 + "m");
            int i5 = this.$currentDistanceInMeters;
            int i6 = i5 % this.$checkLength;
            if (i5 >= random) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$currentDistanceInMeters, this.$nextBaseDistance, this.$runFaceCheckConfigDTO, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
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
        return ((BaseRunActivity$calculateRunningFaceCheck$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
