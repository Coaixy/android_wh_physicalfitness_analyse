package com.zjwh.android_wh_physicalfitness.mvi.home.rank;

import android.content.Context;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankCheatBean;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankCheatListBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportContract;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankReportPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankReportContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankReportContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankReportContract$IView;)V", "mHasMoreItems", "", "mPageNo", "", "mUnId", "getData", "", "weakReference", "Landroid/content/Context;", "loadMore", "context", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RankReportPImpl extends BasePImpl<RankReportContract.IView> implements RankReportContract.IPresenter {
    private boolean mHasMoreItems = true;
    private int mPageNo = 1;
    private final int mUnId;

    /* JADX WARN: Multi-variable type inference failed */
    public RankReportPImpl(@Nullable RankReportContract.IView iView) {
        this.mView = iView;
        this.mUnId = UserManager.getInstance().getUnId();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportContract.IPresenter
    public void getData(@NotNull Context weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        RankReportContract.IView iView = (RankReportContract.IView) this.mView;
        if (iView != null) {
            iView.showPerData(this.mPageNo);
        }
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getCheatList(this.mPageNo, this.mUnId, new HttpCallback<RankCheatListBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportPImpl$getData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                int i;
                Object obj2;
                Object obj3;
                obj = ((BasePImpl) RankReportPImpl.this).mView;
                if (obj == null) {
                    return;
                }
                i = RankReportPImpl.this.mPageNo;
                if (i == 1) {
                    obj3 = ((BasePImpl) RankReportPImpl.this).mView;
                    RankReportContract.IView iView2 = (RankReportContract.IView) obj3;
                    if (iView2 != null) {
                        iView2.showFirstError(message);
                        return;
                    }
                    return;
                }
                obj2 = ((BasePImpl) RankReportPImpl.this).mView;
                RankReportContract.IView iView3 = (RankReportContract.IView) obj2;
                if (iView3 != null) {
                    iView3.showMoreError(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                Object obj;
                obj = ((BasePImpl) RankReportPImpl.this).mView;
                RankReportContract.IView iView2 = (RankReportContract.IView) obj;
                if (iView2 != null) {
                    iView2.showFinish();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable RankCheatListBean result) {
                int i;
                Object obj;
                Object obj2;
                boolean z;
                int i2;
                Object obj3;
                int i3;
                Object obj4;
                int i4;
                boolean z2 = false;
                RankReportPImpl.this.mHasMoreItems = false;
                if (result != null) {
                    List<RankCheatBean> list = result.getList();
                    if (list == null || (list.size() <= 0 && result.getSelf() == null)) {
                        i2 = RankReportPImpl.this.mPageNo;
                        if (i2 == 1) {
                            obj3 = ((BasePImpl) RankReportPImpl.this).mView;
                            RankReportContract.IView iView2 = (RankReportContract.IView) obj3;
                            if (iView2 != null) {
                                iView2.showEmpty();
                                return;
                            }
                            return;
                        }
                    } else {
                        obj4 = ((BasePImpl) RankReportPImpl.this).mView;
                        RankReportContract.IView iView3 = (RankReportContract.IView) obj4;
                        if (iView3 != null) {
                            i4 = RankReportPImpl.this.mPageNo;
                            iView3.showView(result, i4 == 1);
                        }
                    }
                    RankReportPImpl rankReportPImpl = RankReportPImpl.this;
                    if (list != null && list.size() >= 20) {
                        z2 = true;
                    }
                    rankReportPImpl.mHasMoreItems = z2;
                    RankReportPImpl rankReportPImpl2 = RankReportPImpl.this;
                    i3 = rankReportPImpl2.mPageNo;
                    rankReportPImpl2.mPageNo = i3 + 1;
                } else {
                    i = RankReportPImpl.this.mPageNo;
                    if (i == 1) {
                        obj = ((BasePImpl) RankReportPImpl.this).mView;
                        RankReportContract.IView iView4 = (RankReportContract.IView) obj;
                        if (iView4 != null) {
                            iView4.showEmpty();
                            return;
                        }
                        return;
                    }
                }
                obj2 = ((BasePImpl) RankReportPImpl.this).mView;
                RankReportContract.IView iView5 = (RankReportContract.IView) obj2;
                if (iView5 != null) {
                    z = RankReportPImpl.this.mHasMoreItems;
                    iView5.removeMoreItem(z);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportContract.IPresenter
    public void loadMore(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.mHasMoreItems || this.mPageNo == 1) {
            return;
        }
        getData(context);
        RankReportContract.IView iView = (RankReportContract.IView) this.mView;
        if (iView != null) {
            iView.showMoreItem();
        }
    }
}
