package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.app.Activity;
import com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotEventDispatcher;
import com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotListener;
import com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotMonitor;
import java.lang.ref.WeakReference;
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
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$initData$1", f = "RunHistoryDetailActivity.kt", i = {}, l = {289}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$initData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RunHistoryDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryDetailActivity$initData$1(RunHistoryDetailActivity runHistoryDetailActivity, Continuation<? super RunHistoryDetailActivity$initData$1> continuation) {
        super(2, continuation);
        this.this$0 = runHistoryDetailActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunHistoryDetailActivity$initData$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ScreenShotMonitor instance = ScreenShotMonitor.INSTANCE.instance();
            WeakReference<Activity> weakReference = new WeakReference<>(this.this$0);
            this.label = 1;
            if (instance.startListen(weakReference, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ScreenShotEventDispatcher screenShotEventDispatcher = ScreenShotEventDispatcher.INSTANCE;
        final RunHistoryDetailActivity runHistoryDetailActivity = this.this$0;
        screenShotEventDispatcher.setScreenShotConfig(new ScreenShotListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$initData$1.1
            @Override // com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotListener
            public void onShot(@Nullable String imagePath) {
                RunHistoryDetailActivity.this.showNewShareDialog();
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunHistoryDetailActivity$initData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
