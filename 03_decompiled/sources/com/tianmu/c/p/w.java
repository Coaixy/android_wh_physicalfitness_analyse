package com.tianmu.c.p;

import android.text.TextUtils;
import com.tianmu.TianmuSDK;
import com.tianmu.d.a.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class w {
    private static w b;

    /* renamed from: a, reason: collision with root package name */
    private com.tianmu.d.a.f f10780a;

    private w() {
        if (this.f10780a != null || TianmuSDK.getInstance().getContext() == null) {
            return;
        }
        try {
            this.f10780a = new f.b(TianmuSDK.getInstance().getContext().getApplicationContext()).a(536870912L).a();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static w a() {
        if (b == null) {
            synchronized (w.class) {
                try {
                    if (b == null) {
                        b = new w();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public String a(String str, com.tianmu.d.a.b bVar) {
        if (this.f10780a == null || TextUtils.isEmpty(str)) {
            return str;
        }
        if (bVar != null) {
            try {
                this.f10780a.a(bVar, str);
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }
        return this.f10780a.a(str);
    }

    public void a(com.tianmu.d.a.b bVar) {
        com.tianmu.d.a.f fVar = this.f10780a;
        if (fVar == null || bVar == null) {
            return;
        }
        try {
            fVar.a(bVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean a(String str) {
        com.tianmu.d.a.f fVar;
        return (TextUtils.isEmpty(str) || (fVar = this.f10780a) == null || !fVar.b(str)) ? false : true;
    }
}
