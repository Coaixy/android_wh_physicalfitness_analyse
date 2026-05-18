package com.zjwh.android_wh_physicalfitness.mvi.home.rank;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0017B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0016J)\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankContract$IPresenter;", "view", "sortType", "", "(Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankContract$IView;I)V", "mRankDay", "", "mSortType", "initExtra", "", "bundle", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "requestRankList", "weakReference", "Landroid/content/Context;", "type", CommonConstant.KEY_GENDER, "(Landroid/content/Context;ILjava/lang/Integer;)V", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RankPImpl extends BasePImpl<RankContract.IView> implements RankContract.IPresenter {

    @NotNull
    public static final String EXTRA_RANK_DAY = "extra_rank_day";

    @NotNull
    public static final String EXTRA_RANK_SORT_TYPE = "extra_rank_sort_type";
    public static final int RANK_GENDER_FEMALE = 0;
    public static final int RANK_GENDER_MALE = 1;
    public static final int RANK_SORT_TYPE_DAY = 1;
    public static final int RANK_SORT_TYPE_MONTH = 2;
    public static final int RANK_TYPE_CLASS = 2;
    public static final int RANK_TYPE_DEPART = 3;
    public static final int RANK_TYPE_PERSONAL = 1;

    @Nullable
    private String mRankDay;
    private int mSortType;

    public /* synthetic */ RankPImpl(RankContract.IView iView, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iView, (i2 & 2) != 0 ? 1 : i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IPresenter
    public void initExtra(@Nullable Bundle bundle) {
        this.mRankDay = bundle != null ? bundle.getString(EXTRA_RANK_DAY, "") : null;
        if (bundle == null || !bundle.containsKey("extra_rank_sort_type")) {
            return;
        }
        this.mSortType = bundle.getInt("extra_rank_sort_type", 1);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IPresenter
    public void onSaveInstanceState(@Nullable Bundle outState) {
        if (outState != null) {
            outState.putString(EXTRA_RANK_DAY, this.mRankDay);
        }
        if (outState != null) {
            outState.putInt("extra_rank_sort_type", this.mSortType);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.zjwh.android_wh_physicalfitness.entity.database.UserInfo] */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IPresenter
    public void requestRankList(@Nullable Context weakReference, final int type, @Nullable final Integer gender) {
        if (((Context) new WeakReference(weakReference).get()) == null || this.mView == 0) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (type == 1 && this.mSortType == 1) {
            objectRef.element = UserManager.getInstance().getUserInfo();
        }
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getRankList(type, this.mSortType, this.mRankDay, gender, new HttpCallback<List<? extends RankBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankPImpl$requestRankList$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) RankPImpl.this).mView;
                RankContract.IView iView = (RankContract.IView) obj;
                if (iView != null) {
                    if (message == null) {
                        message = "";
                    }
                    iView.showError(message, type, gender);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends RankBean> list) {
                onSuccess2((List<RankBean>) list);
            }

            /* JADX WARN: Removed duplicated region for block: B:53:0x012d  */
            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onSuccess2(@org.jetbrains.annotations.Nullable java.util.List<com.zjwh.android_wh_physicalfitness.entity.rank.RankBean> r34) {
                /*
                    Method dump skipped, instructions count: 324
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankPImpl$requestRankList$1.onSuccess2(java.util.List):void");
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RankPImpl(@NotNull RankContract.IView view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mRankDay = "";
        this.mView = view;
        this.mSortType = i;
    }
}
