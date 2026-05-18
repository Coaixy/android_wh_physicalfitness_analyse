package com.miui.zeus.mimo.sdk;

import android.app.Application;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class p5 {

    /* renamed from: a, reason: collision with root package name */
    public static List<Class<? extends n5>> f6837a;

    public static void a(@NonNull Application application) {
        n5 n5Var;
        if (f6837a == null) {
            ArrayList arrayList = new ArrayList();
            f6837a = arrayList;
            arrayList.add(q5.class);
            f6837a.add(r5.class);
            f6837a.add(o5.class);
            f6837a.add(u5.class);
            f6837a.add(s5.class);
            f6837a.add(t5.class);
            f6837a.add(v5.class);
        }
        for (Class<? extends n5> cls : f6837a) {
            if (cls != null) {
                try {
                    n5Var = cls.newInstance();
                } catch (Exception unused) {
                    n5Var = null;
                }
                if (n5Var != null) {
                    try {
                        n5Var.a(application);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }
}
