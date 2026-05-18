package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.col.p0003nsl.mr;
import com.amap.api.col.p0003nsl.nz;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ny {

    /* renamed from: a, reason: collision with root package name */
    private Context f3040a;
    private mr b;
    private boolean c = true;
    private String d = "40C27E38DCAD404B5465362914090908";
    private ob e = new ob("40C27E38DCAD404B5465362914090908");

    public final void a(Context context, boolean z, String str, String str2, String str3, String[] strArr) {
        try {
            mr a2 = new mr.a(str, str2, str).a(strArr).a(str3).a();
            if (context != null) {
                Context applicationContext = context.getApplicationContext();
                this.f3040a = applicationContext;
                this.b = a2;
                this.c = z;
                this.e.a(applicationContext, a2);
            }
        } catch (me unused) {
        }
    }

    public final void a(String str, String str2) {
        List<mr> a2 = this.e.a(this.f3040a);
        nz nzVar = nz.a.f3041a;
        nz.a(this.f3040a, str, str2, a2, this.c, this.b);
    }
}
