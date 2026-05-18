package com.umeng.analytics.pro;

import android.text.TextUtils;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class aj {

    /* renamed from: a, reason: collision with root package name */
    private String f11199a;
    private ArrayList<ak> b = new ArrayList<>();

    public aj(String str) {
        this.f11199a = "";
        this.f11199a = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a();
    }

    private void a() {
        try {
            if (!this.f11199a.contains(",")) {
                String str = this.f11199a;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                String trim = str.trim();
                if (this.b != null) {
                    this.b.add(new ak(trim));
                    return;
                }
                return;
            }
            for (String str2 : this.f11199a.split(",")) {
                if (!TextUtils.isEmpty(str2)) {
                    String trim2 = str2.trim();
                    if (this.b != null) {
                        this.b.add(new ak(trim2));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public boolean a(int i) {
        try {
            ArrayList<ak> arrayList = this.b;
            if (arrayList == null) {
                return false;
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ak akVar = this.b.get(i2);
                if (akVar != null && akVar.a(i)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
