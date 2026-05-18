package com.hihonor.adsdk.reward.e;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.reward.R;
import com.hihonor.adsdk.reward.e.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class h extends com.hihonor.adsdk.reward.e.a<b> {

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5013a;

        static {
            a.EnumC0496a.values();
            int[] iArr = new int[4];
            f5013a = iArr;
            try {
                a.EnumC0496a enumC0496a = a.EnumC0496a.LAYOUT_NORMAL_DOWNLOAD;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                int[] iArr2 = f5013a;
                a.EnumC0496a enumC0496a2 = a.EnumC0496a.LAYOUT_LARGE_DOWNLOAD;
                iArr2[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                int[] iArr3 = f5013a;
                a.EnumC0496a enumC0496a3 = a.EnumC0496a.LAYOUT_NORMAL;
                iArr3[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                int[] iArr4 = f5013a;
                a.EnumC0496a enumC0496a4 = a.EnumC0496a.LAYOUT_LARGE;
                iArr4[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public h(@NonNull BaseAd baseAd) {
        super(baseAd);
    }

    @Override // com.hihonor.adsdk.reward.e.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b a(@NonNull View view, @NonNull Context context) {
        return com.hihonor.adsdk.reward.c.a() ? new s(view, context) : new u(view, context);
    }

    @Override // com.hihonor.adsdk.reward.e.a
    public int a() {
        int ordinal = b().ordinal();
        return (ordinal == 1 || ordinal == 3) ? R.layout.honor_ads_reward_portrait_style1_download : R.layout.honor_ads_reward_portrait_style1;
    }
}
