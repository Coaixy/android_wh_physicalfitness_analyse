package com.life.humanaction.staisport.viewmodel;

import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.life.humanaction.staisport.entity.AiSportSealed;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import com.life.humanaction.staisport.utils.AiTimer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0003>?@B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020-J\b\u0010/\u001a\u00020\u0006H\u0002J\u0006\u00100\u001a\u00020\u0006J\u0010\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020\nH\u0002J\u0018\u00103\u001a\u00020-2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0016J\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00180\u0010J\u0016\u00109\u001a\u00020-2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\fJ\u0006\u0010=\u001a\u00020-R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012R\u001a\u0010\u001f\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0012R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0012R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0012¨\u0006A"}, d2 = {"Lcom/life/humanaction/staisport/viewmodel/AiSportViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleEventObserver;", "()V", "_completeLive", "Landroidx/lifecycle/MutableLiveData;", "Lcom/life/humanaction/staisport/entity/AiSportSealed;", "_scoreLive", "Lcom/life/humanaction/staisport/viewmodel/AiSportViewModel$ScoreLiveEntity;", "_startLive", "", "_timerLast10", "", "_timerLive", "Lcom/life/humanaction/staisport/viewmodel/AiSportViewModel$TimerLiveEntity;", "completeLive", "Landroidx/lifecycle/LiveData;", "getCompleteLive", "()Landroidx/lifecycle/LiveData;", "isSave", "()Z", "setSave", "(Z)V", "licenseBuffer", "", "getLicenseBuffer", "()Ljava/lang/String;", "setLicenseBuffer", "(Ljava/lang/String;)V", "scoreLive", "getScoreLive", "sportSealed", "getSportSealed", "()Lcom/life/humanaction/staisport/entity/AiSportSealed;", "setSportSealed", "(Lcom/life/humanaction/staisport/entity/AiSportSealed;)V", "startLive", "getStartLive", "timer", "Lcom/life/humanaction/staisport/utils/AiTimer;", "timerLast10", "getTimerLast10", "timerLive", "getTimerLive", "completeExitSpot", "", "completeSport", "getCompleteExitSportSealed", "getCompleteSportSealed", "initContinue", "isContinue", "onStateChanged", "source", "Landroidx/lifecycle/LifecycleOwner;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "readyDownCount", "setScore", "value", "", "timestamp", "startTimer", "FeedRemindType", "ScoreLiveEntity", "TimerLiveEntity", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AiSportViewModel extends ViewModel implements LifecycleEventObserver {

    @NotNull
    private final MutableLiveData<AiSportSealed> _completeLive;

    @NotNull
    private final MutableLiveData<ScoreLiveEntity> _scoreLive;

    @NotNull
    private final MutableLiveData<Boolean> _startLive;

    @NotNull
    private final MutableLiveData<Long> _timerLast10;

    @NotNull
    private final MutableLiveData<TimerLiveEntity> _timerLive;

    @NotNull
    private final LiveData<AiSportSealed> completeLive;
    private boolean isSave;

    @Nullable
    private String licenseBuffer;

    @NotNull
    private final LiveData<ScoreLiveEntity> scoreLive;
    public AiSportSealed sportSealed;

    @NotNull
    private final LiveData<Boolean> startLive;

    @Nullable
    private AiTimer timer;

    @NotNull
    private final LiveData<Long> timerLast10;

    @NotNull
    private final LiveData<TimerLiveEntity> timerLive;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/life/humanaction/staisport/viewmodel/AiSportViewModel$FeedRemindType;", "", "(Ljava/lang/String;I)V", "KEEP_PHONE", "KEEP_BODY", "SPORT_FEED_BACK", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum FeedRemindType {
        KEEP_PHONE,
        KEEP_BODY,
        SPORT_FEED_BACK
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/life/humanaction/staisport/viewmodel/AiSportViewModel$ScoreLiveEntity;", "", "value", "", "score", "", "difference", "(Ljava/lang/String;JJ)V", "getDifference", "()J", "getScore", "getValue", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class ScoreLiveEntity {
        private final long difference;
        private final long score;

        @NotNull
        private final String value;

        public ScoreLiveEntity(@NotNull String value, long j, long j2) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
            this.score = j;
            this.difference = j2;
        }

        public static /* synthetic */ ScoreLiveEntity copy$default(ScoreLiveEntity scoreLiveEntity, String str, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = scoreLiveEntity.value;
            }
            if ((i & 2) != 0) {
                j = scoreLiveEntity.score;
            }
            long j3 = j;
            if ((i & 4) != 0) {
                j2 = scoreLiveEntity.difference;
            }
            return scoreLiveEntity.copy(str, j3, j2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* renamed from: component2, reason: from getter */
        public final long getScore() {
            return this.score;
        }

        /* renamed from: component3, reason: from getter */
        public final long getDifference() {
            return this.difference;
        }

        @NotNull
        public final ScoreLiveEntity copy(@NotNull String value, long score, long difference) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new ScoreLiveEntity(value, score, difference);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScoreLiveEntity)) {
                return false;
            }
            ScoreLiveEntity scoreLiveEntity = (ScoreLiveEntity) other;
            return Intrinsics.areEqual(this.value, scoreLiveEntity.value) && this.score == scoreLiveEntity.score && this.difference == scoreLiveEntity.difference;
        }

        public final long getDifference() {
            return this.difference;
        }

        public final long getScore() {
            return this.score;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return (((this.value.hashCode() * 31) + Long.hashCode(this.score)) * 31) + Long.hashCode(this.difference);
        }

        @NotNull
        public String toString() {
            return "ScoreLiveEntity(value=" + this.value + ", score=" + this.score + ", difference=" + this.difference + ')';
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/life/humanaction/staisport/viewmodel/AiSportViewModel$TimerLiveEntity;", "", "value", "", "timestamp", "", "sportTime", "(Ljava/lang/String;JJ)V", "getSportTime", "()J", "getTimestamp", "getValue", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class TimerLiveEntity {
        private final long sportTime;
        private final long timestamp;

        @NotNull
        private final String value;

        public TimerLiveEntity(@NotNull String value, long j, long j2) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
            this.timestamp = j;
            this.sportTime = j2;
        }

        public static /* synthetic */ TimerLiveEntity copy$default(TimerLiveEntity timerLiveEntity, String str, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = timerLiveEntity.value;
            }
            if ((i & 2) != 0) {
                j = timerLiveEntity.timestamp;
            }
            long j3 = j;
            if ((i & 4) != 0) {
                j2 = timerLiveEntity.sportTime;
            }
            return timerLiveEntity.copy(str, j3, j2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* renamed from: component2, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        /* renamed from: component3, reason: from getter */
        public final long getSportTime() {
            return this.sportTime;
        }

        @NotNull
        public final TimerLiveEntity copy(@NotNull String value, long timestamp, long sportTime) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new TimerLiveEntity(value, timestamp, sportTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimerLiveEntity)) {
                return false;
            }
            TimerLiveEntity timerLiveEntity = (TimerLiveEntity) other;
            return Intrinsics.areEqual(this.value, timerLiveEntity.value) && this.timestamp == timerLiveEntity.timestamp && this.sportTime == timerLiveEntity.sportTime;
        }

        public final long getSportTime() {
            return this.sportTime;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return (((this.value.hashCode() * 31) + Long.hashCode(this.timestamp)) * 31) + Long.hashCode(this.sportTime);
        }

        @NotNull
        public String toString() {
            return "TimerLiveEntity(value=" + this.value + ", timestamp=" + this.timestamp + ", sportTime=" + this.sportTime + ')';
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AiSportViewModel() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._startLive = mutableLiveData;
        this.startLive = mutableLiveData;
        MutableLiveData<TimerLiveEntity> mutableLiveData2 = new MutableLiveData<>();
        this._timerLive = mutableLiveData2;
        this.timerLive = mutableLiveData2;
        MutableLiveData<ScoreLiveEntity> mutableLiveData3 = new MutableLiveData<>();
        this._scoreLive = mutableLiveData3;
        this.scoreLive = mutableLiveData3;
        MutableLiveData<AiSportSealed> mutableLiveData4 = new MutableLiveData<>();
        this._completeLive = mutableLiveData4;
        this.completeLive = mutableLiveData4;
        MutableLiveData<Long> mutableLiveData5 = new MutableLiveData<>();
        this._timerLast10 = mutableLiveData5;
        this.timerLast10 = mutableLiveData5;
    }

    private final AiSportSealed getCompleteExitSportSealed() {
        getSportSealed().setScore(getSportSealed().getSportTargetCount());
        AiSportSealed sportSealed = getSportSealed();
        ScoreLiveEntity value = this.scoreLive.getValue();
        sportSealed.setAiCount(value != null ? value.getScore() : 0L);
        AiSportSealed sportSealed2 = getSportSealed();
        TimerLiveEntity value2 = this.timerLive.getValue();
        sportSealed2.setSportTime(value2 != null ? value2.getSportTime() : 0L);
        return getSportSealed();
    }

    private final void initContinue(boolean isContinue) {
        AiSportSealed sportSealed = getSportSealed();
        long sportTargetTime = isContinue ? sportSealed.getSportTargetTime() - getSportSealed().getHistoryTimestamp() : sportSealed.getHistoryTimestamp();
        long historyTimestamp = isContinue ? getSportSealed().getHistoryTimestamp() : Math.abs(getSportSealed().getHistoryTimestamp());
        String format = AiSDKExtKt.getMMSS().format(Long.valueOf(historyTimestamp));
        Intrinsics.checkNotNullExpressionValue(format, "MMSS.format(timerData)");
        this._timerLive.setValue(new TimerLiveEntity(format, historyTimestamp, sportTargetTime));
    }

    public final void completeExitSpot() {
        AiTimer aiTimer = this.timer;
        if (aiTimer != null) {
            aiTimer.stop();
        }
        this._completeLive.postValue(getCompleteExitSportSealed());
    }

    public final void completeSport() {
        AiTimer aiTimer = this.timer;
        if (aiTimer != null) {
            aiTimer.stop();
        }
        this._completeLive.postValue(getCompleteSportSealed());
    }

    @NotNull
    public final LiveData<AiSportSealed> getCompleteLive() {
        return this.completeLive;
    }

    @NotNull
    public final AiSportSealed getCompleteSportSealed() {
        AiSportSealed sportSealed = getSportSealed();
        ScoreLiveEntity value = this.scoreLive.getValue();
        sportSealed.setScore(value != null ? value.getScore() : 0L);
        AiSportSealed sportSealed2 = getSportSealed();
        ScoreLiveEntity value2 = this.scoreLive.getValue();
        sportSealed2.setAiCount(value2 != null ? value2.getScore() : 0L);
        AiSportSealed sportSealed3 = getSportSealed();
        TimerLiveEntity value3 = this.timerLive.getValue();
        sportSealed3.setSportTime(value3 != null ? value3.getSportTime() : 0L);
        return getSportSealed();
    }

    @Nullable
    public final String getLicenseBuffer() {
        return this.licenseBuffer;
    }

    @NotNull
    public final LiveData<ScoreLiveEntity> getScoreLive() {
        return this.scoreLive;
    }

    @NotNull
    public final AiSportSealed getSportSealed() {
        AiSportSealed aiSportSealed = this.sportSealed;
        if (aiSportSealed != null) {
            return aiSportSealed;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sportSealed");
        return null;
    }

    @NotNull
    public final LiveData<Boolean> getStartLive() {
        return this.startLive;
    }

    @NotNull
    public final LiveData<Long> getTimerLast10() {
        return this.timerLast10;
    }

    @NotNull
    public final LiveData<TimerLiveEntity> getTimerLive() {
        return this.timerLive;
    }

    /* renamed from: isSave, reason: from getter */
    public final boolean getIsSave() {
        return this.isSave;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        AiTimer aiTimer;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1) {
            AiTimer aiTimer2 = this.timer;
            if (aiTimer2 != null) {
                aiTimer2.pause();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == 3 && (aiTimer = this.timer) != null) {
                aiTimer.stop();
                return;
            }
            return;
        }
        AiTimer aiTimer3 = this.timer;
        if (aiTimer3 != null) {
            aiTimer3.start();
        }
    }

    @NotNull
    public final LiveData<String> readyDownCount() {
        return CoroutineLiveDataKt.liveData$default(Dispatchers.getDefault(), 0L, new AiSportViewModel$readyDownCount$1(new String[]{"3", "2", "1", "GO"}, this, null), 2, (Object) null);
    }

    public final void setLicenseBuffer(@Nullable String str) {
        this.licenseBuffer = str;
    }

    public final void setSave(boolean z) {
        this.isSave = z;
    }

    public final void setScore(int value, long timestamp) {
        ScoreLiveEntity value2 = this._scoreLive.getValue();
        long score = timestamp - (value2 != null ? value2.getScore() : 0L);
        if (getSportSealed().isOnlyTimeSport()) {
            String format = AiSDKExtKt.getMMSS().format(Long.valueOf(timestamp));
            Intrinsics.checkNotNullExpressionValue(format, "MMSS.format(timestamp)");
            this._scoreLive.setValue(new ScoreLiveEntity(format, timestamp, score));
        } else {
            long j = value;
            this._scoreLive.setValue(new ScoreLiveEntity(String.valueOf(value), j, score));
            if (j == getSportSealed().getSportTargetCount()) {
                completeSport();
            }
        }
    }

    public final void setSportSealed(@NotNull AiSportSealed aiSportSealed) {
        Intrinsics.checkNotNullParameter(aiSportSealed, "<set-?>");
        this.sportSealed = aiSportSealed;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startTimer() {
        /*
            r5 = this;
            com.life.humanaction.staisport.entity.AiSportSealed r0 = r5.getSportSealed()
            long r0 = r0.getHistoryTimestamp()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L33
            com.life.humanaction.staisport.entity.AiSportSealed r0 = r5.getSportSealed()
            boolean r0 = r0 instanceof com.life.humanaction.staisport.entity.AiSportSealed.Timer
            if (r0 == 0) goto L33
            com.life.humanaction.staisport.entity.AiSportSealed r0 = r5.getSportSealed()
            java.lang.String r1 = "null cannot be cast to non-null type com.life.humanaction.staisport.entity.AiSportSealed.Timer"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            com.life.humanaction.staisport.entity.AiSportSealed$Timer r0 = (com.life.humanaction.staisport.entity.AiSportSealed.Timer) r0
            boolean r0 = r0.isOnlyTime()
            if (r0 == 0) goto L31
            com.life.humanaction.staisport.entity.AiSportSealed r0 = r5.getSportSealed()
            boolean r0 = r0.getIsFree()
            if (r0 != 0) goto L33
        L31:
            r0 = 1
            goto L34
        L33:
            r0 = 0
        L34:
            r5.initContinue(r0)
            com.life.humanaction.staisport.entity.AiSportSealed r1 = r5.getSportSealed()
            long r1 = r1.getSportTargetTime()
            com.life.humanaction.staisport.utils.AiTimer r3 = new com.life.humanaction.staisport.utils.AiTimer
            r3.<init>()
            r5.timer = r3
            r3.start()
            com.life.humanaction.staisport.utils.AiTimer r3 = r5.timer
            if (r3 != 0) goto L4e
            goto L56
        L4e:
            com.life.humanaction.staisport.viewmodel.AiSportViewModel$startTimer$1 r4 = new com.life.humanaction.staisport.viewmodel.AiSportViewModel$startTimer$1
            r4.<init>()
            r3.setTimestampCallback(r4)
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.life.humanaction.staisport.viewmodel.AiSportViewModel.startTimer():void");
    }
}
