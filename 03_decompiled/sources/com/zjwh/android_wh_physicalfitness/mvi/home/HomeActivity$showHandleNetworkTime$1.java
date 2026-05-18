package com.zjwh.android_wh_physicalfitness.mvi.home;

import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.mvi.run.ExerciseLogActivity;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$showHandleNetworkTime$1", f = "HomeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeActivity$showHandleNetworkTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $errorCount;
    int label;
    final /* synthetic */ HomeActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$showHandleNetworkTime$1(HomeActivity homeActivity, int i, Continuation<? super HomeActivity$showHandleNetworkTime$1> continuation) {
        super(2, continuation);
        this.this$0 = homeActivity;
        this.$errorCount = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new HomeActivity$showHandleNetworkTime$1(this.this$0, this.$errorCount, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MessageDialog.Builder builder = (MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(this.this$0).setTitle("提示").setMessage("您有" + this.$errorCount + " 条跑步记录上传失败").setConfirm("去查看").setCancel("关闭").setCancelable(false)).setCanceledOnTouchOutside(false);
        final HomeActivity homeActivity = this.this$0;
        builder.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$showHandleNetworkTime$1.1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onCancel(@Nullable BaseDialog dialog) {
                Intrinsics.checkNotNull(dialog);
                dialog.dismiss();
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                ExerciseLogActivity.INSTANCE.start(HomeActivity.this);
            }
        }).show();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((HomeActivity$showHandleNetworkTime$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
