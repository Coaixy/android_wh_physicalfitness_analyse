package com.tianmu.apilib.api;

import android.content.Context;
import android.text.TextUtils;
import com.tianmu.api.iinterface.IAdmApiAd;
import com.tianmu.c.p.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a implements b {

    /* renamed from: a, reason: collision with root package name */
    private String f10329a;
    private long b;
    private boolean c;

    private boolean b() {
        return false;
    }

    @Override // com.tianmu.apilib.api.b
    public void a(String str, long j) {
        if (TextUtils.isEmpty(this.f10329a)) {
            this.f10329a = str;
        }
        this.b = j;
        if (this.c) {
            return;
        }
        this.c = true;
    }

    private boolean a() {
        return b();
    }

    @Override // com.tianmu.apilib.api.b
    public boolean a(Context context, String str, String str2) {
        IAdmApiAd a2 = i.b().a();
        if (a2 != null && TextUtils.equals(this.f10329a, str2)) {
            try {
                if (!a()) {
                    a2.readyAd(context, str, this.b);
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // com.tianmu.apilib.api.b
    public boolean a(String str) {
        return false;
    }
}
