package com.zjwh.android_wh_physicalfitness.ext;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import io.microshow.rxffmpeg.AudioVideoUtils;
import io.microshow.rxffmpeg.RxFFmpegCommandList;
import io.microshow.rxffmpeg.RxFFmpegInvoke;
import java.io.IOException;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.ext.VideoThumbnaiHelperKt$getVideoFrame$2", f = "VideoThumbnaiHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class VideoThumbnaiHelperKt$getVideoFrame$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ long $timestamp;
    final /* synthetic */ String $url;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoThumbnaiHelperKt$getVideoFrame$2(String str, long j, Continuation<? super VideoThumbnaiHelperKt$getVideoFrame$2> continuation) {
        super(2, continuation);
        this.$url = str;
        this.$timestamp = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VideoThumbnaiHelperKt$getVideoFrame$2(this.$url, this.$timestamp, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String str;
        String str2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        long j = 1000;
        long duration = AudioVideoUtils.getDuration(this.$url) / j;
        AppExtendKt.log("视频时长" + duration);
        if (duration <= 0) {
            return null;
        }
        long j2 = this.$timestamp;
        if (j2 < 0) {
            duration = 0;
        } else if (j2 <= duration) {
            duration = j2;
        }
        RxFFmpegInvoke.IFFmpegListener iFFmpegListener = new RxFFmpegInvoke.IFFmpegListener() { // from class: com.zjwh.android_wh_physicalfitness.ext.VideoThumbnaiHelperKt$getVideoFrame$2$listener$1
            @Override // io.microshow.rxffmpeg.RxFFmpegInvoke.IFFmpegListener
            public void onCancel() {
            }

            @Override // io.microshow.rxffmpeg.RxFFmpegInvoke.IFFmpegListener
            public void onError(@Nullable String message) {
            }

            @Override // io.microshow.rxffmpeg.RxFFmpegInvoke.IFFmpegListener
            public void onFinish() {
            }

            @Override // io.microshow.rxffmpeg.RxFFmpegInvoke.IFFmpegListener
            public void onProgress(int progress, long progressTime) {
            }
        };
        RxFFmpegCommandList rxFFmpegCommandList = new RxFFmpegCommandList();
        RxFFmpegCommandList append = rxFFmpegCommandList.append("-i").append(this.$url).append("-ss").append(String.valueOf(duration / j)).append("-vframes").append("1");
        str = VideoThumbnaiHelperKt.outputFilePath;
        append.append(str);
        AppExtendKt.log(String.valueOf(duration));
        try {
            RxFFmpegInvoke.getInstance().runCommand(rxFFmpegCommandList.build(), iFFmpegListener);
            str2 = VideoThumbnaiHelperKt.outputFilePath;
            return BitmapFactory.decodeFile(str2);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Bitmap> continuation) {
        return ((VideoThumbnaiHelperKt$getVideoFrame$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
