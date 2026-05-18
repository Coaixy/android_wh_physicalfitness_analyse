package com.hihonor.adsdk.common.b.i;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.common.b.g;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d implements g {
    static final String hnadsa = "NO_TAG";

    @Override // com.hihonor.adsdk.common.b.g
    public void hnadsa(int i, @Nullable String str, @NonNull String str2) {
        if (str == null) {
            str = hnadsa;
        }
        Log.println(i, str, str2);
    }
}
