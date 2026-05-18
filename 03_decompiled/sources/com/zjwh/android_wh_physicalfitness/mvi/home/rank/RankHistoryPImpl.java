package com.zjwh.android_wh_physicalfitness.mvi.home.rank;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankHistoryBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0016B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0015\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankHistoryPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankContract$IHistoryView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankContract$IHistoryPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankContract$IHistoryView;)V", CommonConstant.KEY_GENDER, "", "mHasMore", "", "mPageNum", "mSortType", "initExtra", "", "bundle", "Landroid/os/Bundle;", "loadMore", "weakReference", "Landroid/content/Context;", "onSaveInstanceState", "outState", "requestHistoryRankList", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RankHistoryPImpl extends BasePImpl<RankContract.IHistoryView> implements RankContract.IHistoryPresenter {

    @NotNull
    public static final String EXTRA_RANK_SORT_TYPE = "extra_rank_sort_type";
    public static final int RANK_SORT_TYPE_DAY = 1;
    public static final int RANK_SORT_TYPE_MONTH = 2;
    private final int gender;
    private boolean mHasMore;
    private int mPageNum;
    private int mSortType;

    /* JADX WARN: Multi-variable type inference failed */
    public RankHistoryPImpl(@NotNull RankContract.IHistoryView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mSortType = 1;
        this.mPageNum = 1;
        this.gender = UserManager.getInstance().getUserInfo().getSex();
        this.mView = view;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IHistoryPresenter
    public void initExtra(@Nullable Bundle bundle) {
        this.mSortType = bundle != null ? bundle.getInt("extra_rank_sort_type", 1) : 1;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IHistoryPresenter
    public void loadMore(@Nullable Context weakReference) {
        if (!this.mHasMore || this.mPageNum == 1) {
            return;
        }
        RankContract.IHistoryView iHistoryView = (RankContract.IHistoryView) this.mView;
        if (iHistoryView != null) {
            iHistoryView.showMoreItem();
        }
        requestHistoryRankList(weakReference);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IHistoryPresenter
    public void onSaveInstanceState(@Nullable Bundle outState) {
        if (outState != null) {
            outState.putInt("extra_rank_sort_type", this.mSortType);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IHistoryPresenter
    public void requestHistoryRankList(@Nullable Context weakReference) {
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getHistoryRankList(this.mPageNum, this.mSortType, this.gender, new HttpCallback<List<? extends RankHistoryBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankHistoryPImpl$requestHistoryRankList$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) RankHistoryPImpl.this).mView;
                RankContract.IHistoryView iHistoryView = (RankContract.IHistoryView) obj;
                if (iHistoryView != null) {
                    if (message == null) {
                        message = "";
                    }
                    iHistoryView.showError(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends RankHistoryBean> list) {
                onSuccess2((List<RankHistoryBean>) list);
            }

            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<RankHistoryBean> result) {
                int i;
                Object obj;
                int i2;
                Object obj2;
                boolean z;
                Object obj3;
                int i3;
                int i4;
                if (result != null) {
                    RankHistoryPImpl rankHistoryPImpl = RankHistoryPImpl.this;
                    for (RankHistoryBean rankHistoryBean : result) {
                        i4 = rankHistoryPImpl.mSortType;
                        rankHistoryBean.setType(i4);
                    }
                    if (!result.isEmpty()) {
                        rankHistoryPImpl.mHasMore = result.size() >= 20;
                        obj3 = ((BasePImpl) rankHistoryPImpl).mView;
                        RankContract.IHistoryView iHistoryView = (RankContract.IHistoryView) obj3;
                        if (iHistoryView != null) {
                            i3 = rankHistoryPImpl.mPageNum;
                            iHistoryView.showData(result, i3 == 1);
                        }
                    } else {
                        rankHistoryPImpl.mHasMore = false;
                        i = rankHistoryPImpl.mPageNum;
                        if (i == 1) {
                            obj = ((BasePImpl) rankHistoryPImpl).mView;
                            RankContract.IHistoryView iHistoryView2 = (RankContract.IHistoryView) obj;
                            if (iHistoryView2 != null) {
                                iHistoryView2.showEmpty();
                            }
                        }
                    }
                    i2 = rankHistoryPImpl.mPageNum;
                    rankHistoryPImpl.mPageNum = i2 + 1;
                    obj2 = ((BasePImpl) rankHistoryPImpl).mView;
                    RankContract.IHistoryView iHistoryView3 = (RankContract.IHistoryView) obj2;
                    if (iHistoryView3 != null) {
                        z = rankHistoryPImpl.mHasMore;
                        iHistoryView3.removeMoreItem(z);
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
