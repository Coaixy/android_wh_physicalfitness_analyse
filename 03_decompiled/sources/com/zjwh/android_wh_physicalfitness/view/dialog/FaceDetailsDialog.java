package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.reflect.TypeToken;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.FaceDetailsAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.dialog.FaceDetailsDialog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/FaceDetailsDialog;", "", "()V", "Builder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceDetailsDialog {

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0016\u0010\u001a\u001a\u00020\u001b2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dJ\n\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010 \u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/FaceDetailsDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/FaceDetailsAdapter;", "dialogCaptureRecycler", "Landroidx/recyclerview/widget/RecyclerView;", "getDialogCaptureRecycler", "()Landroidx/recyclerview/widget/RecyclerView;", "dialogCaptureRecycler$delegate", "Lkotlin/Lazy;", "ivClose", "Landroid/widget/ImageView;", "getIvClose", "()Landroid/widget/ImageView;", "ivClose$delegate", "loadingView", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "getLoadingView", "()Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "loadingView$delegate", "runFaceCheck", "", "getData", "", "banners", "", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunFaceCheckEntity;", "getStatusLayout", "setRunFaceCheck", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends BaseDialog.Builder<Builder> implements StatusAction {

        @NotNull
        private final FaceDetailsAdapter adapter;

        /* renamed from: dialogCaptureRecycler$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy dialogCaptureRecycler;

        /* renamed from: ivClose$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy ivClose;

        /* renamed from: loadingView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy loadingView;

        @NotNull
        private String runFaceCheck;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.dialogCaptureRecycler = LazyKt.lazy(new Function0<RecyclerView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.FaceDetailsDialog$Builder$dialogCaptureRecycler$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final RecyclerView invoke() {
                    return (RecyclerView) FaceDetailsDialog.Builder.this.findViewById(R.id.dialog_capture_recycler);
                }
            });
            this.loadingView = LazyKt.lazy(new Function0<StatusLayout>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.FaceDetailsDialog$Builder$loadingView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final StatusLayout invoke() {
                    return (StatusLayout) FaceDetailsDialog.Builder.this.findViewById(R.id.loadingView);
                }
            });
            this.ivClose = LazyKt.lazy(new Function0<ImageView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.FaceDetailsDialog$Builder$ivClose$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final ImageView invoke() {
                    return (ImageView) FaceDetailsDialog.Builder.this.findViewById(R.id.ivClose);
                }
            });
            FaceDetailsAdapter faceDetailsAdapter = new FaceDetailsAdapter();
            this.adapter = faceDetailsAdapter;
            this.runFaceCheck = "";
            setContentView(R.layout.dialog_face_detail);
            setHeight((int) (getResources().getDisplayMetrics().heightPixels * 0.8d));
            RecyclerView dialogCaptureRecycler = getDialogCaptureRecycler();
            if (dialogCaptureRecycler != null) {
                dialogCaptureRecycler.setAdapter(faceDetailsAdapter);
            }
            ImageView ivClose = getIvClose();
            if (ivClose != null) {
                ivClose.setOnClickListener(new View.OnClickListener() { // from class: xn
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        FaceDetailsDialog.Builder._init_$lambda$0(FaceDetailsDialog.Builder.this, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(Builder this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.dismiss();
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

        public final void getData(@Nullable List<RunFaceCheckEntity> banners) {
            Unit unit;
            if (banners != null) {
                this.adapter.setList(banners);
                showComplete();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                showEmptyLayout(ContextCompat.getDrawable(getContextBuilder(), R.drawable.empty_capture_icon), "未采集到图像\n");
            }
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
        @Nullable
        public StatusLayout getStatusLayout() {
            return getLoadingView();
        }

        @NotNull
        public final Builder setRunFaceCheck(@Nullable String runFaceCheck) {
            List<RunFaceCheckEntity> list;
            if (runFaceCheck == null || runFaceCheck.length() == 0) {
                list = null;
            } else {
                this.runFaceCheck = runFaceCheck;
                list = (List) GsonUtil.getInstance().fromJson(runFaceCheck, new TypeToken<List<? extends RunFaceCheckEntity>>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.FaceDetailsDialog$Builder$setRunFaceCheck$1$banners$1
                }.getType());
            }
            getData(list);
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
