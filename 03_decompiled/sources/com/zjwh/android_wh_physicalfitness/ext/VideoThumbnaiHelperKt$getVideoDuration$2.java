package com.zjwh.android_wh_physicalfitness.ext;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.ext.VideoThumbnaiHelperKt$getVideoDuration$2", f = "VideoThumbnaiHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class VideoThumbnaiHelperKt$getVideoDuration$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    final /* synthetic */ String $url;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoThumbnaiHelperKt$getVideoDuration$2(String str, Continuation<? super VideoThumbnaiHelperKt$getVideoDuration$2> continuation) {
        super(2, continuation);
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VideoThumbnaiHelperKt$getVideoDuration$2(this.$url, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0057, code lost:
    
        r10 = kotlin.text.StringsKt.indexOf$default((java.lang.CharSequence) r0, "Duration:", 0, false, 6, (java.lang.Object) null) + 10;
        r0 = r0.substring(r10, kotlin.text.StringsKt.indexOf$default((java.lang.CharSequence) r0, ",", r10, false, 4, (java.lang.Object) null));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "substring(...)");
        r2 = com.zjwh.android_wh_physicalfitness.ext.VideoThumbnaiHelperKt.parseDuration(r0);
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            if (r0 != 0) goto L9d
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.String r12 = r11.$url
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "-i "
            r0.append(r1)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "ffmpeg "
            r1.append(r2)
            r1.append(r12)
            java.lang.String r12 = r1.toString()
            java.lang.Process r12 = r0.exec(r12)
            java.io.InputStream r0 = r12.getErrorStream()
            java.io.BufferedReader r1 = new java.io.BufferedReader
            java.io.InputStreamReader r2 = new java.io.InputStreamReader
            r2.<init>(r0)
            r1.<init>(r2)
            r2 = 0
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Throwable -> L7d java.io.IOException -> L7f
        L4a:
            if (r0 == 0) goto L86
            java.lang.String r4 = "Duration:"
            r5 = 2
            r6 = 0
            r7 = 0
            boolean r4 = kotlin.text.StringsKt.contains$default(r0, r4, r7, r5, r6)     // Catch: java.lang.Throwable -> L7d java.io.IOException -> L7f
            if (r4 == 0) goto L81
            java.lang.String r5 = "Duration:"
            r8 = 6
            r9 = 0
            r6 = 0
            r7 = 0
            r4 = r0
            int r4 = kotlin.text.StringsKt.indexOf$default(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L7d java.io.IOException -> L7f
            int r10 = r4 + 10
            java.lang.String r5 = ","
            r8 = 4
            r9 = 0
            r7 = 0
            r4 = r0
            r6 = r10
            int r4 = kotlin.text.StringsKt.indexOf$default(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L7d java.io.IOException -> L7f
            java.lang.String r0 = r0.substring(r10, r4)     // Catch: java.lang.Throwable -> L7d java.io.IOException -> L7f
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)     // Catch: java.lang.Throwable -> L7d java.io.IOException -> L7f
            long r2 = com.zjwh.android_wh_physicalfitness.ext.VideoThumbnaiHelperKt.parseDuration(r0)     // Catch: java.lang.Throwable -> L7d java.io.IOException -> L7f
            goto L86
        L7d:
            r0 = move-exception
            goto L96
        L7f:
            r0 = move-exception
            goto L8d
        L81:
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Throwable -> L7d java.io.IOException -> L7f
            goto L4a
        L86:
            r1.close()
            r12.destroy()
            goto L91
        L8d:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L7d
            goto L86
        L91:
            java.lang.Long r12 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r2)
            return r12
        L96:
            r1.close()
            r12.destroy()
            throw r0
        L9d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.ext.VideoThumbnaiHelperKt$getVideoDuration$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Long> continuation) {
        return ((VideoThumbnaiHelperKt$getVideoDuration$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
