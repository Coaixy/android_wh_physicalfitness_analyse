package com.zjwh.android_wh_physicalfitness.mvi.home.rank;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.rank.IndoorExerciseRankBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentContract;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0016J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/IndoorExerciseRankFragmentPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/IndoorExerciseRankFragmentContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/IndoorExerciseRankFragmentContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/IndoorExerciseRankFragmentContract$IView;)V", "mDataRange", "", "mGender", "mHasMore", "", "mPageNum", "getData", "", "context", "Landroid/content/Context;", "initExtra", "bundle", "Landroid/os/Bundle;", "loadMore", "onSaveInstanceState", "outState", "requestRank", "dateRange", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class IndoorExerciseRankFragmentPImpl extends BasePImpl<IndoorExerciseRankFragmentContract.IView> implements IndoorExerciseRankFragmentContract.IPresenter {
    private int mDataRange;
    private int mGender;
    private boolean mHasMore;
    private int mPageNum;

    /* JADX WARN: Multi-variable type inference failed */
    public IndoorExerciseRankFragmentPImpl(@NotNull IndoorExerciseRankFragmentContract.IView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mPageNum = 1;
        this.mDataRange = 1;
        this.mView = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentContract.IPresenter
    public void getData(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getIndoorExerciseRank(this.mPageNum, this.mGender, this.mDataRange, new HttpCallback<List<? extends IndoorExerciseRankBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentPImpl$getData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                int i;
                Object obj;
                Object obj2;
                i = IndoorExerciseRankFragmentPImpl.this.mPageNum;
                if (i == 1) {
                    obj2 = ((BasePImpl) IndoorExerciseRankFragmentPImpl.this).mView;
                    IndoorExerciseRankFragmentContract.IView iView = (IndoorExerciseRankFragmentContract.IView) obj2;
                    if (iView != null) {
                        if (message == null) {
                            message = "";
                        }
                        iView.showFirstError(message);
                        return;
                    }
                    return;
                }
                obj = ((BasePImpl) IndoorExerciseRankFragmentPImpl.this).mView;
                IndoorExerciseRankFragmentContract.IView iView2 = (IndoorExerciseRankFragmentContract.IView) obj;
                if (iView2 != null) {
                    if (message == null) {
                        message = "";
                    }
                    iView2.showMoreError(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends IndoorExerciseRankBean> list) {
                onSuccess2((List<IndoorExerciseRankBean>) list);
            }

            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<IndoorExerciseRankBean> result) {
                int i;
                Object obj;
                int i2;
                Object obj2;
                boolean z;
                int i3;
                Object obj3;
                Object obj4;
                if (result != null) {
                    IndoorExerciseRankFragmentPImpl indoorExerciseRankFragmentPImpl = IndoorExerciseRankFragmentPImpl.this;
                    if (!result.isEmpty()) {
                        i3 = indoorExerciseRankFragmentPImpl.mPageNum;
                        if (i3 == 1) {
                            obj4 = ((BasePImpl) indoorExerciseRankFragmentPImpl).mView;
                            IndoorExerciseRankFragmentContract.IView iView = (IndoorExerciseRankFragmentContract.IView) obj4;
                            if (iView != null) {
                                iView.showData(result);
                            }
                        } else {
                            obj3 = ((BasePImpl) indoorExerciseRankFragmentPImpl).mView;
                            IndoorExerciseRankFragmentContract.IView iView2 = (IndoorExerciseRankFragmentContract.IView) obj3;
                            if (iView2 != null) {
                                iView2.showMoreData(result);
                            }
                        }
                        indoorExerciseRankFragmentPImpl.mHasMore = result.size() >= 20;
                    } else {
                        indoorExerciseRankFragmentPImpl.mHasMore = false;
                        i = indoorExerciseRankFragmentPImpl.mPageNum;
                        if (i == 1) {
                            obj = ((BasePImpl) indoorExerciseRankFragmentPImpl).mView;
                            IndoorExerciseRankFragmentContract.IView iView3 = (IndoorExerciseRankFragmentContract.IView) obj;
                            if (iView3 != null) {
                                iView3.showEmpty();
                            }
                        }
                    }
                    i2 = indoorExerciseRankFragmentPImpl.mPageNum;
                    indoorExerciseRankFragmentPImpl.mPageNum = i2 + 1;
                    obj2 = ((BasePImpl) indoorExerciseRankFragmentPImpl).mView;
                    IndoorExerciseRankFragmentContract.IView iView4 = (IndoorExerciseRankFragmentContract.IView) obj2;
                    if (iView4 != null) {
                        z = indoorExerciseRankFragmentPImpl.mHasMore;
                        iView4.removeMoreItem(z);
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentContract.IPresenter
    public void initExtra(@Nullable Bundle bundle) {
        Integer valueOf = bundle != null ? Integer.valueOf(bundle.getInt("extra_type", 0)) : null;
        Intrinsics.checkNotNull(valueOf);
        this.mGender = valueOf.intValue();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentContract.IPresenter
    public void loadMore(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.mHasMore || this.mPageNum == 1) {
            return;
        }
        getData(context);
        IndoorExerciseRankFragmentContract.IView iView = (IndoorExerciseRankFragmentContract.IView) this.mView;
        if (iView != null) {
            iView.showMoreItem();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentContract.IPresenter
    public void onSaveInstanceState(@Nullable Bundle outState) {
        if (outState != null) {
            outState.putInt("extra_type", this.mGender);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentContract.IPresenter
    public void requestRank(@NotNull Context context, int dateRange) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mDataRange = dateRange;
        this.mPageNum = 1;
        getData(context);
    }
}
