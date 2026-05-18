package com.zjwh.android_wh_physicalfitness.utils;

import android.widget.TextView;
import com.igexin.push.g.q;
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
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.ViewExtKt$typeWrite$1", f = "ViewExt.kt", i = {0}, l = {173}, m = "invokeSuspend", n = {q.f}, s = {"I$2"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ViewExtKt$typeWrite$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $intervalMs;
    final /* synthetic */ String $text;
    final /* synthetic */ TextView $this_typeWrite;
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewExtKt$typeWrite$1(String str, long j, TextView textView, Continuation<? super ViewExtKt$typeWrite$1> continuation) {
        super(2, continuation);
        this.$text = str;
        this.$intervalMs = j;
        this.$this_typeWrite = textView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ViewExtKt$typeWrite$1(this.$text, this.$intervalMs, this.$this_typeWrite, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0053 -> B:5:0x0054). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L27
            if (r1 != r2) goto L1f
            int r1 = r9.I$2
            int r3 = r9.I$1
            long r4 = r9.J$0
            int r6 = r9.I$0
            java.lang.Object r7 = r9.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r9.L$0
            android.widget.TextView r8 = (android.widget.TextView) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L54
        L1f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L27:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.String r10 = r9.$text
            int r10 = r10.length()
            long r3 = r9.$intervalMs
            android.widget.TextView r1 = r9.$this_typeWrite
            java.lang.String r5 = r9.$text
            r6 = 0
            r8 = r1
            r7 = r5
            r1 = r6
            r6 = r10
            r4 = r3
        L3c:
            if (r1 >= r6) goto L5f
            r9.L$0 = r8
            r9.L$1 = r7
            r9.I$0 = r6
            r9.J$0 = r4
            r9.I$1 = r1
            r9.I$2 = r1
            r9.label = r2
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r4, r9)
            if (r10 != r0) goto L53
            return r0
        L53:
            r3 = r1
        L54:
            int r1 = r1 + r2
            java.lang.String r10 = kotlin.text.StringsKt.take(r7, r1)
            r8.setText(r10)
            int r1 = r3 + 1
            goto L3c
        L5f:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.ViewExtKt$typeWrite$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ViewExtKt$typeWrite$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
