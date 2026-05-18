package com.zx.a.I8b7;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class a1 {

    /* renamed from: a, reason: collision with root package name */
    public final List<q0> f12603a = new ArrayList();

    public void a(int i, String str, String str2, Throwable th) {
        for (q0 q0Var : this.f12603a) {
            try {
                if (q0Var.a(i, null)) {
                    q0Var.a(i, null, str2, th);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public void a(q0 q0Var) {
        this.f12603a.add(q0Var);
    }
}
