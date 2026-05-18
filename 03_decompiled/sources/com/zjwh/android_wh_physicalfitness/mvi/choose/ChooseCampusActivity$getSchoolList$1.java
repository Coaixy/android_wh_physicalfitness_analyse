package com.zjwh.android_wh_physicalfitness.mvi.choose;

import android.util.ArrayMap;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.adapter.SchoolListStickyAdapter;
import com.zjwh.android_wh_physicalfitness.entity.School;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import se.emilsjolander.stickylistheaders.StickyListHeadersAdapter;
import se.emilsjolander.stickylistheaders.StickyListHeadersListView;

@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/choose/ChooseCampusActivity$getSchoolList$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/School;", "onError", "", "code", "", "message", "", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ChooseCampusActivity$getSchoolList$1 implements HttpCallback<List<? extends School>> {
    final /* synthetic */ ChooseCampusActivity this$0;

    public ChooseCampusActivity$getSchoolList$1(ChooseCampusActivity chooseCampusActivity) {
        this.this$0 = chooseCampusActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        Utils.showNifty(this.this$0, message);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        this.this$0.dismissLoadingDialog();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable List<? extends School> result) {
        ArrayList arrayList;
        ArrayList arrayList2;
        StickyListHeadersAdapter stickyListHeadersAdapter;
        String alpha;
        String alpha2;
        this.this$0.schoolList = (ArrayList) result;
        arrayList = this.this$0.schoolList;
        if (arrayList != null) {
            ChooseCampusActivity chooseCampusActivity = this.this$0;
            chooseCampusActivity.sort();
            arrayList2 = chooseCampusActivity.schoolList;
            chooseCampusActivity.adapter = new SchoolListStickyAdapter(chooseCampusActivity, arrayList2);
            StickyListHeadersListView stickyListHeadersListView = ChooseCampusActivity.access$getBinding(chooseCampusActivity).schoolList;
            stickyListHeadersAdapter = chooseCampusActivity.adapter;
            stickyListHeadersListView.setAdapter(stickyListHeadersAdapter);
            chooseCampusActivity.alphaIndexer = new ArrayMap();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                alpha = chooseCampusActivity.getAlpha(((School) arrayList.get(i)).getFirstLetter());
                int i2 = i - 1;
                if (!Intrinsics.areEqual(i2 >= 0 ? chooseCampusActivity.getAlpha(((School) arrayList.get(i2)).getFirstLetter()) : PPSLabelView.Code, alpha)) {
                    alpha2 = chooseCampusActivity.getAlpha(((School) arrayList.get(i)).getFirstLetter());
                    Integer valueOf = Integer.valueOf(i);
                    ArrayMap arrayMap = chooseCampusActivity.alphaIndexer;
                    Intrinsics.checkNotNull(arrayMap);
                    arrayMap.put(alpha2, valueOf);
                }
            }
        }
    }
}
