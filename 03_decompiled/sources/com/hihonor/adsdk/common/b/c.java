package com.hihonor.adsdk.common.b;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
class c implements e {
    private final List<f> hnadsa = new ArrayList();
    private boolean hnadsb = false;

    @Override // com.hihonor.adsdk.common.b.e
    public void hnadsa(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        hnadsa(3, str, null, str2, objArr);
    }

    @Override // com.hihonor.adsdk.common.b.e
    public void hnadsb(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        hnadsa(5, str, null, str2, objArr);
    }

    @Override // com.hihonor.adsdk.common.b.e
    public void hnadsc(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        hnadsa(7, str, null, str2, objArr);
    }

    @Override // com.hihonor.adsdk.common.b.e
    public void hnadsd(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        hnadsa(str, (Throwable) null, str2, objArr);
    }

    @Override // com.hihonor.adsdk.common.b.e
    public void hnadse(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        hnadsa(2, str, null, str2, objArr);
    }

    @Override // com.hihonor.adsdk.common.b.e
    public void hnadsf(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        hnadsa(4, str, null, str2, objArr);
    }

    @Override // com.hihonor.adsdk.common.b.e
    public void hnadsa(@NonNull String str, @Nullable Object obj) {
        hnadsa(3, str, null, com.hihonor.adsdk.common.b.j.b.hnadsa(obj), new Object[0]);
    }

    @Override // com.hihonor.adsdk.common.b.e
    public void hnadsa(@NonNull String str, @Nullable Throwable th, @NonNull String str2, @Nullable Object... objArr) {
        hnadsa(6, str, th, str2, objArr);
    }

    @Override // com.hihonor.adsdk.common.b.e
    public void hnadsa(int i, @Nullable String str, @Nullable String str2, @Nullable Throwable th) {
        if (th != null) {
            if (str2 != null) {
                str2 = str2 + " : " + com.hihonor.adsdk.common.b.j.b.hnadsa(th);
            }
            if (str2 == null) {
                str2 = com.hihonor.adsdk.common.b.j.b.hnadsa(th);
            }
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "Log content is empty or none";
        }
        for (f fVar : this.hnadsa) {
            if (fVar.hnadsa(i, str) || this.hnadsb) {
                fVar.hnadsa(i, str, str2);
            }
        }
    }

    @Override // com.hihonor.adsdk.common.b.e
    public void hnadsa() {
        this.hnadsa.clear();
    }

    @Override // com.hihonor.adsdk.common.b.e
    public void hnadsa(boolean z) {
        this.hnadsb = z;
    }

    @Override // com.hihonor.adsdk.common.b.e
    public void hnadsa(@NonNull f fVar) {
        this.hnadsa.add(fVar);
    }

    private void hnadsa(int i, String str, @Nullable Throwable th, @NonNull String str2, @Nullable Object... objArr) {
        hnadsa(i, str, hnadsa(str2, objArr), th);
    }

    @NonNull
    private String hnadsa(@NonNull String str, @Nullable Object... objArr) {
        return (objArr == null || objArr.length == 0) ? str : String.format(str, objArr);
    }
}
