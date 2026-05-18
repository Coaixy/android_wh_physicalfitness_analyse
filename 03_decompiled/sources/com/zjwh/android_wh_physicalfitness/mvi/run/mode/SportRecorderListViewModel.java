package com.zjwh.android_wh_physicalfitness.mvi.run.mode;

import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiSportRecordEntity;
import com.zjwh.android_wh_physicalfitness.entity.ai.RecordInfo;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportRecordListEntity;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportRecordPageParent;
import com.zjwh.android_wh_physicalfitness.entity.ai.VideoRecordEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014JE\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192-\u0010\u001a\u001a)\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0004\u0012\u00020\u00120\u001bJ \u0010\u001f\u001a\u00020\u00122\n\u0010 \u001a\u0006\u0012\u0002\b\u00030!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120#R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/SportRecorderListViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "lastItemEndTime", "", "pageIndex", "", "getPageIndex", "()I", "setPageIndex", "(I)V", "sportId", "getSportId", "setSportId", "sqlFromData", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/RecordInfo;", "deleteItem", "", "value", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/VideoRecordEntity;", "getFuseSportList", "smartRefreshLayout", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "isRefresh", "", "successListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "isPageOne", "selectFromSQL", "context", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "listListener", "Lkotlin/Function0;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportRecorderListViewModel extends ViewModel {
    private int sportId;
    private int pageIndex = 1;
    private long lastItemEndTime = -1;

    @NotNull
    private final List<RecordInfo> sqlFromData = new ArrayList();

    public final void deleteItem(@NotNull VideoRecordEntity value) {
        AiSportRecordEntity sqlDataModel;
        Intrinsics.checkNotNullParameter(value, "value");
        for (int size = this.sqlFromData.size(); -1 < size; size--) {
            if (size < this.sqlFromData.size() && (sqlDataModel = this.sqlFromData.get(size).getSqlDataModel()) != null && value.getIsUploadSuccess() && value.getTimeStamp() == sqlDataModel.getTimeStamp() && Intrinsics.areEqual(value.getUserId(), String.valueOf(sqlDataModel.getUserId()))) {
                this.sqlFromData.remove(size);
            }
        }
    }

    public final void getFuseSportList(@NotNull final SmartRefreshLayout smartRefreshLayout, final boolean isRefresh, @NotNull final Function2<? super Boolean, ? super List<RecordInfo>, Unit> successListener) {
        Intrinsics.checkNotNullParameter(smartRefreshLayout, "smartRefreshLayout");
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getAiSportRecorderList(this.sportId, 20, this.pageIndex, new HttpCallback<SportRecordPageParent>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.SportRecorderListViewModel$getFuseSportList$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                SmartRefreshLayout.this.finishRefresh();
                SmartRefreshLayout.this.finishLoadMore();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable SportRecordPageParent result) {
                List list;
                int intValue;
                List<SportRecordListEntity> list2;
                SmartRefreshLayout.this.finishRefresh();
                SmartRefreshLayout.this.finishLoadMore();
                ArrayList<RecordInfo> arrayList = new ArrayList();
                if (result != null && (list2 = result.getList()) != null) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        Iterator<T> it2 = ((SportRecordListEntity) it.next()).getRecordInfoList().iterator();
                        while (it2.hasNext()) {
                            arrayList.add((RecordInfo) it2.next());
                        }
                    }
                }
                SmartRefreshLayout.this.setNoMoreData(arrayList.size() < 2);
                if (isRefresh) {
                    this.lastItemEndTime = -1L;
                }
                if (!arrayList.isEmpty()) {
                    this.lastItemEndTime = ((RecordInfo) arrayList.get(CollectionsKt.getLastIndex(arrayList))).getScoreDate();
                }
                long currentTimeMillis = isRefresh ? System.currentTimeMillis() : this.lastItemEndTime;
                long scoreDate = arrayList.size() >= 2 ? ((RecordInfo) arrayList.get(CollectionsKt.getLastIndex(arrayList))).getScoreDate() : 0L;
                list = this.sqlFromData;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    long scoreDate2 = ((RecordInfo) obj).getScoreDate();
                    if (scoreDate <= scoreDate2 && scoreDate2 < currentTimeMillis) {
                        arrayList2.add(obj);
                    }
                }
                arrayList.addAll(arrayList2);
                CollectionsKt.sort(arrayList);
                HashMap hashMap = new HashMap();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    String str = ((RecordInfo) it3.next()).todayFormat();
                    if (hashMap.keySet().contains(str)) {
                        Integer num = (Integer) hashMap.get(str);
                        if (num == null) {
                            num = 0;
                        }
                        Intrinsics.checkNotNull(num);
                        int intValue2 = num.intValue();
                        Intrinsics.checkNotNull(str);
                        hashMap.put(str, Integer.valueOf(intValue2 + 1));
                    } else {
                        Intrinsics.checkNotNull(str);
                        hashMap.put(str, 1);
                    }
                }
                for (RecordInfo recordInfo : arrayList) {
                    String str2 = recordInfo.todayFormat();
                    Intrinsics.checkNotNull(str2);
                    recordInfo.setCustomScoreDate(str2);
                    Integer num2 = (Integer) hashMap.get(str2);
                    if (num2 == null) {
                        intValue = 0;
                    } else {
                        Intrinsics.checkNotNull(num2);
                        intValue = num2.intValue();
                    }
                    recordInfo.setCustomFrequency(intValue);
                }
                successListener.invoke(Boolean.valueOf(this.getPageIndex() == 1), arrayList);
                SportRecorderListViewModel sportRecorderListViewModel = this;
                sportRecorderListViewModel.setPageIndex(sportRecorderListViewModel.getPageIndex() + 1);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final int getSportId() {
        return this.sportId;
    }

    public final void selectFromSQL(@NotNull BaseActivity<?> context, @NotNull Function0<Unit> listListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listListener, "listListener");
        this.sqlFromData.clear();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(context), null, null, new SportRecorderListViewModel$selectFromSQL$1(context, this, listListener, null), 3, null);
    }

    public final void setPageIndex(int i) {
        this.pageIndex = i;
    }

    public final void setSportId(int i) {
        this.sportId = i;
    }
}
