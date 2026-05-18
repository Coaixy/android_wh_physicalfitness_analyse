package com.zjwh.android_wh_physicalfitness.mvi.home;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$getPromoPush$1$openAdDeferred$1", f = "HomeActivity.kt", i = {}, l = {749}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeActivity$getPromoPush$1$openAdDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    int label;

    public HomeActivity$getPromoPush$1$openAdDeferred$1(Continuation<? super HomeActivity$getPromoPush$1$openAdDeferred$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final native Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation);

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final native Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Integer> continuation);

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final native Object invokeSuspend(@NotNull Object obj);
}
