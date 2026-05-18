package com.zjwh.android_wh_physicalfitness.othe.screenshot;

import android.app.Activity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotMonitor$stopListen$2", f = "ScreenShotMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ScreenShotMonitor$stopListen$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WeakReference<Activity> $weakActivity;
    int label;
    final /* synthetic */ ScreenShotMonitor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenShotMonitor$stopListen$2(WeakReference<Activity> weakReference, ScreenShotMonitor screenShotMonitor, Continuation<? super ScreenShotMonitor$stopListen$2> continuation) {
        super(2, continuation);
        this.$weakActivity = weakReference;
        this.this$0 = screenShotMonitor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ScreenShotMonitor$stopListen$2(this.$weakActivity, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Activity activity = this.$weakActivity.get();
        if (activity == null) {
            return null;
        }
        ScreenShotMonitor screenShotMonitor = this.this$0;
        screenShotMonitor.setActivity(null);
        z = screenShotMonitor.isHasScreenShotListen;
        z2 = screenShotMonitor.isHasScreenShotCaptureCallback;
        AppExtendKt.log("Activity[" + activity + "]: Try to stop screen shot listener: isHasScreenShotListen: " + z + " isHasScreenShotCaptureCallback: " + z2);
        z3 = screenShotMonitor.isHasScreenShotListen;
        if (z3) {
            screenShotMonitor.unregisterObserver(activity);
        }
        z4 = screenShotMonitor.isHasScreenShotCaptureCallback;
        if (z4) {
            screenShotMonitor.unregisterCallback(activity);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ScreenShotMonitor$stopListen$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
