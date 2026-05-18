package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.heytap.mcssdk.constant.b;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.databinding.DialogAuthorizeBinding;
import com.zjwh.android_wh_physicalfitness.entity.authorize.AuthorizeBean;
import com.zjwh.android_wh_physicalfitness.entity.authorize.AuthorizeContentBean;
import com.zjwh.android_wh_physicalfitness.entity.authorize.AuthorizeFileBean;
import com.zjwh.android_wh_physicalfitness.entity.authorize.AuthorizeInfo;
import com.zjwh.android_wh_physicalfitness.entity.authorize.AuthorizePreBean;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.CommonLiveBus;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.mvi.auth.AuthorizeContract;
import com.zjwh.android_wh_physicalfitness.mvi.auth.AuthorizePImpl;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.EntryOnePay;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.view.dialog.LuAuthorizeDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/LuAuthorizeDialog;", "", "()V", "Builder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LuAuthorizeDialog {

    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001aH\u0016J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020 H\u0016J\u0012\u0010!\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0012\u0010$\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0014R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/LuAuthorizeDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/mvi/auth/AuthorizeContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnDismissListener;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnShowListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogAuthorizeBinding;", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/DialogAuthorizeBinding;", "binding$delegate", "Lkotlin/Lazy;", "isAgreeProtocol", "", "()Z", "setAgreeProtocol", "(Z)V", "mAppKey", "", "mCode", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/auth/AuthorizeContract$IPresenter;", "sceneCode", "authorizeError", "", "authorizeSuccess", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/authorize/AuthorizeBean;", "getPreAuthorizeInfoError", "getPreAuthorizeInfoSuccess", "Lcom/zjwh/android_wh_physicalfitness/entity/authorize/AuthorizePreBean;", "onDismiss", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onShow", "setBarrageData", b.z, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLuAuthorizeDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LuAuthorizeDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/LuAuthorizeDialog$Builder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,210:1\n256#2,2:211\n1855#3,2:213\n*S KotlinDebug\n*F\n+ 1 LuAuthorizeDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/LuAuthorizeDialog$Builder\n*L\n127#1:211,2\n132#1:213,2\n*E\n"})
    public static final class Builder extends BaseDialog.Builder<Builder> implements AuthorizeContract.IView, BaseDialog.OnDismissListener, BaseDialog.OnShowListener {

        /* renamed from: binding$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy binding;
        private boolean isAgreeProtocol;

        @Nullable
        private String mAppKey;

        @Nullable
        private String mCode;

        @Nullable
        private AuthorizeContract.IPresenter mPresenter;

        @Nullable
        private String sceneCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull final Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.binding = LazyKt.lazy(new Function0<DialogAuthorizeBinding>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.LuAuthorizeDialog$Builder$binding$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final DialogAuthorizeBinding invoke() {
                    DialogAuthorizeBinding bind = DialogAuthorizeBinding.bind(LayoutInflater.from(context).inflate(R.layout.dialog_authorize, (ViewGroup) new FrameLayout(context), false));
                    Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
                    return bind;
                }
            });
            this.sceneCode = "";
            setContentView(getBinding().getRoot());
            setCancelable(false);
            setCanceledOnTouchOutside(false);
            this.mPresenter = new AuthorizePImpl(this);
            addOnDismissListener(this);
            getBinding().selectSportClose.setOnClickListener(new View.OnClickListener() { // from class: b20
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LuAuthorizeDialog.Builder._init_$lambda$0(LuAuthorizeDialog.Builder.this, view);
                }
            });
            ImageView cBoxProtocol = getBinding().cBoxProtocol;
            Intrinsics.checkNotNullExpressionValue(cBoxProtocol, "cBoxProtocol");
            AppExtendKt.setOnClickListen$default(cBoxProtocol, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.LuAuthorizeDialog.Builder.2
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
                    if (Builder.this.getIsAgreeProtocol()) {
                        Builder.this.getBinding().cBoxProtocol.setSelected(false);
                        Builder.this.setAgreeProtocol(false);
                    } else {
                        Builder.this.setAgreeProtocol(true);
                        Builder.this.getBinding().cBoxProtocol.setSelected(true);
                    }
                }
            }, 1, null);
            addOnShowListener(this);
            TextView tvGoAuthorize = getBinding().tvGoAuthorize;
            Intrinsics.checkNotNullExpressionValue(tvGoAuthorize, "tvGoAuthorize");
            AppExtendKt.setOnClickListen$default(tvGoAuthorize, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.LuAuthorizeDialog.Builder.3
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
                    if (!Builder.this.getIsAgreeProtocol()) {
                        ToastUtil.INSTANCE.show("请选阅读并勾选" + ((Object) Builder.this.getBinding().tvProtocol.getText()));
                        return;
                    }
                    if (!Utils.isNetworkConnected(context)) {
                        ToastUtil.INSTANCE.show("请检查您的网络设置");
                        return;
                    }
                    if (TextUtils.isEmpty(Builder.this.mCode) || TextUtils.isEmpty(Builder.this.mAppKey)) {
                        ToastUtil.INSTANCE.show("授权超时，请重新授权");
                        return;
                    }
                    AuthorizeContract.IPresenter iPresenter = Builder.this.mPresenter;
                    if (iPresenter != null) {
                        iPresenter.goAuthorize(Builder.this.mAppKey, Builder.this.mCode);
                    }
                }
            }, 1, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(Builder this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.dismiss();
            CommonLiveBus.INSTANCE.isLuPermissionApp().setValue(Boolean.valueOf(EntryOnePay.luIsAuth));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final DialogAuthorizeBinding getBinding() {
            return (DialogAuthorizeBinding) this.binding.getValue();
        }

        @Override // com.zjwh.android_wh_physicalfitness.mvi.auth.AuthorizeContract.IView
        public void authorizeError() {
            dismiss();
            CommonLiveBus.INSTANCE.isLuPermissionApp().setValue(Boolean.valueOf(EntryOnePay.luIsAuth));
        }

        @Override // com.zjwh.android_wh_physicalfitness.mvi.auth.AuthorizeContract.IView
        public void authorizeSuccess(@Nullable AuthorizeBean bean) {
            dismiss();
            CommonLiveBus.INSTANCE.isLuPermissionApp().setValue(Boolean.TRUE);
        }

        @Override // com.zjwh.android_wh_physicalfitness.mvi.auth.AuthorizeContract.IView
        public void getPreAuthorizeInfoError() {
            dismiss();
            CommonLiveBus.INSTANCE.isLuPermissionApp().setValue(Boolean.valueOf(EntryOnePay.luIsAuth));
        }

        @Override // com.zjwh.android_wh_physicalfitness.mvi.auth.AuthorizeContract.IView
        public void getPreAuthorizeInfoSuccess(@NotNull AuthorizePreBean bean) {
            AuthorizeContentBean authorizeContentBean;
            Intrinsics.checkNotNullParameter(bean, "bean");
            if (!TextUtils.isEmpty(bean.getAccessToken())) {
                authorizeSuccess(bean);
                return;
            }
            DialogAuthorizeBinding binding = getBinding();
            this.mCode = bean.getCode();
            AuthorizeInfo authorizer = bean.getAuthorizer();
            if (authorizer == null || (authorizeContentBean = (AuthorizeContentBean) GsonUtil.getInstance().fromJson(authorizer.getContent(), AuthorizeContentBean.class)) == null) {
                return;
            }
            binding.tvTip.setText(authorizeContentBean.getText());
            UserInfo userInfo = UserManager.getInstance().getUserInfo();
            String username = userInfo != null ? userInfo.getUsername() : null;
            int i = 0;
            if (authorizeContentBean.getShowPhone() == 1 && username != null && username.length() != 0) {
                TextView textView = binding.tvPhone;
                String substring = username.substring(0, 3);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                String substring2 = username.substring(7);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                textView.setText("授权手机号：" + substring + "****" + substring2);
                TextView tvPhone = binding.tvPhone;
                Intrinsics.checkNotNullExpressionValue(tvPhone, "tvPhone");
                tvPhone.setVisibility(0);
            }
            SpannableString spannableString = new SpannableString(CollectionsKt.joinToString$default(authorizeContentBean.getFile(), "", null, null, 0, null, new Function1<AuthorizeFileBean, CharSequence>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.LuAuthorizeDialog$Builder$getPreAuthorizeInfoSuccess$1$1$1$fileContent$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final CharSequence invoke(@NotNull AuthorizeFileBean it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it.getText();
                }
            }, 30, null));
            for (final AuthorizeFileBean authorizeFileBean : authorizeContentBean.getFile()) {
                int length = authorizeFileBean.getText().length() + i;
                spannableString.setSpan(new ClickableSpan() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.LuAuthorizeDialog$Builder$getPreAuthorizeInfoSuccess$1$1$1$1$1
                    @Override // android.text.style.ClickableSpan
                    public void onClick(@NotNull View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Activity activity = LuAuthorizeDialog.Builder.this.getActivity();
                        if (activity != null) {
                            WebViewActivity.INSTANCE.start(activity, authorizeFileBean.getUrl());
                        }
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(@NotNull TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setColor(ContextCompat.getColor(LuAuthorizeDialog.Builder.this.getContextBuilder(), R.color.color_primary));
                        ds.setUnderlineText(false);
                        ds.clearShadowLayer();
                    }
                }, i, length, 34);
                i = length;
            }
            binding.tvProtocol.setMovementMethod(LinkMovementMethod.getInstance());
            binding.tvProtocol.setHighlightColor(ContextCompat.getColor(getContextBuilder(), R.color.transparent));
            binding.tvProtocol.setText(spannableString);
        }

        /* renamed from: isAgreeProtocol, reason: from getter */
        public final boolean getIsAgreeProtocol() {
            return this.isAgreeProtocol;
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnDismissListener
        public void onDismiss(@Nullable BaseDialog dialog) {
            if (this.mPresenter != null) {
                this.mPresenter = null;
            }
            CommonLiveBus.INSTANCE.isLuPermissionApp().setValue(Boolean.valueOf(EntryOnePay.luIsAuth));
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnShowListener
        public void onShow(@Nullable BaseDialog dialog) {
        }

        public final void setAgreeProtocol(boolean z) {
            this.isAgreeProtocol = z;
        }

        @NotNull
        public final Builder setBarrageData(@NotNull String appKey) {
            Intrinsics.checkNotNullParameter(appKey, "appKey");
            this.mAppKey = appKey;
            AuthorizeContract.IPresenter iPresenter = this.mPresenter;
            if (iPresenter != null) {
                iPresenter.getPreAuthorizeInfo(appKey);
            }
            return this;
        }
    }
}
