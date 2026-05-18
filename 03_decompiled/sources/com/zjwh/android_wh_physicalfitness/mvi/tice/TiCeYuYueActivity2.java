package com.zjwh.android_wh_physicalfitness.mvi.tice;

import android.view.View;
import com.haibin.calendarview.Calendar;
import com.igexin.push.g.q;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.TiCeYuYueAdapter2;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityTiceyuyue2Binding;
import com.zjwh.android_wh_physicalfitness.entity.tice.GeneralBean;
import com.zjwh.android_wh_physicalfitness.entity.tice.TiCeBooking;
import com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0016J0\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0015H\u0002J\b\u0010\u001e\u001a\u00020\u0013H\u0014J\b\u0010\u001f\u001a\u00020\u0013H\u0002J\b\u0010 \u001a\u00020\u0013H\u0014J\b\u0010!\u001a\u00020\u0013H\u0016J\u0012\u0010\"\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u000e\u0010#\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0015J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020&H\u0016J\u0016\u0010)\u001a\u00020\u00132\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011¨\u0006-"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeYuYueActivity2;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityTiceyuyue2Binding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract2$IView;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/TiCeYuYueAdapter2;", "clickDay", "", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract2$IPresenter;", "getMPresenter", "()Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract2$IPresenter;", "mPresenter$delegate", "Lkotlin/Lazy;", "physicalId", "", "Ljava/lang/Long;", "errorBooking", "", "msg", "", "errorPhysical", "getSchemeCalendar", "Lcom/haibin/calendarview/Calendar;", "year", "month", "day", "color", "text", a.c, "initRequest", "initView", "refreshBookingCancel", "refreshBookingClick", "requestData", "setCalendar", q.f, "Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeBooking;", "showBookingDate", "bean", "showPhysical", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/GeneralBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTiCeYuYueActivity2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TiCeYuYueActivity2.kt\ncom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeYuYueActivity2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,200:1\n1855#2,2:201\n325#3,4:203\n329#3,11:208\n340#3,2:220\n13309#4:207\n13310#4:219\n*S KotlinDebug\n*F\n+ 1 TiCeYuYueActivity2.kt\ncom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeYuYueActivity2\n*L\n103#1:201,2\n54#1:203,4\n54#1:208,11\n54#1:220,2\n54#1:207\n54#1:219\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TiCeYuYueActivity2 extends BaseActivity<ActivityTiceyuyue2Binding> implements TiCeContract2.IView {

    @Nullable
    private TiCeYuYueAdapter2 adapter;
    private int clickDay = -1;

    /* renamed from: mPresenter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mPresenter = LazyKt.lazy(new Function0<TiCePresenter2>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeYuYueActivity2$mPresenter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TiCePresenter2 invoke() {
            return new TiCePresenter2(TiCeYuYueActivity2.this);
        }
    });

    @Nullable
    private Long physicalId;

    /* JADX INFO: Access modifiers changed from: private */
    public final native TiCeContract2.IPresenter getMPresenter();

    private final native Calendar getSchemeCalendar(int year, int month, int day, int color, String text);

    private final native void initRequest();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$0(TiCeYuYueActivity2 tiCeYuYueActivity2, RefreshLayout refreshLayout);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$1(TiCeYuYueActivity2 tiCeYuYueActivity2, View view);

    private final native void setCalendar(TiCeBooking it);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract2.IView
    public native void errorBooking(@Nullable String msg);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract2.IView
    public native void errorPhysical();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract2.IView
    public native void refreshBookingCancel();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract2.IView
    public native void refreshBookingClick(@Nullable String msg);

    public final native void requestData(@NotNull String day);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract2.IView
    public native void showBookingDate(@NotNull TiCeBooking bean);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract2.IView
    public native void showPhysical(@NotNull List<GeneralBean> list);
}
