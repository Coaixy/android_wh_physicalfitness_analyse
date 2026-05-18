package com.zjwh.android_wh_physicalfitness.mvi.home;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.entity.InterestLabelBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010\r\u001a\u00020\f2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011R'\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/InterestLabelViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "interestLabelList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/InterestLabelBean;", "getInterestLabelList", "()Landroidx/lifecycle/MutableLiveData;", "interestLabelList$delegate", "Lkotlin/Lazy;", "requestDataList", "", "uploadLabel", "labelList", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInterestLabelViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InterestLabelViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/InterestLabelViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n1855#2,2:40\n*S KotlinDebug\n*F\n+ 1 InterestLabelViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/InterestLabelViewModel\n*L\n32#1:40,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class InterestLabelViewModel extends ViewModel {

    /* renamed from: interestLabelList$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy interestLabelList = LazyKt.lazy(new Function0<MutableLiveData<List<? extends InterestLabelBean>>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.InterestLabelViewModel$interestLabelList$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MutableLiveData<List<? extends InterestLabelBean>> invoke() {
            return new MutableLiveData<>();
        }
    });

    @NotNull
    public final MutableLiveData<List<InterestLabelBean>> getInterestLabelList() {
        return (MutableLiveData) this.interestLabelList.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void requestDataList() {
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getInterestTagList(new HttpCallback<List<? extends InterestLabelBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.InterestLabelViewModel$requestDataList$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends InterestLabelBean> list) {
                onSuccess2((List<InterestLabelBean>) list);
            }

            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<InterestLabelBean> result) {
                InterestLabelViewModel.this.getInterestLabelList().setValue(result);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void uploadLabel(@NotNull HashSet<Integer> labelList) {
        Intrinsics.checkNotNullParameter(labelList, "labelList");
        if (labelList.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = labelList.iterator();
        while (it.hasNext()) {
            sb.append(((Number) it.next()).intValue());
            sb.append(",");
        }
        Intrinsics.checkNotNullExpressionValue(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        DiscoveryApiManager discoveryApiManager = DiscoveryApiManager.INSTANCE;
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        FlowKt.launchIn(DiscoveryApiManager.commitInterestTag$default(discoveryApiManager, sb2, null, 2, null), ViewModelKt.getViewModelScope(this));
    }
}
