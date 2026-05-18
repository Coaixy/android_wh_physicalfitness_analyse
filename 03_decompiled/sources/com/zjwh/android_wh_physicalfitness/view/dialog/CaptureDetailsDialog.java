package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.CaptureDetailsAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.dialog.CaptureDetailsDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/CaptureDetailsDialog;", "", "()V", "Builder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CaptureDetailsDialog {

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0006\u0010!\u001a\u00020\"J\n\u0010#\u001a\u0004\u0018\u00010\u0019H\u0016J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u001eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/CaptureDetailsDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/CaptureDetailsAdapter;", "couponTitle", "Landroid/widget/TextView;", "getCouponTitle", "()Landroid/widget/TextView;", "couponTitle$delegate", "Lkotlin/Lazy;", "dialogCaptureRecycler", "Landroidx/recyclerview/widget/RecyclerView;", "getDialogCaptureRecycler", "()Landroidx/recyclerview/widget/RecyclerView;", "dialogCaptureRecycler$delegate", "ivClose", "Landroid/widget/ImageView;", "getIvClose", "()Landroid/widget/ImageView;", "ivClose$delegate", "loadingView", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "getLoadingView", "()Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "loadingView$delegate", "mRrid", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getData", "", "getStatusLayout", "setRrid", "rrid", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends BaseDialog.Builder<Builder> implements StatusAction {

        @NotNull
        private final CaptureDetailsAdapter adapter;

        /* renamed from: couponTitle$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy couponTitle;

        /* renamed from: dialogCaptureRecycler$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy dialogCaptureRecycler;

        /* renamed from: ivClose$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy ivClose;

        /* renamed from: loadingView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy loadingView;
        private int mRrid;

        @NotNull
        private final CoroutineScope scope;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.dialogCaptureRecycler = LazyKt.lazy(new Function0<RecyclerView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.CaptureDetailsDialog$Builder$dialogCaptureRecycler$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final RecyclerView invoke() {
                    return (RecyclerView) CaptureDetailsDialog.Builder.this.findViewById(R.id.dialog_capture_recycler);
                }
            });
            this.loadingView = LazyKt.lazy(new Function0<StatusLayout>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.CaptureDetailsDialog$Builder$loadingView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final StatusLayout invoke() {
                    return (StatusLayout) CaptureDetailsDialog.Builder.this.findViewById(R.id.loadingView);
                }
            });
            this.couponTitle = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.CaptureDetailsDialog$Builder$couponTitle$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) CaptureDetailsDialog.Builder.this.findViewById(R.id.tv_coupon_title);
                }
            });
            this.ivClose = LazyKt.lazy(new Function0<ImageView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.CaptureDetailsDialog$Builder$ivClose$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final ImageView invoke() {
                    return (ImageView) CaptureDetailsDialog.Builder.this.findViewById(R.id.ivClose);
                }
            });
            this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
            CaptureDetailsAdapter captureDetailsAdapter = new CaptureDetailsAdapter();
            this.adapter = captureDetailsAdapter;
            this.mRrid = -1;
            setContentView(R.layout.dialog_capture_detail);
            setHeight((int) (getResources().getDisplayMetrics().heightPixels * 0.8d));
            RecyclerView dialogCaptureRecycler = getDialogCaptureRecycler();
            if (dialogCaptureRecycler != null) {
                dialogCaptureRecycler.setAdapter(captureDetailsAdapter);
            }
            ImageView ivClose = getIvClose();
            if (ivClose != null) {
                AppExtendKt.setOnClickListen$default(ivClose, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.CaptureDetailsDialog.Builder.1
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
                        Builder.this.dismiss();
                    }
                }, 1, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TextView getCouponTitle() {
            return (TextView) this.couponTitle.getValue();
        }

        private final RecyclerView getDialogCaptureRecycler() {
            return (RecyclerView) this.dialogCaptureRecycler.getValue();
        }

        private final ImageView getIvClose() {
            return (ImageView) this.ivClose.getValue();
        }

        private final StatusLayout getLoadingView() {
            return (StatusLayout) this.loadingView.getValue();
        }

        public final void getData() {
            FlowKt.launchIn(CommonApiManager.INSTANCE.getRunCheatingDetails(this.mRrid, new CaptureDetailsDialog$Builder$getData$1(this)), this.scope);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
        @Nullable
        public StatusLayout getStatusLayout() {
            return getLoadingView();
        }

        @NotNull
        public final Builder setRrid(int rrid) {
            this.mRrid = rrid;
            getData();
            return this;
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
        public void showComplete() {
            StatusAction.DefaultImpls.showComplete(this);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
        public void showEmptyLayout() {
            StatusAction.DefaultImpls.showEmptyLayout(this);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
        public void showError(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener) {
            StatusAction.DefaultImpls.showError(this, drawable, charSequence, onRetryListener);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
        public void showLayout(@DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener) {
            StatusAction.DefaultImpls.showLayout(this, i, i2, onRetryListener);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
        public void showLoading(@RawRes int i) {
            StatusAction.DefaultImpls.showLoading(this, i);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
        public void showEmptyLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence) {
            StatusAction.DefaultImpls.showEmptyLayout(this, drawable, charSequence);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
        public void showError(@Nullable StatusLayout.OnRetryListener onRetryListener) {
            StatusAction.DefaultImpls.showError(this, onRetryListener);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
        public void showLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener) {
            StatusAction.DefaultImpls.showLayout(this, drawable, charSequence, onRetryListener);
        }
    }
}
