package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.kuaishou.weapon.p0.jni.A;
import org.json.JSONArray;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    private Context f6431a;
    private int b;
    private h c;

    public w(Context context) {
        this.b = 0;
        this.f6431a = context;
        h a2 = h.a(context, "re_po_rt");
        this.c = a2;
        if (a2 != null) {
            this.b = a2.b(dd.r, 0);
        }
    }

    public JSONArray a(int i) {
        try {
            new A(this.f6431a, i);
            JSONArray jsonObject = A.getJsonObject();
            JSONArray jSONArray = new JSONArray();
            if (jsonObject != null) {
                for (int i2 = 0; i2 < jsonObject.length(); i2++) {
                    jSONArray.put(jsonObject.get(i2));
                }
                A.setJsonObject(null);
                return jSONArray;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public JSONArray b(int i) {
        try {
            return c(i);
        } catch (Throwable unused) {
            return null;
        }
    }

    public JSONArray c(int i) {
        return d(i);
    }

    public JSONArray d(int i) {
        String[] strArr;
        JSONArray jSONArray = new JSONArray();
        try {
            PackageManager packageManager = this.f6431a.getPackageManager();
            for (int i2 = 1000; i2 <= 19999; i2++) {
                try {
                    strArr = packageManager.getPackagesForUid(i2);
                } catch (Exception unused) {
                    strArr = null;
                }
                if (strArr != null) {
                    for (String str : strArr) {
                        try {
                            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
                            if (i != 1 || (packageInfo.applicationInfo.flags & 1) != 1) {
                                v vVar = new v(packageInfo, this.f6431a);
                                vVar.h();
                                jSONArray.put(vVar.k());
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
            }
        } catch (Exception unused3) {
        }
        return jSONArray;
    }
}
