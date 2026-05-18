package com.zjwh.android_wh_physicalfitness.mvi.tice;

import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.tice.GeneralBean3;
import com.zjwh.android_wh_physicalfitness.entity.tice.TiCeBookedList;
import com.zjwh.android_wh_physicalfitness.entity.tice.TiCeRoot3;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract3;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016J(\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00142\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002R\u0011\u0010\u0004\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCePresenter3;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract3$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract3$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract3$IView;)V", "getView", "()Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract3$IView;", "requestBooked", "", "physicalId", "", "requestBookingCancel", "recordId", "", "requestBookingClick", "selectedId", "transferList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/GeneralBean3;", "Lkotlin/collections/ArrayList;", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeRoot3;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTiCePresenter3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TiCePresenter3.kt\ncom/zjwh/android_wh_physicalfitness/mvi/tice/TiCePresenter3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1549#2:86\n1620#2,3:87\n*S KotlinDebug\n*F\n+ 1 TiCePresenter3.kt\ncom/zjwh/android_wh_physicalfitness/mvi/tice/TiCePresenter3\n*L\n25#1:86\n25#1:87,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TiCePresenter3 extends BasePImpl<TiCeContract3.IView> implements TiCeContract3.IPresenter {

    @NotNull
    private final TiCeContract3.IView view;

    public TiCePresenter3(@NotNull TiCeContract3.IView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayList<GeneralBean3> transferList(List<TiCeRoot3> list) {
        List<TiCeRoot3> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return new ArrayList<>();
        }
        IntRange indices = CollectionsKt.getIndices(list2);
        ArrayList<TiCeRoot3> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(list.get(((IntIterator) it).nextInt()));
        }
        ArrayList<GeneralBean3> arrayList2 = new ArrayList<>();
        for (TiCeRoot3 tiCeRoot3 : arrayList) {
            arrayList2.add(new GeneralBean3(String.valueOf(tiCeRoot3.getRecordDate()), tiCeRoot3.getItemList(), tiCeRoot3.getHasFinish()));
        }
        return arrayList2;
    }

    @NotNull
    public final TiCeContract3.IView getView() {
        return this.view;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract3.IPresenter
    public void requestBooked(long physicalId) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getPhysicalBookingStudent(physicalId, new HttpCallback<TiCeBookedList>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tice.TiCePresenter3$requestBooked$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                TiCePresenter3.this.getView().errorBooked();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable TiCeBookedList result) {
                ArrayList transferList;
                if (result != null) {
                    int recordCount = result.getRecordCount();
                    TiCePresenter3 tiCePresenter3 = TiCePresenter3.this;
                    TiCeContract3.IView view = tiCePresenter3.getView();
                    transferList = tiCePresenter3.transferList(result.getRecordList());
                    view.showBooked(transferList, recordCount);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract3.IPresenter
    public void requestBookingCancel(int recordId) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("recordId", recordId);
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getPhysicalBookingCancel(jSONObject2, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tice.TiCePresenter3$requestBookingCancel$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                TiCePresenter3.this.getView().refreshBookingCancel(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                TiCePresenter3.this.getView().refreshBooking();
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract3.IPresenter
    public void requestBookingClick(int selectedId) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("selectedId", selectedId);
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getPhysicalBookingClick(jSONObject2, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tice.TiCePresenter3$requestBookingClick$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                TiCePresenter3.this.getView().refreshBooking();
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
