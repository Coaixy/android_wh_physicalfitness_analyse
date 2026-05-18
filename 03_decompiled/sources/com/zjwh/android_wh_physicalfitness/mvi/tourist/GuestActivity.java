package com.zjwh.android_wh_physicalfitness.mvi.tourist;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.NavigationAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.FragmentPagerAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityTouristBinding;
import com.zjwh.android_wh_physicalfitness.entity.mine.IconBean;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\b\u0010\u0012\u001a\u00020\u0010H\u0002J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/tourist/GuestActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityTouristBinding;", "()V", "mModuleId", "", "navigationAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/NavigationAdapter;", "pagerAdapter", "Lcom/zjwh/android_wh_physicalfitness/common/FragmentPagerAdapter;", "Landroidx/fragment/app/Fragment;", "tabs", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/IconBean;", "Lkotlin/collections/ArrayList;", a.c, "", "initView", "intentSplashActivity", "switchFragment", "fragmentIndex", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GuestActivity extends BaseActivity<ActivityTouristBinding> {

    @Nullable
    private FragmentPagerAdapter<Fragment> pagerAdapter;

    @NotNull
    private final NavigationAdapter navigationAdapter = new NavigationAdapter(true);

    @NotNull
    private final ArrayList<IconBean> tabs = CollectionsKt.arrayListOf(new IconBean(10009, "动态", "", "", "", "", 1, "", null, null, null, null, 3840, null), new IconBean(10004, "我的", "", "", "", "", 5, "", null, null, null, null, 3840, null));
    private int mModuleId = 10009;

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$1(GuestActivity guestActivity, BaseQuickAdapter baseQuickAdapter, View view, int i);

    private final native void intentSplashActivity();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void intentSplashActivity$lambda$2(GuestActivity guestActivity, View view);

    private final native void switchFragment(int fragmentIndex);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();
}
