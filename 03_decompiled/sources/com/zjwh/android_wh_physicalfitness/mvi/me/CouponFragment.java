package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.CouponAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentCouponBinding;
import com.zjwh.android_wh_physicalfitness.entity.pay.UserExperienceEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.qrcode.ScanActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\nH\u0014J\b\u0010\u000f\u001a\u00020\nH\u0014J\b\u0010\u0010\u001a\u00020\nH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/CouponFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentCouponBinding;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/CouponAdapter;", "couponType", "", "mPageNum", "getData", "", "isRefresh", "", "initExtra", "initView", "loadData", "refreshStra", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCouponFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CouponFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/CouponFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,125:1\n256#2,2:126\n256#2,2:128\n*S KotlinDebug\n*F\n+ 1 CouponFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/CouponFragment\n*L\n67#1:126,2\n68#1:128,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CouponFragment extends BaseFragment<FragmentCouponBinding> {

    @NotNull
    private static final String COUPON_TYPE = "coupon_type";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private CouponAdapter adapter;
    private int couponType = 1;
    private int mPageNum = 1;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/CouponFragment$Companion;", "", "()V", "COUPON_TYPE", "", "newInstance", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/CouponFragment;", "couponType", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CouponFragment newInstance(int couponType) {
            Bundle bundle = new Bundle();
            bundle.putInt(CouponFragment.COUPON_TYPE, couponType);
            CouponFragment couponFragment = new CouponFragment();
            couponFragment.setArguments(bundle);
            return couponFragment;
        }

        private Companion() {
        }
    }

    private final void initExtra() {
        if (getArguments() == null) {
            ToastUtil.INSTANCE.showToast(getString(R.string.get_extra_fail));
        } else {
            this.couponType = requireArguments().getInt(COUPON_TYPE, 1);
            refreshStra();
        }
    }

    private final void refreshStra() {
        LinearLayout couponScan = getBinding().couponScan;
        Intrinsics.checkNotNullExpressionValue(couponScan, "couponScan");
        couponScan.setVisibility(this.couponType == 2 ? 0 : 8);
        ConstraintLayout tvCoupon = getBinding().tvCoupon;
        Intrinsics.checkNotNullExpressionValue(tvCoupon, "tvCoupon");
        tvCoupon.setVisibility(this.couponType == 2 ? 0 : 8);
        this.adapter = new CouponAdapter(this.couponType);
        LinearLayout couponScan2 = getBinding().couponScan;
        Intrinsics.checkNotNullExpressionValue(couponScan2, "couponScan");
        AppExtendKt.setOnClickListen$default(couponScan2, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.CouponFragment$refreshStra$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ScanActivity.Companion companion = ScanActivity.INSTANCE;
                Context requireContext = CouponFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                companion.launch(requireContext, 2);
            }
        }, 1, null);
        ConstraintLayout tvCoupon2 = getBinding().tvCoupon;
        Intrinsics.checkNotNullExpressionValue(tvCoupon2, "tvCoupon");
        AppExtendKt.setOnClickListen$default(tvCoupon2, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.CouponFragment$refreshStra$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Context requireContext = CouponFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                requireContext.startActivity(new Intent(requireContext, (Class<?>) VipToDayActivity.class));
            }
        }, 1, null);
        getData(true);
        getBinding().couponRecycler.setAdapter(this.adapter);
        getBinding().couponSmart.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.CouponFragment$refreshStra$3
            @Override // com.scwang.smart.refresh.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NotNull RefreshLayout refreshLayout) {
                int i;
                Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
                CouponFragment couponFragment = CouponFragment.this;
                i = couponFragment.mPageNum;
                couponFragment.mPageNum = i + 1;
                CouponFragment.this.getData(false);
            }

            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public void onRefresh(@NotNull RefreshLayout refreshLayout) {
                Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
                CouponFragment.this.mPageNum = 1;
                CouponFragment.this.getData(true);
            }
        });
    }

    public final void getData(final boolean isRefresh) {
        FlowKt.launchIn(DiscoveryApiManager.getExperienceCard$default(DiscoveryApiManager.INSTANCE, this.mPageNum, this.couponType, 0, new HttpCallback<UserExperienceEntity>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.CouponFragment$getData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                FragmentCouponBinding binding;
                FragmentCouponBinding binding2;
                binding = CouponFragment.this.getBinding();
                binding.couponSmart.finishRefresh();
                binding2 = CouponFragment.this.getBinding();
                binding2.couponSmart.finishLoadMore();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
            
                if (r1.setNoMoreData(((r2 == null || (r2 = r2.getData()) == null) ? 0 : r2.size()) >= r6.getTotal()) == null) goto L23;
             */
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onSuccess(@org.jetbrains.annotations.Nullable com.zjwh.android_wh_physicalfitness.entity.pay.UserExperienceEntity r6) {
                /*
                    r5 = this;
                    if (r6 == 0) goto L67
                    com.zjwh.android_wh_physicalfitness.mvi.me.CouponFragment r0 = com.zjwh.android_wh_physicalfitness.mvi.me.CouponFragment.this
                    boolean r1 = r2
                    java.util.List r2 = r6.getModels()
                    r3 = 1
                    if (r2 == 0) goto L4c
                    if (r1 == 0) goto L1b
                    com.zjwh.android_wh_physicalfitness.adapter.CouponAdapter r1 = com.zjwh.android_wh_physicalfitness.mvi.me.CouponFragment.access$getAdapter$p(r0)
                    if (r1 == 0) goto L26
                    java.util.Collection r2 = (java.util.Collection) r2
                    r1.setList(r2)
                    goto L26
                L1b:
                    com.zjwh.android_wh_physicalfitness.adapter.CouponAdapter r1 = com.zjwh.android_wh_physicalfitness.mvi.me.CouponFragment.access$getAdapter$p(r0)
                    if (r1 == 0) goto L26
                    java.util.Collection r2 = (java.util.Collection) r2
                    r1.addData(r2)
                L26:
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentCouponBinding r1 = com.zjwh.android_wh_physicalfitness.mvi.me.CouponFragment.access$getBinding(r0)
                    com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = r1.couponSmart
                    com.zjwh.android_wh_physicalfitness.adapter.CouponAdapter r2 = com.zjwh.android_wh_physicalfitness.mvi.me.CouponFragment.access$getAdapter$p(r0)
                    r4 = 0
                    if (r2 == 0) goto L3e
                    java.util.List r2 = r2.getData()
                    if (r2 == 0) goto L3e
                    int r2 = r2.size()
                    goto L3f
                L3e:
                    r2 = r4
                L3f:
                    int r6 = r6.getTotal()
                    if (r2 < r6) goto L46
                    r4 = r3
                L46:
                    com.scwang.smart.refresh.layout.api.RefreshLayout r6 = r1.setNoMoreData(r4)
                    if (r6 != 0) goto L55
                L4c:
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentCouponBinding r6 = com.zjwh.android_wh_physicalfitness.mvi.me.CouponFragment.access$getBinding(r0)
                    com.scwang.smart.refresh.layout.SmartRefreshLayout r6 = r6.couponSmart
                    r6.setNoMoreData(r3)
                L55:
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentCouponBinding r6 = com.zjwh.android_wh_physicalfitness.mvi.me.CouponFragment.access$getBinding(r0)
                    com.scwang.smart.refresh.layout.SmartRefreshLayout r6 = r6.couponSmart
                    r6.finishLoadMore()
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentCouponBinding r6 = com.zjwh.android_wh_physicalfitness.mvi.me.CouponFragment.access$getBinding(r0)
                    com.scwang.smart.refresh.layout.SmartRefreshLayout r6 = r6.couponSmart
                    r6.finishRefresh()
                L67:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.me.CouponFragment$getData$1.onSuccess(com.zjwh.android_wh_physicalfitness.entity.pay.UserExperienceEntity):void");
            }
        }, 4, null), LifecycleOwnerKt.getLifecycleScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        initExtra();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
    }
}
