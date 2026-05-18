package com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor;

import android.app.Application;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.google.android.exoplayer2.util.MimeTypes;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.sport.helper.PluginServiceHelper;
import com.zjwh.android_wh_physicalfitness.mvi.sport.helper.RunRecordHelper;
import com.zjwh.android_wh_physicalfitness.mvi.sport.helper.RunUploadHelper;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.RunEvent;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.music.VoiceAction;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunConsumptionRecorder;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import com.zjwh.map.gaode.MapLogKt;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020 H\u0002J\u0010\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u001cH\u0002J\u0018\u0010A\u001a\u00020?2\u0006\u0010B\u001a\u00020\u001c2\u0006\u0010C\u001a\u00020 H\u0002J\u0010\u0010D\u001a\u00020?2\u0006\u0010E\u001a\u00020\u001cH\u0002J\b\u0010F\u001a\u00020?H\u0002J\u001e\u0010G\u001a\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001e0HH\u0002J\u000e\u0010I\u001a\u00020?2\u0006\u0010J\u001a\u000203J\u0010\u0010K\u001a\u00020\u001e2\u0006\u0010L\u001a\u00020\u0006H\u0002J\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\t0NJ\u000f\u0010O\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0002\u0010PJ\b\u0010Q\u001a\u00020?H\u0002J\u0006\u0010R\u001a\u000203J\u0006\u0010S\u001a\u00020?J\u0006\u0010T\u001a\u00020?J\b\u0010U\u001a\u00020?H\u0014J\u0006\u0010V\u001a\u00020?J\b\u0010W\u001a\u00020?H\u0002J\u0006\u0010X\u001a\u00020?J\b\u0010Y\u001a\u00020?H\u0002J\u0006\u0010Z\u001a\u00020?J\u0018\u0010[\u001a\u00020?2\u0006\u0010\\\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u001cH\u0002J\u0010\u0010^\u001a\u00020?2\u0006\u0010_\u001a\u000203H\u0002J\u0010\u0010`\u001a\u00020?2\u0006\u0010a\u001a\u00020\fH\u0002J\u000e\u0010b\u001a\u00020?2\u0006\u0010c\u001a\u00020\u001eJ\b\u0010d\u001a\u00020?H\u0002J,\u0010e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001e0f2\b\u0010g\u001a\u0004\u0018\u00010\u001e2\b\u0010h\u001a\u0004\u0018\u00010\u001eH\u0002J\u0006\u0010i\u001a\u00020?J\b\u0010j\u001a\u00020?H\u0002J\u0010\u0010k\u001a\u00020?2\u0006\u0010l\u001a\u00020mH\u0002J\b\u0010n\u001a\u00020?H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00110-¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006o"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/OutdoorRunViewModel;", "Landroidx/lifecycle/AndroidViewModel;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "(Landroid/app/Application;)V", "PACE_VOICE_INTERVAL_MS", "", "_allSegments", "", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/LocusSegment;", "_events", "Lkotlinx/coroutines/channels/Channel;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "_newSegment", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunUiState;", "events", "Lkotlinx/coroutines/flow/Flow;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "lastConsumptionTime", "lastLocation", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "lastPaceGoalDisplayUpdateTime", "lastPaceVoiceTime", "lastVoiceKm", "", "mStartPointStr", "", "mTotalDis", "", "mTotalTime", "mUploadCount", "newSegment", "Lkotlinx/coroutines/flow/SharedFlow;", "getNewSegment", "()Lkotlinx/coroutines/flow/SharedFlow;", "recordHelper", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/helper/RunRecordHelper;", "serviceHelper", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/helper/PluginServiceHelper;", "totalConsumptionKcal", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "uploadHelper", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/helper/RunUploadHelper;", "voiceCalories300Played", "", "voiceCalories600Played", "voiceGoalAchievedPlayed", "voiceGoalLast1KmPlayed", "voiceGoalLast500mPlayed", "voiceGoalOneThirdPlayed", "voiceGoalTwoThirdsPlayed", "buildFinishTip", "Landroid/text/SpannableString;", "totalTime", "totalDis", "checkCaloriesVoice", "", "kcal", "checkGoalVoice", "percent", "distanceM", "checkPaceVoice", "paceState", "collectServiceFlows", "computeGoalDisplay", "Lkotlin/Triple;", "finishRun", "needUpload", "formatPauseTime", "remainingSeconds", "getAllSegments", "", "getFastestPaceMinPerKmFromStoredPoints", "()Ljava/lang/Double;", "handleUploadFailed", "isSportComplete", "onAppResume", "onAppStop", "onCleared", "onCountdownFinished", "requestEmitSenseDataThenUpload", "requestFinish", "requestStartTime", "retryUpload", "saveConsumptionSegment", "segmentStartSec", "totalKcal", "saveStartPointToDb", "isRestart", "sendEvent", "event", "startRun", "startPoint", "startUpload", "throttlePaceGoalDisplay", "Lkotlin/Pair;", "avgPace", "fastestPace", "togglePause", "updateNotification", "uploadRecord", "entity", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "uploadToObs", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOutdoorRunViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutdoorRunViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/OutdoorRunViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,715:1\n226#2,5:716\n226#2,5:721\n226#2,5:726\n226#2,5:732\n226#2,5:737\n1#3:731\n*S KotlinDebug\n*F\n+ 1 OutdoorRunViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/OutdoorRunViewModel\n*L\n116#1:716,5\n171#1:721,5\n189#1:726,5\n457#1:732,5\n468#1:737,5\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class OutdoorRunViewModel extends AndroidViewModel {
    private final long PACE_VOICE_INTERVAL_MS;

    @NotNull
    private final List<LocusSegment> _allSegments;

    @NotNull
    private final Channel<RunEvent> _events;

    @NotNull
    private final MutableSharedFlow<LocusSegment> _newSegment;

    @NotNull
    private final MutableStateFlow<RunUiState> _uiState;

    @NotNull
    private final Flow<RunEvent> events;
    private long lastConsumptionTime;

    @Nullable
    private MyLocation lastLocation;
    private long lastPaceGoalDisplayUpdateTime;
    private long lastPaceVoiceTime;
    private int lastVoiceKm;

    @Nullable
    private String mStartPointStr;
    private double mTotalDis;
    private long mTotalTime;
    private int mUploadCount;

    @NotNull
    private final SharedFlow<LocusSegment> newSegment;

    @NotNull
    private final RunRecordHelper recordHelper;

    @NotNull
    private final PluginServiceHelper serviceHelper;
    private double totalConsumptionKcal;

    @NotNull
    private final StateFlow<RunUiState> uiState;

    @NotNull
    private final RunUploadHelper uploadHelper;
    private boolean voiceCalories300Played;
    private boolean voiceCalories600Played;
    private boolean voiceGoalAchievedPlayed;
    private boolean voiceGoalLast1KmPlayed;
    private boolean voiceGoalLast500mPlayed;
    private boolean voiceGoalOneThirdPlayed;
    private boolean voiceGoalTwoThirdsPlayed;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutdoorRunViewModel(@NotNull Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.serviceHelper = new PluginServiceHelper(application);
        this.recordHelper = new RunRecordHelper();
        this.uploadHelper = new RunUploadHelper(ViewModelKt.getViewModelScope(this));
        MutableStateFlow<RunUiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new RunUiState(null, null, null, 0L, 0, 0, 0, null, false, false, false, null, null, false, 0, null, null, null, 0, 524287, null));
        this._uiState = MutableStateFlow;
        this.uiState = FlowKt.asStateFlow(MutableStateFlow);
        this._allSegments = new ArrayList();
        MutableSharedFlow<LocusSegment> MutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 6, null);
        this._newSegment = MutableSharedFlow$default;
        this.newSegment = MutableSharedFlow$default;
        Channel<RunEvent> Channel$default = ChannelKt.Channel$default(-2, null, null, 6, null);
        this._events = Channel$default;
        this.events = FlowKt.receiveAsFlow(Channel$default);
        this.PACE_VOICE_INTERVAL_MS = 60000L;
    }

    private final SpannableString buildFinishTip(long totalTime, double totalDis) {
        int coerceAtMost;
        Application application = getApplication();
        String string = totalTime <= ((long) Constant.getMinRunTime()) ? application.getString(R.string.msg_finish_invalid) : totalDis < 100.0d ? application.getString(R.string.msg_finish_invalid_dis) : application.getString(R.string.msg_finish_complete);
        Intrinsics.checkNotNull(string);
        String str = string + "上传后的数据我们将会存储，并提供给校方。";
        SpannableString spannableString = new SpannableString(str);
        if (!Intrinsics.areEqual(string, application.getString(R.string.msg_finish_complete)) && (coerceAtMost = RangesKt.coerceAtMost(8, str.length())) > 4) {
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(application, R.color.color_warning)), 4, coerceAtMost, 34);
        }
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkCaloriesVoice(int kcal) {
        if (!this.voiceCalories600Played && kcal >= 600) {
            this.voiceCalories600Played = true;
            sendEvent(new RunEvent.Voice(VoiceAction.Calories600.INSTANCE));
        } else {
            if (this.voiceCalories300Played || kcal < 300) {
                return;
            }
            this.voiceCalories300Played = true;
            sendEvent(new RunEvent.Voice(VoiceAction.Calories300.INSTANCE));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkGoalVoice(int percent, double distanceM) {
        if (percent <= 0) {
            return;
        }
        if (!this.voiceGoalAchievedPlayed && percent >= 100) {
            this.voiceGoalAchievedPlayed = true;
            sendEvent(new RunEvent.Voice(VoiceAction.GoalAchieved.INSTANCE));
            return;
        }
        Pair<Integer, Integer> load = MyRunningGoalStore.INSTANCE.load(MyRunningGoalStore.RunType.OUTDOOR);
        if (load != null && load.getFirst().intValue() == 1) {
            double intValue = load.getSecond().intValue();
            if (intValue <= 0.0d) {
                return;
            }
            double d = intValue - distanceM;
            if (!this.voiceGoalLast500mPlayed && intValue >= 2000.0d && 400.0d <= d && d <= 550.0d) {
                this.voiceGoalLast500mPlayed = true;
                sendEvent(new RunEvent.Voice(VoiceAction.GoalLast500m.INSTANCE));
                return;
            }
            if (!this.voiceGoalLast1KmPlayed && intValue >= 2000.0d && 900.0d <= d && d <= 1100.0d) {
                this.voiceGoalLast1KmPlayed = true;
                sendEvent(new RunEvent.Voice(VoiceAction.GoalLast1Km.INSTANCE));
                return;
            }
            if (!this.voiceGoalTwoThirdsPlayed && intValue >= 5000.0d && percent >= 67) {
                this.voiceGoalTwoThirdsPlayed = true;
                sendEvent(new RunEvent.Voice(VoiceAction.GoalTwoThirds.INSTANCE));
            } else {
                if (this.voiceGoalOneThirdPlayed || intValue < 5000.0d || percent < 33) {
                    return;
                }
                this.voiceGoalOneThirdPlayed = true;
                sendEvent(new RunEvent.Voice(VoiceAction.GoalOneThird.INSTANCE));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkPaceVoice(int paceState) {
        if (paceState == 0 || paceState == 3 || this.mTotalDis < 800.0d) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.lastPaceVoiceTime < this.PACE_VOICE_INTERVAL_MS) {
            return;
        }
        this.lastPaceVoiceTime = currentTimeMillis;
        if (paceState == 1) {
            sendEvent(new RunEvent.Voice(VoiceAction.PaceTooSlow.INSTANCE));
        } else {
            if (paceState != 2) {
                return;
            }
            sendEvent(new RunEvent.Voice(VoiceAction.PaceTooFast.INSTANCE));
        }
    }

    private final void collectServiceFlows() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OutdoorRunViewModel$collectServiceFlows$1(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OutdoorRunViewModel$collectServiceFlows$2(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OutdoorRunViewModel$collectServiceFlows$3(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OutdoorRunViewModel$collectServiceFlows$4(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OutdoorRunViewModel$collectServiceFlows$5(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OutdoorRunViewModel$collectServiceFlows$6(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Triple<Integer, String, String> computeGoalDisplay() {
        String formatSpeed;
        MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
        MyRunningGoalStore.RunType runType = MyRunningGoalStore.RunType.OUTDOOR;
        Pair<Integer, Integer> load = myRunningGoalStore.load(runType);
        if (load == null) {
            return new Triple<>(0, null, null);
        }
        if (load.getFirst().intValue() != 3) {
            Integer computeGoalProgressPercent = myRunningGoalStore.computeGoalProgressPercent(runType, this.mTotalDis, this.mTotalTime, this.totalConsumptionKcal);
            return new Triple<>(Integer.valueOf(computeGoalProgressPercent != null ? computeGoalProgressPercent.intValue() : 0), null, null);
        }
        double d = this.mTotalDis;
        String str = "--";
        String formatSpeed2 = d >= 10.0d ? Utils.formatSpeed((this.mTotalTime / 60.0d) / (d / 1000.0d)) : "--";
        Intrinsics.checkNotNull(formatSpeed2);
        Double fastestPaceMinPerKmFromStoredPoints = getFastestPaceMinPerKmFromStoredPoints();
        if (fastestPaceMinPerKmFromStoredPoints != null && (formatSpeed = Utils.formatSpeed(fastestPaceMinPerKmFromStoredPoints.doubleValue())) != null) {
            str = formatSpeed;
        }
        return new Triple<>(0, formatSpeed2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String formatPauseTime(long remainingSeconds) {
        long coerceAtLeast = RangesKt.coerceAtLeast(remainingSeconds, 0L);
        long j = 60;
        long j2 = coerceAtLeast / j;
        long j3 = coerceAtLeast % j;
        StringBuilder sb = new StringBuilder();
        if (j2 > 0) {
            sb.append(j2);
            sb.append("分");
        }
        if (j3 > 0) {
            sb.append(j3);
            sb.append("秒");
        }
        int length = sb.length();
        CharSequence charSequence = sb;
        if (length == 0) {
            charSequence = "0秒";
        }
        return charSequence.toString();
    }

    private final Double getFastestPaceMinPerKmFromStoredPoints() {
        try {
            List<MyLocation> locationList = SportRecordManager.getInstance().getLocationList();
            Intrinsics.checkNotNull(locationList);
            return SequencesKt.minOrNull(SequencesKt.filter(SequencesKt.map(SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(locationList), new Function1<MyLocation, Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$getFastestPaceMinPerKmFromStoredPoints$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(MyLocation myLocation) {
                    return Boolean.valueOf(myLocation.getType() != -1);
                }
            }), new Function1<MyLocation, Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$getFastestPaceMinPerKmFromStoredPoints$2
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(MyLocation myLocation) {
                    return Boolean.valueOf(myLocation.getTotalTime() > 0 && myLocation.getTotalDis() > 0.0d);
                }
            }), new Function1<MyLocation, Double>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$getFastestPaceMinPerKmFromStoredPoints$3
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Double invoke(MyLocation myLocation) {
                    return Double.valueOf(myLocation.getSpeed());
                }
            }), new Function1<Double, Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$getFastestPaceMinPerKmFromStoredPoints$4
                @NotNull
                public final Boolean invoke(double d) {
                    return Boolean.valueOf(d > 0.0d && d <= 10000.0d);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Double d) {
                    return invoke(d.doubleValue());
                }
            }));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleUploadFailed() {
        Application application = getApplication();
        Pair pair = Utils.isNetworkConnected(application) ^ true ? TuplesKt.to(application.getString(R.string.title_run_network_failure), application.getString(R.string.msg_save_local)) : TuplesKt.to(application.getString(R.string.title_due_run_failure), application.getString(R.string.txt_upload_fail));
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(str2);
        sendEvent(new RunEvent.ShowUploadFailed(str, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestEmitSenseDataThenUpload() {
        CommonApiManager.INSTANCE.getEmitSenseData(new Function2<String, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$requestEmitSenseDataThenUpload$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                invoke(str, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable String str, int i) {
                Constant constant = Constant.INSTANCE;
                constant.setGeeToken(str);
                constant.setErrorCode(i);
                OutdoorRunViewModel.this.uploadToObs();
            }
        });
    }

    private final void requestStartTime() {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSystemTime(new HttpCallback<Long>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$requestStartTime$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable Long result) {
                if (result != null) {
                    SportRecordManager.getInstance().updateStartTime(result.longValue());
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveConsumptionSegment(long segmentStartSec, int totalKcal) {
        if (segmentStartSec < 0) {
            return;
        }
        long timestamp = SportRecordManager.getInstance().getTimestamp();
        if (timestamp == 0) {
            return;
        }
        RunConsumptionRecorder.record(getApplication(), timestamp, segmentStartSec, 0, totalKcal);
    }

    private final void saveStartPointToDb(boolean isRestart) {
        RunUiState value;
        RunUiState copy;
        RunUiState copy2;
        if (isRestart) {
            try {
                MyLocation location = SportRecordManager.getInstance().getLocation(null, false);
                if (location != null) {
                    SWLatLng sWLatLng = new SWLatLng(location.getgLat(), location.getgLng(), location.getLat(), location.getLng());
                    MutableStateFlow<RunUiState> mutableStateFlow = this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                        copy = r2.copy((r38 & 1) != 0 ? r2.distance : null, (r38 & 2) != 0 ? r2.time : null, (r38 & 4) != 0 ? r2.pace : null, (r38 & 8) != 0 ? r2.avgStep : 0L, (r38 & 16) != 0 ? r2.paceState : 0, (r38 & 32) != 0 ? r2.stepState : 0, (r38 & 64) != 0 ? r2.gpsLevel : 0, (r38 & 128) != 0 ? r2.pauseRemaining : null, (r38 & 256) != 0 ? r2.isRunning : false, (r38 & 512) != 0 ? r2.isPaused : false, (r38 & 1024) != 0 ? r2.isFinished : false, (r38 & 2048) != 0 ? r2.startPoint : sWLatLng, (r38 & 4096) != 0 ? r2.myLocation : null, (r38 & 8192) != 0 ? r2.inArea : false, (r38 & 16384) != 0 ? r2.goalProgressPercent : 0, (r38 & 32768) != 0 ? r2.goalAvgPaceStr : null, (r38 & 65536) != 0 ? r2.goalFastestPaceStr : null, (r38 & 131072) != 0 ? r2.goalRemainingStr : null, (r38 & 262144) != 0 ? value.consumptionKcal : 0);
                    } while (!mutableStateFlow.compareAndSet(value, copy));
                    return;
                }
                return;
            } catch (DbException e) {
                AppExtendKt.log("中断恢复读取起点异常");
                e.printStackTrace();
                return;
            }
        }
        MyLocation myLocation = (MyLocation) GsonUtil.getInstance().fromJson(this.mStartPointStr, MyLocation.class);
        if (myLocation == null) {
            AppExtendKt.log("起点错误");
            sendEvent(new RunEvent.ShowWarning("起点数据异常"));
            return;
        }
        SWLatLng sWLatLng2 = new SWLatLng(myLocation.getgLat(), myLocation.getgLng(), myLocation.getLat(), myLocation.getLng());
        MutableStateFlow<RunUiState> mutableStateFlow2 = this._uiState;
        while (true) {
            RunUiState value2 = mutableStateFlow2.getValue();
            MutableStateFlow<RunUiState> mutableStateFlow3 = mutableStateFlow2;
            copy2 = r3.copy((r38 & 1) != 0 ? r3.distance : null, (r38 & 2) != 0 ? r3.time : null, (r38 & 4) != 0 ? r3.pace : null, (r38 & 8) != 0 ? r3.avgStep : 0L, (r38 & 16) != 0 ? r3.paceState : 0, (r38 & 32) != 0 ? r3.stepState : 0, (r38 & 64) != 0 ? r3.gpsLevel : 0, (r38 & 128) != 0 ? r3.pauseRemaining : null, (r38 & 256) != 0 ? r3.isRunning : false, (r38 & 512) != 0 ? r3.isPaused : false, (r38 & 1024) != 0 ? r3.isFinished : false, (r38 & 2048) != 0 ? r3.startPoint : sWLatLng2, (r38 & 4096) != 0 ? r3.myLocation : null, (r38 & 8192) != 0 ? r3.inArea : false, (r38 & 16384) != 0 ? r3.goalProgressPercent : 0, (r38 & 32768) != 0 ? r3.goalAvgPaceStr : null, (r38 & 65536) != 0 ? r3.goalFastestPaceStr : null, (r38 & 131072) != 0 ? r3.goalRemainingStr : null, (r38 & 262144) != 0 ? value2.consumptionKcal : 0);
            if (mutableStateFlow3.compareAndSet(value2, copy2)) {
                break;
            } else {
                mutableStateFlow2 = mutableStateFlow3;
            }
        }
        myLocation.setFlag(SportRecordManager.getInstance().getTimestamp());
        try {
            Utils.getDb().saveBindingId(myLocation);
        } catch (DbException e2) {
            e2.printStackTrace();
        }
        MapLogKt.getCity(getApplication(), myLocation.getgLat(), myLocation.getgLng(), new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$saveStartPointToDb$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
                SportRecordManager sportRecordManager = SportRecordManager.getInstance();
                if (str == null) {
                    str = "";
                }
                sportRecordManager.setAddress(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendEvent(RunEvent event) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OutdoorRunViewModel$sendEvent$1(this, event, null), 3, null);
    }

    private final void startUpload() {
        if (!Utils.isNetworkConnected(getApplication())) {
            Application application = getApplication();
            String string = application.getString(R.string.title_run_network_failure);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = application.getString(R.string.msg_save_local);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            sendEvent(new RunEvent.ShowUploadFailed(string, string2));
            return;
        }
        this.mUploadCount = 0;
        long timestamp = SportRecordManager.getInstance().getTimestamp();
        if (timestamp != 0 && this.lastConsumptionTime >= 0) {
            RunConsumptionRecorder.recordBlocking(getApplication(), timestamp, this.lastConsumptionTime, 0, (int) this.totalConsumptionKcal);
        }
        sendEvent(new RunEvent.ShowUploadDialog(0));
        this.uploadHelper.checkTimeAndUpload(new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$startUpload$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                OutdoorRunViewModel.this.requestEmitSenseDataThenUpload();
            }
        }, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$startUpload$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                OutdoorRunViewModel.this.sendEvent(new RunEvent.ShowNetworkTimeError("请修改为准确的北京时间后再上传"));
            }
        }, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$startUpload$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                OutdoorRunViewModel.this.handleUploadFailed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<String, String> throttlePaceGoalDisplay(String avgPace, String fastestPace) {
        if (avgPace == null) {
            return new Pair<>(avgPace, fastestPace);
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.lastPaceGoalDisplayUpdateTime;
        if (j != 0 && currentTimeMillis - j < 10000) {
            return new Pair<>(this._uiState.getValue().getGoalAvgPaceStr(), this._uiState.getValue().getGoalFastestPaceStr());
        }
        this.lastPaceGoalDisplayUpdateTime = currentTimeMillis;
        return new Pair<>(avgPace, fastestPace);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateNotification() {
        String distance = this._uiState.getValue().getDistance();
        this.serviceHelper.updateNotification(this._uiState.getValue().getTime(), distance, this._uiState.getValue().getPace());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadRecord(final UploadFormatEntity entity) {
        this.mUploadCount++;
        this.uploadHelper.uploadToServer(entity, new Function1<GetDrawChanceBean, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$uploadRecord$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GetDrawChanceBean getDrawChanceBean) {
                invoke2(getDrawChanceBean);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable GetDrawChanceBean getDrawChanceBean) {
                RunRecordHelper runRecordHelper;
                int id = SportRecordManager.getInstance().getId();
                runRecordHelper = OutdoorRunViewModel.this.recordHelper;
                runRecordHelper.removeSportRecord();
                OutdoorRunViewModel.this.sendEvent(RunEvent.DismissUploadDialog.INSTANCE);
                OutdoorRunViewModel.this.sendEvent(new RunEvent.NavigateToDetail(6, id, entity.getUuid(), getDrawChanceBean));
                OutdoorRunViewModel.this.sendEvent(RunEvent.FinishActivity.INSTANCE);
            }
        }, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$uploadRecord$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                RunRecordHelper runRecordHelper;
                runRecordHelper = OutdoorRunViewModel.this.recordHelper;
                runRecordHelper.removeSportRecord();
                OutdoorRunViewModel.this.sendEvent(RunEvent.DismissUploadDialog.INSTANCE);
                OutdoorRunViewModel.this.sendEvent(RunEvent.NavigateToHistory.INSTANCE);
                OutdoorRunViewModel.this.sendEvent(RunEvent.FinishActivity.INSTANCE);
            }
        }, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$uploadRecord$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                OutdoorRunViewModel.this.handleUploadFailed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadToObs() {
        Pair<UploadFormatEntity, RunDataEntity> buildUploadData = this.uploadHelper.buildUploadData(getApplication(), 6, this.mTotalTime, this.mTotalDis);
        if (buildUploadData == null) {
            handleUploadFailed();
            return;
        }
        final UploadFormatEntity component1 = buildUploadData.component1();
        this.uploadHelper.uploadObs(DateUtil.INSTANCE.dateFormat(DateUtil.FORMAT_TYPE_YMDH, component1.getStartTime()), buildUploadData.component2(), new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$uploadToObs$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                OutdoorRunViewModel.this.uploadRecord(component1);
            }
        }, new Function2<String, String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$uploadToObs$2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                invoke2(str, str2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 1>");
                OutdoorRunViewModel.this.handleUploadFailed();
            }
        });
    }

    public final void finishRun(boolean needUpload) {
        RunUiState value;
        RunUiState copy;
        if (this._uiState.getValue().isFinished()) {
            return;
        }
        MutableStateFlow<RunUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            copy = r3.copy((r38 & 1) != 0 ? r3.distance : null, (r38 & 2) != 0 ? r3.time : null, (r38 & 4) != 0 ? r3.pace : null, (r38 & 8) != 0 ? r3.avgStep : 0L, (r38 & 16) != 0 ? r3.paceState : 0, (r38 & 32) != 0 ? r3.stepState : 0, (r38 & 64) != 0 ? r3.gpsLevel : 0, (r38 & 128) != 0 ? r3.pauseRemaining : null, (r38 & 256) != 0 ? r3.isRunning : false, (r38 & 512) != 0 ? r3.isPaused : false, (r38 & 1024) != 0 ? r3.isFinished : true, (r38 & 2048) != 0 ? r3.startPoint : null, (r38 & 4096) != 0 ? r3.myLocation : null, (r38 & 8192) != 0 ? r3.inArea : false, (r38 & 16384) != 0 ? r3.goalProgressPercent : 0, (r38 & 32768) != 0 ? r3.goalAvgPaceStr : null, (r38 & 65536) != 0 ? r3.goalFastestPaceStr : null, (r38 & 131072) != 0 ? r3.goalRemainingStr : null, (r38 & 262144) != 0 ? value.consumptionKcal : 0);
        } while (!mutableStateFlow.compareAndSet(value, copy));
        sendEvent(new RunEvent.Vibrate(1));
        sendEvent(new RunEvent.Voice(VoiceAction.RunFinish.INSTANCE));
        if (this.mTotalTime <= Constant.getMinRunTime() || this.mTotalDis < 100.0d) {
            this.recordHelper.removeSportRecord();
            this.serviceHelper.setFinish();
            this.serviceHelper.unbind();
            sendEvent(RunEvent.FinishActivity.INSTANCE);
            return;
        }
        this.recordHelper.updateStopTime();
        this.serviceHelper.setFinish();
        this.serviceHelper.setEndLeLapsData();
        this.serviceHelper.unbind();
        this.recordHelper.updateLastValidPoint(this.mTotalTime, this.mTotalDis);
        MyRunningGoalStore.INSTANCE.clear(MyRunningGoalStore.RunType.OUTDOOR);
        if (needUpload) {
            startUpload();
        }
    }

    @NotNull
    public final List<LocusSegment> getAllSegments() {
        return CollectionsKt.toList(this._allSegments);
    }

    @NotNull
    public final Flow<RunEvent> getEvents() {
        return this.events;
    }

    @NotNull
    public final SharedFlow<LocusSegment> getNewSegment() {
        return this.newSegment;
    }

    @NotNull
    public final StateFlow<RunUiState> getUiState() {
        return this.uiState;
    }

    public final boolean isSportComplete() {
        return this.mTotalDis >= 100.0d && this.mTotalTime > ((long) Constant.getMinRunTime());
    }

    public final void onAppResume() {
        this.serviceHelper.disableBackgroundLocation();
    }

    public final void onAppStop() {
        this.serviceHelper.enableBackgroundLocation();
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.serviceHelper.unbind();
        super.onCleared();
    }

    public final void onCountdownFinished() {
        this.lastPaceGoalDisplayUpdateTime = 0L;
        Pair<Long, Integer> lastConsumptionStateBlocking = RunConsumptionRecorder.getLastConsumptionStateBlocking(getApplication(), SportRecordManager.getInstance().getTimestamp());
        long longValue = lastConsumptionStateBlocking.component1().longValue();
        int intValue = lastConsumptionStateBlocking.component2().intValue();
        this.lastConsumptionTime = longValue;
        this.totalConsumptionKcal = intValue;
        requestStartTime();
        String str = this.mStartPointStr;
        boolean z = str == null || str.length() == 0;
        if (z) {
            this.serviceHelper.setRecovery();
        }
        saveStartPointToDb(z);
        this.serviceHelper.setValid();
        collectServiceFlows();
    }

    public final void requestFinish() {
        sendEvent(new RunEvent.ShowFinishConfirm(buildFinishTip(this.mTotalTime, this.mTotalDis)));
    }

    public final void retryUpload() {
        startUpload();
    }

    public final void startRun(@NotNull String startPoint) {
        RunUiState value;
        RunUiState copy;
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        this.mStartPointStr = startPoint;
        int init$default = RunRecordHelper.init$default(this.recordHelper, 6, 0, 100, 30, 0, null, 50, null);
        if (init$default == 3) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OutdoorRunViewModel$startRun$1(this, null), 3, null);
            return;
        }
        boolean z = init$default == 1;
        this.serviceHelper.bind(7, startPoint, z);
        MutableStateFlow<RunUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            copy = r5.copy((r38 & 1) != 0 ? r5.distance : null, (r38 & 2) != 0 ? r5.time : null, (r38 & 4) != 0 ? r5.pace : null, (r38 & 8) != 0 ? r5.avgStep : 0L, (r38 & 16) != 0 ? r5.paceState : 0, (r38 & 32) != 0 ? r5.stepState : 0, (r38 & 64) != 0 ? r5.gpsLevel : 0, (r38 & 128) != 0 ? r5.pauseRemaining : null, (r38 & 256) != 0 ? r5.isRunning : true, (r38 & 512) != 0 ? r5.isPaused : false, (r38 & 1024) != 0 ? r5.isFinished : false, (r38 & 2048) != 0 ? r5.startPoint : null, (r38 & 4096) != 0 ? r5.myLocation : null, (r38 & 8192) != 0 ? r5.inArea : false, (r38 & 16384) != 0 ? r5.goalProgressPercent : 0, (r38 & 32768) != 0 ? r5.goalAvgPaceStr : null, (r38 & 65536) != 0 ? r5.goalFastestPaceStr : null, (r38 & 131072) != 0 ? r5.goalRemainingStr : null, (r38 & 262144) != 0 ? value.consumptionKcal : 0);
        } while (!mutableStateFlow.compareAndSet(value, copy));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OutdoorRunViewModel$startRun$3(this, z, null), 3, null);
    }

    public final void togglePause() {
        RunUiState copy;
        boolean z = !this._uiState.getValue().isPaused();
        this.serviceHelper.setPause(z);
        MutableStateFlow<RunUiState> mutableStateFlow = this._uiState;
        while (true) {
            RunUiState value = mutableStateFlow.getValue();
            MutableStateFlow<RunUiState> mutableStateFlow2 = mutableStateFlow;
            copy = r2.copy((r38 & 1) != 0 ? r2.distance : null, (r38 & 2) != 0 ? r2.time : null, (r38 & 4) != 0 ? r2.pace : null, (r38 & 8) != 0 ? r2.avgStep : 0L, (r38 & 16) != 0 ? r2.paceState : 0, (r38 & 32) != 0 ? r2.stepState : 0, (r38 & 64) != 0 ? r2.gpsLevel : 0, (r38 & 128) != 0 ? r2.pauseRemaining : null, (r38 & 256) != 0 ? r2.isRunning : false, (r38 & 512) != 0 ? r2.isPaused : z, (r38 & 1024) != 0 ? r2.isFinished : false, (r38 & 2048) != 0 ? r2.startPoint : null, (r38 & 4096) != 0 ? r2.myLocation : null, (r38 & 8192) != 0 ? r2.inArea : false, (r38 & 16384) != 0 ? r2.goalProgressPercent : 0, (r38 & 32768) != 0 ? r2.goalAvgPaceStr : null, (r38 & 65536) != 0 ? r2.goalFastestPaceStr : null, (r38 & 131072) != 0 ? r2.goalRemainingStr : null, (r38 & 262144) != 0 ? value.consumptionKcal : 0);
            if (mutableStateFlow2.compareAndSet(value, copy)) {
                break;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
        sendEvent(new RunEvent.Voice(z ? VoiceAction.RunPause.INSTANCE : VoiceAction.RunResume.INSTANCE));
    }
}
