package com.hihonor.adsdk.reward.e;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.reward.R;
import com.hihonor.adsdk.reward.e.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class m extends com.hihonor.adsdk.reward.e.a<b> {

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5018a;

        static {
            a.EnumC0496a.values();
            int[] iArr = new int[4];
            f5018a = iArr;
            try {
                a.EnumC0496a enumC0496a = a.EnumC0496a.LAYOUT_NORMAL;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                int[] iArr2 = f5018a;
                a.EnumC0496a enumC0496a2 = a.EnumC0496a.LAYOUT_NORMAL_DOWNLOAD;
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                int[] iArr3 = f5018a;
                a.EnumC0496a enumC0496a3 = a.EnumC0496a.LAYOUT_LARGE;
                iArr3[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public m(@NonNull BaseAd baseAd) {
        super(baseAd);
    }

    @Override // com.hihonor.adsdk.reward.e.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b a(@NonNull View view, @NonNull Context context) {
        return new t(view, context);
    }

    @Override // com.hihonor.adsdk.reward.e.a
    public int a() {
        int ordinal = b().ordinal();
        return ordinal != 0 ? ordinal != 1 ? ordinal != 2 ? R.layout.honor_ads_reward_portrait_style2_download : R.layout.honor_ads_reward_portrait_style2 : R.layout.honor_ads_reward_horizontal_720_1280_08_download : R.layout.honor_ads_reward_horizontal_720_1280_08;
    }
}
