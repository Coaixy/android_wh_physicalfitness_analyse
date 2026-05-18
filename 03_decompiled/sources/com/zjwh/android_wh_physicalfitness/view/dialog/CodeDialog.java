package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.databinding.ViewCodeDialogBinding;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract;
import com.zjwh.android_wh_physicalfitness.mvi.code.VerCodePImpl;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.view.CountdownView;
import com.zjwh.android_wh_physicalfitness.view.dialog.CommonDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/CodeDialog;", "", "()V", "Builder", "OnListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CodeDialog {

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0012H\u0016J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rR\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/CodeDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/CommonDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/ViewCodeDialogBinding;", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/ViewCodeDialogBinding;", "binding$delegate", "Lkotlin/Lazy;", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/view/dialog/CodeDialog$OnListener;", "mCodePresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IPresenter;", "getCodePresenter", "onCodeFailed", "", "message", "", "onCodeSuccess", "setListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends CommonDialog.Builder<Builder> implements VerCodeContract.IView {

        /* renamed from: binding$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy binding;

        @Nullable
        private OnListener listener;

        @Nullable
        private VerCodeContract.IPresenter mCodePresenter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull final Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.binding = LazyKt.lazy(new Function0<ViewCodeDialogBinding>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.CodeDialog$Builder$binding$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ViewCodeDialogBinding invoke() {
                    ViewCodeDialogBinding bind = ViewCodeDialogBinding.bind(LayoutInflater.from(context).inflate(R.layout.view_code_dialog, (ViewGroup) new FrameLayout(context), false));
                    Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
                    return bind;
                }
            });
            setContentView(getBinding().getRoot());
            getBinding().cvSafeCountdown.setTotalTime(180);
            CountdownView cvSafeCountdown = getBinding().cvSafeCountdown;
            Intrinsics.checkNotNullExpressionValue(cvSafeCountdown, "cvSafeCountdown");
            AppExtendKt.setOnClickListen$default(cvSafeCountdown, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.CodeDialog.Builder.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    UserInfo userInfo = UserManager.getInstance().getUserInfo();
                    if (userInfo != null) {
                        Builder.this.getBinding().cvSafeCountdown.setEnabled(false);
                        VerCodeContract.IPresenter codePresenter = Builder.this.getCodePresenter();
                        Intrinsics.checkNotNull(codePresenter);
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        String username = userInfo.getUsername();
                        Intrinsics.checkNotNullExpressionValue(username, "getUsername(...)");
                        codePresenter.requestVerCode(applicationContext, username, 4);
                    }
                }
            }, 1, null);
            TextView confirmView = getConfirmView();
            if (confirmView != null) {
                AppExtendKt.setOnClickListen$default(confirmView, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.CodeDialog.Builder.2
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
                        String obj = StringsKt.trim((CharSequence) String.valueOf(Builder.this.getBinding().etSafeCode.getText())).toString();
                        if (TextUtils.isEmpty(obj)) {
                            ToastUtil.show(R.string.msg_invalid_ver_code);
                            return;
                        }
                        Builder.this.dismiss();
                        OnListener onListener = Builder.this.listener;
                        if (onListener != null) {
                            onListener.onConfirm(Builder.this.getDialog(), obj);
                        }
                    }
                }, 1, null);
            }
            TextView cancelView = getCancelView();
            if (cancelView != null) {
                AppExtendKt.setOnClickListen$default(cancelView, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.CodeDialog.Builder.3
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
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ViewCodeDialogBinding getBinding() {
            return (ViewCodeDialogBinding) this.binding.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final VerCodeContract.IPresenter getCodePresenter() {
            if (this.mCodePresenter == null) {
                this.mCodePresenter = new VerCodePImpl(getContextBuilder(), this);
            }
            return this.mCodePresenter;
        }

        @Override // com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract.IView
        public void onCodeFailed(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            getBinding().cvSafeCountdown.stop();
            getBinding().cvSafeCountdown.setEnabled(true);
            ToastUtil.INSTANCE.show(message);
        }

        @Override // com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract.IView
        public void onCodeSuccess() {
            getBinding().cvSafeCountdown.start();
        }

        @NotNull
        public final Builder setListener(@Nullable OnListener listener) {
            this.listener = listener;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/CodeDialog$OnListener;", "", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onConfirm", "code", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnListener {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onCancel(@NotNull OnListener onListener, @Nullable BaseDialog baseDialog) {
            }
        }

        void onCancel(@Nullable BaseDialog dialog);

        void onConfirm(@Nullable BaseDialog dialog, @NotNull String code);
    }
}
