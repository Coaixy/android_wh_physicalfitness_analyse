package com.byazt.wax;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.UUID;

@com.byazt.od.st(st = {0, 1, 201, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class k {
    public static ix<String> st = new ix<String>() { // from class: com.byazt.wax.k.1
        @Override // com.byazt.wax.ix
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public String st(Object... objArr) {
            SharedPreferences sharedPreferences = (SharedPreferences) objArr[0];
            String string = sharedPreferences.getString("cdid", "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            String uuid = UUID.randomUUID().toString();
            sharedPreferences.edit().putString("cdid", uuid).apply();
            return uuid;
        }
    };

    public static String st(SharedPreferences sharedPreferences) {
        return st.ix(sharedPreferences);
    }
}
