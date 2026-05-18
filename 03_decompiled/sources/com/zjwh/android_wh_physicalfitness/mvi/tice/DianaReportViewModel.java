package com.zjwh.android_wh_physicalfitness.mvi.tice;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.entity.DianaReportEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J0\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\t¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/tice/DianaReportViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "getHisPhysical", "Lkotlinx/coroutines/Job;", "uid", "", "physicalId", "successListener", "Lkotlin/Function1;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/DianaReportEntity;", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DianaReportViewModel extends ViewModel {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final Job getHisPhysical(int uid, int physicalId, @NotNull final Function1<? super List<DianaReportEntity>, Unit> successListener) {
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        return FlowKt.launchIn(CommonApiManager.INSTANCE.getHisPhysical(uid, physicalId, new HttpCallback<List<? extends DianaReportEntity>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tice.DianaReportViewModel$getHisPhysical$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends DianaReportEntity> list) {
                onSuccess2((List<DianaReportEntity>) list);
            }

            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<DianaReportEntity> result) {
                List mutableList;
                ArrayList<DianaReportEntity> arrayList = new ArrayList();
                if (result != null && (mutableList = CollectionsKt.toMutableList((Collection) result)) != null) {
                    Iterator it = mutableList.iterator();
                    while (it.hasNext()) {
                        arrayList.add((DianaReportEntity) it.next());
                    }
                }
                HashMap hashMap = new HashMap();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str = ((DianaReportEntity) it2.next()).todayFormat();
                    if (hashMap.keySet().contains(str)) {
                        Integer num = (Integer) hashMap.get(str);
                        if (num == null) {
                            num = 0;
                        }
                        Intrinsics.checkNotNull(num);
                        int intValue = num.intValue();
                        Intrinsics.checkNotNull(str);
                        hashMap.put(str, Integer.valueOf(intValue + 1));
                    } else {
                        Intrinsics.checkNotNull(str);
                        hashMap.put(str, 1);
                    }
                }
                for (DianaReportEntity dianaReportEntity : arrayList) {
                    String str2 = dianaReportEntity.todayFormat();
                    Intrinsics.checkNotNull(str2);
                    dianaReportEntity.setCustomScoreDate(str2);
                }
                successListener.invoke(arrayList);
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
