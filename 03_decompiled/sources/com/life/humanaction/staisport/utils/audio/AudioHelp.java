package com.life.humanaction.staisport.utils.audio;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.life.humanaction.staisport.R;
import com.life.humanaction.staisport.entity.AiSportSealed;
import com.life.humanaction.staisport.entity.SoundPools;
import com.life.humanaction.staisport.sdk.AiSportEnum;
import com.life.humanaction.staisport.utils.audio.MediaFeedPlayerManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ;2\u00020\u0001:\u0001;B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0018\u001a\u00020\u0019J\u0014\u0010\u001a\u001a\u00020\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eJ\u0018\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\u0006\u0010$\u001a\u00020\u0019J\u000e\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020'J\u0006\u0010(\u001a\u00020\u0019J\b\u0010)\u001a\u00020\u0019H\u0002J\u000e\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020\u0019J\u0006\u0010.\u001a\u00020\u0019J\u0010\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u000201H\u0002J\u0018\u00102\u001a\u00020\u00192\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000204H\u0002J\u0016\u00106\u001a\u00020\u00192\u0006\u00107\u001a\u0002042\u0006\u00108\u001a\u000209J\u0016\u0010:\u001a\u00020\u00192\u0006\u00105\u001a\u0002042\u0006\u00108\u001a\u000209R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0016\u0010\b¨\u0006<"}, d2 = {"Lcom/life/humanaction/staisport/utils/audio/AudioHelp;", "Landroidx/lifecycle/LifecycleEventObserver;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "dingPlayerManger", "Lcom/life/humanaction/staisport/utils/audio/SoundPlayerManger;", "getDingPlayerManger", "()Lcom/life/humanaction/staisport/utils/audio/SoundPlayerManger;", "dingPlayerManger$delegate", "Lkotlin/Lazy;", "mediaPlayerFeedUtil", "Lcom/life/humanaction/staisport/utils/audio/MediaFeedPlayerManager;", "getMediaPlayerFeedUtil", "()Lcom/life/humanaction/staisport/utils/audio/MediaFeedPlayerManager;", "mediaPlayerFeedUtil$delegate", "mediaPlayerUtil", "Lcom/life/humanaction/staisport/utils/audio/MediaPlayerManager;", "getMediaPlayerUtil", "()Lcom/life/humanaction/staisport/utils/audio/MediaPlayerManager;", "mediaPlayerUtil$delegate", "soundPlayerManger", "getSoundPlayerManger", "soundPlayerManger$delegate", "complete", "", "getFeedCompletionListener", "OnCompletionListener", "Lkotlin/Function0;", "getFeedIsPlay", "", "onStateChanged", "source", "Landroidx/lifecycle/LifecycleOwner;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "playAngleStable", "playBgm", "sportEnum", "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "playDeviceStable", "playDing", "playFeed", "res", "", "playGoSound", "playPersonMiss", "playSound", "soundPool", "Lcom/life/humanaction/staisport/entity/SoundPools;", "playUpdateTime", "targetTimestamp", "", "timestamp", "updateScore", "score", "sportSealed", "Lcom/life/humanaction/staisport/entity/AiSportSealed;", "updateTimer", "Companion", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AudioHelp implements LifecycleEventObserver {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static SoundPlayerManger soundPlayerManger;

    @NotNull
    private final Context context;

    /* renamed from: dingPlayerManger$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dingPlayerManger;

    /* renamed from: mediaPlayerFeedUtil$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mediaPlayerFeedUtil;

    /* renamed from: mediaPlayerUtil$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mediaPlayerUtil;

    /* renamed from: soundPlayerManger$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy soundPlayerManger;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000e\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/life/humanaction/staisport/utils/audio/AudioHelp$Companion;", "", "()V", "soundPlayerManger", "Lcom/life/humanaction/staisport/utils/audio/SoundPlayerManger;", "getSoundPlayerManger", "playComplete", "", "context", "Landroid/content/Context;", "playRes", "res", "", RemoteMessageConst.Notification.PRIORITY, "releaseSoundPlayer", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final SoundPlayerManger getSoundPlayerManger() {
            SoundPlayerManger soundPlayerManger = AudioHelp.soundPlayerManger;
            return soundPlayerManger == null ? new SoundPlayerManger(1) : soundPlayerManger;
        }

        public final void playComplete(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            SoundPools.Complete complete = SoundPools.Complete.INSTANCE;
            playRes(applicationContext, ((Number) ArraysKt.random(complete.getSounds(), Random.INSTANCE)).intValue(), complete.getPriority());
        }

        public final void playRes(@NotNull Context context, int res, int priority) {
            Intrinsics.checkNotNullParameter(context, "context");
            SoundPlayerManger soundPlayerManger = getSoundPlayerManger();
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            soundPlayerManger.playRes(applicationContext, res, priority);
        }

        public final void releaseSoundPlayer() {
            getSoundPlayerManger().release();
            AudioHelp.soundPlayerManger = null;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AiSportEnum.values().length];
            try {
                iArr2[AiSportEnum.JumpJack.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AiSportEnum.JumpRope.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public AudioHelp(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.mediaPlayerUtil = LazyKt.lazy(new Function0<MediaPlayerManager>() { // from class: com.life.humanaction.staisport.utils.audio.AudioHelp$mediaPlayerUtil$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MediaPlayerManager invoke() {
                Context context2;
                context2 = AudioHelp.this.context;
                return new MediaPlayerManager(context2);
            }
        });
        this.mediaPlayerFeedUtil = LazyKt.lazy(new Function0<MediaFeedPlayerManager>() { // from class: com.life.humanaction.staisport.utils.audio.AudioHelp$mediaPlayerFeedUtil$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MediaFeedPlayerManager invoke() {
                Context context2;
                context2 = AudioHelp.this.context;
                return new MediaFeedPlayerManager(context2);
            }
        });
        this.soundPlayerManger = LazyKt.lazy(new Function0<SoundPlayerManger>() { // from class: com.life.humanaction.staisport.utils.audio.AudioHelp$soundPlayerManger$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SoundPlayerManger invoke() {
                return new SoundPlayerManger(1);
            }
        });
        this.dingPlayerManger = LazyKt.lazy(new Function0<SoundPlayerManger>() { // from class: com.life.humanaction.staisport.utils.audio.AudioHelp$dingPlayerManger$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SoundPlayerManger invoke() {
                return new SoundPlayerManger(1);
            }
        });
    }

    private final SoundPlayerManger getDingPlayerManger() {
        return (SoundPlayerManger) this.dingPlayerManger.getValue();
    }

    private final MediaFeedPlayerManager getMediaPlayerFeedUtil() {
        return (MediaFeedPlayerManager) this.mediaPlayerFeedUtil.getValue();
    }

    private final MediaPlayerManager getMediaPlayerUtil() {
        return (MediaPlayerManager) this.mediaPlayerUtil.getValue();
    }

    private final SoundPlayerManger getSoundPlayerManger() {
        return (SoundPlayerManger) this.soundPlayerManger.getValue();
    }

    private final void playDing() {
        SoundPlayerManger dingPlayerManger = getDingPlayerManger();
        Context context = this.context;
        SoundPools.Ding ding = SoundPools.Ding.INSTANCE;
        dingPlayerManger.playRes(context, ((Number) ArraysKt.random(ding.getSounds(), Random.INSTANCE)).intValue(), ding.getPriority());
    }

    private final void playSound(SoundPools soundPool) {
        getSoundPlayerManger().playRes(this.context, ((Number) ArraysKt.random(soundPool.getSounds(), Random.INSTANCE)).intValue(), soundPool.getPriority());
    }

    private final void playUpdateTime(long targetTimestamp, long timestamp) {
        if (targetTimestamp != timestamp) {
            long j = targetTimestamp - timestamp;
            if (j == SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US) {
                playSound(SoundPools.Time_Last20.INSTANCE);
                return;
            }
            if (j == 10000) {
                playSound(SoundPools.Time_Last10.INSTANCE);
                return;
            }
            if (timestamp == 10000) {
                playSound(SoundPools.Time_Start10.INSTANCE);
            } else if (timestamp == 30000) {
                playSound(SoundPools.Time_Start30.INSTANCE);
            } else if (timestamp % 30000 == 0) {
                playSound(SoundPools.Time_Plus30.INSTANCE);
            }
        }
    }

    public final void complete() {
        getMediaPlayerUtil().onStop();
        INSTANCE.playComplete(this.context);
    }

    public final void getFeedCompletionListener(@NotNull final Function0<Unit> OnCompletionListener) {
        Intrinsics.checkNotNullParameter(OnCompletionListener, "OnCompletionListener");
        getMediaPlayerFeedUtil().setOnCompletionListener(new MediaFeedPlayerManager.OnCompletionListener() { // from class: com.life.humanaction.staisport.utils.audio.AudioHelp$getFeedCompletionListener$1
            @Override // com.life.humanaction.staisport.utils.audio.MediaFeedPlayerManager.OnCompletionListener
            public void onCompletion() {
                OnCompletionListener.invoke();
            }
        });
    }

    public final boolean getFeedIsPlay() {
        return getMediaPlayerFeedUtil().getMeiPlayer();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 2) {
            getSoundPlayerManger().resume();
            return;
        }
        if (i == 3) {
            getSoundPlayerManger().pause();
            return;
        }
        if (i == 4) {
            getMediaPlayerUtil().onStop();
            getMediaPlayerFeedUtil().onStop();
        } else {
            if (i != 5) {
                return;
            }
            getMediaPlayerUtil().onRelease();
            getSoundPlayerManger().release();
            getMediaPlayerFeedUtil().onRelease();
        }
    }

    public final void playAngleStable() {
        playSound(SoundPools.AngleStable.INSTANCE);
    }

    public final void playBgm(@NotNull AiSportEnum sportEnum) {
        Intrinsics.checkNotNullParameter(sportEnum, "sportEnum");
        int i = WhenMappings.$EnumSwitchMapping$1[sportEnum.ordinal()];
        if (i == 1 || i == 2) {
            getMediaPlayerUtil().play(R.raw.tt_audio_bgm1);
        } else {
            getMediaPlayerUtil().play(R.raw.tt_audio_bgm2);
        }
    }

    public final void playDeviceStable() {
        playSound(SoundPools.DeviceStable.INSTANCE);
    }

    public final void playFeed(int res) {
        getMediaPlayerFeedUtil().play(res);
    }

    public final void playGoSound() {
        playSound(SoundPools.GO.INSTANCE);
    }

    public final void playPersonMiss() {
        playSound(SoundPools.PersonMiss.INSTANCE);
    }

    public final void updateScore(long score, @NotNull AiSportSealed sportSealed) {
        Intrinsics.checkNotNullParameter(sportSealed, "sportSealed");
        if (!(sportSealed instanceof AiSportSealed.Count)) {
            if (sportSealed instanceof AiSportSealed.Timer) {
                AiSportSealed.Timer timer = (AiSportSealed.Timer) sportSealed;
                if (timer.isOnlyTime()) {
                    playUpdateTime(timer.getTargetTime(), score);
                    return;
                }
                playDing();
                int i = (int) score;
                if (i == 80) {
                    playSound(SoundPools.Count_Start80.INSTANCE);
                    return;
                }
                if (i == 100) {
                    playSound(SoundPools.Count_Start100.INSTANCE);
                    return;
                } else {
                    if (i <= 50 || i % 50 != 0) {
                        return;
                    }
                    playSound(SoundPools.Count_Push50.INSTANCE);
                    return;
                }
            }
            return;
        }
        playDing();
        int i2 = (int) score;
        AiSportSealed.Count count = (AiSportSealed.Count) sportSealed;
        if (count.getTargetCount() != i2) {
            if (count.getTargetCount() - i2 == 10) {
                playSound(SoundPools.Count_Last10.INSTANCE);
                return;
            }
            if (i2 == 10) {
                playSound(SoundPools.Count_Start10.INSTANCE);
                return;
            }
            if (i2 == 30) {
                playSound(SoundPools.Count_Start30.INSTANCE);
                return;
            }
            if (i2 == 50) {
                playSound(SoundPools.Count_Start50.INSTANCE);
                return;
            }
            if (i2 == 80) {
                playSound(SoundPools.Count_Start80.INSTANCE);
            } else if (i2 == 100) {
                playSound(SoundPools.Count_Start100.INSTANCE);
            } else if (i2 % 50 == 0) {
                playSound(SoundPools.Count_Push50.INSTANCE);
            }
        }
    }

    public final void updateTimer(long timestamp, @NotNull AiSportSealed sportSealed) {
        Intrinsics.checkNotNullParameter(sportSealed, "sportSealed");
        if (sportSealed instanceof AiSportSealed.Timer) {
            AiSportSealed.Timer timer = (AiSportSealed.Timer) sportSealed;
            if (timer.isOnlyTime()) {
                return;
            }
            playUpdateTime(timer.getTargetTime(), timestamp);
        }
    }
}
