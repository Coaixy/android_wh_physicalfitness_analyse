package com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode;

import com.zjwh.android_wh_physicalfitness.entity.exam.ExamBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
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
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamViewModel$getNetExamDetail$2", f = "ExamViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamViewModel$getNetExamDetail$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
    final /* synthetic */ Function3<Integer, String, String, Unit> $onError;
    final /* synthetic */ Function1<ExamBean, Unit> $onSuccess;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ExamViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExamViewModel$getNetExamDetail$2(ExamViewModel examViewModel, Function1<? super ExamBean, Unit> function1, Function3<? super Integer, ? super String, ? super String, Unit> function3, Continuation<? super ExamViewModel$getNetExamDetail$2> continuation) {
        super(2, continuation);
        this.this$0 = examViewModel;
        this.$onSuccess = function1;
        this.$onError = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ExamViewModel$getNetExamDetail$2 examViewModel$getNetExamDetail$2 = new ExamViewModel$getNetExamDetail$2(this.this$0, this.$onSuccess, this.$onError, continuation);
        examViewModel$getNetExamDetail$2.L$0 = obj;
        return examViewModel$getNetExamDetail$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        int examId = this.this$0.getExamId();
        int examType = this.this$0.getExamType();
        final ExamViewModel examViewModel = this.this$0;
        final Function1<ExamBean, Unit> function1 = this.$onSuccess;
        final Function3<Integer, String, String, Unit> function3 = this.$onError;
        return FlowKt.launchIn(commonApiManager.getExamInfoPaper(examId, examType, new HttpCallback<ExamBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamViewModel$getNetExamDetail$2.1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Function3<Integer, String, String, Unit> function32 = function3;
                if (function32 != null) {
                    function32.invoke(Integer.valueOf(code), message, data);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable ExamBean result) {
                if (result != null) {
                    ExamViewModel examViewModel2 = ExamViewModel.this;
                    Function1<ExamBean, Unit> function12 = function1;
                    examViewModel2.questionNum = result.getQuestions().size();
                    examViewModel2.levelMap = result.getLevelMap();
                    examViewModel2.totalScore = result.getTotalScore();
                    if (examViewModel2.isRealExam()) {
                        examViewModel2.saveExamDetail(examViewModel2.getExamId(), result);
                    }
                    function12.invoke(result);
                }
            }
        }), coroutineScope);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Job> continuation) {
        return ((ExamViewModel$getNetExamDetail$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
