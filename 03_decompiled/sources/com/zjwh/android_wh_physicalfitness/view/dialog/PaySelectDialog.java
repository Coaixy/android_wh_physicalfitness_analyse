package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.AppCompatImageView;
import com.alipay.sdk.widget.d;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.databinding.DialogPaySelectBinding;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.SettingBar;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/PaySelectDialog;", "", "()V", "Builder", "OnPayListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PaySelectDialog {

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0010\u001a\u00020\u00002\b\b\u0001\u0010\u0013\u001a\u00020\u000eJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000eJ\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0017\u001a\u00020\u00002\b\b\u0001\u0010\u0013\u001a\u00020\u000eR\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/PaySelectDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogPaySelectBinding;", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/DialogPaySelectBinding;", "binding$delegate", "Lkotlin/Lazy;", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/view/dialog/PaySelectDialog$OnPayListener;", "payChannel", "", "setListener", "setMoney", "money", "", "id", "setPayChannel", "", "payChannelType", d.f, "title", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends BaseDialog.Builder<Builder> {

        /* renamed from: binding$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy binding;

        @Nullable
        private OnPayListener listener;
        private int payChannel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull final Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.binding = LazyKt.lazy(new Function0<DialogPaySelectBinding>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PaySelectDialog$Builder$binding$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final DialogPaySelectBinding invoke() {
                    DialogPaySelectBinding bind = DialogPaySelectBinding.bind(LayoutInflater.from(context).inflate(R.layout.dialog_pay_select, (ViewGroup) new FrameLayout(context), false));
                    Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
                    return bind;
                }
            });
            this.payChannel = 1;
            setContentView(getBinding().getRoot());
            AppCompatImageView ivPayClose = getBinding().ivPayClose;
            Intrinsics.checkNotNullExpressionValue(ivPayClose, "ivPayClose");
            AppExtendKt.setOnClickListen$default(ivPayClose, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PaySelectDialog.Builder.1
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
            setPayChannel(1);
            SettingBar tvAliPay = getBinding().tvAliPay;
            Intrinsics.checkNotNullExpressionValue(tvAliPay, "tvAliPay");
            AppExtendKt.setOnClickListen$default(tvAliPay, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PaySelectDialog.Builder.2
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
                    Builder.this.setPayChannel(1);
                }
            }, 1, null);
            SettingBar tvWxPay = getBinding().tvWxPay;
            Intrinsics.checkNotNullExpressionValue(tvWxPay, "tvWxPay");
            AppExtendKt.setOnClickListen$default(tvWxPay, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PaySelectDialog.Builder.3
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
                    Builder.this.setPayChannel(2);
                }
            }, 1, null);
            TextView goPay = getBinding().goPay;
            Intrinsics.checkNotNullExpressionValue(goPay, "goPay");
            AppExtendKt.setOnClickListen$default(goPay, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PaySelectDialog.Builder.4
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
                    OnPayListener onPayListener = Builder.this.listener;
                    if (onPayListener != null) {
                        onPayListener.onSelected(Builder.this.getDialog(), Builder.this.payChannel);
                    }
                    Builder.this.dismiss();
                }
            }, 1, null);
        }

        private final DialogPaySelectBinding getBinding() {
            return (DialogPaySelectBinding) this.binding.getValue();
        }

        @NotNull
        public final Builder setListener(@Nullable OnPayListener listener) {
            this.listener = listener;
            return this;
        }

        @NotNull
        public final Builder setMoney(@StringRes int id) {
            setMoney(getString(id));
            return this;
        }

        public final void setPayChannel(int payChannelType) {
            this.payChannel = payChannelType;
            getBinding().tvAliPay.setSelected(payChannelType == 1);
            getBinding().tvWxPay.setSelected(payChannelType == 2);
        }

        @NotNull
        public final Builder setTitle(@StringRes int id) {
            setTitle(getString(id));
            return this;
        }

        @NotNull
        public final Builder setMoney(@Nullable CharSequence money) {
            getBinding().tvPayMoney.setText("￥" + ((Object) money));
            return this;
        }

        @NotNull
        public final Builder setTitle(@Nullable CharSequence title) {
            getBinding().tvPayTitle.setText(title);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/PaySelectDialog$OnPayListener;", "", "onSelected", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "type", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnPayListener {
        void onSelected(@Nullable BaseDialog dialog, int type);
    }
}
