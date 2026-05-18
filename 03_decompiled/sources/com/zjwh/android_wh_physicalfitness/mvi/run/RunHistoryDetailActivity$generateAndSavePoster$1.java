package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.graphics.Bitmap;
import com.zjwh.android_wh_physicalfitness.utils.BitmapUtil;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.poster.PosterGenerator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$generateAndSavePoster$1", f = "RunHistoryDetailActivity.kt", i = {}, l = {829}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$generateAndSavePoster$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RunHistoryDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryDetailActivity$generateAndSavePoster$1(RunHistoryDetailActivity runHistoryDetailActivity, Continuation<? super RunHistoryDetailActivity$generateAndSavePoster$1> continuation) {
        super(2, continuation);
        this.this$0 = runHistoryDetailActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunHistoryDetailActivity$generateAndSavePoster$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        PosterGenerator.PosterData buildPosterDataWithMapAndChart;
        PosterGenerator mPosterGenerator;
        int i;
        boolean z;
        boolean z2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            buildPosterDataWithMapAndChart = this.this$0.buildPosterDataWithMapAndChart();
            if (buildPosterDataWithMapAndChart == null) {
                return Unit.INSTANCE;
            }
            mPosterGenerator = this.this$0.getMPosterGenerator();
            i = this.this$0.mCurrentTemplateType;
            z = this.this$0.isShowCity;
            z2 = this.this$0.isShowCode;
            final RunHistoryDetailActivity runHistoryDetailActivity = this.this$0;
            Function1<Bitmap, Unit> function1 = new Function1<Bitmap, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$generateAndSavePoster$1.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                    invoke2(bitmap);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable Bitmap bitmap) {
                    RunHistoryDetailActivity.this.dismissLoadingDialog();
                    if (bitmap == null) {
                        ToastUtil.INSTANCE.show("生成海报失败");
                    } else if (BitmapUtil.saveImageToGallery(RunHistoryDetailActivity.this, bitmap)) {
                        ToastUtil.INSTANCE.show("海报已保存到相册");
                    } else {
                        ToastUtil.INSTANCE.show("保存失败");
                    }
                }
            };
            this.label = 1;
            if (mPosterGenerator.generatePoster(i, buildPosterDataWithMapAndChart, z, z2, function1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunHistoryDetailActivity$generateAndSavePoster$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
