package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.CommonDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.VipMessageDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/VipMessageDialog;", "", "()V", "Builder", "OnListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VipMessageDialog {

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00002\b\b\u0001\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010\u0018\u001a\u00020\u00002\b\b\u0001\u0010\u0015\u001a\u00020\u0016R\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u0004\u0018\u00010\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/VipMessageDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/CommonDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "iconMessageView", "Landroid/widget/ImageView;", "getIconMessageView", "()Landroid/widget/ImageView;", "iconMessageView$delegate", "Lkotlin/Lazy;", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/view/dialog/VipMessageDialog$OnListener;", "messageView", "Landroid/widget/TextView;", "getMessageView", "()Landroid/widget/TextView;", "messageView$delegate", "create", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "setIcon", "id", "", "setListener", "setMessage", "text", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends CommonDialog.Builder<Builder> {

        /* renamed from: iconMessageView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy iconMessageView;

        @Nullable
        private OnListener listener;

        /* renamed from: messageView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy messageView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.messageView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.VipMessageDialog$Builder$messageView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) VipMessageDialog.Builder.this.findViewById(R.id.tv_message_message);
                }
            });
            this.iconMessageView = LazyKt.lazy(new Function0<ImageView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.VipMessageDialog$Builder$iconMessageView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final ImageView invoke() {
                    return (ImageView) VipMessageDialog.Builder.this.findViewById(R.id.iv_vip_message);
                }
            });
            setCustomView(R.layout.vip_message_dialog);
            TextView confirmView = getConfirmView();
            if (confirmView != null) {
                AppExtendKt.setOnClickListen$default(confirmView, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.VipMessageDialog.Builder.1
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
                        Builder.this.autoDismiss();
                        OnListener onListener = Builder.this.listener;
                        if (onListener != null) {
                            onListener.onConfirm(Builder.this.getDialog());
                        }
                    }
                }, 1, null);
            }
        }

        private final ImageView getIconMessageView() {
            return (ImageView) this.iconMessageView.getValue();
        }

        private final TextView getMessageView() {
            return (TextView) this.messageView.getValue();
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder
        @NotNull
        public BaseDialog create() {
            TextView messageView = getMessageView();
            if (Intrinsics.areEqual("", String.valueOf(messageView != null ? messageView.getText() : null))) {
                throw new IllegalArgumentException("Dialog message not null");
            }
            return super.create();
        }

        @NotNull
        public final Builder setIcon(@DrawableRes int id) {
            ImageView iconMessageView = getIconMessageView();
            if (iconMessageView != null) {
                iconMessageView.setImageResource(id);
            }
            return this;
        }

        @NotNull
        public final Builder setListener(@Nullable OnListener listener) {
            this.listener = listener;
            return this;
        }

        @NotNull
        public final Builder setMessage(@StringRes int id) {
            setMessage(getString(id));
            return this;
        }

        @NotNull
        public final Builder setMessage(@Nullable CharSequence text) {
            TextView messageView = getMessageView();
            if (messageView != null) {
                messageView.setText(text);
            }
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/VipMessageDialog$OnListener;", "", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onConfirm", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
