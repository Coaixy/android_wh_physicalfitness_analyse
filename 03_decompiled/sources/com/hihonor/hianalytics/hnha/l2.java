package com.hihonor.hianalytics.hnha;

import android.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class l2 extends i2 {
    private l2() {
    }

    public static n2 a() {
        return new l2();
    }

    @Override // com.hihonor.hianalytics.hnha.n2
    public n2 a(String str) {
        return this;
    }

    @Override // com.hihonor.hianalytics.hnha.n2
    public void a(String str, int i, String str2, String str3) {
        if (str == null) {
            return;
        }
        if (i != 3 && i != 5 && i == 6) {
            Log.e(str2, str);
        }
        n2 n2Var = this.f5089a;
        if (n2Var != null) {
            n2Var.a(null, 0, str2, str3);
        }
    }
}
