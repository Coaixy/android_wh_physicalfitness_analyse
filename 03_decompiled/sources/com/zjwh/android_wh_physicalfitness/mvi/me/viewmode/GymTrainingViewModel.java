package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import android.graphics.Color;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cdo.oaps.ad.wrapper.BaseWrapper;
import com.haibin.calendarview.Calendar;
import com.zjwh.android_wh_physicalfitness.entity.CalendarItem;
import com.zjwh.android_wh_physicalfitness.entity.GymTrainingData;
import com.zjwh.android_wh_physicalfitness.entity.HomePageInfo;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u00102\u001a\u000203J\"\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\f\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J6\u00106\u001a2\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001308\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130807J\u001f\u00109\u001a\u0002032\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00132\u0006\u0010;\u001a\u00020\u0006¢\u0006\u0002\u0010<R \u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001d\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u000f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0011R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0011R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0011¨\u0006="}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/GymTrainingViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_calendarSchemes", "Landroidx/lifecycle/MutableLiveData;", "", "", "Lcom/haibin/calendarview/Calendar;", "_qualifiedDates", "", "Lcom/zjwh/android_wh_physicalfitness/entity/CalendarItem;", "_trainingDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/GymTrainingData;", "_trainingDetailError", "calendarSchemes", "Landroidx/lifecycle/LiveData;", "getCalendarSchemes", "()Landroidx/lifecycle/LiveData;", "mCurSid", "", "mSemesterBeginTime", "", "getMSemesterBeginTime", "()J", "setMSemesterBeginTime", "(J)V", "mSemesterEndTime", "getMSemesterEndTime", "setMSemesterEndTime", "mSemesterList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfo;", "getMSemesterList", "()Ljava/util/List;", "mSid", "getMSid", "()I", "setMSid", "(I)V", "mSname", "getMSname", "()Ljava/lang/String;", "setMSname", "(Ljava/lang/String;)V", "qualifiedDates", "getQualifiedDates", "trainingDetail", "getTrainingDetail", "trainingDetailError", "getTrainingDetailError", "addSemesterData", "", "generateCalendarScheme", "calendarList", "getCalendarRange", "Lkotlin/Pair;", "Lkotlin/Triple;", "getMonthTrainingData", "sid", "chooseDate", "(Ljava/lang/Integer;Ljava/lang/String;)V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGymTrainingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GymTrainingViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/GymTrainingViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,163:1\n1179#2,2:164\n1253#2,4:166\n*S KotlinDebug\n*F\n+ 1 GymTrainingViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/GymTrainingViewModel\n*L\n56#1:164,2\n56#1:166,4\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GymTrainingViewModel extends ViewModel {

    @NotNull
    private final MutableLiveData<Map<String, Calendar>> _calendarSchemes;

    @NotNull
    private final MutableLiveData<List<CalendarItem>> _qualifiedDates;

    @NotNull
    private final MutableLiveData<GymTrainingData> _trainingDetail;

    @NotNull
    private final MutableLiveData<String> _trainingDetailError;

    @NotNull
    private final LiveData<Map<String, Calendar>> calendarSchemes;
    private int mCurSid;
    private long mSemesterBeginTime;
    private long mSemesterEndTime;

    @NotNull
    private final List<SemesterInfo> mSemesterList;
    private int mSid;

    @NotNull
    private String mSname;

    @NotNull
    private final LiveData<List<CalendarItem>> qualifiedDates;

    @NotNull
    private final LiveData<GymTrainingData> trainingDetail;

    @NotNull
    private final LiveData<String> trainingDetailError;

    public GymTrainingViewModel() {
        MutableLiveData<GymTrainingData> mutableLiveData = new MutableLiveData<>();
        this._trainingDetail = mutableLiveData;
        this.trainingDetail = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this._trainingDetailError = mutableLiveData2;
        this.trainingDetailError = mutableLiveData2;
        MutableLiveData<List<CalendarItem>> mutableLiveData3 = new MutableLiveData<>();
        this._qualifiedDates = mutableLiveData3;
        this.qualifiedDates = mutableLiveData3;
        this.mSemesterList = new ArrayList();
        this.mSname = "";
        MutableLiveData<Map<String, Calendar>> mutableLiveData4 = new MutableLiveData<>();
        this._calendarSchemes = mutableLiveData4;
        this.calendarSchemes = mutableLiveData4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Calendar> generateCalendarScheme(List<CalendarItem> calendarList) {
        List<CalendarItem> list = calendarList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (CalendarItem calendarItem : list) {
            Triple<Integer, Integer, Integer> timestampToYMD = DateUtil.INSTANCE.timestampToYMD(calendarItem.getScoreDate());
            Calendar calendar = new Calendar();
            calendar.setYear(timestampToYMD.getFirst().intValue());
            calendar.setMonth(timestampToYMD.getSecond().intValue());
            calendar.setDay(timestampToYMD.getThird().intValue());
            calendar.setSchemeColor(calendarItem.getStatus() == 1 ? Color.parseColor("#00c18b") : Color.parseColor("#FC8333"));
            calendar.setScheme(BaseWrapper.ENTER_ID_SYSTEM_HELPER);
            Pair pair = TuplesKt.to(calendar.toString(), calendar);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public static /* synthetic */ void getMonthTrainingData$default(GymTrainingViewModel gymTrainingViewModel, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        gymTrainingViewModel.getMonthTrainingData(num, str);
    }

    public final void addSemesterData() {
        List<SemesterInfo> semesterInfo;
        SemesterInfo semesterInfo2 = new SemesterInfo();
        semesterInfo2.setSname("当前选择");
        semesterInfo2.setViewType(1);
        this.mSemesterList.add(semesterInfo2);
        SemesterInfo semesterInfo3 = new SemesterInfo();
        semesterInfo3.setSname("更多选择");
        semesterInfo3.setViewType(1);
        this.mSemesterList.add(semesterInfo3);
        SemesterInfo semesterInfo4 = new SemesterInfo();
        semesterInfo4.setSid(0);
        semesterInfo4.setSname("累计汇总");
        semesterInfo4.setViewType(2);
        HomePageInfo cacheHomePageInfo = CacheDataUtils.getCacheHomePageInfo();
        if (cacheHomePageInfo != null && (semesterInfo = cacheHomePageInfo.getSemesterInfo()) != null && semesterInfo.size() > 0) {
            SemesterInfo semesterInfo5 = semesterInfo.get(0);
            Intrinsics.checkNotNullExpressionValue(semesterInfo5, "get(...)");
            semesterInfo4 = semesterInfo5;
            this.mSid = semesterInfo4.getSid();
            String sname = semesterInfo4.getSname();
            Intrinsics.checkNotNullExpressionValue(sname, "getSname(...)");
            this.mSname = sname;
            this.mCurSid = semesterInfo4.getSid();
            this.mSemesterBeginTime = semesterInfo4.getStartDate();
            this.mSemesterEndTime = semesterInfo4.getEndDate();
            this.mSemesterList.addAll(semesterInfo);
        }
        this.mSemesterList.add(1, semesterInfo4);
    }

    @NotNull
    public final Pair<Triple<Integer, Integer, Integer>, Triple<Integer, Integer, Integer>> getCalendarRange() {
        DateUtil dateUtil = DateUtil.INSTANCE;
        Triple<Integer, Integer, Integer> timestampToYMD = dateUtil.timestampToYMD(this.mSemesterBeginTime);
        System.currentTimeMillis();
        Triple<Integer, Integer, Integer> timestampToYMD2 = dateUtil.timestampToYMD(this.mSemesterEndTime);
        return new Pair<>(new Triple(timestampToYMD.getFirst(), timestampToYMD.getSecond(), timestampToYMD.getThird()), new Triple(timestampToYMD2.getFirst(), timestampToYMD2.getSecond(), timestampToYMD2.getThird()));
    }

    @NotNull
    public final LiveData<Map<String, Calendar>> getCalendarSchemes() {
        return this.calendarSchemes;
    }

    public final long getMSemesterBeginTime() {
        return this.mSemesterBeginTime;
    }

    public final long getMSemesterEndTime() {
        return this.mSemesterEndTime;
    }

    @NotNull
    public final List<SemesterInfo> getMSemesterList() {
        return this.mSemesterList;
    }

    public final int getMSid() {
        return this.mSid;
    }

    @NotNull
    public final String getMSname() {
        return this.mSname;
    }

    public final void getMonthTrainingData(@Nullable Integer sid, @NotNull String chooseDate) {
        Intrinsics.checkNotNullParameter(chooseDate, "chooseDate");
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getGymTraining(sid != null ? sid.intValue() : this.mSid, chooseDate, new HttpCallback<GymTrainingData>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.GymTrainingViewModel$getMonthTrainingData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                MutableLiveData mutableLiveData;
                mutableLiveData = GymTrainingViewModel.this._trainingDetailError;
                if (message == null) {
                    message = "学期未配置任务";
                }
                mutableLiveData.setValue(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable GymTrainingData result) {
                MutableLiveData mutableLiveData;
                MutableLiveData mutableLiveData2;
                Map generateCalendarScheme;
                MutableLiveData mutableLiveData3;
                if (result != null) {
                    GymTrainingViewModel gymTrainingViewModel = GymTrainingViewModel.this;
                    mutableLiveData = gymTrainingViewModel._trainingDetail;
                    mutableLiveData.setValue(result);
                    mutableLiveData2 = gymTrainingViewModel._qualifiedDates;
                    mutableLiveData2.setValue(result.getCalendarList());
                    generateCalendarScheme = gymTrainingViewModel.generateCalendarScheme(result.getCalendarList());
                    mutableLiveData3 = gymTrainingViewModel._calendarSchemes;
                    mutableLiveData3.setValue(generateCalendarScheme);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @NotNull
    public final LiveData<List<CalendarItem>> getQualifiedDates() {
        return this.qualifiedDates;
    }

    @NotNull
    public final LiveData<GymTrainingData> getTrainingDetail() {
        return this.trainingDetail;
    }

    @NotNull
    public final LiveData<String> getTrainingDetailError() {
        return this.trainingDetailError;
    }

    public final void setMSemesterBeginTime(long j) {
        this.mSemesterBeginTime = j;
    }

    public final void setMSemesterEndTime(long j) {
        this.mSemesterEndTime = j;
    }

    public final void setMSid(int i) {
        this.mSid = i;
    }

    public final void setMSname(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mSname = str;
    }
}
