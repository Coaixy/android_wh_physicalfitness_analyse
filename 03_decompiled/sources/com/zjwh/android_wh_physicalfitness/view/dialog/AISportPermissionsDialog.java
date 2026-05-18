package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.app.Activity;
import android.content.Context;
import android.widget.TextView;
import androidx.annotation.StringRes;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.AnimAction;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.AISportPermissionsDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/AISportPermissionsDialog;", "", "()V", "Builder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AISportPermissionsDialog {

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010\u001c\u001a\u00020\u00002\b\b\u0001\u0010\u001f\u001a\u00020 R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001d\u0010\r\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000e\u0010\nR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0013\u0010\nR\u001d\u0010\u0015\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0016\u0010\n¨\u0006!"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/AISportPermissionsDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "autoDismiss", "", "cancelView", "Landroid/widget/TextView;", "getCancelView", "()Landroid/widget/TextView;", "cancelView$delegate", "Lkotlin/Lazy;", "confirmView", "getConfirmView", "confirmView$delegate", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$OnListener;", "messageView", "getMessageView", "messageView$delegate", "titleView", "getTitleView", "titleView$delegate", "", "create", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "setListener", "setMessage", "text", "", "id", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends BaseDialog.Builder<Builder> {
        private boolean autoDismiss;

        /* renamed from: cancelView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy cancelView;

        /* renamed from: confirmView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy confirmView;

        @Nullable
        private MessageDialog.OnListener listener;

        /* renamed from: messageView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy messageView;

        /* renamed from: titleView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy titleView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.autoDismiss = true;
            this.titleView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AISportPermissionsDialog$Builder$titleView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) AISportPermissionsDialog.Builder.this.findViewById(R.id.tv_ui_title);
                }
            });
            this.cancelView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AISportPermissionsDialog$Builder$cancelView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) AISportPermissionsDialog.Builder.this.findViewById(R.id.tv_ui_cancel);
                }
            });
            this.confirmView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AISportPermissionsDialog$Builder$confirmView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) AISportPermissionsDialog.Builder.this.findViewById(R.id.tv_ui_confirm);
                }
            });
            this.messageView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AISportPermissionsDialog$Builder$messageView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) AISportPermissionsDialog.Builder.this.findViewById(R.id.tv_message_message);
                }
            });
            setContentView(R.layout.ai_sport_permission_dialog);
            setAnimStyle(AnimAction.INSTANCE.getANIM_IOS());
            setGravity(17);
            TextView cancelView = getCancelView();
            if (cancelView != null) {
                AppExtendKt.setOnClickListen$default(cancelView, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AISportPermissionsDialog.Builder.1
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
                        MessageDialog.OnListener onListener = Builder.this.listener;
                        if (onListener != null) {
                            onListener.onCancel(Builder.this.getDialog());
                        }
                    }
                }, 1, null);
            }
            TextView confirmView = getConfirmView();
            if (confirmView != null) {
                AppExtendKt.setOnClickListen$default(confirmView, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AISportPermissionsDialog.Builder.2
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
                        MessageDialog.OnListener onListener = Builder.this.listener;
                        if (onListener != null) {
                            onListener.onConfirm(Builder.this.getDialog());
                        }
                    }
                }, 1, null);
            }
            TextView messageView = getMessageView();
            if (messageView != null) {
                AppExtendKt.setOnClickListen$default(messageView, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AISportPermissionsDialog.Builder.3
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
                        Activity activity = Builder.this.getActivity();
                        if (activity != null) {
                            WebViewActivity.INSTANCE.start(activity, Builder.this.getString(R.string.secret_url));
                        }
                    }
                }, 1, null);
            }
        }

        private final TextView getCancelView() {
            return (TextView) this.cancelView.getValue();
        }

        private final TextView getConfirmView() {
            return (TextView) this.confirmView.getValue();
        }

        private final TextView getMessageView() {
            return (TextView) this.messageView.getValue();
        }

        private final TextView getTitleView() {
            return (TextView) this.titleView.getValue();
        }

        public final void autoDismiss() {
            if (this.autoDismiss) {
                dismiss();
            }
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
        public final Builder setListener(@Nullable MessageDialog.OnListener listener) {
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
            TextView titleView = getTitleView();
            if (titleView != null) {
                titleView.setText(text);
            }
            return this;
        }
    }
}
