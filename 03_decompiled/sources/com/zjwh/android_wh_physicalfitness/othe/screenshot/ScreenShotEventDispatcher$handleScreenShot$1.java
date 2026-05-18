package com.zjwh.android_wh_physicalfitness.othe.screenshot;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotEventDispatcher$handleScreenShot$1", f = "ScreenShotEventDispatcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ScreenShotEventDispatcher$handleScreenShot$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $filePath;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenShotEventDispatcher$handleScreenShot$1(String str, Continuation<? super ScreenShotEventDispatcher$handleScreenShot$1> continuation) {
        super(2, continuation);
        this.$filePath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ScreenShotEventDispatcher$handleScreenShot$1(this.$filePath, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        r7 = com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotEventDispatcher.screenShotConfigListener;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            if (r0 != 0) goto L3b
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotEventDispatcher.access$getDebounceLock$p()
            monitor-enter(r7)
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L38
            long r2 = com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotEventDispatcher.access$getLastDispatchedTime$p()     // Catch: java.lang.Throwable -> L38
            long r2 = r0 - r2
            r4 = 2500(0x9c4, double:1.235E-320)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L21
            r0 = 0
            goto L27
        L21:
            com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotEventDispatcher r2 = com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotEventDispatcher.INSTANCE     // Catch: java.lang.Throwable -> L38
            com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotEventDispatcher.access$setLastDispatchedTime$p(r0)     // Catch: java.lang.Throwable -> L38
            r0 = 1
        L27:
            monitor-exit(r7)
            if (r0 == 0) goto L35
            com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotListener r7 = com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotEventDispatcher.access$getScreenShotConfigListener$p()
            if (r7 == 0) goto L35
            java.lang.String r0 = r6.$filePath
            r7.onShot(r0)
        L35:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L38:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        L3b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotEventDispatcher$handleScreenShot$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ScreenShotEventDispatcher$handleScreenShot$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
