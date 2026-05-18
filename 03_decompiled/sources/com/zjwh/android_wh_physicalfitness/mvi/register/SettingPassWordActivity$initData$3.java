package com.zjwh.android_wh_physicalfitness.mvi.register;

import com.zjwh.android_wh_physicalfitness.databinding.ActivitySettingPassWordBinding;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.register.SettingPassWordActivity$initData$3", f = "SettingPassWordActivity.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SettingPassWordActivity$initData$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SettingPassWordActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingPassWordActivity$initData$3(SettingPassWordActivity settingPassWordActivity, Continuation<? super SettingPassWordActivity$initData$3> continuation) {
        super(2, continuation);
        this.this$0 = settingPassWordActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SettingPassWordActivity$initData$3(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        RegisterViewModel myViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            myViewModel = this.this$0.getMyViewModel();
            StateFlow<Triple<Integer, String, String>> netErrorMessage = myViewModel.getNetErrorMessage();
            final SettingPassWordActivity settingPassWordActivity = this.this$0;
            FlowCollector<? super Triple<Integer, String, String>> flowCollector = new FlowCollector() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.SettingPassWordActivity$initData$3.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Triple<Integer, String, String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable Triple<Integer, String, String> triple, @NotNull Continuation<? super Unit> continuation) {
                    ActivitySettingPassWordBinding binding;
                    if (triple != null) {
                        SettingPassWordActivity settingPassWordActivity2 = SettingPassWordActivity.this;
                        int intValue = triple.component1().intValue();
                        String component2 = triple.component2();
                        String component3 = triple.component3();
                        if (intValue == 18001) {
                            if (component2 == null) {
                                component2 = "绑定设备";
                            }
                            settingPassWordActivity2.showDeviceBindingDialog(component2, component3);
                        } else if (component2 != null) {
                            binding = settingPassWordActivity2.getBinding();
                            binding.etPassword.showError(component2);
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (netErrorMessage.collect(flowCollector, this) == coroutine_suspended) {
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
        return ((SettingPassWordActivity$initData$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
