package com.zjwh.android_wh_physicalfitness.utils;

import android.net.Uri;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u00042\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u0006\u0010-\u001a\u00020\u0013J\u0006\u0010.\u001a\u00020\u0013J\u000e\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\nJ\u0006\u00101\u001a\u00020\u0013J\u0006\u00102\u001a\u00020\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u00063"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/ExoPlayerManager;", "", "()V", "currEventListener", "Lcom/google/android/exoplayer2/Player$Listener;", "getCurrEventListener", "()Lcom/google/android/exoplayer2/Player$Listener;", "setCurrEventListener", "(Lcom/google/android/exoplayer2/Player$Listener;)V", "currPlayStatus", "", "currPlayerView", "Lcom/google/android/exoplayer2/ui/PlayerView;", "getCurrPlayerView", "()Lcom/google/android/exoplayer2/ui/PlayerView;", "setCurrPlayerView", "(Lcom/google/android/exoplayer2/ui/PlayerView;)V", "currRelease", "Lkotlin/Function0;", "", "getCurrRelease", "()Lkotlin/jvm/functions/Function0;", "setCurrRelease", "(Lkotlin/jvm/functions/Function0;)V", "currUri", "Landroid/net/Uri;", "getCurrUri", "()Landroid/net/Uri;", "setCurrUri", "(Landroid/net/Uri;)V", "exoPlayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;", "getExoPlayer", "()Lcom/google/android/exoplayer2/SimpleExoPlayer;", "setExoPlayer", "(Lcom/google/android/exoplayer2/SimpleExoPlayer;)V", "isRestVideo", "()Z", "setRestVideo", "(Z)V", "initVideo", ContentProviderManager.PROVIDER_URI, "playerView", br.f.s, "release", "releasePlayer", "resetVideo", "setPlayStatus", "isPlay", "videoPause", "videoResume", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExoPlayerManager {
    public Player.Listener currEventListener;
    private boolean currPlayStatus;

    @Nullable
    private PlayerView currPlayerView;
    public Function0<Unit> currRelease;
    public Uri currUri;

    @Nullable
    private SimpleExoPlayer exoPlayer;
    private boolean isRestVideo;

    @NotNull
    public final Player.Listener getCurrEventListener() {
        Player.Listener listener = this.currEventListener;
        if (listener != null) {
            return listener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currEventListener");
        return null;
    }

    @Nullable
    public final PlayerView getCurrPlayerView() {
        return this.currPlayerView;
    }

    @NotNull
    public final Function0<Unit> getCurrRelease() {
        Function0<Unit> function0 = this.currRelease;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currRelease");
        return null;
    }

    @NotNull
    public final Uri getCurrUri() {
        Uri uri = this.currUri;
        if (uri != null) {
            return uri;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currUri");
        return null;
    }

    @Nullable
    public final SimpleExoPlayer getExoPlayer() {
        return this.exoPlayer;
    }

    public final void initVideo(@NotNull Uri uri, @NotNull PlayerView playerView, @NotNull Player.Listener listener, @NotNull Function0<Unit> release) {
        SimpleExoPlayer build;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(release, "release");
        setCurrUri(uri);
        this.currPlayerView = playerView;
        setCurrEventListener(listener);
        SimpleExoPlayer simpleExoPlayer = this.exoPlayer;
        if (simpleExoPlayer == null) {
            setCurrRelease(release);
            build = new SimpleExoPlayer.Builder(playerView.getContext()).build();
        } else {
            if (simpleExoPlayer != null) {
                simpleExoPlayer.stop(true);
            }
            SimpleExoPlayer simpleExoPlayer2 = this.exoPlayer;
            if (simpleExoPlayer2 != null) {
                simpleExoPlayer2.release();
            }
            getCurrRelease().invoke();
            setCurrRelease(release);
            build = new SimpleExoPlayer.Builder(playerView.getContext()).build();
        }
        this.exoPlayer = build;
        playerView.setPlayer(build);
        ProgressiveMediaSource createMediaSource = new ProgressiveMediaSource.Factory(new CacheDataSourceFactory(playerView.getContext(), CacheDataSink.DEFAULT_FRAGMENT_SIZE)).createMediaSource(MediaItem.fromUri(uri));
        Intrinsics.checkNotNullExpressionValue(createMediaSource, "createMediaSource(...)");
        SimpleExoPlayer simpleExoPlayer3 = this.exoPlayer;
        if (simpleExoPlayer3 != null) {
            simpleExoPlayer3.setRepeatMode(1);
        }
        SimpleExoPlayer simpleExoPlayer4 = this.exoPlayer;
        if (simpleExoPlayer4 != null) {
            simpleExoPlayer4.setMediaSource(createMediaSource);
        }
        SimpleExoPlayer simpleExoPlayer5 = this.exoPlayer;
        if (simpleExoPlayer5 != null) {
            simpleExoPlayer5.prepare();
        }
        SimpleExoPlayer simpleExoPlayer6 = this.exoPlayer;
        if (simpleExoPlayer6 != null) {
            simpleExoPlayer6.setVolume(0.0f);
        }
        SimpleExoPlayer simpleExoPlayer7 = this.exoPlayer;
        if (simpleExoPlayer7 != null) {
            simpleExoPlayer7.addListener(listener);
        }
        setPlayStatus(true);
    }

    /* renamed from: isRestVideo, reason: from getter */
    public final boolean getIsRestVideo() {
        return this.isRestVideo;
    }

    public final void releasePlayer() {
        try {
            SimpleExoPlayer simpleExoPlayer = this.exoPlayer;
            if (simpleExoPlayer != null) {
                simpleExoPlayer.stop(true);
            }
            SimpleExoPlayer simpleExoPlayer2 = this.exoPlayer;
            if (simpleExoPlayer2 != null) {
                simpleExoPlayer2.release();
            }
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
    }

    public final void resetVideo() {
        this.isRestVideo = true;
        setPlayStatus(false);
    }

    public final void setCurrEventListener(@NotNull Player.Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "<set-?>");
        this.currEventListener = listener;
    }

    public final void setCurrPlayerView(@Nullable PlayerView playerView) {
        this.currPlayerView = playerView;
    }

    public final void setCurrRelease(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.currRelease = function0;
    }

    public final void setCurrUri(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<set-?>");
        this.currUri = uri;
    }

    public final void setExoPlayer(@Nullable SimpleExoPlayer simpleExoPlayer) {
        this.exoPlayer = simpleExoPlayer;
    }

    public final void setPlayStatus(boolean isPlay) {
        SimpleExoPlayer simpleExoPlayer = this.exoPlayer;
        if (simpleExoPlayer == null || simpleExoPlayer.isPlaying() == isPlay) {
            return;
        }
        simpleExoPlayer.setPlayWhenReady(isPlay);
        this.currPlayStatus = isPlay;
        if (this.isRestVideo) {
            simpleExoPlayer.seekTo(0L);
            this.isRestVideo = false;
        }
    }

    public final void setRestVideo(boolean z) {
        this.isRestVideo = z;
    }

    public final void videoPause() {
        setPlayStatus(false);
    }

    public final void videoResume() {
        PlayerView playerView = this.currPlayerView;
        if (playerView != null) {
            if (playerView.getPlayer() != null) {
                setPlayStatus(this.currPlayStatus);
            } else if (this.currPlayStatus) {
                initVideo(getCurrUri(), playerView, getCurrEventListener(), getCurrRelease());
            }
        }
    }
}
