package com.life.humanaction.staisport.utils.audio;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\u0006J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0016J\u0006\u0010\r\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/life/humanaction/staisport/utils/audio/MediaPlayerManager;", "Landroid/media/MediaPlayer$OnPreparedListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "closePlay", "", "mediaPlayer", "Landroid/media/MediaPlayer;", "isClosePlay", "onPrepared", "", "mp", "onRelease", "onStop", "play", "resource", "", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class MediaPlayerManager implements MediaPlayer.OnPreparedListener {
    private boolean closePlay;

    @NotNull
    private final Context context;

    @Nullable
    private MediaPlayer mediaPlayer;

    public MediaPlayerManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final boolean isClosePlay() {
        boolean z = !this.closePlay;
        this.closePlay = z;
        return z;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(@Nullable MediaPlayer mp) {
        if (mp != null) {
            mp.setVolume(1.0f, 1.0f);
        }
        if (mp != null) {
            mp.start();
        }
        if (mp == null) {
            return;
        }
        mp.setLooping(true);
    }

    public final void onRelease() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.mediaPlayer = null;
    }

    public final void onStop() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }

    public final void play(int resource) {
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if ((mediaPlayer == null || !mediaPlayer.isPlaying()) && !this.closePlay) {
                AssetFileDescriptor openRawResourceFd = this.context.getApplicationContext().getResources().openRawResourceFd(resource);
                MediaPlayer mediaPlayer2 = this.mediaPlayer;
                if (mediaPlayer2 == null) {
                    mediaPlayer2 = new MediaPlayer();
                    mediaPlayer2.setOnPreparedListener(this);
                }
                MediaPlayer mediaPlayer3 = mediaPlayer2;
                this.mediaPlayer = mediaPlayer3;
                mediaPlayer3.reset();
                mediaPlayer3.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
                mediaPlayer3.setDataSource(openRawResourceFd.getFileDescriptor(), openRawResourceFd.getStartOffset(), openRawResourceFd.getLength());
                openRawResourceFd.close();
                mediaPlayer3.prepareAsync();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
