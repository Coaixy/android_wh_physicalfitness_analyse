package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.huawei.openalliance.ad.constant.ba;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.SportTab;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingModelEnum;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.utils.transform.RoundedTransform;
import com.zjwh.android_wh_physicalfitness.view.dialog.HomePageActivityDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/HomePageActivityDialog;", "", "()V", "Builder", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomePageActivityDialog {
    public static final int HOME_DIALOG_TYPE_IRREGULAR = 1;
    public static final int HOME_DIALOG_TYPE_RULE = 0;

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0006J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u0010!\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u0010\"\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\tR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/HomePageActivityDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnShowListener;", "context", "Landroid/content/Context;", "buildType", "", "(Landroid/content/Context;I)V", "adExposingCodes", "", "bounceId", "mCancel", "Landroid/widget/ImageView;", "mIv", "mTvPrizeDetail", "Landroid/widget/TextView;", "mTvTip", "mTvTitle", "onShow", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "setAdExposingCodes", "setBounceId", "setDetail", ba.as, "setImage", "imgUrl", "setMainTitle", "title", "setOnCancelClickListener", "onClickListener", "Landroid/view/View$OnClickListener;", "setOnDetailClickListener", "setTip", "tip", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends BaseDialog.Builder<Builder> implements BaseDialog.OnShowListener {

        @Nullable
        private String adExposingCodes;
        private int bounceId;
        private int buildType;

        @Nullable
        private ImageView mCancel;

        @Nullable
        private ImageView mIv;

        @Nullable
        private TextView mTvPrizeDetail;

        @Nullable
        private TextView mTvTip;

        @Nullable
        private TextView mTvTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull Context context, int i) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            if (i == 0) {
                setContentView(R.layout.layout_home_page_dialog);
            } else if (i == 1) {
                setContentView(R.layout.layout_home_page_irregular_dialog);
            }
            this.buildType = i;
            this.mIv = (ImageView) findViewById(R.id.iv);
            this.mCancel = (ImageView) findViewById(R.id.iv_cancel);
            if (i == 0) {
                this.mTvTitle = (TextView) findViewById(R.id.tv_title);
                this.mTvTip = (TextView) findViewById(R.id.tv_tip);
                this.mTvPrizeDetail = (TextView) findViewById(R.id.tv_prize_detail);
            }
            addOnShowListener(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setOnCancelClickListener$lambda$11$lambda$10(Builder this_apply, View.OnClickListener onClickListener, View view) {
            Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
            this_apply.dismiss();
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setOnDetailClickListener$lambda$9$lambda$7(Builder this_apply, View.OnClickListener onClickListener, View view) {
            Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
            this_apply.dismiss();
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setOnDetailClickListener$lambda$9$lambda$8(Builder this_apply, View.OnClickListener onClickListener, View view) {
            Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
            this_apply.dismiss();
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnShowListener
        public void onShow(@Nullable BaseDialog dialog) {
            if (this.bounceId > 0) {
                EventTrackingManager.INSTANCE.statistics(TrackingModelEnum.DIALOG.getModelId(), SportTab.HOME_DIALOG_EXPOSURE.getModelType() + this.bounceId, EventTrackingManager.ExposureModel.NONE);
                UMengHelper.uMengEvent(getContextBuilder(), UMengHelper.UMengEventId.TANK, "exposure_" + this.bounceId);
            }
        }

        @NotNull
        public final Builder setAdExposingCodes(@Nullable String adExposingCodes) {
            this.adExposingCodes = adExposingCodes;
            return this;
        }

        @NotNull
        public final Builder setBounceId(int bounceId) {
            this.bounceId = bounceId;
            return this;
        }

        @NotNull
        public final Builder setDetail(@Nullable String detail) {
            TextView textView = this.mTvPrizeDetail;
            if (textView != null) {
                Intrinsics.checkNotNull(textView);
                textView.setText(detail);
            }
            return this;
        }

        @NotNull
        public final Builder setImage(@Nullable String imgUrl) {
            if (this.mIv != null) {
                RequestBuilder<Drawable> load = Glide.with(getContextBuilder()).load(imgUrl);
                Intrinsics.checkNotNullExpressionValue(load, "load(...)");
                int i = this.buildType;
                if (i == 0) {
                    RequestBuilder transform = load.error(R.drawable.shape_dialog_corner_window).placeholder(R.drawable.shape_dialog_corner_window).transform(new RoundedTransform());
                    ImageView imageView = this.mIv;
                    Intrinsics.checkNotNull(imageView);
                    transform.into(imageView);
                } else if (i == 1) {
                    RequestBuilder error = load.error(R.color.color_activity_bg);
                    ImageView imageView2 = this.mIv;
                    Intrinsics.checkNotNull(imageView2);
                    error.into(imageView2);
                }
            }
            return this;
        }

        @NotNull
        public final Builder setMainTitle(@Nullable String title) {
            TextView textView = this.mTvTitle;
            if (textView != null) {
                Intrinsics.checkNotNull(textView);
                textView.setText(title);
            }
            return this;
        }

        @NotNull
        public final Builder setOnCancelClickListener(@Nullable final View.OnClickListener onClickListener) {
            ImageView imageView = this.mCancel;
            if (imageView != null) {
                Intrinsics.checkNotNull(imageView);
                imageView.setOnClickListener(new View.OnClickListener() { // from class: wt
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomePageActivityDialog.Builder.setOnCancelClickListener$lambda$11$lambda$10(HomePageActivityDialog.Builder.this, onClickListener, view);
                    }
                });
            }
            return this;
        }

        @NotNull
        public final Builder setOnDetailClickListener(@Nullable final View.OnClickListener onClickListener) {
            ImageView imageView;
            int i = this.buildType;
            if (i == 0) {
                TextView textView = this.mTvPrizeDetail;
                if (textView != null) {
                    Intrinsics.checkNotNull(textView);
                    textView.setOnClickListener(new View.OnClickListener() { // from class: xt
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            HomePageActivityDialog.Builder.setOnDetailClickListener$lambda$9$lambda$7(HomePageActivityDialog.Builder.this, onClickListener, view);
                        }
                    });
                }
            } else if (i == 1 && (imageView = this.mIv) != null) {
                Intrinsics.checkNotNull(imageView);
                imageView.setOnClickListener(new View.OnClickListener() { // from class: yt
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomePageActivityDialog.Builder.setOnDetailClickListener$lambda$9$lambda$8(HomePageActivityDialog.Builder.this, onClickListener, view);
                    }
                });
            }
            return this;
        }

        @NotNull
        public final Builder setTip(@Nullable String tip) {
            TextView textView = this.mTvTip;
            if (textView != null) {
                Intrinsics.checkNotNull(textView);
                textView.setText(tip);
            }
            return this;
        }

        @NotNull
        public final Builder setBounceId(@Nullable String bounceId) {
            Integer intOrNull;
            this.bounceId = (bounceId == null || (intOrNull = StringsKt.toIntOrNull(bounceId)) == null) ? -1 : intOrNull.intValue();
            return this;
        }
    }
}
