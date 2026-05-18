package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.PrizeListAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityMyWalletBinding;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.MyWalletContract;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\nH\u0014J\b\u0010\f\u001a\u00020\rH\u0016J\u0016\u0010\u000e\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/MyWalletActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityMyWalletBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/MyWalletContract$IView;", "()V", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/PrizeListAdapter;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/MyWalletContract$IPresenter;", a.c, "", "initView", "isActivityColor", "", "showPrize", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/PrizeListBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MyWalletActivity extends BaseActivity<ActivityMyWalletBinding> implements MyWalletContract.IView {

    @Nullable
    private PrizeListAdapter mAdapter;
    private MyWalletContract.IPresenter mPresenter;

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public boolean isActivityColor() {
        return false;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.MyWalletContract.IView
    public native void showPrize(@NotNull List<PrizeListBean> list);
}
