package com.zjwh.android_wh_physicalfitness.mvi.tice;

import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.tice.GeneralBean;
import com.zjwh.android_wh_physicalfitness.entity.tice.TiCeBooking;
import com.zjwh.android_wh_physicalfitness.entity.tice.TiCeRoot;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract2;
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

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J&\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002R\u0011\u0010\u0004\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCePresenter2;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract2$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract2$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract2$IView;)V", "getView", "()Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract2$IView;", "requestBookingCancel", "", "recordId", "", "requestBookingClick", "selectedId", "requestBookingDate", "physicalId", "", "requestPhysical", "date", "", "transferList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/GeneralBean;", "Lkotlin/collections/ArrayList;", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeRoot;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTiCePresenter2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TiCePresenter2.kt\ncom/zjwh/android_wh_physicalfitness/mvi/tice/TiCePresenter2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1549#2:97\n1620#2,3:98\n1620#2,3:101\n*S KotlinDebug\n*F\n+ 1 TiCePresenter2.kt\ncom/zjwh/android_wh_physicalfitness/mvi/tice/TiCePresenter2\n*L\n24#1:97\n24#1:98,3\n25#1:101,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TiCePresenter2 extends BasePImpl<TiCeContract2.IView> implements TiCeContract2.IPresenter {

    @NotNull
    private final TiCeContract2.IView view;

    public TiCePresenter2(@NotNull TiCeContract2.IView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayList<GeneralBean> transferList(List<TiCeRoot> list) {
        IntRange indices = CollectionsKt.getIndices(list);
        ArrayList<TiCeRoot> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(list.get(((IntIterator) it).nextInt()));
        }
        ArrayList<GeneralBean> arrayList2 = new ArrayList<>();
        for (TiCeRoot tiCeRoot : arrayList) {
            arrayList2.add(new GeneralBean(tiCeRoot.getName(), tiCeRoot.getItemList()));
        }
        return arrayList2;
    }

    @NotNull
    public final TiCeContract2.IView getView() {
        return this.view;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract2.IPresenter
    public void requestBookingCancel(int recordId) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("recordId", recordId);
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getPhysicalBookingCancel(jSONObject2, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tice.TiCePresenter2$requestBookingCancel$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                TiCePresenter2.this.getView().errorBooking(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                TiCePresenter2.this.getView().refreshBookingCancel();
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract2.IPresenter
    public void requestBookingClick(int selectedId) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("selectedId", selectedId);
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getPhysicalBookingClick(jSONObject2, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tice.TiCePresenter2$requestBookingClick$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                TiCePresenter2.this.getView().errorBooking(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                TiCePresenter2.this.getView().refreshBookingClick(result);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract2.IPresenter
    public void requestBookingDate(long physicalId) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getBookingDate(physicalId, new HttpCallback<TiCeBooking>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tice.TiCePresenter2$requestBookingDate$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                TiCePresenter2.this.getView().errorBooking(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable TiCeBooking result) {
                if (result != null) {
                    TiCePresenter2.this.getView().showBookingDate(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract2.IPresenter
    public void requestPhysical(long physicalId, @NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getPhysicalBookingItem(physicalId, date, new HttpCallback<List<? extends TiCeRoot>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tice.TiCePresenter2$requestPhysical$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                TiCePresenter2.this.getView().errorPhysical();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends TiCeRoot> list) {
                onSuccess2((List<TiCeRoot>) list);
            }

            /* JADX WARN: Code restructure failed: missing block: B:2:0x0002, code lost:
            
                r2 = r1.this$0.transferList(r2);
             */
            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onSuccess2(@org.jetbrains.annotations.Nullable java.util.List<com.zjwh.android_wh_physicalfitness.entity.tice.TiCeRoot> r2) {
                /*
                    r1 = this;
                    if (r2 == 0) goto L13
                    com.zjwh.android_wh_physicalfitness.mvi.tice.TiCePresenter2 r0 = com.zjwh.android_wh_physicalfitness.mvi.tice.TiCePresenter2.this
                    java.util.ArrayList r2 = com.zjwh.android_wh_physicalfitness.mvi.tice.TiCePresenter2.access$transferList(r0, r2)
                    if (r2 == 0) goto L13
                    com.zjwh.android_wh_physicalfitness.mvi.tice.TiCePresenter2 r0 = com.zjwh.android_wh_physicalfitness.mvi.tice.TiCePresenter2.this
                    com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract2$IView r0 = r0.getView()
                    r0.showPhysical(r2)
                L13:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.tice.TiCePresenter2$requestPhysical$1.onSuccess2(java.util.List):void");
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
