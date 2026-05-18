package com.opos.cmn.an.f.b;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.cmn.an.f.b.a.b f7240a;
    private e b = new e();

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f7241a;
        final /* synthetic */ int b;

        public a(Object obj, int i) {
            this.f7241a = obj;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.b(this.f7241a, this.b);
        }
    }

    private void a(com.opos.cmn.an.f.b.b.c cVar) {
        if (cVar.f7231a.e == 2 && a()) {
            this.f7240a = new com.opos.cmn.an.f.b.a.d();
            c.b();
        }
        if (this.f7240a == null) {
            this.f7240a = new com.opos.cmn.an.f.b.a.a();
            c.b();
        }
    }

    public void b(Object obj, int i) {
        if (obj != null) {
            try {
                switch (i) {
                    case 1:
                        com.opos.cmn.an.f.b.b.c cVar = (com.opos.cmn.an.f.b.b.c) obj;
                        a(cVar);
                        this.f7240a.a(cVar.f7231a);
                        break;
                    case 2:
                        com.opos.cmn.an.f.b.a.b bVar = this.f7240a;
                        if (bVar != null) {
                            bVar.a((com.opos.cmn.an.f.b.b.d) obj);
                            break;
                        }
                        break;
                    case 3:
                        com.opos.cmn.an.f.b.a.b bVar2 = this.f7240a;
                        if (bVar2 != null) {
                            com.opos.cmn.an.f.b.b.g gVar = (com.opos.cmn.an.f.b.b.g) obj;
                            bVar2.a(gVar.f7237a, gVar.b);
                            break;
                        }
                        break;
                    case 4:
                        com.opos.cmn.an.f.b.a.b bVar3 = this.f7240a;
                        if (bVar3 != null) {
                            bVar3.a(((com.opos.cmn.an.f.b.b.b) obj).f7230a);
                            break;
                        }
                        break;
                    case 5:
                        com.opos.cmn.an.f.b.a.b bVar4 = this.f7240a;
                        if (bVar4 != null) {
                            bVar4.a();
                            break;
                        }
                        break;
                    case 6:
                        com.opos.cmn.an.f.b.a.b bVar5 = this.f7240a;
                        if (bVar5 != null) {
                            bVar5.a(((com.opos.cmn.an.f.b.b.e) obj).f7235a);
                            break;
                        }
                        break;
                    case 7:
                        com.opos.cmn.an.f.b.a.b bVar6 = this.f7240a;
                        if (bVar6 != null) {
                            bVar6.b(((com.opos.cmn.an.f.b.b.f) obj).f7236a);
                            break;
                        }
                        break;
                    default:
                        return;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void a(Object obj, int i) {
        this.b.a(new a(obj, i));
    }

    private boolean a() {
        try {
            String canonicalName = com.oplus.log.b.class.getCanonicalName();
            if (TextUtils.isEmpty(canonicalName) || !c.b()) {
                return true;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(canonicalName);
            sb.append(" exits");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
