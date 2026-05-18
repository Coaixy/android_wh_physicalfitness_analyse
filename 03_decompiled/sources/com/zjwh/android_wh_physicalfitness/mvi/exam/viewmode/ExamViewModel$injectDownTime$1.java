package com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode;

import android.os.CountDownTimer;
import androidx.lifecycle.MutableLiveData;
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
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamViewModel$injectDownTime$1", f = "ExamViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamViewModel$injectDownTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $time;
    int label;
    final /* synthetic */ ExamViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamViewModel$injectDownTime$1(long j, ExamViewModel examViewModel, Continuation<? super ExamViewModel$injectDownTime$1> continuation) {
        super(2, continuation);
        this.$time = j;
        this.this$0 = examViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ExamViewModel$injectDownTime$1(this.$time, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        final long j = this.$time * 1000;
        final ExamViewModel examViewModel = this.this$0;
        new CountDownTimer(j) { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamViewModel$injectDownTime$1$timer$1
            @Override // android.os.CountDownTimer
            public void onFinish() {
                ExamViewModel.this.uploadExamAnswer();
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                String timeDataFormat;
                MutableLiveData<String> timeDown = ExamViewModel.this.getTimeDown();
                timeDataFormat = ExamViewModel.this.timeDataFormat(millisUntilFinished / 1000);
                timeDown.setValue("倒计时：" + timeDataFormat);
            }
        }.start();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ExamViewModel$injectDownTime$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
