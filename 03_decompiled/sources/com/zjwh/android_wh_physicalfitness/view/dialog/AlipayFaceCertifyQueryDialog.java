package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.AlipayFaceCertifyQueryDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.CommonDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/AlipayFaceCertifyQueryDialog;", "", "()V", "Builder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AlipayFaceCertifyQueryDialog {

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u000fH\u0002J&\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00152\b\b\u0002\u0010.\u001a\u00020\u00152\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u0006\u00100\u001a\u00020\u0018R\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u001a\u0010\bR\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u001d\u0010\bR\u001d\u0010\u001f\u001a\u0004\u0018\u00010 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\n\u001a\u0004\b!\u0010\"R\u001d\u0010$\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\n\u001a\u0004\b%\u0010\bR\u001d\u0010'\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\n\u001a\u0004\b(\u0010\b¨\u00062"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/AlipayFaceCertifyQueryDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/CommonDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "bodyNormalView", "Landroid/widget/TextView;", "getBodyNormalView", "()Landroid/widget/TextView;", "bodyNormalView$delegate", "Lkotlin/Lazy;", "countdownView", "getCountdownView", "countdownView$delegate", "queryCountDownGeneration", "", "queryCountDownHandler", "Landroid/os/Handler;", "queryCountDownTick", "Ljava/lang/Runnable;", "queryDeadlineElapsedRealtime", "", "queryOnExpired", "Lkotlin/Function0;", "", "subHintView", "getSubHintView", "subHintView$delegate", "subRedView", "getSubRedView", "subRedView$delegate", "uiContentContainer", "Landroid/view/ViewGroup;", "getUiContentContainer", "()Landroid/view/ViewGroup;", "uiContentContainer$delegate", "uiTitleView", "getUiTitleView", "uiTitleView$delegate", "urgentLineView", "getUrgentLineView", "urgentLineView$delegate", "applyQueryUi", "remainingSec", "startQueryCountDown", "totalDurationMs", "elapsedStartAt", "onExpired", "stopQueryCountDown", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlipayFaceCertifyQueryDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlipayFaceCertifyQueryDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/AlipayFaceCertifyQueryDialog$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,165:1\n1#2:166\n256#3,2:167\n256#3,2:169\n256#3,2:171\n256#3,2:173\n256#3,2:175\n256#3,2:177\n256#3,2:179\n256#3,2:181\n256#3,2:183\n256#3,2:185\n*S KotlinDebug\n*F\n+ 1 AlipayFaceCertifyQueryDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/AlipayFaceCertifyQueryDialog$Builder\n*L\n127#1:167,2\n128#1:169,2\n129#1:171,2\n130#1:173,2\n131#1:175,2\n151#1:177,2\n152#1:179,2\n153#1:181,2\n154#1:183,2\n155#1:185,2\n*E\n"})
    public static final class Builder extends CommonDialog.Builder<Builder> {
        private static final long QUERY_UI_TICK_MS = 200;
        private static final int URGENT_REMAINING_SEC = 6;

        /* renamed from: bodyNormalView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy bodyNormalView;

        /* renamed from: countdownView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy countdownView;
        private int queryCountDownGeneration;

        @NotNull
        private final Handler queryCountDownHandler;

        @Nullable
        private Runnable queryCountDownTick;
        private long queryDeadlineElapsedRealtime;

        @Nullable
        private Function0<Unit> queryOnExpired;

        /* renamed from: subHintView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy subHintView;

        /* renamed from: subRedView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy subRedView;

        /* renamed from: uiContentContainer$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy uiContentContainer;

        /* renamed from: uiTitleView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy uiTitleView;

        /* renamed from: urgentLineView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy urgentLineView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull Context context) {
            super(context);
            View childAt;
            Intrinsics.checkNotNullParameter(context, "context");
            this.uiTitleView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AlipayFaceCertifyQueryDialog$Builder$uiTitleView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) AlipayFaceCertifyQueryDialog.Builder.this.findViewById(R.id.tv_ui_title);
                }
            });
            this.uiContentContainer = LazyKt.lazy(new Function0<ViewGroup>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AlipayFaceCertifyQueryDialog$Builder$uiContentContainer$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final ViewGroup invoke() {
                    return (ViewGroup) AlipayFaceCertifyQueryDialog.Builder.this.findViewById(R.id.ll_ui_container);
                }
            });
            this.countdownView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AlipayFaceCertifyQueryDialog$Builder$countdownView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) AlipayFaceCertifyQueryDialog.Builder.this.findViewById(R.id.tv_alipay_query_countdown);
                }
            });
            this.bodyNormalView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AlipayFaceCertifyQueryDialog$Builder$bodyNormalView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) AlipayFaceCertifyQueryDialog.Builder.this.findViewById(R.id.tv_alipay_query_body_normal);
                }
            });
            this.urgentLineView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AlipayFaceCertifyQueryDialog$Builder$urgentLineView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) AlipayFaceCertifyQueryDialog.Builder.this.findViewById(R.id.tv_alipay_query_urgent_line);
                }
            });
            this.subHintView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AlipayFaceCertifyQueryDialog$Builder$subHintView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) AlipayFaceCertifyQueryDialog.Builder.this.findViewById(R.id.tv_alipay_query_sub_hint);
                }
            });
            this.subRedView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AlipayFaceCertifyQueryDialog$Builder$subRedView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) AlipayFaceCertifyQueryDialog.Builder.this.findViewById(R.id.tv_alipay_query_sub_red);
                }
            });
            this.queryCountDownHandler = new Handler(Looper.getMainLooper());
            setCustomView(R.layout.dialog_alipay_face_certify_query);
            setCancelable(false);
            setCanceledOnTouchOutside(false);
            setAutoDismiss(false);
            setCancel("");
            setConfirm("");
            TextView uiTitleView = getUiTitleView();
            if (uiTitleView != null) {
                uiTitleView.setVisibility(8);
            }
            ViewGroup uiContentContainer = getUiContentContainer();
            if (uiContentContainer != null && uiContentContainer.getChildCount() > 2 && (childAt = uiContentContainer.getChildAt(2)) != null) {
                childAt.setVisibility(8);
            }
            TextView cancelView = getCancelView();
            ViewParent parent = cancelView != null ? cancelView.getParent() : null;
            View view = parent instanceof View ? (View) parent : null;
            if (view != null) {
                view.setVisibility(8);
            }
            addOnDismissListener(new BaseDialog.OnDismissListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AlipayFaceCertifyQueryDialog.Builder.1
                @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnDismissListener
                public void onDismiss(@Nullable BaseDialog dialog) {
                    Builder.this.stopQueryCountDown();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void applyQueryUi(int remainingSec) {
            TextView bodyNormalView;
            TextView urgentLineView;
            TextView subHintView;
            TextView subRedView;
            TextView countdownView = getCountdownView();
            if (countdownView == null || (bodyNormalView = getBodyNormalView()) == null || (urgentLineView = getUrgentLineView()) == null || (subHintView = getSubHintView()) == null || (subRedView = getSubRedView()) == null) {
                return;
            }
            int color = ContextCompat.getColor(getContextBuilder(), R.color.color_text_bright);
            int color2 = ContextCompat.getColor(getContextBuilder(), R.color.color_warning);
            if (remainingSec > 6) {
                countdownView.setVisibility(0);
                bodyNormalView.setVisibility(0);
                urgentLineView.setVisibility(8);
                subHintView.setVisibility(8);
                subRedView.setVisibility(8);
                countdownView.setText(remainingSec + "s");
                countdownView.setTextColor(color);
                bodyNormalView.setText("支付宝人脸结果查询中\n请耐心等待");
                bodyNormalView.setTextColor(color);
                return;
            }
            countdownView.setVisibility(8);
            bodyNormalView.setVisibility(8);
            urgentLineView.setVisibility(0);
            subHintView.setVisibility(0);
            subRedView.setVisibility(0);
            String str = remainingSec + "s";
            String str2 = str + " 努力查询中";
            SpannableString spannableString = new SpannableString(str2);
            spannableString.setSpan(new ForegroundColorSpan(color2), 0, str.length(), 33);
            spannableString.setSpan(new ForegroundColorSpan(color), str.length(), str2.length(), 33);
            urgentLineView.setText(spannableString);
            subHintView.setTextColor(color);
        }

        private final TextView getBodyNormalView() {
            return (TextView) this.bodyNormalView.getValue();
        }

        private final TextView getCountdownView() {
            return (TextView) this.countdownView.getValue();
        }

        private final TextView getSubHintView() {
            return (TextView) this.subHintView.getValue();
        }

        private final TextView getSubRedView() {
            return (TextView) this.subRedView.getValue();
        }

        private final ViewGroup getUiContentContainer() {
            return (ViewGroup) this.uiContentContainer.getValue();
        }

        private final TextView getUiTitleView() {
            return (TextView) this.uiTitleView.getValue();
        }

        private final TextView getUrgentLineView() {
            return (TextView) this.urgentLineView.getValue();
        }

        public static /* synthetic */ Builder startQueryCountDown$default(Builder builder, long j, long j2, Function0 function0, int i, Object obj) {
            if ((i & 2) != 0) {
                j2 = SystemClock.elapsedRealtime();
            }
            return builder.startQueryCountDown(j, j2, function0);
        }

        @NotNull
        public final Builder startQueryCountDown(long totalDurationMs, long elapsedStartAt, @NotNull Function0<Unit> onExpired) {
            Intrinsics.checkNotNullParameter(onExpired, "onExpired");
            stopQueryCountDown();
            final long coerceAtLeast = elapsedStartAt + RangesKt.coerceAtLeast(totalDurationMs, 1L);
            this.queryDeadlineElapsedRealtime = coerceAtLeast;
            this.queryOnExpired = onExpired;
            final int i = this.queryCountDownGeneration;
            Runnable runnable = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AlipayFaceCertifyQueryDialog$Builder$startQueryCountDown$1$tick$1
                @Override // java.lang.Runnable
                public void run() {
                    int i2;
                    Handler handler;
                    int i3;
                    Function0 function0;
                    int i4 = i;
                    i2 = this.queryCountDownGeneration;
                    if (i4 != i2) {
                        return;
                    }
                    long elapsedRealtime = coerceAtLeast - SystemClock.elapsedRealtime();
                    this.applyQueryUi(Math.max(0, (int) ((999 + elapsedRealtime) / 1000)));
                    if (elapsedRealtime > 0) {
                        handler = this.queryCountDownHandler;
                        handler.postDelayed(this, 200L);
                        return;
                    }
                    int i5 = i;
                    i3 = this.queryCountDownGeneration;
                    if (i5 != i3) {
                        return;
                    }
                    this.queryCountDownTick = null;
                    function0 = this.queryOnExpired;
                    this.queryOnExpired = null;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            };
            this.queryCountDownTick = runnable;
            this.queryCountDownHandler.post(runnable);
            return this;
        }

        public final void stopQueryCountDown() {
            Runnable runnable = this.queryCountDownTick;
            if (runnable != null) {
                this.queryCountDownHandler.removeCallbacks(runnable);
            }
            this.queryCountDownTick = null;
            this.queryOnExpired = null;
            this.queryCountDownGeneration++;
        }
    }
}
