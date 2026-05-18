package com.miui.zeus.mimo.sdk;

import android.net.Uri;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.b5;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class u4 extends x8 {
    public final /* synthetic */ MimoAdInfo c;
    public final /* synthetic */ t4 d;

    public class a implements b5.b {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f6899a;

        public a(String str) {
            this.f6899a = str;
        }

        @Override // com.miui.zeus.mimo.sdk.b5.b
        public void a(String str) {
        }

        @Override // com.miui.zeus.mimo.sdk.b5.b
        public void b(String str) {
            if (b.a(str, this.f6899a)) {
                File file = new File(o4.a().c(str, false));
                u4 u4Var = u4.this;
                t4.a(u4Var.d, u4Var.c, file);
            }
        }
    }

    public u4(t4 t4Var, MimoAdInfo mimoAdInfo) {
        this.d = t4Var;
        this.c = mimoAdInfo;
    }

    @Override // com.miui.zeus.mimo.sdk.x8
    public void a() {
        Uri parse = Uri.parse(this.c.w);
        String str = parse.getScheme() + ijiami_1011.s.s.s.d(new byte[]{15, Ascii.ETB, 77}, "58b3d7") + parse.getAuthority() + parse.getPath();
        String c = o4.a().c(str, this.c.F0);
        if (b.h(c)) {
            t4.a(this.d, this.c, new File(c));
            return;
        }
        a aVar = new a(str);
        this.d.f6890a.add(aVar);
        o4.a().a(aVar);
        o4.a().a(str, z4.a(this.c));
    }
}
