package com.kwad.sdk.crash.b;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private Set<String> bdq = new HashSet();
    private Set<String> bdr = new HashSet();

    public final synchronized String[] PV() {
        Set<String> set;
        set = this.bdr;
        return (String[]) set.toArray(new String[set.size()]);
    }

    public final synchronized String[] Qg() {
        Set<String> set;
        set = this.bdq;
        return (String[]) set.toArray(new String[set.size()]);
    }

    public final synchronized void a(String[] strArr, String[] strArr2) {
        if (strArr != null) {
            try {
                if (strArr.length > 0) {
                    for (String str : strArr) {
                        if (!TextUtils.isEmpty(str)) {
                            this.bdq.add(str);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (strArr2 != null && strArr2.length > 0) {
            for (String str2 : strArr2) {
                if (!TextUtils.isEmpty(str2)) {
                    this.bdr.add(str2);
                }
            }
        }
    }
}
