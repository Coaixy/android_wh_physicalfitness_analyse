package com.zjwh.android_wh_physicalfitness.utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ActorScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ActorScope;", "com/zjwh/android_wh_physicalfitness/utils/LayoutKt$setShakelessClickListener$Click"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.LayoutKt$setShakelessClickListener$clickActor$1", f = "Layout.kt", i = {0}, l = {1578}, m = "invokeSuspend", n = {"preClick"}, s = {"L$0"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LayoutKt$setShakelessClickListener$clickActor$1 extends SuspendLambda implements Function2<ActorScope<LayoutKt$setShakelessClickListener$Click>, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $threshold;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutKt$setShakelessClickListener$clickActor$1(long j, Continuation<? super LayoutKt$setShakelessClickListener$clickActor$1> continuation) {
        super(2, continuation);
        this.$threshold = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        LayoutKt$setShakelessClickListener$clickActor$1 layoutKt$setShakelessClickListener$clickActor$1 = new LayoutKt$setShakelessClickListener$clickActor$1(this.$threshold, continuation);
        layoutKt$setShakelessClickListener$clickActor$1.L$0 = obj;
        return layoutKt$setShakelessClickListener$clickActor$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0053  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0048 -> B:5:0x004b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r1 = r12.L$1
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r3 = r12.L$0
            com.zjwh.android_wh_physicalfitness.utils.LayoutKt$setShakelessClickListener$Click r3 = (com.zjwh.android_wh_physicalfitness.utils.LayoutKt$setShakelessClickListener$Click) r3
            kotlin.ResultKt.throwOnFailure(r13)
            goto L4b
        L17:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1f:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.L$0
            kotlinx.coroutines.channels.ActorScope r13 = (kotlinx.coroutines.channels.ActorScope) r13
            com.zjwh.android_wh_physicalfitness.utils.LayoutKt$setShakelessClickListener$Click r1 = new com.zjwh.android_wh_physicalfitness.utils.LayoutKt$setShakelessClickListener$Click
            long r4 = r12.$threshold
            r10 = 14
            r11 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r3 = r1
            r3.<init>(r4, r6, r7, r9, r10, r11)
            kotlinx.coroutines.channels.Channel r13 = r13.getChannel()
            kotlinx.coroutines.channels.ChannelIterator r13 = r13.iterator()
            r1 = r13
        L3e:
            r12.L$0 = r3
            r12.L$1 = r1
            r12.label = r2
            java.lang.Object r13 = r1.hasNext(r12)
            if (r13 != r0) goto L4b
            return r0
        L4b:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L6e
            java.lang.Object r13 = r1.next()
            com.zjwh.android_wh_physicalfitness.utils.LayoutKt$setShakelessClickListener$Click r13 = (com.zjwh.android_wh_physicalfitness.utils.LayoutKt$setShakelessClickListener$Click) r13
            boolean r3 = r13.isShake(r3)
            if (r3 != 0) goto L6c
            kotlin.jvm.functions.Function1 r3 = r13.getOnClick()
            if (r3 == 0) goto L6c
            android.view.View r4 = r13.getView()
            r3.invoke(r4)
        L6c:
            r3 = r13
            goto L3e
        L6e:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.LayoutKt$setShakelessClickListener$clickActor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ActorScope<LayoutKt$setShakelessClickListener$Click> actorScope, @Nullable Continuation<? super Unit> continuation) {
        return ((LayoutKt$setShakelessClickListener$clickActor$1) create(actorScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
