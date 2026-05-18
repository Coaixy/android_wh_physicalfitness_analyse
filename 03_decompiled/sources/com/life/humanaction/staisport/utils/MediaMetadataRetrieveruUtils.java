package com.life.humanaction.staisport.utils;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/life/humanaction/staisport/utils/MediaMetadataRetrieveruUtils;", "", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "stringUrl", "", "getStringUrl", "()Ljava/lang/String;", "setStringUrl", "(Ljava/lang/String;)V", "start", "", "bitmap", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class MediaMetadataRetrieveruUtils {

    @NotNull
    public static final MediaMetadataRetrieveruUtils INSTANCE = new MediaMetadataRetrieveruUtils();

    @NotNull
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));

    @NotNull
    private static String stringUrl = "https://gxapp-vedio.iydsj.com/xiaotiyun/app/sports-clock-video/2023-02-13/CB952D6F-3250-4E50-BE8F-E7B2C4F18C32.mp4";

    private MediaMetadataRetrieveruUtils() {
    }

    @NotNull
    public final String getStringUrl() {
        return stringUrl;
    }

    public final void setStringUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        stringUrl = str;
    }

    public final void start(@NotNull Function1<? super Bitmap, Unit> bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(stringUrl);
        String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
        StringBuilder sb = new StringBuilder();
        sb.append("fileLength : ");
        Intrinsics.checkNotNull(extractMetadata);
        sb.append(Long.parseLong(extractMetadata));
        String extractMetadata2 = mediaMetadataRetriever.extractMetadata(32);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ff : ");
        sb2.append(extractMetadata2);
        int parseInt = Integer.parseInt(extractMetadata);
        Intrinsics.checkNotNull(extractMetadata2);
        double ceil = Math.ceil(parseInt / Integer.parseInt(extractMetadata2));
        StringBuilder sb3 = new StringBuilder();
        sb3.append("frameTime : ");
        sb3.append(ceil);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new MediaMetadataRetrieveruUtils$start$1(mediaMetadataRetriever, extractMetadata2, bitmap, null), 3, null);
    }
}
