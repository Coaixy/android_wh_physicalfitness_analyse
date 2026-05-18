package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.alipay.sdk.widget.d;
import com.huawei.openalliance.ad.constant.br;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.databinding.DialogBottomTipBinding;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/BottomTipDialog;", "", "()V", "Builder", "OnListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BottomTipDialog {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fR\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/BottomTipDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogBottomTipBinding;", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/DialogBottomTipBinding;", "binding$delegate", "Lkotlin/Lazy;", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/view/dialog/BottomTipDialog$OnListener;", "setCancelText", "text", "", "setConfirmText", "setListener", "setMessage", "message", d.f, "title", "setTitleIcon", "iconText", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBottomTipDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomTipDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/BottomTipDialog$Builder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,131:1\n256#2,2:132\n256#2,2:134\n256#2,2:136\n*S KotlinDebug\n*F\n+ 1 BottomTipDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/BottomTipDialog$Builder\n*L\n109#1:132,2\n111#1:134,2\n117#1:136,2\n*E\n"})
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
            this.binding = LazyKt.lazy(new Function0<DialogBottomTipBinding>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog$Builder$binding$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final DialogBottomTipBinding invoke() {
                    DialogBottomTipBinding bind = DialogBottomTipBinding.bind(LayoutInflater.from(context).inflate(R.layout.dialog_bottom_tip, (ViewGroup) new FrameLayout(context), false));
                    Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
                    return bind;
                }
            });
            setContentView(getBinding().getRoot());
            ImageView dialogClose = getBinding().dialogClose;
            Intrinsics.checkNotNullExpressionValue(dialogClose, "dialogClose");
            AppExtendKt.setOnClickListen$default(dialogClose, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.Builder.1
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
                    OnListener onListener = Builder.this.listener;
                    if (onListener != null) {
                        onListener.onClose(Builder.this.getDialog());
                    }
                    Builder.this.dismiss();
                }
            }, 1, null);
            TextView tvUiCancel = getBinding().tvUiCancel;
            Intrinsics.checkNotNullExpressionValue(tvUiCancel, "tvUiCancel");
            AppExtendKt.setOnClickListen$default(tvUiCancel, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.Builder.2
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
                    OnListener onListener = Builder.this.listener;
                    if (onListener != null) {
                        onListener.onCancel(Builder.this.getDialog());
                    }
                    Builder.this.dismiss();
                }
            }, 1, null);
            TextView tvUiConfirm = getBinding().tvUiConfirm;
            Intrinsics.checkNotNullExpressionValue(tvUiConfirm, "tvUiConfirm");
            AppExtendKt.setOnClickListen$default(tvUiConfirm, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.Builder.3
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
                    OnListener onListener = Builder.this.listener;
                    if (onListener != null) {
                        onListener.onConfirm(Builder.this.getDialog());
                    }
                    Builder.this.dismiss();
                }
            }, 1, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final DialogBottomTipBinding getBinding() {
            return (DialogBottomTipBinding) this.binding.getValue();
        }

        @NotNull
        public final Builder setCancelText(@Nullable String text) {
            if (text == null) {
                TextView tvUiCancel = getBinding().tvUiCancel;
                Intrinsics.checkNotNullExpressionValue(tvUiCancel, "tvUiCancel");
                tvUiCancel.setVisibility(8);
            } else {
                TextView tvUiCancel2 = getBinding().tvUiCancel;
                Intrinsics.checkNotNullExpressionValue(tvUiCancel2, "tvUiCancel");
                tvUiCancel2.setVisibility(0);
                getBinding().tvUiCancel.setText(text);
            }
            return this;
        }

        @NotNull
        public final Builder setConfirmText(@Nullable String text) {
            if (text == null) {
                TextView tvUiConfirm = getBinding().tvUiConfirm;
                Intrinsics.checkNotNullExpressionValue(tvUiConfirm, "tvUiConfirm");
                tvUiConfirm.setVisibility(8);
            } else {
                getBinding().tvUiConfirm.setText(text);
            }
            return this;
        }

        @NotNull
        public final Builder setListener(@Nullable OnListener listener) {
            this.listener = listener;
            return this;
        }

        @NotNull
        public final Builder setMessage(@Nullable String message) {
            if (Intrinsics.areEqual(getBinding().dialogTitle.getText().toString(), "跑步冻结")) {
                final long parseLong = (message != null ? Long.parseLong(message) : 0L) * 1000;
                new CountDownTimer(parseLong) { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog$Builder$setMessage$1$downTimer$1
                    @Override // android.os.CountDownTimer
                    public void onFinish() {
                        BottomTipDialog.Builder.this.dismiss();
                    }

                    @Override // android.os.CountDownTimer
                    public void onTick(long millisUntilFinished) {
                        DialogBottomTipBinding binding;
                        long j = 86400000;
                        long j2 = millisUntilFinished / j;
                        long j3 = 3600000;
                        long j4 = (millisUntilFinished % j) / j3;
                        long j5 = 60000;
                        long j6 = (millisUntilFinished % j3) / j5;
                        long j7 = (millisUntilFinished % j5) / 1000;
                        String str = "";
                        if (j2 > 0) {
                            str = "" + j2 + " 天";
                        }
                        if (j4 > 0) {
                            if (str.length() > 0) {
                                str = str + PPSLabelView.Code;
                            }
                            str = str + j4 + " 时";
                        }
                        if (j6 > 0) {
                            if (str.length() > 0) {
                                str = str + PPSLabelView.Code;
                            }
                            str = str + j6 + " 分";
                        }
                        if (j7 > 0) {
                            if (str.length() > 0) {
                                str = str + PPSLabelView.Code;
                            }
                            str = str + j7 + " 秒";
                        }
                        binding = BottomTipDialog.Builder.this.getBinding();
                        TextView dialogMessage = binding.dialogMessage;
                        Intrinsics.checkNotNullExpressionValue(dialogMessage, "dialogMessage");
                        AppExtendKt.setTextSpan(dialogMessage, "您已被查出跑步违规。无法进行跑步，将在" + str + " 后解冻", AppExtendKt.go(TuplesKt.to(19, Integer.valueOf(r11.length() - 3)), new ForegroundColorSpan(AppExtendKt.toResourceColor(R.color.color_warning))));
                    }
                }.start();
            } else {
                getBinding().dialogMessage.setText(message);
            }
            return this;
        }

        @NotNull
        public final Builder setTitle(@Nullable String title) {
            getBinding().dialogTitle.setText(title);
            return this;
        }

        @NotNull
        public final Builder setTitleIcon(@Nullable String iconText) {
            getBinding().titleIcon.setText(iconText);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/BottomTipDialog$OnListener;", "", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onClose", "onConfirm", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnListener {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onClose(@NotNull OnListener onListener, @Nullable BaseDialog baseDialog) {
            }
        }

        void onCancel(@Nullable BaseDialog dialog);

        void onClose(@Nullable BaseDialog dialog);

        void onConfirm(@Nullable BaseDialog dialog);
    }
}
