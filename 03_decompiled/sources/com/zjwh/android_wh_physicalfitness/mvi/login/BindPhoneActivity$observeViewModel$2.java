package com.zjwh.android_wh_physicalfitness.mvi.login;

import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityBindPhoneBinding;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.login.BindPhoneActivity$observeViewModel$2", f = "BindPhoneActivity.kt", i = {}, l = {TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindPhoneActivity$observeViewModel$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BindPhoneActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindPhoneActivity$observeViewModel$2(BindPhoneActivity bindPhoneActivity, Continuation<? super BindPhoneActivity$observeViewModel$2> continuation) {
        super(2, continuation);
        this.this$0 = bindPhoneActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new BindPhoneActivity$observeViewModel$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        BindPhoneViewModel myViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            myViewModel = this.this$0.getMyViewModel();
            StateFlow<String> code = myViewModel.getCode();
            final BindPhoneActivity bindPhoneActivity = this.this$0;
            FlowCollector<? super String> flowCollector = new FlowCollector() { // from class: com.zjwh.android_wh_physicalfitness.mvi.login.BindPhoneActivity$observeViewModel$2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((String) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
                    ActivityBindPhoneBinding binding;
                    ActivityBindPhoneBinding binding2;
                    ActivityBindPhoneBinding binding3;
                    binding = BindPhoneActivity.this.getBinding();
                    if (!Intrinsics.areEqual(binding.etVerificationCode.getText(), str)) {
                        binding2 = BindPhoneActivity.this.getBinding();
                        binding2.etVerificationCode.setText(str);
                        binding3 = BindPhoneActivity.this.getBinding();
                        binding3.etVerificationCode.getEditText().setSelection(str.length());
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (code.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((BindPhoneActivity$observeViewModel$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
