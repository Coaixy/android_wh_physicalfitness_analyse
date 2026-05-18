package com.zjwh.android_wh_physicalfitness.mvi.roll;

import android.content.Context;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.rollcall.RollCallRecordBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallRecordContract;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0005J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0010H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/roll/RollCallRecordPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/roll/RollCallRecordContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/roll/RollCallRecordContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/roll/RollCallRecordContract$IView;)V", "mHasMoreItems", "", "mItems", "", "Lcom/zjwh/android_wh_physicalfitness/entity/rollcall/RollCallRecordBean;", "mPageNum", "", "getData", "", "weakReference", "Landroid/content/Context;", "loadMore", "context", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RollCallRecordPImpl extends BasePImpl<RollCallRecordContract.IView> implements RollCallRecordContract.IPresenter {

    @NotNull
    private final List<RollCallRecordBean> mItems;
    private boolean mHasMoreItems = true;
    private int mPageNum = 1;

    /* JADX WARN: Multi-variable type inference failed */
    public RollCallRecordPImpl(@Nullable RollCallRecordContract.IView iView) {
        this.mView = iView;
        this.mItems = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallRecordContract.IPresenter
    public void getData(@NotNull Context weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        RollCallRecordContract.IView iView = (RollCallRecordContract.IView) this.mView;
        if (iView != null) {
            iView.showPerData(this.mPageNum);
        }
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getRollCallRecordList(this.mPageNum, new HttpCallback<List<? extends RollCallRecordBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallRecordPImpl$getData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                int i;
                Object obj;
                Object obj2;
                i = RollCallRecordPImpl.this.mPageNum;
                if (i == 1) {
                    obj2 = ((BasePImpl) RollCallRecordPImpl.this).mView;
                    RollCallRecordContract.IView iView2 = (RollCallRecordContract.IView) obj2;
                    if (iView2 != null) {
                        iView2.showFirstError(message);
                        return;
                    }
                    return;
                }
                obj = ((BasePImpl) RollCallRecordPImpl.this).mView;
                RollCallRecordContract.IView iView3 = (RollCallRecordContract.IView) obj;
                if (iView3 != null) {
                    iView3.showMoreError(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable List<? extends RollCallRecordBean> result) {
                List list;
                Object obj;
                Object obj2;
                boolean z;
                int i;
                List list2;
                Object obj3;
                int i2;
                Object obj4;
                List list3;
                List list4;
                Object obj5;
                if (result != null) {
                    i = RollCallRecordPImpl.this.mPageNum;
                    if (i != 1) {
                        list2 = RollCallRecordPImpl.this.mItems;
                        list2.addAll(result);
                        obj3 = ((BasePImpl) RollCallRecordPImpl.this).mView;
                        Intrinsics.checkNotNull(obj3);
                        ((RollCallRecordContract.IView) obj3).addData(result);
                    } else if (result.size() <= 0) {
                        obj4 = ((BasePImpl) RollCallRecordPImpl.this).mView;
                        Intrinsics.checkNotNull(obj4);
                        ((RollCallRecordContract.IView) obj4).showEmpty();
                        return;
                    } else {
                        list3 = RollCallRecordPImpl.this.mItems;
                        list3.clear();
                        list4 = RollCallRecordPImpl.this.mItems;
                        list4.addAll(result);
                        obj5 = ((BasePImpl) RollCallRecordPImpl.this).mView;
                        Intrinsics.checkNotNull(obj5);
                        ((RollCallRecordContract.IView) obj5).showData(result);
                    }
                    RollCallRecordPImpl.this.mHasMoreItems = result.size() >= 20;
                    RollCallRecordPImpl rollCallRecordPImpl = RollCallRecordPImpl.this;
                    i2 = rollCallRecordPImpl.mPageNum;
                    rollCallRecordPImpl.mPageNum = i2 + 1;
                } else {
                    list = RollCallRecordPImpl.this.mItems;
                    if (list.size() <= 0) {
                        obj = ((BasePImpl) RollCallRecordPImpl.this).mView;
                        Intrinsics.checkNotNull(obj);
                        ((RollCallRecordContract.IView) obj).showEmpty();
                        return;
                    }
                }
                obj2 = ((BasePImpl) RollCallRecordPImpl.this).mView;
                Intrinsics.checkNotNull(obj2);
                z = RollCallRecordPImpl.this.mHasMoreItems;
                ((RollCallRecordContract.IView) obj2).removeMoreItem(z);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallRecordContract.IPresenter
    public void loadMore(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.mHasMoreItems) {
            getData(context);
            T t = this.mView;
            Intrinsics.checkNotNull(t);
            ((RollCallRecordContract.IView) t).showMoreItem();
        }
    }
}
