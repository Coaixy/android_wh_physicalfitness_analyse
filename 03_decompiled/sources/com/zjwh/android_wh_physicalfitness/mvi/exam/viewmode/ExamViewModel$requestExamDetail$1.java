package com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode;

import com.zjwh.android_wh_physicalfitness.entity.exam.ExamBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamViewModel$requestExamDetail$1", f = "ExamViewModel.kt", i = {}, l = {71, 74}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamViewModel$requestExamDetail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function3<Integer, String, String, Unit> $onError;
    final /* synthetic */ Function1<ExamBean, Unit> $onSuccess;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ExamViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExamViewModel$requestExamDetail$1(ExamViewModel examViewModel, Function1<? super ExamBean, Unit> function1, Function3<? super Integer, ? super String, ? super String, Unit> function3, Continuation<? super ExamViewModel$requestExamDetail$1> continuation) {
        super(2, continuation);
        this.this$0 = examViewModel;
        this.$onSuccess = function1;
        this.$onError = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ExamViewModel$requestExamDetail$1 examViewModel$requestExamDetail$1 = new ExamViewModel$requestExamDetail$1(this.this$0, this.$onSuccess, this.$onError, continuation);
        examViewModel$requestExamDetail$1.L$0 = obj;
        return examViewModel$requestExamDetail$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object netExamDetail;
        ExamBean localExamDetail;
        Object netExamDetail2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
            } else if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (this.this$0.isRealExam()) {
                ExamViewModel examViewModel = this.this$0;
                localExamDetail = examViewModel.getLocalExamDetail(examViewModel.getExamId());
                if (localExamDetail != null) {
                    ExamViewModel examViewModel2 = this.this$0;
                    Function1<ExamBean, Unit> function1 = this.$onSuccess;
                    examViewModel2.applyLocalCache();
                    examViewModel2.questionNum = localExamDetail.getQuestions().size();
                    examViewModel2.levelMap = localExamDetail.getLevelMap();
                    examViewModel2.totalScore = localExamDetail.getTotalScore();
                    function1.invoke(localExamDetail);
                } else {
                    ExamViewModel examViewModel3 = this.this$0;
                    Function1<ExamBean, Unit> function12 = this.$onSuccess;
                    Function3<Integer, String, String, Unit> function3 = this.$onError;
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    netExamDetail2 = examViewModel3.getNetExamDetail(function12, function3, this);
                    if (netExamDetail2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                ExamViewModel examViewModel4 = this.this$0;
                Function1<ExamBean, Unit> function13 = this.$onSuccess;
                Function3<Integer, String, String, Unit> function32 = this.$onError;
                this.label = 2;
                netExamDetail = examViewModel4.getNetExamDetail(function13, function32, this);
                if (netExamDetail == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ExamViewModel$requestExamDetail$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
