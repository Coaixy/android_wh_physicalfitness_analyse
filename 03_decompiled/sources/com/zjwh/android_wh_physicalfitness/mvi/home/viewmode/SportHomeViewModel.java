package com.zjwh.android_wh_physicalfitness.mvi.home.viewmode;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.entity.SportHomeNoticeBean;
import com.zjwh.android_wh_physicalfitness.entity.ai.HomeAiStatus;
import com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig;
import com.zjwh.android_wh_physicalfitness.entity.homepage.HomeDataIndexBean;
import com.zjwh.android_wh_physicalfitness.entity.homepage.HomeRemind;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.model.RunCalendarModel;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.CalendarUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001c\u001a\u00020\u001dJ$\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020 2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001d0\"J\u0006\u0010$\u001a\u00020\u001dJ\u000e\u0010%\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 J/\u0010&\u001a\u00020\u001d2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010 ¢\u0006\u0002\u0010+J\u0006\u0010,\u001a\u00020\u001dJ\u000e\u0010-\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 R\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R(\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000eR\u001d\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00070\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012¨\u0006."}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/viewmode/SportHomeViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_homeDataIndex", "Landroidx/lifecycle/MutableLiveData;", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeDataIndexBean;", "_runHistoryConfig", "", "Lcom/zjwh/android_wh_physicalfitness/entity/config/RunHistoryConfig;", "mHomeDataIndex", "Landroidx/lifecycle/LiveData;", "getMHomeDataIndex", "()Landroidx/lifecycle/LiveData;", "setMHomeDataIndex", "(Landroidx/lifecycle/LiveData;)V", "mHomeRemind", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeRemind;", "getMHomeRemind", "()Landroidx/lifecycle/MutableLiveData;", "mRunHistoryConfig", "getMRunHistoryConfig", "setMRunHistoryConfig", "showSportHomeNotice", "Lcom/zjwh/android_wh_physicalfitness/entity/SportHomeNoticeBean;", "getShowSportHomeNotice", "sportSelect", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/HomeAiStatus;", "getSportSelect", "getAISportSelect", "", "getCurrentWeekCalendar", "type", "", "onSuccess", "Lkotlin/Function1;", "Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarModel;", "getHomeRemind", "getRunDataIndex", "getRunHistoryConfig", "startTime", "", br.f.h, "sid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "requestSportHomeNotice", "requestSportHomeNoticeClick", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportHomeViewModel extends ViewModel {

    @NotNull
    private final MutableLiveData<HomeDataIndexBean> _homeDataIndex;

    @NotNull
    private final MutableLiveData<List<RunHistoryConfig>> _runHistoryConfig;

    @NotNull
    private LiveData<HomeDataIndexBean> mHomeDataIndex;

    @NotNull
    private LiveData<List<RunHistoryConfig>> mRunHistoryConfig;

    @NotNull
    private final MutableLiveData<HomeAiStatus> sportSelect = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<HomeRemind> mHomeRemind = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<List<SportHomeNoticeBean>> showSportHomeNotice = new MutableLiveData<>();

    public SportHomeViewModel() {
        MutableLiveData<HomeDataIndexBean> mutableLiveData = new MutableLiveData<>();
        this._homeDataIndex = mutableLiveData;
        this.mHomeDataIndex = mutableLiveData;
        MutableLiveData<List<RunHistoryConfig>> mutableLiveData2 = new MutableLiveData<>();
        this._runHistoryConfig = mutableLiveData2;
        this.mRunHistoryConfig = mutableLiveData2;
    }

    public static /* synthetic */ void getCurrentWeekCalendar$default(SportHomeViewModel sportHomeViewModel, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        sportHomeViewModel.getCurrentWeekCalendar(i, function1);
    }

    public static /* synthetic */ void getRunHistoryConfig$default(SportHomeViewModel sportHomeViewModel, String str, String str2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        sportHomeViewModel.getRunHistoryConfig(str, str2, num);
    }

    public final void getAISportSelect() {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getAISportSelect(new HttpCallback<HomeAiStatus>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.viewmode.SportHomeViewModel$getAISportSelect$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable HomeAiStatus result) {
                if (result != null) {
                    SportHomeViewModel.this.getSportSelect().postValue(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void getCurrentWeekCalendar(int type, @NotNull final Function1<? super RunCalendarModel, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Pair<Long, Long> currentWeekTimeRange = CalendarUtils.INSTANCE.getCurrentWeekTimeRange();
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getCalendarList(currentWeekTimeRange.component1().longValue(), currentWeekTimeRange.component2().longValue(), type, new HttpCallback<RunCalendarModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.viewmode.SportHomeViewModel$getCurrentWeekCalendar$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable RunCalendarModel result) {
                if (result != null) {
                    onSuccess.invoke(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void getHomeRemind() {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getHomeRemind(new HttpCallback<HomeRemind>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.viewmode.SportHomeViewModel$getHomeRemind$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable HomeRemind result) {
                if (result != null) {
                    SportHomeViewModel.this.getMHomeRemind().postValue(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @NotNull
    public final LiveData<HomeDataIndexBean> getMHomeDataIndex() {
        return this.mHomeDataIndex;
    }

    @NotNull
    public final MutableLiveData<HomeRemind> getMHomeRemind() {
        return this.mHomeRemind;
    }

    @NotNull
    public final LiveData<List<RunHistoryConfig>> getMRunHistoryConfig() {
        return this.mRunHistoryConfig;
    }

    public final void getRunDataIndex(int type) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getRunDataIndex(type, new HttpCallback<HomeDataIndexBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.viewmode.SportHomeViewModel$getRunDataIndex$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "";
                }
                toastUtil.show(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable HomeDataIndexBean result) {
                MutableLiveData mutableLiveData;
                mutableLiveData = SportHomeViewModel.this._homeDataIndex;
                mutableLiveData.postValue(result);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void getRunHistoryConfig(@Nullable String startTime, @Nullable String endTime, @Nullable Integer sid) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getRunHistoryConfig(startTime, endTime, sid, new HttpCallback<List<? extends RunHistoryConfig>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.viewmode.SportHomeViewModel$getRunHistoryConfig$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "";
                }
                toastUtil.show(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends RunHistoryConfig> list) {
                onSuccess2((List<RunHistoryConfig>) list);
            }

            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<RunHistoryConfig> result) {
                MutableLiveData mutableLiveData;
                mutableLiveData = SportHomeViewModel.this._runHistoryConfig;
                mutableLiveData.postValue(result);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @NotNull
    public final MutableLiveData<List<SportHomeNoticeBean>> getShowSportHomeNotice() {
        return this.showSportHomeNotice;
    }

    @NotNull
    public final MutableLiveData<HomeAiStatus> getSportSelect() {
        return this.sportSelect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void requestSportHomeNotice() {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getPhysicalNotice(new HttpCallback<List<? extends SportHomeNoticeBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.viewmode.SportHomeViewModel$requestSportHomeNotice$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends SportHomeNoticeBean> list) {
                onSuccess2((List<SportHomeNoticeBean>) list);
            }

            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<SportHomeNoticeBean> result) {
                if (result != null) {
                    SportHomeViewModel.this.getShowSportHomeNotice().postValue(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void requestSportHomeNoticeClick(int type) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getPhysicalNoticeClick(type, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.viewmode.SportHomeViewModel$requestSportHomeNoticeClick$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void setMHomeDataIndex(@NotNull LiveData<HomeDataIndexBean> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<set-?>");
        this.mHomeDataIndex = liveData;
    }

    public final void setMRunHistoryConfig(@NotNull LiveData<List<RunHistoryConfig>> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<set-?>");
        this.mRunHistoryConfig = liveData;
    }
}
