package com.zjwh.android_wh_physicalfitness.mvi.tourist;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.gyf.immersionbar.ImmersionBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentGuestOneBinding;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.mvi.splash.SplashActivity;
import com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestOneFragment;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import com.zjwh.android_wh_physicalfitness.view.drawable.SportStartDrawable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;
import org.xutils.common.util.DensityUtil;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0014¨\u0006\b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/tourist/GuestOneFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentGuestOneBinding;", "()V", "initView", "", "intentSplashActivity", "loadData", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGuestOneFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestOneFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/tourist/GuestOneFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,79:1\n1855#2,2:80\n*S KotlinDebug\n*F\n+ 1 GuestOneFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/tourist/GuestOneFragment\n*L\n33#1:80,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GuestOneFragment extends BaseFragment<FragmentGuestOneBinding> {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1$lambda$0(GuestOneFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.intentSplashActivity();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void intentSplashActivity() {
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        ((MessageDialog.Builder) new MessageDialog.Builder(requireContext).setTitle("温馨提示").setMessage("请先登录运动世界").setCancelable(false)).setConfirm("去登录").setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestOneFragment$intentSplashActivity$1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onCancel(@Nullable BaseDialog baseDialog) {
                MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                Boolean bool = Boolean.FALSE;
                Object param = SPUtils.getParam(SpKey.SP_ALLOW_SECRET, bool);
                Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.Boolean");
                if (!((Boolean) param).booleanValue()) {
                    SPUtils.setParam(SpKey.SP_NO_ALLOW_SECRET, bool);
                    GuestOneFragment.this.startActivity(new Intent(GuestOneFragment.this.requireContext(), (Class<?>) SplashActivity.class));
                }
                GuestOneFragment.this.requireActivity().finish();
            }
        }).show();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        ArrayList arrayList = new ArrayList();
        ImmersionBar.setTitleBar(this, getBinding().clHead);
        arrayList.add(getBinding().ivAvatar);
        arrayList.add(getBinding().clSport);
        arrayList.add(getBinding().ivStart);
        arrayList.add(getBinding().tabLayout);
        arrayList.add(getBinding().runModule.getRoot());
        arrayList.add(getBinding().tvCampus);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setOnClickListener(new View.OnClickListener() { // from class: ks
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GuestOneFragment.initView$lambda$1$lambda$0(GuestOneFragment.this, view);
                }
            });
        }
        ImageView imageView = getBinding().ivStart;
        SportStartDrawable sportStartDrawable = new SportStartDrawable(DensityUtil.dip2px(108.0f));
        sportStartDrawable.start();
        imageView.setImageDrawable(sportStartDrawable);
        TextView tvPrivacy = getBinding().tvPrivacy;
        Intrinsics.checkNotNullExpressionValue(tvPrivacy, "tvPrivacy");
        AppExtendKt.setOnClickListen$default(tvPrivacy, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestOneFragment$initView$3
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
                WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                Activity scanForActivity = Utils.scanForActivity(GuestOneFragment.this.requireContext());
                Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
                companion.start(scanForActivity, GuestOneFragment.this.getString(R.string.secret_url));
            }
        }, 1, null);
        TextView tvExpandService = getBinding().tvExpandService;
        Intrinsics.checkNotNullExpressionValue(tvExpandService, "tvExpandService");
        AppExtendKt.setOnClickListen$default(tvExpandService, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestOneFragment$initView$4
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
                WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                Activity scanForActivity = Utils.scanForActivity(GuestOneFragment.this.requireContext());
                Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
                companion.start(scanForActivity, GuestOneFragment.this.getString(R.string.expand_server_info));
            }
        }, 1, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
    }
}
