package com.zjwh.android_wh_physicalfitness.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001$B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00162\b\b\u0001\u0010\u001b\u001a\u00020\u0007J\u0010\u0010\u001c\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010\u001c\u001a\u00020\u00162\b\b\u0001\u0010\u001b\u001a\u00020\u0007J\u0010\u0010\u001f\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010!J\u0010\u0010\u001f\u001a\u00020\u00162\b\b\u0001\u0010\u001b\u001a\u00020\u0007J\u0010\u0010\"\u001a\u00020\u00162\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0006\u0010#\u001a\u00020\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "clickWrapper", "Landroid/view/View$OnClickListener;", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout$OnRetryListener;", "lottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "mainLayout", "Landroid/view/ViewGroup;", "retryView", "Landroid/widget/TextView;", "textView", "hide", "", "initLayout", "isShow", "", "setAnimResource", "id", "setHint", "text", "", "setIcon", "drawable", "Landroid/graphics/drawable/Drawable;", "setOnRetryListener", br.b.V, "OnRetryListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class StatusLayout extends FrameLayout {

    @NotNull
    private final View.OnClickListener clickWrapper;

    @Nullable
    private OnRetryListener listener;

    @Nullable
    private LottieAnimationView lottieView;

    @Nullable
    private ViewGroup mainLayout;

    @Nullable
    private TextView retryView;

    @Nullable
    private TextView textView;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout$OnRetryListener;", "", "onRetry", "", TtmlNode.TAG_LAYOUT, "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnRetryListener {
        void onRetry(@NotNull StatusLayout layout);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StatusLayout(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clickWrapper$lambda$2(StatusLayout this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnRetryListener onRetryListener = this$0.listener;
        if (onRetryListener != null) {
            onRetryListener.onRetry(this$0);
        }
    }

    private final void initLayout() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.widget_status_layout, (ViewGroup) this, false);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) inflate;
        this.mainLayout = viewGroup;
        Intrinsics.checkNotNull(viewGroup);
        this.lottieView = (LottieAnimationView) viewGroup.findViewById(R.id.iv_status_icon);
        ViewGroup viewGroup2 = this.mainLayout;
        Intrinsics.checkNotNull(viewGroup2);
        this.textView = (TextView) viewGroup2.findViewById(R.id.iv_status_text);
        ViewGroup viewGroup3 = this.mainLayout;
        Intrinsics.checkNotNull(viewGroup3);
        this.retryView = (TextView) viewGroup3.findViewById(R.id.iv_status_retry);
        ViewGroup viewGroup4 = this.mainLayout;
        Intrinsics.checkNotNull(viewGroup4);
        if (viewGroup4.getBackground() == null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{android.R.attr.windowBackground});
            Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
            ViewGroup viewGroup5 = this.mainLayout;
            Intrinsics.checkNotNull(viewGroup5);
            viewGroup5.setBackground(obtainStyledAttributes.getDrawable(0));
            ViewGroup viewGroup6 = this.mainLayout;
            Intrinsics.checkNotNull(viewGroup6);
            viewGroup6.setClickable(true);
            obtainStyledAttributes.recycle();
        }
        TextView textView = this.retryView;
        Intrinsics.checkNotNull(textView);
        textView.setOnClickListener(this.clickWrapper);
        addView(this.mainLayout);
    }

    public final void hide() {
        if (this.mainLayout == null || !isShow()) {
            return;
        }
        ViewGroup viewGroup = this.mainLayout;
        Intrinsics.checkNotNull(viewGroup);
        viewGroup.setVisibility(4);
    }

    public final boolean isShow() {
        ViewGroup viewGroup = this.mainLayout;
        return (viewGroup == null || viewGroup == null || viewGroup.getVisibility() != 0) ? false : true;
    }

    public final void setAnimResource(@RawRes int id) {
        LottieAnimationView lottieAnimationView = this.lottieView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation(id);
            if (lottieAnimationView.isAnimating()) {
                return;
            }
            lottieAnimationView.playAnimation();
        }
    }

    public final void setHint(@StringRes int id) {
        setHint(getResources().getString(id));
    }

    public final void setIcon(@DrawableRes int id) {
        setIcon(ContextCompat.getDrawable(getContext(), id));
    }

    public final void setOnRetryListener(@Nullable OnRetryListener listener) {
        this.listener = listener;
        if (isShow()) {
            TextView textView = this.retryView;
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(this.listener == null ? 4 : 0);
        }
    }

    public final void show() {
        if (this.mainLayout == null) {
            initLayout();
        }
        if (isShow()) {
            return;
        }
        TextView textView = this.retryView;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(this.listener == null ? 4 : 0);
        ViewGroup viewGroup = this.mainLayout;
        Intrinsics.checkNotNull(viewGroup);
        viewGroup.setVisibility(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StatusLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setHint(@Nullable CharSequence text) {
        TextView textView = this.textView;
        if (textView == null) {
            return;
        }
        if (text == null) {
            text = "";
        }
        textView.setText(text);
    }

    public final void setIcon(@Nullable Drawable drawable) {
        LottieAnimationView lottieAnimationView = this.lottieView;
        if (lottieAnimationView != null) {
            if (lottieAnimationView.isAnimating()) {
                lottieAnimationView.cancelAnimation();
            }
            lottieAnimationView.setImageDrawable(drawable);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StatusLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ StatusLayout(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StatusLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.clickWrapper = new View.OnClickListener() { // from class: xv0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StatusLayout.clickWrapper$lambda$2(StatusLayout.this, view);
            }
        };
    }
}
