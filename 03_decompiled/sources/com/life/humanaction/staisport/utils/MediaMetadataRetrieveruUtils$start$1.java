package com.life.humanaction.staisport.utils;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.life.humanaction.staisport.utils.MediaMetadataRetrieveruUtils$start$1", f = "MediaMetadataRetrieveruUtils.kt", i = {0, 0}, l = {49}, m = "invokeSuspend", n = {CommonConstant.ReqAccessTokenParam.STATE_LABEL, a.Q0}, s = {"I$0", "I$1"})
@SourceDebugExtension({"SMAP\nMediaMetadataRetrieveruUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaMetadataRetrieveruUtils.kt\ncom/life/humanaction/staisport/utils/MediaMetadataRetrieveruUtils$start$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class MediaMetadataRetrieveruUtils$start$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Bitmap, Unit> $bitmap;
    final /* synthetic */ String $ff;
    final /* synthetic */ MediaMetadataRetriever $retriever;
    int I$0;
    int I$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MediaMetadataRetrieveruUtils$start$1(MediaMetadataRetriever mediaMetadataRetriever, String str, Function1<? super Bitmap, Unit> function1, Continuation<? super MediaMetadataRetrieveruUtils$start$1> continuation) {
        super(2, continuation);
        this.$retriever = mediaMetadataRetriever;
        this.$ff = str;
        this.$bitmap = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MediaMetadataRetrieveruUtils$start$1(this.$retriever, this.$ff, this.$bitmap, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        r10 = r9.$retriever.getFrameAtIndex(r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x004f -> B:5:0x0052). Please report as a decompilation issue!!! */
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
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 != r3) goto L14
            int r1 = r9.I$1
            int r4 = r9.I$0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L52
        L14:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1c:
            kotlin.ResultKt.throwOnFailure(r10)
            r1 = r2
            r4 = r3
        L21:
            if (r4 == 0) goto L60
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r5 = "fileLength : "
            r10.append(r5)
            r10.append(r1)
            int r10 = android.os.Build.VERSION.SDK_INT
            r5 = 28
            if (r10 < r5) goto L43
            android.media.MediaMetadataRetriever r10 = r9.$retriever
            android.graphics.Bitmap r10 = defpackage.j90.OooO00o(r10, r1)
            if (r10 == 0) goto L43
            kotlin.jvm.functions.Function1<android.graphics.Bitmap, kotlin.Unit> r5 = r9.$bitmap
            r5.invoke(r10)
        L43:
            r9.I$0 = r4
            r9.I$1 = r1
            r9.label = r3
            r5 = 1
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r5, r9)
            if (r10 != r0) goto L52
            return r0
        L52:
            int r1 = r1 + r3
            long r5 = (long) r1
            java.lang.String r10 = r9.$ff
            long r7 = java.lang.Long.parseLong(r10)
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 < 0) goto L21
            r4 = r2
            goto L21
        L60:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.life.humanaction.staisport.utils.MediaMetadataRetrieveruUtils$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((MediaMetadataRetrieveruUtils$start$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
