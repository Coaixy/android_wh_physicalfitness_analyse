package com.zjwh.android_wh_physicalfitness.mvi.dynamic;

import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicBean;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicListTO;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityContract;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\u000b\u001a\u00020\u00052\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivityPImpl$getDynamicList$callback$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicBean;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDynamicDetailActivityPImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicDetailActivityPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivityPImpl$getDynamicList$callback$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,118:1\n1549#2:119\n1620#2,3:120\n*S KotlinDebug\n*F\n+ 1 DynamicDetailActivityPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivityPImpl$getDynamicList$callback$1\n*L\n88#1:119\n88#1:120,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DynamicDetailActivityPImpl$getDynamicList$callback$1 implements HttpCallback<List<? extends DynamicBean>> {
    final /* synthetic */ DynamicDetailActivityPImpl this$0;

    public DynamicDetailActivityPImpl$getDynamicList$callback$1(DynamicDetailActivityPImpl dynamicDetailActivityPImpl) {
        this.this$0 = dynamicDetailActivityPImpl;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable List<? extends DynamicBean> result) {
        int i;
        Object obj;
        List<? extends DynamicBean> list = result;
        if (list == null || list.isEmpty()) {
            this.this$0.mHasMore = false;
            return;
        }
        ArrayList<DynamicListTO> arrayList = new ArrayList<>();
        List<? extends DynamicBean> list2 = result;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (DynamicBean dynamicBean : list2) {
            arrayList2.add(Boolean.valueOf(arrayList.add(new DynamicListTO(dynamicBean.getId(), dynamicBean.getItemType() == 1 ? 2 : dynamicBean.getDynamicType()))));
        }
        DynamicDetailActivityPImpl dynamicDetailActivityPImpl = this.this$0;
        i = dynamicDetailActivityPImpl.mPageNum;
        dynamicDetailActivityPImpl.mPageNum = i + 1;
        this.this$0.mHasMore = result.size() >= 20;
        obj = ((BasePImpl) this.this$0).mView;
        DynamicDetailActivityContract.IView iView = (DynamicDetailActivityContract.IView) obj;
        if (iView != null) {
            iView.showData(arrayList);
        }
        this.this$0.mLastDynamicId = result.get(result.size() - 1).getId();
    }
}
