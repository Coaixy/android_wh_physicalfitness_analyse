package com.zjwh.android_wh_physicalfitness.mvi.setting.metronome;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.util.Log;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.push.core.b;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeSoundGenerator;
import com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.PresetAudioStyle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\rH\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\rJ\u0006\u0010\u0017\u001a\u00020\u0012J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\tR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeSoundGenerator;", "", "()V", "audioAttributes", "Landroid/media/AudioAttributes;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "customVolume", "", "playerLock", "players", "", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/PresetAudioStyle;", "Landroid/media/MediaPlayer;", "obtainPlayerLocked", "style", "playBeatSound", "", b.X, "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeConfig;", "playPresetAudio", "audioStyle", "release", "setCustomVolume", "volume", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetronomeSoundGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetronomeSoundGenerator.kt\ncom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeSoundGenerator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n1#2:147\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MetronomeSoundGenerator {

    @NotNull
    private static final String TAG = "MetronomeSoundGenerator";
    private float customVolume = 1.0f;

    @NotNull
    private final Context context = MyApplication.INSTANCE.getMInstance();
    private final AudioAttributes audioAttributes = new AudioAttributes.Builder().setUsage(13).setContentType(4).build();

    @NotNull
    private final Map<PresetAudioStyle, MediaPlayer> players = new LinkedHashMap();

    @NotNull
    private final Object playerLock = new Object();

    private final MediaPlayer obtainPlayerLocked(final PresetAudioStyle style) {
        MediaPlayer mediaPlayer = this.players.get(style);
        if (mediaPlayer != null) {
            return mediaPlayer;
        }
        MediaPlayer create = MediaPlayer.create(this.context, style.getResourceId());
        if (create != null) {
            create.setAudioAttributes(this.audioAttributes);
            create.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: tc0
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                    boolean obtainPlayerLocked$lambda$2;
                    obtainPlayerLocked$lambda$2 = MetronomeSoundGenerator.obtainPlayerLocked$lambda$2(PresetAudioStyle.this, mediaPlayer2, i, i2);
                    return obtainPlayerLocked$lambda$2;
                }
            });
            MediaPlayer mediaPlayer2 = this.players.get(style);
            if (mediaPlayer2 != null) {
                create.release();
                return mediaPlayer2;
            }
            this.players.put(style, create);
            return create;
        }
        Log.e(TAG, "MediaPlayer.create 失败 raw=" + style.name() + " resId=" + style.getResourceId());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean obtainPlayerLocked$lambda$2(PresetAudioStyle style, MediaPlayer mediaPlayer, int i, int i2) {
        Intrinsics.checkNotNullParameter(style, "$style");
        Log.e(TAG, "MediaPlayer 错误 style=" + style + " what=" + i + " extra=" + i2);
        return true;
    }

    public final void playBeatSound(@NotNull MetronomeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        playPresetAudio(config.getPresetAudioStyle());
    }

    public final void playPresetAudio(@NotNull PresetAudioStyle audioStyle) {
        Intrinsics.checkNotNullParameter(audioStyle, "audioStyle");
        synchronized (this.playerLock) {
            try {
                MediaPlayer obtainPlayerLocked = obtainPlayerLocked(audioStyle);
                if (obtainPlayerLocked == null) {
                    return;
                }
                float coerceIn = RangesKt.coerceIn(this.customVolume, 0.0f, 1.0f);
                obtainPlayerLocked.setVolume(coerceIn, coerceIn);
                try {
                    if (obtainPlayerLocked.isPlaying()) {
                        obtainPlayerLocked.pause();
                    }
                    obtainPlayerLocked.seekTo(0L, 3);
                    obtainPlayerLocked.start();
                } catch (Exception e) {
                    Log.e(TAG, "播放失败 style=" + audioStyle + PPSLabelView.Code + e.getMessage());
                    try {
                        obtainPlayerLocked.reset();
                        AssetFileDescriptor openRawResourceFd = this.context.getResources().openRawResourceFd(audioStyle.getResourceId());
                        try {
                            obtainPlayerLocked.setDataSource(openRawResourceFd.getFileDescriptor(), openRawResourceFd.getStartOffset(), openRawResourceFd.getLength());
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(openRawResourceFd, null);
                            obtainPlayerLocked.setAudioAttributes(this.audioAttributes);
                            obtainPlayerLocked.prepare();
                            obtainPlayerLocked.setVolume(coerceIn, coerceIn);
                            obtainPlayerLocked.start();
                        } finally {
                        }
                    } catch (Exception e2) {
                        Log.e(TAG, "重置后仍失败 " + e2.getMessage());
                        this.players.remove(audioStyle);
                        try {
                            obtainPlayerLocked.release();
                        } catch (Exception unused) {
                        }
                    }
                }
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void release() {
        synchronized (this.playerLock) {
            for (Map.Entry<PresetAudioStyle, MediaPlayer> entry : this.players.entrySet()) {
                entry.getKey();
                try {
                    entry.getValue().release();
                } catch (Exception unused) {
                }
            }
            this.players.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void setCustomVolume(float volume) {
        this.customVolume = RangesKt.coerceIn(volume, 0.0f, 1.0f);
    }
}
