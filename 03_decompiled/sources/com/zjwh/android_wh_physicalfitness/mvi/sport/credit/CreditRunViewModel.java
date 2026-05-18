package com.zjwh.android_wh_physicalfitness.mvi.sport.credit;

import android.app.Application;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.reflect.TypeToken;
import com.umeng.analytics.pro.bm;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.sport.helper.PluginServiceHelper;
import com.zjwh.android_wh_physicalfitness.mvi.sport.helper.RunRecordHelper;
import com.zjwh.android_wh_physicalfitness.mvi.sport.helper.RunUploadHelper;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.LocusSegment;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.RunEvent;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.RunUiState;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.music.VoiceAction;
import com.zjwh.android_wh_physicalfitness.utils.sport.LocationAnalysisHelper;
import com.zjwh.android_wh_physicalfitness.utils.sport.LocationGeoFenceHelper;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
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

@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u00062\u0006\u0010@\u001a\u00020%H\u0002J\b\u0010A\u001a\u00020BH\u0002J\u000e\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u001cJ\u0010\u0010E\u001a\u00020\u001e2\u0006\u0010F\u001a\u00020\u0006H\u0002J\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\t0HJ\u000e\u0010I\u001a\n\u0012\u0004\u0012\u00020J\u0018\u00010HJ\u001c\u0010K\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c\u0018\u00010L2\u0006\u0010M\u001a\u00020\u001aJ\u001c\u0010N\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c\u0018\u00010L2\u0006\u0010M\u001a\u00020\u001aJ\u0006\u0010O\u001a\u00020\u001aJ\b\u0010P\u001a\u00020BH\u0002J\b\u0010Q\u001a\u00020BH\u0002J\u0006\u0010R\u001a\u00020\u001cJ\u0006\u0010S\u001a\u00020BJ\u0006\u0010T\u001a\u00020BJ\b\u0010U\u001a\u00020BH\u0014J\u0006\u0010V\u001a\u00020BJ\u0006\u0010W\u001a\u00020BJ\b\u0010X\u001a\u00020BH\u0002J\u0006\u0010Y\u001a\u00020BJ\b\u0010Z\u001a\u00020BH\u0002J\b\u0010[\u001a\u00020BH\u0002J\u0010\u0010\\\u001a\u00020B2\u0006\u0010]\u001a\u00020\fH\u0002JB\u0010^\u001a\u00020B2\u0006\u0010_\u001a\u00020\u001a2\u0006\u0010`\u001a\u00020\u001e2\b\u0010a\u001a\u0004\u0018\u00010\u001e2\b\u0010b\u001a\u0004\u0018\u00010\u001e2\u0006\u0010c\u001a\u00020\u001a2\u0006\u0010d\u001a\u00020\u001a2\u0006\u0010e\u001a\u00020\u001aJ\b\u0010f\u001a\u00020BH\u0002J\u0006\u0010g\u001a\u00020BJ\b\u0010h\u001a\u00020BH\u0002J\u0010\u0010i\u001a\u00020B2\u0006\u0010j\u001a\u00020kH\u0002J\b\u0010l\u001a\u00020BH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u001101¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006m"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/credit/CreditRunViewModel;", "Landroidx/lifecycle/AndroidViewModel;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "(Landroid/app/Application;)V", "PACE_VOICE_INTERVAL_MS", "", "_allSegments", "", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/LocusSegment;", "_events", "Lkotlinx/coroutines/channels/Channel;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "_newSegment", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunUiState;", "events", "Lkotlinx/coroutines/flow/Flow;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "lastLocation", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "lastPaceVoiceTime", "lastVoiceKm", "", "mAssessPass", "", "mFivePointsStr", "", "mPassCount", "mPolicy", "mRunes", "mServiceType", "mStartPointStr", "mTotalDis", "", "mTotalTime", "mUploadCount", "newSegment", "Lkotlinx/coroutines/flow/SharedFlow;", "getNewSegment", "()Lkotlinx/coroutines/flow/SharedFlow;", "recordHelper", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/helper/RunRecordHelper;", "serviceHelper", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/helper/PluginServiceHelper;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "uploadHelper", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/helper/RunUploadHelper;", "voiceCalories300Played", "voiceCalories600Played", "voiceGoalAchievedPlayed", "voiceGoalLast1KmPlayed", "voiceGoalLast500mPlayed", "voiceGoalOneThirdPlayed", "voiceGoalTwoThirdsPlayed", "buildFinishTip", "Landroid/text/SpannableString;", "totalTime", "totalDis", "collectServiceFlows", "", "finishRun", "needUpload", "formatPauseTime", "remainingSeconds", "getAllSegments", "", "getFivePointsList", "Lcom/zjwh/android_wh_physicalfitness/entity/database/FivePoint;", "getPassPointForRandom", "Lkotlin/Pair;", "fivePointId", "getPassPointForSequence", "getPolicy", "handleUploadFailed", "injectCreditHelpers", "isSportComplete", "onAppResume", "onAppStop", "onCleared", "onCountdownFinished", "requestFinish", "requestStartTime", "retryUpload", "saveFivePointsToDb", "saveStartPointToDb", "sendEvent", "event", "startRun", "serviceType", "startPoint", "fivePoints", "runes", bm.bw, "selDistance", "selMinRunTime", "startUpload", "togglePause", "updateNotification", "uploadRecord", "entity", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "uploadToObs", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreditRunViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreditRunViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/credit/CreditRunViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,499:1\n226#2,5:500\n226#2,5:505\n226#2,5:518\n226#2,5:523\n350#3,7:510\n1#4:517\n*S KotlinDebug\n*F\n+ 1 CreditRunViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/credit/CreditRunViewModel\n*L\n140#1:500,5\n185#1:505,5\n345#1:518,5\n356#1:523,5\n226#1:510,7\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CreditRunViewModel extends AndroidViewModel {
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

    @Nullable
    private MyLocation lastLocation;
    private long lastPaceVoiceTime;
    private int lastVoiceKm;
    private boolean mAssessPass;

    @Nullable
    private String mFivePointsStr;
    private int mPassCount;
    private int mPolicy;

    @Nullable
    private String mRunes;
    private int mServiceType;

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
    public CreditRunViewModel(@NotNull Application application) {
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
        this.mServiceType = 8;
        this.PACE_VOICE_INTERVAL_MS = 60000L;
    }

    private final SpannableString buildFinishTip(long totalTime, double totalDis) {
        int coerceAtMost;
        Application application = getApplication();
        String string = totalTime <= ((long) Constant.getMinRunTime()) ? application.getString(R.string.msg_finish_invalid) : totalDis < 100.0d ? application.getString(R.string.msg_finish_invalid_dis) : !isSportComplete() ? "未达成跑步条件" : application.getString(R.string.msg_finish_complete);
        Intrinsics.checkNotNull(string);
        String str = string + "上传后的数据我们将会存储，并提供给校方。";
        SpannableString spannableString = new SpannableString(str);
        if (!Intrinsics.areEqual(string, application.getString(R.string.msg_finish_complete)) && (coerceAtMost = RangesKt.coerceAtMost(8, str.length())) > 4) {
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(application, R.color.color_warning)), 4, coerceAtMost, 34);
        }
        return spannableString;
    }

    private final void collectServiceFlows() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreditRunViewModel$collectServiceFlows$1(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreditRunViewModel$collectServiceFlows$2(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreditRunViewModel$collectServiceFlows$3(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreditRunViewModel$collectServiceFlows$4(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreditRunViewModel$collectServiceFlows$5(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreditRunViewModel$collectServiceFlows$6(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreditRunViewModel$collectServiceFlows$7(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreditRunViewModel$collectServiceFlows$8(this, null), 3, null);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleUploadFailed() {
        sendEvent(new RunEvent.ShowUploadDialog(this.mUploadCount > 1 ? 2 : 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void injectCreditHelpers() {
        this.serviceHelper.setGeoFenceHelper(new LocationGeoFenceHelper(getApplication(), this.mServiceType));
        this.serviceHelper.setAnalysisHelper(new LocationAnalysisHelper());
    }

    private final void requestStartTime() {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSystemTime(new HttpCallback<Long>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$requestStartTime$1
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

    private final void saveFivePointsToDb() {
        String str = this.mFivePointsStr;
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            List list = (List) GsonUtil.getInstance().fromJson(this.mFivePointsStr, new TypeToken<List<? extends FivePoint>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$saveFivePointsToDb$list$1
            }.getType());
            if (list == null) {
                return;
            }
            long timestamp = SportRecordManager.getInstance().getTimestamp();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((FivePoint) it.next()).setFlag(timestamp);
            }
            Utils.getDb().saveBindingId(list);
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    private final void saveStartPointToDb() {
        RunUiState copy;
        MyLocation myLocation = (MyLocation) GsonUtil.getInstance().fromJson(this.mStartPointStr, MyLocation.class);
        if (myLocation == null) {
            AppExtendKt.log("起点错误");
            sendEvent(new RunEvent.ShowWarning("起点数据异常"));
            return;
        }
        SWLatLng sWLatLng = new SWLatLng(myLocation.getgLat(), myLocation.getgLng(), myLocation.getLat(), myLocation.getLng());
        MutableStateFlow<RunUiState> mutableStateFlow = this._uiState;
        while (true) {
            RunUiState value = mutableStateFlow.getValue();
            MutableStateFlow<RunUiState> mutableStateFlow2 = mutableStateFlow;
            copy = r3.copy((r38 & 1) != 0 ? r3.distance : null, (r38 & 2) != 0 ? r3.time : null, (r38 & 4) != 0 ? r3.pace : null, (r38 & 8) != 0 ? r3.avgStep : 0L, (r38 & 16) != 0 ? r3.paceState : 0, (r38 & 32) != 0 ? r3.stepState : 0, (r38 & 64) != 0 ? r3.gpsLevel : 0, (r38 & 128) != 0 ? r3.pauseRemaining : null, (r38 & 256) != 0 ? r3.isRunning : false, (r38 & 512) != 0 ? r3.isPaused : false, (r38 & 1024) != 0 ? r3.isFinished : false, (r38 & 2048) != 0 ? r3.startPoint : sWLatLng, (r38 & 4096) != 0 ? r3.myLocation : null, (r38 & 8192) != 0 ? r3.inArea : false, (r38 & 16384) != 0 ? r3.goalProgressPercent : 0, (r38 & 32768) != 0 ? r3.goalAvgPaceStr : null, (r38 & 65536) != 0 ? r3.goalFastestPaceStr : null, (r38 & 131072) != 0 ? r3.goalRemainingStr : null, (r38 & 262144) != 0 ? value.consumptionKcal : 0);
            if (mutableStateFlow2.compareAndSet(value, copy)) {
                myLocation.setFlag(SportRecordManager.getInstance().getTimestamp());
                try {
                    Utils.getDb().saveBindingId(myLocation);
                    return;
                } catch (DbException e) {
                    e.printStackTrace();
                    return;
                }
            }
            mutableStateFlow = mutableStateFlow2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendEvent(RunEvent event) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreditRunViewModel$sendEvent$1(this, event, null), 3, null);
    }

    private final void startUpload() {
        if (!Utils.isNetworkConnected(getApplication())) {
            sendEvent(new RunEvent.ShowUploadDialog(2));
            return;
        }
        this.mUploadCount = 0;
        sendEvent(new RunEvent.ShowUploadDialog(0));
        this.uploadHelper.checkTimeAndUpload(new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$startUpload$1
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
                CreditRunViewModel.this.uploadToObs();
            }
        }, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$startUpload$2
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
                CreditRunViewModel.this.sendEvent(new RunEvent.ShowNetworkTimeError("请修改为准确的北京时间后再上传"));
            }
        }, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$startUpload$3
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
                CreditRunViewModel.this.handleUploadFailed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateNotification() {
        String distance = this._uiState.getValue().getDistance();
        this.serviceHelper.updateNotification(this._uiState.getValue().getTime(), distance, this._uiState.getValue().getPace());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadRecord(final UploadFormatEntity entity) {
        this.mUploadCount++;
        this.uploadHelper.uploadToServer(entity, new Function1<GetDrawChanceBean, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$uploadRecord$1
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
                runRecordHelper = CreditRunViewModel.this.recordHelper;
                runRecordHelper.removeSportRecord();
                CreditRunViewModel.this.sendEvent(RunEvent.DismissUploadDialog.INSTANCE);
                if (entity.getFaceCheck() == 2) {
                    CreditRunViewModel.this.sendEvent(new RunEvent.ShowWarning("人脸验证未通过，本次成绩不达标"));
                }
                CreditRunViewModel.this.sendEvent(new RunEvent.NavigateToDetail(1, id, entity.getUuid(), getDrawChanceBean));
                CreditRunViewModel.this.sendEvent(RunEvent.FinishActivity.INSTANCE);
            }
        }, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$uploadRecord$2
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
                runRecordHelper = CreditRunViewModel.this.recordHelper;
                runRecordHelper.removeSportRecord();
                CreditRunViewModel.this.sendEvent(RunEvent.DismissUploadDialog.INSTANCE);
                CreditRunViewModel.this.sendEvent(RunEvent.NavigateToHistory.INSTANCE);
                CreditRunViewModel.this.sendEvent(RunEvent.FinishActivity.INSTANCE);
            }
        }, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$uploadRecord$3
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
                CreditRunViewModel.this.handleUploadFailed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadToObs() {
        Pair<UploadFormatEntity, RunDataEntity> buildUploadData = this.uploadHelper.buildUploadData(getApplication(), 1, this.mTotalTime, this.mTotalDis);
        if (buildUploadData == null) {
            handleUploadFailed();
            return;
        }
        final UploadFormatEntity component1 = buildUploadData.component1();
        this.uploadHelper.uploadObs(DateUtil.INSTANCE.dateFormat(DateUtil.FORMAT_TYPE_YMDH, component1.getStartTime()), buildUploadData.component2(), new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$uploadToObs$1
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
                CreditRunViewModel.this.uploadRecord(component1);
            }
        }, new Function2<String, String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$uploadToObs$2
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
                CreditRunViewModel.this.handleUploadFailed();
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
        if (this.mTotalTime <= Constant.getMinRunTime()) {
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
        sendEvent(new RunEvent.Voice(VoiceAction.RunFinish.INSTANCE));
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

    @Nullable
    public final List<FivePoint> getFivePointsList() {
        String str = this.mFivePointsStr;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            return (List) GsonUtil.getInstance().fromJson(this.mFivePointsStr, new TypeToken<List<? extends FivePoint>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$getFivePointsList$1
            }.getType());
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public final SharedFlow<LocusSegment> getNewSegment() {
        return this.newSegment;
    }

    @Nullable
    public final Pair<Integer, Boolean> getPassPointForRandom(int fivePointId) {
        List<FivePoint> fivePointsList = getFivePointsList();
        if (fivePointsList == null) {
            return null;
        }
        Iterator<FivePoint> it = fivePointsList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().getId() == fivePointId) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(i), Boolean.valueOf(fivePointsList.get(i).getIsFixed() == 1));
    }

    @Nullable
    public final Pair<Integer, Boolean> getPassPointForSequence(int fivePointId) {
        if (fivePointId < 1 || fivePointId > 5) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(fivePointId), Boolean.valueOf(fivePointId == 5));
    }

    /* renamed from: getPolicy, reason: from getter */
    public final int getMPolicy() {
        return this.mPolicy;
    }

    @NotNull
    public final StateFlow<RunUiState> getUiState() {
        return this.uiState;
    }

    public final boolean isSportComplete() {
        if (this.mTotalDis < 100.0d || this.mTotalTime <= Constant.getMinRunTime()) {
            return false;
        }
        int i = this.mPolicy;
        if (i != 0) {
            if (i == 1) {
                return this.mAssessPass;
            }
            if (i != 2 && this.mPassCount < 2 && !this.mAssessPass) {
                return false;
            }
        } else if (this.mPassCount < 2 && !this.mAssessPass) {
            return false;
        }
        return true;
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
        requestStartTime();
        saveStartPointToDb();
        saveFivePointsToDb();
        this.serviceHelper.setValid();
        collectServiceFlows();
        sendEvent(new RunEvent.Voice(VoiceAction.RunStart.INSTANCE));
    }

    public final void requestFinish() {
        sendEvent(new RunEvent.ShowFinishConfirm(buildFinishTip(this.mTotalTime, this.mTotalDis)));
    }

    public final void retryUpload() {
        startUpload();
    }

    public final void startRun(int serviceType, @NotNull String startPoint, @Nullable String fivePoints, @Nullable String runes, int policy, int selDistance, int selMinRunTime) {
        RunUiState value;
        RunUiState copy;
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        this.mStartPointStr = startPoint;
        this.mFivePointsStr = fivePoints;
        this.mRunes = runes;
        this.mPolicy = policy;
        this.mServiceType = serviceType;
        int init$default = RunRecordHelper.init$default(this.recordHelper, 1, 0, Integer.valueOf(selDistance), Integer.valueOf(selMinRunTime), policy, runes == null ? "" : runes, 2, null);
        if (init$default == 3) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreditRunViewModel$startRun$1(this, null), 3, null);
            return;
        }
        boolean z = init$default == 1;
        this.serviceHelper.bind(serviceType, startPoint, z, fivePoints, runes, policy);
        MutableStateFlow<RunUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            copy = r10.copy((r38 & 1) != 0 ? r10.distance : null, (r38 & 2) != 0 ? r10.time : null, (r38 & 4) != 0 ? r10.pace : null, (r38 & 8) != 0 ? r10.avgStep : 0L, (r38 & 16) != 0 ? r10.paceState : 0, (r38 & 32) != 0 ? r10.stepState : 0, (r38 & 64) != 0 ? r10.gpsLevel : 0, (r38 & 128) != 0 ? r10.pauseRemaining : null, (r38 & 256) != 0 ? r10.isRunning : true, (r38 & 512) != 0 ? r10.isPaused : false, (r38 & 1024) != 0 ? r10.isFinished : false, (r38 & 2048) != 0 ? r10.startPoint : null, (r38 & 4096) != 0 ? r10.myLocation : null, (r38 & 8192) != 0 ? r10.inArea : false, (r38 & 16384) != 0 ? r10.goalProgressPercent : 0, (r38 & 32768) != 0 ? r10.goalAvgPaceStr : null, (r38 & 65536) != 0 ? r10.goalFastestPaceStr : null, (r38 & 131072) != 0 ? r10.goalRemainingStr : null, (r38 & 262144) != 0 ? value.consumptionKcal : 0);
        } while (!mutableStateFlow.compareAndSet(value, copy));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreditRunViewModel$startRun$3(this, z, null), 3, null);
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
