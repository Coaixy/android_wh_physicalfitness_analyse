package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.content.Context;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.tencent.connect.share.QzonePublish;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.AiActivityExoVideoPlayBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\"B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u001aH\u0014J\b\u0010\u001c\u001a\u00020\u001aH\u0014J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J!\u0010 \u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010!R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\nR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006#"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/ExoVideoPlayActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/AiActivityExoVideoPlayBinding;", "Lcom/google/android/exoplayer2/ui/StyledPlayerView$ControllerVisibilityListener;", "()V", "beginPosition", "", "getBeginPosition", "()J", "setBeginPosition", "(J)V", "endPosition", "getEndPosition", "setEndPosition", "mPlayer", "Lcom/google/android/exoplayer2/ExoPlayer;", QzonePublish.PUBLISH_TO_QZONE_VIDEO_DURATION, "getVideoDuration", "setVideoDuration", "videoUrl", "", "getVideoUrl", "()Ljava/lang/String;", "setVideoUrl", "(Ljava/lang/String;)V", a.c, "", "initView", "onDestroy", "onVisibilityChanged", RemoteMessageConst.Notification.VISIBILITY, "", "playVideoPart", "(JLjava/lang/Long;)V", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExoVideoPlayActivity extends BaseActivity<AiActivityExoVideoPlayBinding> implements StyledPlayerView.ControllerVisibilityListener {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String intentBeginPositionKey = "intentBeginPositionKey";

    @NotNull
    private static final String intentEndPositionKey = "intentEndPositionKey";

    @NotNull
    private static final String intentVideoDurationKey = "intentVideoDurationKey";

    @NotNull
    private static final String intentVideoUrlKey = "intentVideoUrlKey";
    private long beginPosition;
    private long endPosition;

    @Nullable
    private ExoPlayer mPlayer;
    private long videoDuration;

    @NotNull
    private String videoUrl = "";

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eJ.\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/ExoVideoPlayActivity$Companion;", "", "()V", ExoVideoPlayActivity.intentBeginPositionKey, "", ExoVideoPlayActivity.intentEndPositionKey, ExoVideoPlayActivity.intentVideoDurationKey, ExoVideoPlayActivity.intentVideoUrlKey, "start", "", "context", "Landroid/content/Context;", "videoUrl", QzonePublish.PUBLISH_TO_QZONE_VIDEO_DURATION, "", "beginPosition", "endPosition", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nExoVideoPlayActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExoVideoPlayActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/ExoVideoPlayActivity$Companion\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,137:1\n325#2,4:138\n329#2,11:143\n340#2,2:155\n325#2,4:157\n329#2,11:162\n340#2,2:174\n13309#3:142\n13310#3:154\n13309#3:161\n13310#3:173\n*S KotlinDebug\n*F\n+ 1 ExoVideoPlayActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/ExoVideoPlayActivity$Companion\n*L\n118#1:138,4\n118#1:143,11\n118#1:155,2\n130#1:157,4\n130#1:162,11\n130#1:174,2\n118#1:142\n118#1:154\n130#1:161\n130#1:173\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Context context, @NotNull String videoUrl, long videoDuration);

        public final native void start(@NotNull Context context, @NotNull String videoUrl, long videoDuration, long beginPosition, long endPosition);

        private Companion() {
        }
    }

    private final native void playVideoPart(long beginPosition, Long endPosition);

    public static /* synthetic */ void playVideoPart$default(ExoVideoPlayActivity exoVideoPlayActivity, long j, Long l, int i, Object obj) {
        if ((i & 2) != 0) {
            l = null;
        }
        exoVideoPlayActivity.playVideoPart(j, l);
    }

    public final long getBeginPosition() {
        return this.beginPosition;
    }

    public final long getEndPosition() {
        return this.endPosition;
    }

    public final long getVideoDuration() {
        return this.videoDuration;
    }

    @NotNull
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // com.google.android.exoplayer2.ui.StyledPlayerView.ControllerVisibilityListener
    public native void onVisibilityChanged(int visibility);

    public final void setBeginPosition(long j) {
        this.beginPosition = j;
    }

    public final void setEndPosition(long j) {
        this.endPosition = j;
    }

    public final void setVideoDuration(long j) {
        this.videoDuration = j;
    }

    public final native void setVideoUrl(@NotNull String str);
}
