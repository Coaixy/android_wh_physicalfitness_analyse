package com.huawei.hms.ads;

import android.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class fj extends ff {
    private fj() {
    }

    public static fm Code() {
        return new fj();
    }

    @Override // com.huawei.hms.ads.fm
    public fm Code(String str, String str2) {
        fm fmVar = this.Code;
        if (fmVar != null) {
            fmVar.Code(str, str2);
        }
        return this;
    }

    @Override // com.huawei.hms.ads.fm
    public void Code(fo foVar, int i, String str) {
        if (foVar == null) {
            return;
        }
        Code(foVar.V(), i, str);
        fm fmVar = this.Code;
        if (fmVar != null) {
            fmVar.Code(foVar, i, str);
        }
    }

    private void Code(String str, int i, String str2) {
        if (str != null && i == 6) {
            Log.e(str2, str);
        }
    }
}
