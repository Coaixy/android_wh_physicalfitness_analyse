package com.opos.mobad.ui.c;

import android.content.Context;
import com.opos.mobad.d.a;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.template.a;
import com.opos.mobad.template.c.h;
import com.opos.mobad.template.c.i;
import com.opos.mobad.template.c.j;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private a f9638a;
    private final com.opos.mobad.d.a b;
    private com.opos.mobad.d.a c;
    private final j d;
    private com.opos.mobad.template.f e;

    public interface a {
        void a(int i, int i2);
    }

    /* renamed from: com.opos.mobad.ui.c.b$b, reason: collision with other inner class name */
    public static final class C1005b {

        /* renamed from: a, reason: collision with root package name */
        static final b f9640a;
        private static final b b;

        static {
            f9640a = new b();
            b = new b();
        }
    }

    private b() {
        com.opos.mobad.d.a aVar = new com.opos.mobad.d.a() { // from class: com.opos.mobad.ui.c.b.1
            @Override // com.opos.mobad.d.a
            public void a(String str, String str2, int i, int i2, a.InterfaceC0929a interfaceC0929a) {
                com.opos.mobad.f.e.a().a(str, str2, i, i2, interfaceC0929a);
            }

            @Override // com.opos.mobad.d.a
            public void a(String str, String str2, a.InterfaceC0929a interfaceC0929a) {
                com.opos.mobad.f.e.a().a(str, str2, interfaceC0929a);
            }
        };
        this.b = aVar;
        this.c = aVar;
        this.d = a(-1).a();
    }

    private com.opos.mobad.template.a b(Context context, int i, com.opos.mobad.template.l.a aVar, a.InterfaceC0977a interfaceC0977a) {
        return a(context, i, aVar, interfaceC0977a, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0095, code lost:
    
        if (r8.a() != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a8, code lost:
    
        if (r8.a() != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00d8, code lost:
    
        if (r8.a() != false) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.opos.mobad.template.a a(android.app.Activity r6, com.opos.mobad.model.data.AdItemData r7, com.opos.mobad.model.data.MaterialData r8, android.os.Bundle r9, com.opos.mobad.template.a.InterfaceC0977a r10) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.ui.c.b.a(android.app.Activity, com.opos.mobad.model.data.AdItemData, com.opos.mobad.model.data.MaterialData, android.os.Bundle, com.opos.mobad.template.a$a):com.opos.mobad.template.a");
    }

    public com.opos.mobad.template.a a(Context context, int i, int i2, int i3, a.InterfaceC0977a interfaceC0977a) {
        int i4;
        com.opos.mobad.template.l.a a2 = com.opos.mobad.j.b.c.a(i3);
        com.opos.mobad.template.a a3 = a(context.getApplicationContext(), i, a2, interfaceC0977a);
        if (a3 != null) {
            return a3;
        }
        if (i2 != 1) {
            i4 = 3;
            if (i2 != 2) {
                if (i2 != 3) {
                    i4 = 4;
                    if (i2 == 4) {
                        i4 = 2032;
                    } else if (i2 != 5) {
                        if (i2 == 20) {
                            i4 = 2045;
                        } else if (i2 != 21) {
                            if (i2 == 30 || i2 == 31) {
                                i4 = 53;
                            } else if (i2 != 34) {
                                i4 = i2 != 71 ? 0 : 2047;
                            }
                        }
                    }
                }
                i4 = 2;
            }
        } else {
            i4 = 2044;
        }
        return a(context.getApplicationContext(), i4, a2, interfaceC0977a);
    }

    public com.opos.mobad.template.a b(Context context, MaterialData materialData, com.opos.mobad.template.l.a aVar, a.InterfaceC0977a interfaceC0977a) {
        com.opos.mobad.template.a a2 = a(context, materialData.b(), aVar, interfaceC0977a);
        if (a2 != null) {
            return a2;
        }
        int Z = materialData.Z();
        return a(context, (Z == 60 || Z == 63) ? materialData.a() ? 2030 : 2029 : 0, aVar, interfaceC0977a);
    }

    public com.opos.mobad.template.a a(Context context, int i, int i2, com.opos.mobad.template.l.a aVar, a.InterfaceC0977a interfaceC0977a) {
        com.opos.mobad.template.a a2 = a(context.getApplicationContext(), i, aVar, interfaceC0977a);
        if (a2 == null) {
            return a(context.getApplicationContext(), i2 != 1 ? i2 != 2 ? i2 != 20 ? i2 != 21 ? i2 != 30 ? i2 != 31 ? i2 != 50 ? i2 != 60 ? i2 != 63 ? i2 != 71 ? 0 : 2124 : 2141 : 2129 : 2126 : 84 : 2094 : 2143 : 2132 : 2128 : 2127, aVar, interfaceC0977a);
        }
        return a2;
    }

    private com.opos.mobad.template.a a(Context context, int i, com.opos.mobad.template.l.a aVar, a.InterfaceC0977a interfaceC0977a) {
        return a(context, i, aVar, interfaceC0977a, 0);
    }

    private com.opos.mobad.template.a a(Context context, int i, com.opos.mobad.template.l.a aVar, a.InterfaceC0977a interfaceC0977a, int i2) {
        int b = com.opos.mobad.service.b.b.a().b(i);
        com.opos.mobad.template.a a2 = this.e.a(context, i, aVar, interfaceC0977a);
        if (a2 != null) {
            return new c(context, a2, interfaceC0977a);
        }
        com.opos.cmn.an.f.a.b("AdTemplateFactoryWrapper", "createTemplate but null", Integer.valueOf(i), Integer.valueOf(b));
        a aVar2 = this.f9638a;
        if (aVar2 == null) {
            return null;
        }
        aVar2.a(i, b);
        return null;
    }

    public com.opos.mobad.template.a a(Context context, MaterialData materialData, com.opos.mobad.template.l.a aVar, a.InterfaceC0977a interfaceC0977a) {
        com.opos.mobad.template.a a2 = a(context, materialData.b(), aVar, interfaceC0977a);
        if (a2 != null) {
            return a2;
        }
        int Z = materialData.Z();
        return a(context, (Z == 60 || Z == 63) ? materialData.a() ? 2030 : 2029 : 0, aVar, interfaceC0977a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        if (r7.d.a() != false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.opos.mobad.template.a a(android.content.Context r6, com.opos.mobad.model.utils.AdHelper.a r7, com.opos.mobad.template.a.InterfaceC0977a r8) {
        /*
            r5 = this;
            com.opos.mobad.model.data.AdItemData r0 = r7.c
            int r0 = r0.V()
            com.opos.mobad.template.l.a r0 = com.opos.mobad.j.b.c.a(r0)
            android.content.Context r1 = r6.getApplicationContext()
            com.opos.mobad.model.data.MaterialData r2 = r7.d
            int r2 = r2.b()
            com.opos.mobad.template.a r1 = r5.b(r1, r2, r0, r8)
            if (r1 != 0) goto L87
            com.opos.mobad.model.data.MaterialData r1 = r7.d
            int r1 = r1.Z()
            r2 = 3
            r3 = 68
            r4 = 62
            if (r1 == r2) goto L76
            r2 = 4
            if (r1 == r2) goto L76
            r2 = 5
            if (r1 == r2) goto L6b
            r2 = 34
            if (r1 == r2) goto L5e
            r2 = 51
            if (r1 == r2) goto L5b
            r2 = 63
            if (r1 == r2) goto L58
            r2 = 71
            if (r1 == r2) goto L4a
            r7 = 60
            if (r1 == r7) goto L47
            r7 = 61
            if (r1 == r7) goto L58
            r3 = 0
            goto L7f
        L47:
            r3 = 76
            goto L7f
        L4a:
            com.opos.mobad.model.data.MaterialData r7 = r7.d
            boolean r7 = r7.a()
            if (r7 == 0) goto L55
            r3 = 2058(0x80a, float:2.884E-42)
            goto L7f
        L55:
            r3 = 2061(0x80d, float:2.888E-42)
            goto L7f
        L58:
            r3 = 25
            goto L7f
        L5b:
            r3 = 2041(0x7f9, float:2.86E-42)
            goto L7f
        L5e:
            com.opos.mobad.model.data.MaterialData r7 = r7.d
            boolean r7 = r7.a()
            if (r7 == 0) goto L68
        L66:
            r3 = r4
            goto L7f
        L68:
            r3 = 2073(0x819, float:2.905E-42)
            goto L7f
        L6b:
            com.opos.mobad.model.data.MaterialData r7 = r7.d
            boolean r7 = r7.a()
            if (r7 == 0) goto L7f
            r3 = 2026(0x7ea, float:2.839E-42)
            goto L7f
        L76:
            com.opos.mobad.model.data.MaterialData r7 = r7.d
            boolean r7 = r7.a()
            if (r7 == 0) goto L7f
            goto L66
        L7f:
            android.content.Context r6 = r6.getApplicationContext()
            com.opos.mobad.template.a r1 = r5.b(r6, r3, r0, r8)
        L87:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.ui.c.b.a(android.content.Context, com.opos.mobad.model.utils.AdHelper$a, com.opos.mobad.template.a$a):com.opos.mobad.template.a");
    }

    private static j.a a(int i) {
        j.a aVar = new j.a();
        if (a(i, 1)) {
            aVar.a(new i());
        }
        if (a(i, 2)) {
            aVar.a(new com.opos.mobad.template.c.b());
        }
        if (a(i, 4)) {
            aVar.a(new com.opos.mobad.template.c.f());
        }
        if (a(i, 8)) {
            aVar.a(new h());
        }
        if (a(i, 16)) {
            aVar.a(new com.opos.mobad.template.c.g());
        }
        return aVar;
    }

    public static b a() {
        return C1005b.f9640a;
    }

    public void a(a aVar) {
        this.f9638a = aVar;
        if (this.e == null) {
            this.e = new com.opos.mobad.template.f(this.d, this.c);
        }
    }

    private static boolean a(int i, int i2) {
        return i == -1 || (i & i2) == i2;
    }
}
