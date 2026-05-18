package com.zjwh.android_wh_physicalfitness.mvi.register;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.FlyVerifyData;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/register/FlyVerifyPreActivity$setupPrivacyAgreement$operatorPrivacySpan$1", "Landroid/text/style/ClickableSpan;", "onClick", "", "widget", "Landroid/view/View;", "updateDrawState", "ds", "Landroid/text/TextPaint;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FlyVerifyPreActivity$setupPrivacyAgreement$operatorPrivacySpan$1 extends ClickableSpan {
    final /* synthetic */ FlyVerifyPreActivity this$0;

    public FlyVerifyPreActivity$setupPrivacyAgreement$operatorPrivacySpan$1(FlyVerifyPreActivity flyVerifyPreActivity) {
        this.this$0 = flyVerifyPreActivity;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View widget) {
        FlyVerifyData flyVerifyData;
        String privacyUrl;
        Intrinsics.checkNotNullParameter(widget, "widget");
        flyVerifyData = this.this$0.flyVerifyData;
        if (flyVerifyData == null || (privacyUrl = flyVerifyData.getPrivacyUrl()) == null) {
            return;
        }
        WebViewActivity.INSTANCE.start(this.this$0, privacyUrl);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        ds.setColor(this.this$0.getColor(R.color.color_text_white));
        ds.setUnderlineText(false);
    }
}
