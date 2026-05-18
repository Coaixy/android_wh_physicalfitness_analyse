package com.zjwh.android_wh_physicalfitness.utils.music;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.music.VoicePlayerEngine;
import com.zjwh.android_wh_physicalfitness.utils.music.VoiceTask;
import java.util.PriorityQueue;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\u0010\bJ\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000eH\u0002J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000eH\u0002J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\u0006\u0010\u001c\u001a\u00020\u0017J\b\u0010\u001d\u001a\u00020\u0017H\u0002J\b\u0010\u001e\u001a\u00020\u0017H\u0002J\u000e\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000eR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/music/VoicePlayerEngine;", "", "context", "Landroid/content/Context;", "rawResFor", "Lkotlin/Function1;", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceClip;", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "audioFocusRequest", "Landroid/media/AudioFocusRequest;", "audioManager", "Landroid/media/AudioManager;", "currentTask", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceTask;", "lastPlayFinishTime", "", "mediaPlayer", "Landroid/media/MediaPlayer;", "minIntervalMs", "queue", "Ljava/util/PriorityQueue;", "abandonAudioFocus", "", "interruptAndPlay", "task", "play", "playNext", "release", "requestAudioFocus", "stopCurrent", "submit", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVoicePlayerEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoicePlayerEngine.kt\ncom/zjwh/android_wh_physicalfitness/utils/music/VoicePlayerEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1#2:167\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VoicePlayerEngine {

    @Nullable
    private AudioFocusRequest audioFocusRequest;

    @NotNull
    private final AudioManager audioManager;

    @NotNull
    private final Context context;

    @Nullable
    private VoiceTask currentTask;
    private long lastPlayFinishTime;

    @Nullable
    private MediaPlayer mediaPlayer;
    private final long minIntervalMs;

    @NotNull
    private final PriorityQueue<VoiceTask> queue;

    @NotNull
    private final Function1<VoiceClip, Integer> rawResFor;

    /* JADX WARN: Multi-variable type inference failed */
    public VoicePlayerEngine(@NotNull Context context, @NotNull Function1<? super VoiceClip, Integer> rawResFor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rawResFor, "rawResFor");
        this.context = context;
        this.rawResFor = rawResFor;
        this.queue = new PriorityQueue<>();
        Object systemService = context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.audioManager = (AudioManager) systemService;
        this.minIntervalMs = 5000L;
    }

    private final void abandonAudioFocus() {
        AudioFocusRequest audioFocusRequest = this.audioFocusRequest;
        if (audioFocusRequest != null) {
            this.audioManager.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    private final void interruptAndPlay(VoiceTask task) {
        stopCurrent();
        this.queue.clear();
        play(task);
    }

    private final void play(final VoiceTask task) {
        requestAudioFocus();
        this.currentTask = task;
        try {
            int intValue = this.rawResFor.invoke(task.getClip()).intValue();
            MediaPlayer create = MediaPlayer.create(this.context, intValue);
            if (create == null) {
                AppExtendKt.log("VoiceEngine: MediaPlayer.create 返回 null，资源 " + task.getClip().name() + " rawId=" + intValue);
                this.currentTask = null;
                playNext();
                return;
            }
            this.mediaPlayer = create;
            create.setAudioAttributes(new AudioAttributes.Builder().setContentType(1).setUsage(12).build());
            create.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: w31
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    VoicePlayerEngine.play$lambda$0(VoicePlayerEngine.this, mediaPlayer);
                }
            });
            create.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: x31
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                    boolean play$lambda$1;
                    play$lambda$1 = VoicePlayerEngine.play$lambda$1(VoiceTask.this, this, mediaPlayer, i, i2);
                    return play$lambda$1;
                }
            });
            create.start();
            AppExtendKt.log("VoiceEngine: 开始播放 " + task.getClip().name() + " (" + task.getType() + ")");
        } catch (Exception e) {
            AppExtendKt.log("VoiceEngine: play 异常 " + e.getMessage());
            this.currentTask = null;
            playNext();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void play$lambda$0(VoicePlayerEngine this$0, MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        mediaPlayer.release();
        this$0.mediaPlayer = null;
        this$0.currentTask = null;
        this$0.lastPlayFinishTime = System.currentTimeMillis();
        this$0.playNext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean play$lambda$1(VoiceTask task, VoicePlayerEngine this$0, MediaPlayer mediaPlayer, int i, int i2) {
        Intrinsics.checkNotNullParameter(task, "$task");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AppExtendKt.log("VoiceEngine: 播放错误 what=" + i + " extra=" + i2 + " clip=" + task.getClip().name());
        mediaPlayer.release();
        this$0.mediaPlayer = null;
        this$0.currentTask = null;
        this$0.playNext();
        return true;
    }

    private final void playNext() {
        abandonAudioFocus();
        if (this.queue.isEmpty()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.lastPlayFinishTime;
        if (currentTimeMillis < this.minIntervalMs) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: v31
                @Override // java.lang.Runnable
                public final void run() {
                    VoicePlayerEngine.playNext$lambda$3(VoicePlayerEngine.this);
                }
            }, this.minIntervalMs - currentTimeMillis);
            return;
        }
        VoiceTask poll = this.queue.poll();
        if (poll != null) {
            play(poll);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playNext$lambda$3(VoicePlayerEngine this$0) {
        VoiceTask poll;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.currentTask != null || (poll = this$0.queue.poll()) == null) {
            return;
        }
        this$0.play(poll);
    }

    private final void requestAudioFocus() {
        AudioFocusRequest build = new AudioFocusRequest.Builder(3).setAudioAttributes(new AudioAttributes.Builder().setUsage(12).build()).build();
        this.audioFocusRequest = build;
        AudioManager audioManager = this.audioManager;
        Intrinsics.checkNotNull(build);
        audioManager.requestAudioFocus(build);
    }

    private final void stopCurrent() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            try {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
            } catch (Exception unused) {
            }
        }
        this.mediaPlayer = null;
        this.currentTask = null;
    }

    public final void release() {
        stopCurrent();
        this.queue.clear();
        abandonAudioFocus();
    }

    public final void submit(@NotNull VoiceTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (this.rawResFor.invoke(task.getClip()).intValue() == 0) {
            AppExtendKt.log("VoiceEngine: resId=0，音频资源未配置，跳过 " + task.getClip().name());
            return;
        }
        if (task.getType() == VoiceType.START_STOP) {
            interruptAndPlay(task);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.lastPlayFinishTime;
        if (this.currentTask != null || currentTimeMillis < this.minIntervalMs) {
            this.queue.offer(task);
        } else {
            play(task);
        }
    }
}
