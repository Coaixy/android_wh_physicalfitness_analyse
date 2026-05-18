package com.oplus.stdid.sdk;

import android.content.Context;
import com.oplus.stdid.sdk.c;
import java.util.List;
import s_a.s_a.s_a.c.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends s_a.s_a.s_a.a.b {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final b f7171a = new b();
    }

    @Override // s_a.s_a.s_a.a.b
    public void a(Context context, List<String> list, boolean z) {
        a(list, "OUID", "");
        a(list, "OUID_STATUS", "FALSE");
        c.b.f7173a.a(context, list, z);
    }

    public final void a(List<String> list, String str, String str2) {
        if (list.contains(str)) {
            this.f12786a.put(str, new f(str2, System.currentTimeMillis() + s_a.s_a.s_a.c.a.b(str)));
            list.remove(str);
        }
    }
}
