package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.AnimAction;
import com.zjwh.android_wh_physicalfitness.databinding.LayoutAggrementDialogBinding;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.view.dialog.AgreementDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/AgreementDialog;", "", "()V", "Builder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AgreementDialog {

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/AgreementDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnDismissListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/LayoutAggrementDialogBinding;", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/LayoutAggrementDialogBinding;", "binding$delegate", "Lkotlin/Lazy;", "onDismiss", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "setAgreeListener", br.f.s, "Landroid/view/View$OnClickListener;", "setRefuseListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends BaseDialog.Builder<Builder> implements BaseDialog.OnDismissListener {

        /* renamed from: binding$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull final Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.binding = LazyKt.lazy(new Function0<LayoutAggrementDialogBinding>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AgreementDialog$Builder$binding$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final LayoutAggrementDialogBinding invoke() {
                    LayoutAggrementDialogBinding bind = LayoutAggrementDialogBinding.bind(LayoutInflater.from(context).inflate(R.layout.layout_aggrement_dialog, (ViewGroup) new FrameLayout(context), false));
                    Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
                    return bind;
                }
            });
            setContentView(getBinding().getRoot());
            setCancelable(false);
            addOnDismissListener(this);
            setAnimStyle(AnimAction.INSTANCE.getANIM_BOTTOM());
            SpannableString spannableString = new SpannableString("我们申请获取您的OAID(可变匿名设备标识信息)用于广告个性化推荐，我们可能会与广告主、广告发布平台、广告经营者共享OAID，以实现广告个性化推荐及提高广告推荐效果的目的。您可以通过【我的-设置-隐私设置-个人信息与权限-个性化内容推荐】中自行控制OAID收集的关闭或开启。您关闭后OAID收集后，我们将不再基于广告个性化推荐的目的收集处理您的OAID，而仅会向您推送与您的偏好无关的具有普遍性的厂告。\n");
            spannableString.setSpan(new ClickableSpan() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AgreementDialog.Builder.1
                @Override // android.text.style.ClickableSpan
                public void onClick(@NotNull View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(@NotNull TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(ContextCompat.getColor(context, R.color.color_primary));
                    ds.setUnderlineText(false);
                    ds.clearShadowLayer();
                }
            }, 91, AdEventType.AD_MINI_APP, 34);
            getBinding().tvTip2.setText(spannableString);
            getBinding().tvTip2.setMovementMethod(LinkMovementMethod.getInstance());
            getBinding().tvTip2.setHighlightColor(ContextCompat.getColor(context, android.R.color.transparent));
            SpannableString spannableString2 = new SpannableString("请您在使用我们的服务前仔细阅读《用户协议》和《隐私政策》与《儿童隐私政策》。请您知悉，您同意隐私政策仅代表您已了解应用提供的功能，以及功能运行所需的必要个人信息，并不代表您已同意我们可以收集非必要个人信息，非必要个人信息会根据您使用过程中的授权情况单独征求您的同意。");
            spannableString2.setSpan(new ClickableSpan() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AgreementDialog.Builder.2
                @Override // android.text.style.ClickableSpan
                public void onClick(@NotNull View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                    Activity scanForActivity = Utils.scanForActivity(Builder.this.getContextBuilder());
                    Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
                    companion.start(scanForActivity, Builder.this.getContextBuilder().getString(R.string.clause_url));
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(@NotNull TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(ContextCompat.getColor(context, R.color.color_primary));
                    ds.setUnderlineText(false);
                    ds.clearShadowLayer();
                }
            }, 15, 21, 34);
            spannableString2.setSpan(new ClickableSpan() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AgreementDialog.Builder.3
                @Override // android.text.style.ClickableSpan
                public void onClick(@NotNull View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                    Activity scanForActivity = Utils.scanForActivity(Builder.this.getContextBuilder());
                    Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
                    companion.start(scanForActivity, Builder.this.getContextBuilder().getString(R.string.secret_url));
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(@NotNull TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(ContextCompat.getColor(context, R.color.color_primary));
                    ds.setUnderlineText(false);
                    ds.clearShadowLayer();
                }
            }, 22, 28, 34);
            spannableString2.setSpan(new ClickableSpan() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.AgreementDialog.Builder.4
                @Override // android.text.style.ClickableSpan
                public void onClick(@NotNull View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                    Activity scanForActivity = Utils.scanForActivity(Builder.this.getContextBuilder());
                    Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
                    companion.start(scanForActivity, Builder.this.getContextBuilder().getString(R.string.child_secret_url));
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(@NotNull TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(ContextCompat.getColor(context, R.color.color_primary));
                    ds.setUnderlineText(false);
                    ds.clearShadowLayer();
                }
            }, 29, 37, 18);
            getBinding().tvMessage.setText(spannableString2);
            getBinding().tvMessage.setMovementMethod(LinkMovementMethod.getInstance());
            getBinding().tvMessage.setHighlightColor(ContextCompat.getColor(context, android.R.color.transparent));
        }

        private final LayoutAggrementDialogBinding getBinding() {
            return (LayoutAggrementDialogBinding) this.binding.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setAgreeListener$lambda$3$lambda$2(View.OnClickListener onClickListener, View view) {
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setRefuseListener$lambda$1$lambda$0(View.OnClickListener onClickListener, View view) {
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnDismissListener
        public void onDismiss(@Nullable BaseDialog dialog) {
        }

        @NotNull
        public final Builder setAgreeListener(@Nullable final View.OnClickListener listener) {
            getBinding().tvAgree.setOnClickListener(new View.OnClickListener() { // from class: o0OO000
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AgreementDialog.Builder.setAgreeListener$lambda$3$lambda$2(listener, view);
                }
            });
            return this;
        }

        @NotNull
        public final Builder setRefuseListener(@Nullable final View.OnClickListener listener) {
            getBinding().tvRefuse.setOnClickListener(new View.OnClickListener() { // from class: o0OO000o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AgreementDialog.Builder.setRefuseListener$lambda$1$lambda$0(listener, view);
                }
            });
            return this;
        }
    }
}
