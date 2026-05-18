package com.yfanads.android.db.imp;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.yfanads.android.YFAdsManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class f implements com.yfanads.android.db.inf.a<String> {
    @Override // com.yfanads.android.db.inf.a
    public final String a(String str) {
        return YFAdsManager.getInstance().getContext().getSharedPreferences("adsConfig", 0).getString(str, null);
    }

    @Override // com.yfanads.android.db.inf.a
    public final boolean a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        SharedPreferences.Editor edit = YFAdsManager.getInstance().getContext().getSharedPreferences("adsConfig", 0).edit();
        edit.putString(str, str2);
        edit.apply();
        return true;
    }
}
