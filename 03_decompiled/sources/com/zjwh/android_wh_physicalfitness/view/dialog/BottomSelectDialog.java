package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import com.alipay.sdk.widget.d;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.AnimAction;
import com.zjwh.android_wh_physicalfitness.databinding.DialogBottomSelectBinding;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/BottomSelectDialog;", "", "()V", "Builder", "OnListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BottomSelectDialog {

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\r\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0011J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0014\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0011J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0011J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cR\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/BottomSelectDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogBottomSelectBinding;", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/DialogBottomSelectBinding;", "binding$delegate", "Lkotlin/Lazy;", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/view/dialog/BottomSelectDialog$OnListener;", "setCancel", "text", "", "id", "", "setCancelVisibility", RemoteMessageConst.Notification.VISIBILITY, "setConfirm", "setConfirmVisibility", "setListener", d.f, "sp", "Landroid/text/SpannableString;", "resId", "title", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends BaseDialog.Builder<Builder> {

        /* renamed from: binding$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy binding;

        @Nullable
        private OnListener listener;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull final Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.binding = LazyKt.lazy(new Function0<DialogBottomSelectBinding>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.BottomSelectDialog$Builder$binding$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final DialogBottomSelectBinding invoke() {
                    DialogBottomSelectBinding bind = DialogBottomSelectBinding.bind(LayoutInflater.from(context).inflate(R.layout.dialog_bottom_select, (ViewGroup) new FrameLayout(context), false));
                    Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
                    return bind;
                }
            });
            setContentView(getBinding().getRoot());
            setAnimStyle(AnimAction.INSTANCE.getANIM_BOTTOM());
            TextView tvUiCancel = getBinding().tvUiCancel;
            Intrinsics.checkNotNullExpressionValue(tvUiCancel, "tvUiCancel");
            AppExtendKt.setOnClickListen$default(tvUiCancel, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.BottomSelectDialog.Builder.1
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
                    OnListener onListener = Builder.this.listener;
                    if (onListener != null) {
                        onListener.onCancel(Builder.this.getDialog());
                    }
                }
            }, 1, null);
            TextView tvUiConfirm = getBinding().tvUiConfirm;
            Intrinsics.checkNotNullExpressionValue(tvUiConfirm, "tvUiConfirm");
            AppExtendKt.setOnClickListen$default(tvUiConfirm, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.BottomSelectDialog.Builder.2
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
                    OnListener onListener = Builder.this.listener;
                    if (onListener != null) {
                        onListener.onConfirm(Builder.this.getDialog());
                    }
                }
            }, 1, null);
            TextView tvSecret = getBinding().tvSecret;
            Intrinsics.checkNotNullExpressionValue(tvSecret, "tvSecret");
            AppExtendKt.setOnClickListen$default(tvSecret, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.BottomSelectDialog.Builder.3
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
                    Activity scanForActivity = Utils.scanForActivity(Builder.this.getContextBuilder());
                    Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
                    companion.start(scanForActivity, Builder.this.getContextBuilder().getString(R.string.secret_url));
                }
            }, 1, null);
        }

        private final DialogBottomSelectBinding getBinding() {
            return (DialogBottomSelectBinding) this.binding.getValue();
        }

        @NotNull
        public final Builder setCancel(@StringRes int id) {
            return setCancel(getString(id));
        }

        @NotNull
        public final Builder setCancelVisibility(int visibility) {
            getBinding().tvUiCancel.setVisibility(visibility);
            return this;
        }

        @NotNull
        public final Builder setConfirm(@StringRes int id) {
            return setConfirm(getString(id));
        }

        @NotNull
        public final Builder setConfirmVisibility(int visibility) {
            getBinding().tvUiConfirm.setVisibility(visibility);
            return this;
        }

        @NotNull
        public final Builder setListener(@Nullable OnListener listener) {
            this.listener = listener;
            return this;
        }

        @NotNull
        public final Builder setTitle(@Nullable String title) {
            TextView textView = getBinding().tvContent;
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            return this;
        }

        @NotNull
        public final Builder setCancel(@Nullable CharSequence text) {
            getBinding().tvUiCancel.setText(text);
            return this;
        }

        @NotNull
        public final Builder setConfirm(@Nullable CharSequence text) {
            getBinding().tvUiConfirm.setText(text);
            return this;
        }

        @NotNull
        public final Builder setTitle(int resId) {
            getBinding().tvContent.setText(getString(resId));
            return this;
        }

        @NotNull
        public final Builder setTitle(@NotNull SpannableString sp) {
            Intrinsics.checkNotNullParameter(sp, "sp");
            getBinding().tvContent.setText(sp);
            getBinding().tvContent.setVisibility(0);
            getBinding().tvContent.setMovementMethod(LinkMovementMethod.getInstance());
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/BottomSelectDialog$OnListener;", "", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onConfirm", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnListener {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onCancel(@NotNull OnListener onListener, @Nullable BaseDialog baseDialog) {
            }

            public static void onConfirm(@NotNull OnListener onListener, @Nullable BaseDialog baseDialog) {
            }
        }

        void onCancel(@Nullable BaseDialog dialog);

        void onConfirm(@Nullable BaseDialog dialog);
    }
}
