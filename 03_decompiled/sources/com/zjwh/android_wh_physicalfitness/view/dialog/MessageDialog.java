package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.StringRes;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.CommonDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog;", "", "()V", "Builder", "OnListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MessageDialog {

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00002\b\b\u0001\u0010\u0018\u001a\u00020\u0006J\u0010\u0010\u0019\u001a\u00020\u00002\b\b\u0001\u0010\u001a\u001a\u00020\u0006J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0006J\u0010\u0010 \u001a\u00020\u00002\b\b\u0001\u0010\u001a\u001a\u00020\u0006J\u0010\u0010!\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\"\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\bJ\u0010\u0010\"\u001a\u00020\u00002\b\b\u0001\u0010\u0018\u001a\u00020\u0006J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u0006'"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/CommonDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "confirmCountDownSeconds", "", "countDownBaseText", "", "countDownHandler", "Landroid/os/Handler;", "countDownTick", "Ljava/lang/Runnable;", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$OnListener;", "messageView", "Landroid/widget/TextView;", "getMessageView", "()Landroid/widget/TextView;", "messageView$delegate", "Lkotlin/Lazy;", "create", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "setCancelTextColor", "id", "setCancelTextColorInt", "color", "setCancelViewVis", "isVisible", "", "setConfirmCountDown", "seconds", "setConfirmTextColorInt", "setListener", "setMessage", "text", "startConfirmCountDown", "", "stopConfirmCountDown", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMessageDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$Builder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n256#2,2:159\n256#2,2:161\n1#3:163\n*S KotlinDebug\n*F\n+ 1 MessageDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$Builder\n*L\n63#1:159,2\n64#1:161,2\n*E\n"})
    public static final class Builder extends CommonDialog.Builder<Builder> {
        private int confirmCountDownSeconds;

        @Nullable
        private CharSequence countDownBaseText;

        @NotNull
        private final Handler countDownHandler;

        @Nullable
        private Runnable countDownTick;

        @Nullable
        private OnListener listener;

        /* renamed from: messageView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy messageView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.messageView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog$Builder$messageView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) MessageDialog.Builder.this.findViewById(R.id.tv_message_message);
                }
            });
            this.countDownHandler = new Handler(Looper.getMainLooper());
            setCustomView(R.layout.message_dialog);
            TextView cancelView = getCancelView();
            if (cancelView != null) {
                AppExtendKt.setOnClickListen$default(cancelView, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.Builder.1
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
                            onListener.onCancel(Builder.this.getDialog());
                        }
                    }
                }, 1, null);
            }
            TextView confirmView = getConfirmView();
            if (confirmView != null) {
                AppExtendKt.setOnClickListen$default(confirmView, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.Builder.2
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
                        Builder.this.dismiss();
                    }
                }, 1, null);
            }
            addOnShowListener(new BaseDialog.OnShowListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.Builder.3
                @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnShowListener
                public void onShow(@Nullable BaseDialog dialog) {
                    if (Builder.this.confirmCountDownSeconds > 0) {
                        Builder.this.startConfirmCountDown();
                    }
                }
            });
            addOnDismissListener(new BaseDialog.OnDismissListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.Builder.4
                @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnDismissListener
                public void onDismiss(@Nullable BaseDialog dialog) {
                    TextView confirmView2;
                    Builder.this.stopConfirmCountDown();
                    if (Builder.this.confirmCountDownSeconds > 0) {
                        CharSequence charSequence = Builder.this.countDownBaseText;
                        if (charSequence != null && (confirmView2 = Builder.this.getConfirmView()) != null) {
                            confirmView2.setText(charSequence);
                        }
                        TextView confirmView3 = Builder.this.getConfirmView();
                        if (confirmView3 != null) {
                            confirmView3.setClickable(true);
                        }
                        TextView confirmView4 = Builder.this.getConfirmView();
                        if (confirmView4 == null) {
                            return;
                        }
                        confirmView4.setAlpha(1.0f);
                    }
                }
            });
        }

        private final TextView getMessageView() {
            return (TextView) this.messageView.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void startConfirmCountDown() {
            final TextView confirmView;
            stopConfirmCountDown();
            int i = this.confirmCountDownSeconds;
            if (i > 0 && (confirmView = getConfirmView()) != null) {
                this.countDownBaseText = confirmView.getText();
                confirmView.setClickable(false);
                confirmView.setAlpha(0.5f);
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = i;
                Runnable runnable = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog$Builder$startConfirmCountDown$tick$1
                    @Override // java.lang.Runnable
                    public void run() {
                        Handler handler;
                        CharSequence charSequence = MessageDialog.Builder.this.countDownBaseText;
                        if (charSequence == null) {
                            return;
                        }
                        int i2 = intRef.element;
                        if (i2 <= 0) {
                            confirmView.setText(charSequence);
                            confirmView.setClickable(true);
                            confirmView.setAlpha(1.0f);
                            MessageDialog.Builder.this.countDownTick = null;
                            return;
                        }
                        confirmView.setText(((Object) charSequence) + "（" + i2 + "秒）");
                        Ref.IntRef intRef2 = intRef;
                        intRef2.element = intRef2.element + (-1);
                        handler = MessageDialog.Builder.this.countDownHandler;
                        handler.postDelayed(this, 1000L);
                    }
                };
                this.countDownTick = runnable;
                runnable.run();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void stopConfirmCountDown() {
            Runnable runnable = this.countDownTick;
            if (runnable != null) {
                this.countDownHandler.removeCallbacks(runnable);
            }
            this.countDownTick = null;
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
        public final Builder setCancelTextColor(@ColorRes int id) {
            TextView cancelView = getCancelView();
            if (cancelView != null) {
                cancelView.setTextColor(getColor(id));
            }
            return this;
        }

        @NotNull
        public final Builder setCancelTextColorInt(@ColorInt int color) {
            TextView cancelView = getCancelView();
            if (cancelView != null) {
                cancelView.setTextColor(color);
            }
            return this;
        }

        @NotNull
        public final Builder setCancelViewVis(boolean isVisible) {
            View lineView = getLineView();
            if (lineView != null) {
                lineView.setVisibility(isVisible ? 0 : 8);
            }
            TextView cancelView = getCancelView();
            if (cancelView != null) {
                cancelView.setVisibility(isVisible ? 0 : 8);
            }
            return this;
        }

        @NotNull
        public final Builder setConfirmCountDown(int seconds) {
            this.confirmCountDownSeconds = RangesKt.coerceAtLeast(seconds, 0);
            return this;
        }

        @NotNull
        public final Builder setConfirmTextColorInt(@ColorInt int color) {
            TextView confirmView = getConfirmView();
            if (confirmView != null) {
                confirmView.setTextColor(color);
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

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$OnListener;", "", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onConfirm", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnListener {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onCancel(@NotNull OnListener onListener, @Nullable BaseDialog baseDialog) {
                if (baseDialog != null) {
                    baseDialog.dismiss();
                }
            }
        }

        void onCancel(@Nullable BaseDialog dialog);

        void onConfirm(@Nullable BaseDialog dialog);
    }
}
