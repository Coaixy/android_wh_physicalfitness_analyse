package com.zjwh.android_wh_physicalfitness.mvi.tice;

import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.TiCeYuYueAdapter3;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityTiceyuyue3Binding;
import com.zjwh.android_wh_physicalfitness.entity.tice.GeneralBean3;
import com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract3;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0014J\b\u0010\u0019\u001a\u00020\u0015H\u0016J\u0012\u0010\u001a\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001e\u0010\u001d\u001a\u00020\u00152\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\"H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006#"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeYuYueActivity3;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityTiceyuyue3Binding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract3$IView;", "()V", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/TiCeYuYueAdapter3;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract3$IPresenter;", "getMPresenter", "()Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract3$IPresenter;", "mPresenter$delegate", "Lkotlin/Lazy;", "physicalId", "", "getPhysicalId", "()Ljava/lang/Long;", "setPhysicalId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "errorBooked", "", a.c, "initRequest", "initView", "refreshBooking", "refreshBookingCancel", "msg", "", "showBooked", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/GeneralBean3;", com.hihonor.adsdk.base.g.j.e.a.Q0, "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TiCeYuYueActivity3 extends BaseActivity<ActivityTiceyuyue3Binding> implements TiCeContract3.IView {

    @Nullable
    private TiCeYuYueAdapter3 mAdapter;

    /* renamed from: mPresenter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mPresenter = LazyKt.lazy(new Function0<TiCePresenter3>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeYuYueActivity3$mPresenter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TiCePresenter3 invoke() {
            return new TiCePresenter3(TiCeYuYueActivity3.this);
        }
    });

    @Nullable
    private Long physicalId;

    /* JADX INFO: Access modifiers changed from: private */
    public final native TiCeContract3.IPresenter getMPresenter();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$0(TiCeYuYueActivity3 tiCeYuYueActivity3, RefreshLayout refreshLayout);

    private final native void initRequest();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract3.IView
    public native void errorBooked();

    @Nullable
    public final Long getPhysicalId() {
        return this.physicalId;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initView() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract3.IView
    public native void refreshBooking();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract3.IView
    public native void refreshBookingCancel(@Nullable String msg);

    public final void setPhysicalId(@Nullable Long l) {
        this.physicalId = l;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract3.IView
    public native void showBooked(@NotNull List<GeneralBean3> list, int count);
}
