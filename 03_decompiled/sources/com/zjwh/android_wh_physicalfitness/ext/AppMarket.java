package com.zjwh.android_wh_physicalfitness.ext;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.byazt.pw.BaseConstants;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005J\n\u0010\u0006\u001a\u00020\u0007*\u00020\u0005J\n\u0010\b\u001a\u00020\u0007*\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/ext/AppMarket;", "", "()V", "hasAppMarket", "", "Landroid/app/Activity;", "openAppMarket", "", "openTencentMarket", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AppMarket {

    @NotNull
    public static final AppMarket INSTANCE = new AppMarket();

    private AppMarket() {
    }

    public final boolean hasAppMarket(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        try {
            new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(BaseConstants.MARKET_PREFIX + activity.getPackageName())).addFlags(268435456);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void openAppMarket(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Uri parse = Uri.parse(BaseConstants.MARKET_PREFIX + activity.getPackageName());
        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, parse);
        intent.addFlags(268435456);
        activity.startActivity(intent);
    }

    public final void openTencentMarket(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        WebViewActivity.INSTANCE.start(activity, "https://sj.qq.com/appdetail/com.zjwh.android_wh_physicalfitness");
    }
}
