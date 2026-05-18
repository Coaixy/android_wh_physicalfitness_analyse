package com.zjwh.android_wh_physicalfitness.utils;

import android.net.Uri;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.utils.VideoPlayHelper;
import com.zjwh.android_wh_physicalfitness.utils.VideoPlayManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\bH\u0002J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\bJ\b\u0010\u0018\u001a\u00020\u0011H\u0007J\b\u0010\u0019\u001a\u00020\u0011H\u0007J\b\u0010\u000b\u001a\u00020\u0011H\u0007J\u0006\u0010\u001a\u001a\u00020\u0011J\u0006\u0010\u001b\u001a\u00020\u0011J\u0006\u0010\u001c\u001a\u00020\u0011R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/VideoPlayManager;", "Landroidx/lifecycle/LifecycleObserver;", "baseActivity", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "playerView", "Lcom/google/android/exoplayer2/ui/PlayerView;", "(Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;Lcom/google/android/exoplayer2/ui/PlayerView;)V", "currentUri", "Landroid/net/Uri;", "maxRetryCount", "", "onResume", "", "player", "Lcom/google/android/exoplayer2/SimpleExoPlayer;", "retryCount", "handlePlaybackError", "", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "initPlayer", ContentProviderManager.PROVIDER_URI, "initVideo", "onDestroy", "onPause", "release", "start", "stop", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VideoPlayManager implements LifecycleObserver {

    @NotNull
    private final BaseActivity<?> baseActivity;

    @Nullable
    private Uri currentUri;
    private final int maxRetryCount;
    private boolean onResume;

    @Nullable
    private SimpleExoPlayer player;

    @NotNull
    private final PlayerView playerView;
    private int retryCount;

    public VideoPlayManager(@NotNull BaseActivity<?> baseActivity, @NotNull PlayerView playerView) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        this.baseActivity = baseActivity;
        this.playerView = playerView;
        this.maxRetryCount = 3;
        baseActivity.getLifecycle().addObserver(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePlaybackError(Exception error) {
        Log.e("VideoPlayManager", "处理播放错误: " + error.getMessage());
        if (!(error.getCause() instanceof DataSourceException)) {
            Log.e("VideoPlayManager", "其他类型错误: " + error.getMessage());
            return;
        }
        int i = this.retryCount;
        if (i >= this.maxRetryCount || this.currentUri == null) {
            Log.e("VideoPlayManager", "重试次数已达上限或URI为空，停止重试");
            return;
        }
        int i2 = i + 1;
        this.retryCount = i2;
        StringBuilder sb = new StringBuilder();
        sb.append("尝试重试播放，第 ");
        sb.append(i2);
        sb.append(" 次");
        this.playerView.postDelayed(new Runnable() { // from class: f21
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlayManager.handlePlaybackError$lambda$0(VideoPlayManager.this);
            }
        }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handlePlaybackError$lambda$0(VideoPlayManager this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            SimpleExoPlayer simpleExoPlayer = this$0.player;
            if (simpleExoPlayer != null) {
                simpleExoPlayer.stop();
            }
            SimpleExoPlayer simpleExoPlayer2 = this$0.player;
            if (simpleExoPlayer2 != null) {
                simpleExoPlayer2.release();
            }
            this$0.player = null;
            Uri uri = this$0.currentUri;
            Intrinsics.checkNotNull(uri);
            this$0.initPlayer(uri);
        } catch (Exception e) {
            Log.e("VideoPlayManager", "重试播放失败", e);
        }
    }

    private final void initPlayer(Uri uri) {
        DataSource.Factory defaultDataSourceFactory;
        try {
            if (this.player == null) {
                SimpleExoPlayer build = new SimpleExoPlayer.Builder(this.baseActivity).build();
                this.player = build;
                this.playerView.setPlayer(build);
                SimpleExoPlayer simpleExoPlayer = this.player;
                if (simpleExoPlayer != null) {
                    simpleExoPlayer.addListener(new Player.Listener() { // from class: com.zjwh.android_wh_physicalfitness.utils.VideoPlayManager$initPlayer$1
                        @Override // com.google.android.exoplayer2.Player.Listener
                        public void onPlaybackStateChanged(int playbackState) {
                            if (playbackState != 3) {
                                return;
                            }
                            VideoPlayManager.this.retryCount = 0;
                        }

                        @Override // com.google.android.exoplayer2.Player.Listener
                        public void onPlayerError(@NotNull PlaybackException error) {
                            Intrinsics.checkNotNullParameter(error, "error");
                            Log.e("VideoPlayManager", "播放错误: " + error.getMessage(), error);
                            VideoPlayManager.this.handlePlaybackError(error);
                        }
                    });
                }
            }
            try {
                defaultDataSourceFactory = new CacheDataSourceFactory(this.baseActivity, 10485760L);
            } catch (Exception unused) {
                defaultDataSourceFactory = new DefaultDataSourceFactory(this.baseActivity);
            }
            ProgressiveMediaSource createMediaSource = new ProgressiveMediaSource.Factory(defaultDataSourceFactory).createMediaSource(MediaItem.fromUri(uri));
            Intrinsics.checkNotNullExpressionValue(createMediaSource, "createMediaSource(...)");
            SimpleExoPlayer simpleExoPlayer2 = this.player;
            if (simpleExoPlayer2 != null) {
                simpleExoPlayer2.setRepeatMode(1);
            }
            SimpleExoPlayer simpleExoPlayer3 = this.player;
            if (simpleExoPlayer3 != null) {
                simpleExoPlayer3.setMediaSource(createMediaSource);
            }
            SimpleExoPlayer simpleExoPlayer4 = this.player;
            if (simpleExoPlayer4 != null) {
                simpleExoPlayer4.prepare();
            }
        } catch (Exception e) {
            Log.e("VideoPlayManager", "初始化播放器失败", e);
            handlePlaybackError(e);
        }
    }

    public final void initVideo(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.currentUri = uri;
        this.retryCount = 0;
        VideoPlayHelper videoPlayHelper = VideoPlayHelper.INSTANCE;
        String uri2 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
        VideoPlayHelper.PlaybackDiagnosis diagnosePlaybackIssue = videoPlayHelper.diagnosePlaybackIssue(uri2);
        if (diagnosePlaybackIssue.hasIssues()) {
            String issuesSummary = diagnosePlaybackIssue.getIssuesSummary();
            StringBuilder sb = new StringBuilder();
            sb.append("视频诊断发现问题: ");
            sb.append(issuesSummary);
        }
        initPlayer(uri);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        try {
            SimpleExoPlayer simpleExoPlayer = this.player;
            if (simpleExoPlayer != null) {
                simpleExoPlayer.stop();
            }
            SimpleExoPlayer simpleExoPlayer2 = this.player;
            if (simpleExoPlayer2 != null) {
                simpleExoPlayer2.release();
            }
            this.player = null;
        } catch (Exception e) {
            Log.e("VideoPlayManager", "销毁播放器时出错", e);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.onResume = false;
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer == null) {
            return;
        }
        simpleExoPlayer.setPlayWhenReady(false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.onResume = true;
    }

    public final void release() {
        try {
            SimpleExoPlayer simpleExoPlayer = this.player;
            if (simpleExoPlayer != null) {
                simpleExoPlayer.stop();
            }
            SimpleExoPlayer simpleExoPlayer2 = this.player;
            if (simpleExoPlayer2 != null) {
                simpleExoPlayer2.release();
            }
            this.player = null;
        } catch (Exception e) {
            Log.e("VideoPlayManager", "释放播放器时出错", e);
        }
    }

    public final void start() {
        SimpleExoPlayer simpleExoPlayer;
        SimpleExoPlayer simpleExoPlayer2;
        if (!this.onResume || (simpleExoPlayer = this.player) == null || simpleExoPlayer.isPlaying() || (simpleExoPlayer2 = this.player) == null) {
            return;
        }
        simpleExoPlayer2.setPlayWhenReady(true);
    }

    public final void stop() {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer == null) {
            return;
        }
        simpleExoPlayer.setPlayWhenReady(false);
    }
}
