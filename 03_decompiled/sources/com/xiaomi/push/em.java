package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class em implements am.b.a {

    /* renamed from: a, reason: collision with root package name */
    private int f12176a;

    /* renamed from: a, reason: collision with other field name */
    private fb f416a;

    /* renamed from: a, reason: collision with other field name */
    private XMPushService f417a;

    /* renamed from: a, reason: collision with other field name */
    private am.b f418a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f420a = false;

    /* renamed from: a, reason: collision with other field name */
    private am.c f419a = am.c.binding;

    /* renamed from: com.xiaomi.push.em$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12178a;

        static {
            int[] iArr = new int[am.c.values().length];
            f12178a = iArr;
            try {
                iArr[am.c.unbind.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12178a[am.c.binding.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12178a[am.c.binded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public em(XMPushService xMPushService, am.b bVar) {
        this.f417a = xMPushService;
        this.f418a = bVar;
    }

    private void b() {
        this.f418a.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c() {
        /*
            r4 = this;
            r4.b()
            boolean r0 = r4.f420a
            if (r0 != 0) goto L8
            return
        L8:
            int r0 = r4.f12176a
            r1 = 11
            if (r0 != r1) goto Lf
            return
        Lf:
            com.xiaomi.push.ep r0 = com.xiaomi.push.ep.m465a()
            com.xiaomi.push.ek r0 = r0.m467a()
            int[] r1 = com.xiaomi.push.em.AnonymousClass2.f12178a
            com.xiaomi.push.service.am$c r2 = r4.f419a
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 1
            if (r1 == r2) goto L31
            r3 = 3
            if (r1 == r3) goto L28
            goto L5c
        L28:
            com.xiaomi.push.ej r1 = com.xiaomi.push.ej.BIND_SUCCESS
        L2a:
            int r1 = r1.a()
            r0.f402a = r1
            goto L5c
        L31:
            int r1 = r4.f12176a
            r3 = 17
            if (r1 != r3) goto L3a
            com.xiaomi.push.ej r1 = com.xiaomi.push.ej.BIND_TCP_READ_TIMEOUT
            goto L2a
        L3a:
            r3 = 21
            if (r1 != r3) goto L41
            com.xiaomi.push.ej r1 = com.xiaomi.push.ej.BIND_TIMEOUT
            goto L2a
        L41:
            com.xiaomi.push.eo r1 = com.xiaomi.push.ep.a()     // Catch: java.lang.NullPointerException -> L5b
            java.lang.Exception r1 = r1.a()     // Catch: java.lang.NullPointerException -> L5b
            com.xiaomi.push.en$a r1 = com.xiaomi.push.en.c(r1)     // Catch: java.lang.NullPointerException -> L5b
            com.xiaomi.push.ej r3 = r1.f12179a     // Catch: java.lang.NullPointerException -> L5b
            int r3 = r3.a()     // Catch: java.lang.NullPointerException -> L5b
            r0.f402a = r3     // Catch: java.lang.NullPointerException -> L5b
            java.lang.String r1 = r1.f421a     // Catch: java.lang.NullPointerException -> L5b
            r0.c(r1)     // Catch: java.lang.NullPointerException -> L5b
            goto L5c
        L5b:
            r0 = 0
        L5c:
            if (r0 == 0) goto L83
            com.xiaomi.push.fb r1 = r4.f416a
            java.lang.String r1 = r1.mo497a()
            r0.b(r1)
            com.xiaomi.push.service.am$b r1 = r4.f418a
            java.lang.String r1 = r1.f973b
            r0.d(r1)
            r0.f405b = r2
            com.xiaomi.push.service.am$b r1 = r4.f418a     // Catch: java.lang.NumberFormatException -> L7c
            java.lang.String r1 = r1.g     // Catch: java.lang.NumberFormatException -> L7c
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L7c
            byte r1 = (byte) r1     // Catch: java.lang.NumberFormatException -> L7c
            r0.a(r1)     // Catch: java.lang.NumberFormatException -> L7c
        L7c:
            com.xiaomi.push.ep r1 = com.xiaomi.push.ep.m465a()
            r1.a(r0)
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.em.c():void");
    }

    public void a() {
        this.f418a.a(this);
        this.f416a = this.f417a.m744a();
    }

    @Override // com.xiaomi.push.service.am.b.a
    public void a(am.c cVar, am.c cVar2, int i) {
        if (!this.f420a && cVar == am.c.binding) {
            this.f419a = cVar2;
            this.f12176a = i;
            this.f420a = true;
        }
        this.f417a.a(new XMPushService.j(4) { // from class: com.xiaomi.push.em.1
            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "Handling bind stats";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a, reason: collision with other method in class */
            public void mo462a() {
                em.this.c();
            }
        });
    }
}
