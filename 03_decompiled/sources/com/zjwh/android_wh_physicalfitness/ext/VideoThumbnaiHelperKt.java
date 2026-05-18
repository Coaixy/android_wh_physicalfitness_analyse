package com.zjwh.android_wh_physicalfitness.ext;

import android.graphics.Bitmap;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.utils.FileUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u001a\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0086@¢\u0006\u0002\u0010\u0005\u001a \u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010\t\u001a$\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rH\u0086@¢\u0006\u0002\u0010\u000e\u001a\u000e\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"outputFilePath", "", "getVideoDuration", "", "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVideoFrame", "Landroid/graphics/Bitmap;", "timestamp", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVideoFrames", "Lcom/zjwh/android_wh_physicalfitness/entity/VideoFrameResult;", "timestamps", "", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseDuration", "durationStr", "sportsword_1_3_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class VideoThumbnaiHelperKt {

    @NotNull
    private static final String outputFilePath = FileUtil.INSTANCE.getAiVideoCachePath(MyApplication.INSTANCE.getMInstance()) + "ai_frame.jpg";

    @Nullable
    public static final Object getVideoDuration(@NotNull String str, @NotNull Continuation<? super Long> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new VideoThumbnaiHelperKt$getVideoDuration$2(str, null), continuation);
    }

    @Nullable
    public static final Object getVideoFrame(@NotNull String str, long j, @NotNull Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new VideoThumbnaiHelperKt$getVideoFrame$2(str, j, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007f -> B:10:0x0083). Please report as a decompilation issue!!! */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object getVideoFrames(@org.jetbrains.annotations.NotNull java.lang.String r9, @org.jetbrains.annotations.NotNull java.util.List<java.lang.Long> r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.zjwh.android_wh_physicalfitness.entity.VideoFrameResult> r11) {
        /*
            boolean r0 = r11 instanceof com.zjwh.android_wh_physicalfitness.ext.VideoThumbnaiHelperKt$getVideoFrames$1
            if (r0 == 0) goto L13
            r0 = r11
            com.zjwh.android_wh_physicalfitness.ext.VideoThumbnaiHelperKt$getVideoFrames$1 r0 = (com.zjwh.android_wh_physicalfitness.ext.VideoThumbnaiHelperKt$getVideoFrames$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.zjwh.android_wh_physicalfitness.ext.VideoThumbnaiHelperKt$getVideoFrames$1 r0 = new com.zjwh.android_wh_physicalfitness.ext.VideoThumbnaiHelperKt$getVideoFrames$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            long r9 = r0.J$1
            long r4 = r0.J$0
            java.lang.Object r2 = r0.L$2
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r6 = r0.L$1
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r7 = r0.L$0
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r11)
            goto L83
        L39:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L41:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            long r4 = io.microshow.rxffmpeg.AudioVideoUtils.getDuration(r9)
            r11 = 1000(0x3e8, float:1.401E-42)
            long r6 = (long) r11
            long r4 = r4 / r6
            java.util.LinkedHashMap r11 = new java.util.LinkedHashMap
            r11.<init>()
            java.util.Iterator r10 = r10.iterator()
            r2 = r10
            r6 = r11
        L5c:
            boolean r10 = r2.hasNext()
            if (r10 == 0) goto L9c
            java.lang.Object r10 = r2.next()
            java.lang.Number r10 = (java.lang.Number) r10
            long r10 = r10.longValue()
            r0.L$0 = r9
            r0.L$1 = r6
            r0.L$2 = r2
            r0.J$0 = r4
            r0.J$1 = r10
            r0.label = r3
            java.lang.Object r7 = getVideoFrame(r9, r10, r0)
            if (r7 != r1) goto L7f
            return r1
        L7f:
            r8 = r7
            r7 = r9
            r9 = r10
            r11 = r8
        L83:
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
            if (r11 == 0) goto L9a
            java.lang.Long r9 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r9)
            kotlin.Pair r9 = kotlin.TuplesKt.to(r9, r11)
            java.lang.Object r10 = r9.getFirst()
            java.lang.Object r9 = r9.getSecond()
            r6.put(r10, r9)
        L9a:
            r9 = r7
            goto L5c
        L9c:
            com.zjwh.android_wh_physicalfitness.entity.VideoFrameResult r9 = new com.zjwh.android_wh_physicalfitness.entity.VideoFrameResult
            r9.<init>(r4, r6)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.ext.VideoThumbnaiHelperKt.getVideoFrames(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final long parseDuration(@NotNull String durationStr) {
        Intrinsics.checkNotNullParameter(durationStr, "durationStr");
        List split$default = StringsKt.split$default((CharSequence) durationStr, new String[]{":"}, false, 0, 6, (Object) null);
        return (((Long.parseLong((String) split$default.get(0)) * 3600) + (Long.parseLong((String) split$default.get(1)) * 60) + Long.parseLong((String) StringsKt.split$default((CharSequence) split$default.get(2), new String[]{com.alibaba.idst.nui.FileUtil.FILE_EXTENSION_SEPARATOR}, false, 0, 6, (Object) null).get(0))) * 1000) + Long.parseLong((String) StringsKt.split$default((CharSequence) split$default.get(2), new String[]{com.alibaba.idst.nui.FileUtil.FILE_EXTENSION_SEPARATOR}, false, 0, 6, (Object) null).get(1));
    }
}
