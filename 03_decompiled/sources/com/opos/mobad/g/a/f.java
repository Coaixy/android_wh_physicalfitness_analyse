package com.opos.mobad.g.a;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.opos.mobad.ad.b;
import com.opos.mobad.ad.d.h;
import com.opos.mobad.ad.d.t;
import com.opos.mobad.c.a.d;
import com.opos.mobad.g.a.a.q;
import com.opos.mobad.g.a.a.r;
import com.opos.mobad.g.a.i;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f extends com.opos.mobad.q.e {
    private q<com.opos.mobad.ad.d.g, com.opos.mobad.ad.d.h> b;
    private String c;
    private String d;
    private List<String> e;

    public class a extends r<com.opos.mobad.ad.d.h> implements com.opos.mobad.ad.d.j, com.opos.mobad.ad.f {
        private final com.opos.mobad.ad.d.j b;

        public a(int i, com.opos.mobad.g.a.a.p pVar, com.opos.mobad.ad.d.j jVar) {
            super(i, pVar);
            this.b = jVar;
        }

        @Override // com.opos.mobad.ad.f
        public void a(Map<String, String> map) {
            com.opos.mobad.ad.d.j jVar = this.b;
            if (jVar instanceof com.opos.mobad.ad.f) {
                ((com.opos.mobad.ad.f) jVar).a(map);
            }
        }
    }

    public static class b implements com.opos.mobad.ad.d.h {

        /* renamed from: a, reason: collision with root package name */
        private com.opos.mobad.ad.d.h f8315a;
        private String b;
        private String c;
        private boolean d = false;
        private int e;
        private int f;
        private List<String> g;

        public b(com.opos.mobad.ad.d.h hVar, String str, String str2, int i, int i2, List<String> list) {
            this.f8315a = hVar;
            this.b = str;
            this.c = str2;
            this.e = i;
            this.f = i2;
            this.g = list;
        }

        @Override // com.opos.mobad.ad.d.h
        public String a() {
            return this.f8315a.a();
        }

        @Override // com.opos.mobad.ad.d.h
        public String b() {
            return this.f8315a.b();
        }

        @Override // com.opos.mobad.ad.d.h
        public List<com.opos.mobad.ad.d.e> c() {
            return this.f8315a.c();
        }

        @Override // com.opos.mobad.ad.d.h
        public List<com.opos.mobad.ad.d.e> d() {
            return this.f8315a.d();
        }

        @Override // com.opos.mobad.ad.i
        public int e() {
            return 0;
        }

        @Override // com.opos.mobad.ad.i
        public int f() {
            int i;
            if (com.opos.mobad.c.b.a().b(this.b)) {
                i = this.f;
            } else {
                com.opos.cmn.an.f.a.b("NativeAdvanceAdDelegator", "isBiddingOutEnable: false");
                i = -102;
            }
            com.opos.mobad.c.b.f().a(this.b, this.c, i, this.e);
            return i;
        }

        @Override // com.opos.mobad.ad.d.h
        public int g() {
            return this.f8315a.g();
        }

        @Override // com.opos.mobad.ad.d.h
        public int h() {
            return this.f8315a.h();
        }

        @Override // com.opos.mobad.ad.d.h
        public com.opos.mobad.ad.d.e i() {
            return this.f8315a.i();
        }

        @Override // com.opos.mobad.ad.d.h
        public boolean j() {
            return this.f8315a.j();
        }

        @Override // com.opos.mobad.ad.d.h
        public String k() {
            return this.f8315a.k();
        }

        @Override // com.opos.mobad.ad.d.h
        public String l() {
            return this.f8315a.l();
        }

        @Override // com.opos.mobad.ad.d.h
        public void m() {
            this.f8315a.m();
        }

        @Override // com.opos.mobad.ad.d.h
        public com.opos.mobad.ad.d.b n() {
            return this.f8315a.n();
        }

        @Override // com.opos.mobad.ad.d.h
        public String o() {
            return this.f8315a.o();
        }

        @Override // com.opos.mobad.ad.d.h
        public int p() {
            return this.f8315a.p();
        }

        @Override // com.opos.mobad.ad.i
        public void a(int i, String str, int i2) {
            if (!com.opos.mobad.c.b.a().b(this.b) || this.d) {
                return;
            }
            this.d = true;
            com.opos.mobad.c.b.f().a(this.b, this.c, i, str, this.e, this.f, i2);
        }

        @Override // com.opos.mobad.ad.i
        public void b(int i) {
            if (!com.opos.mobad.c.b.a().b(this.b) || this.d) {
                return;
            }
            this.d = true;
            com.opos.mobad.c.b.f().a(this.b, this.c, this.e, this.f, i);
        }

        @Override // com.opos.mobad.ad.i
        public void c(int i) {
            if ((com.opos.mobad.c.b.a().b(this.b) || this.g != null) && !this.d) {
                this.f8315a.c(i);
            }
        }

        @Override // com.opos.mobad.ad.d.h
        public void a(Context context, FrameLayout frameLayout, com.opos.mobad.ad.d.k kVar) {
            this.f8315a.a(context, frameLayout, kVar);
        }

        @Override // com.opos.mobad.ad.d.h
        public void a(Context context, FrameLayout frameLayout, t tVar, List<View> list, List<View> list2) {
            this.f8315a.a(context, frameLayout, tVar, list, list2);
        }

        @Override // com.opos.mobad.ad.d.h
        public void a(Context context, List<View> list, h.a aVar, List<View> list2, h.a aVar2) {
            this.f8315a.a(context, list, aVar, list2, aVar2);
        }

        @Override // com.opos.mobad.ad.d.h
        public void a(Context context, List<View> list, h.a aVar, List<View> list2, h.a aVar2, List<View> list3, h.a aVar3) {
            this.f8315a.a(context, list, aVar, list2, aVar2, list3, aVar3);
        }

        @Override // com.opos.mobad.ad.d.h
        public void a(com.opos.mobad.ad.d.i iVar) {
            this.f8315a.a(iVar);
        }

        @Override // com.opos.mobad.ad.d.h
        public boolean a(String str) {
            return this.f8315a.a(str);
        }
    }

    public f(final Context context, final String str, com.opos.mobad.g.a.e.a aVar, final com.opos.mobad.ad.d.j jVar, List<d.a> list, d.a aVar2, long j, final com.opos.mobad.g.b bVar, final com.opos.mobad.ad.privacy.a aVar3) {
        super(jVar);
        this.d = str;
        this.b = a(str, aVar, list, aVar2, j, new com.opos.mobad.g.a.b.c<com.opos.mobad.ad.d.g>() { // from class: com.opos.mobad.g.a.f.1
            @Override // com.opos.mobad.g.a.b.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public com.opos.mobad.ad.d.g b(d.a aVar4, com.opos.mobad.g.a.a.p pVar) {
                com.opos.mobad.ad.c b2 = bVar.b(aVar4.m);
                if (b2 == null) {
                    return null;
                }
                return b2.a(context, str, aVar4.n, aVar4.q, aVar4.p, f.this.new a(aVar4.m, pVar, jVar), aVar3);
            }
        }, new com.opos.mobad.g.a.c.a(context));
    }

    private int h() {
        return com.opos.mobad.c.b.a().s();
    }

    @Override // com.opos.mobad.q.f, com.opos.mobad.ad.b
    public void b() {
        super.b();
        this.b.b();
    }

    @Override // com.opos.mobad.q.f
    public boolean c(String str) {
        return false;
    }

    @Override // com.opos.mobad.q.f, com.opos.mobad.ad.b
    public boolean d() {
        return false;
    }

    private q<com.opos.mobad.ad.d.g, com.opos.mobad.ad.d.h> a(String str, com.opos.mobad.g.a.e.a aVar, List<d.a> list, d.a aVar2, long j, com.opos.mobad.g.a.b.c<com.opos.mobad.ad.d.g> cVar, com.opos.mobad.g.a.c.a aVar3) {
        return com.opos.mobad.g.a.a.k.a(str, aVar, list, aVar2, j, cVar, aVar3, new b.a() { // from class: com.opos.mobad.g.a.f.2
            @Override // com.opos.mobad.ad.b.a
            public void a() {
                List g = f.this.b.g();
                f fVar = f.this;
                fVar.b(fVar.a((List<com.opos.mobad.ad.d.h>) g, fVar.b.i()));
            }

            @Override // com.opos.mobad.ad.b.a
            public void b() {
            }

            @Override // com.opos.mobad.ad.b.a
            public void a(int i, String str2) {
                int a2 = com.opos.mobad.g.a.a.l.a(i);
                com.opos.cmn.an.f.a.b("NativeAdvanceAdDelegator", "onAdFailed code=" + i + ",msg =" + str2 + "ErrorCodeTranslate: " + a2);
                f.this.c(a2, str2);
            }
        });
    }

    @Override // com.opos.mobad.q.f
    public boolean b(String str, int i) {
        return b(str, i, null);
    }

    @Override // com.opos.mobad.q.f
    public boolean b(String str, int i, List<String> list) {
        return b(str, i, list, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<com.opos.mobad.ad.d.h> a(List<com.opos.mobad.ad.d.h> list, int i) {
        if (list == null || list.size() <= 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (com.opos.mobad.ad.d.h hVar : list) {
            if (hVar != null) {
                arrayList.add(new b(hVar, this.d, this.c, i, h.a(this.b.i(), hVar, this.b.j()), this.e));
            }
        }
        return arrayList;
    }

    @Override // com.opos.mobad.q.f
    public boolean b(String str, int i, List<String> list, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.c = str;
            this.e = list;
            this.b.a(str, i, list, str2);
            return true;
        }
        com.opos.cmn.an.f.a.b("NativeAdvanceAdDelegator", "error request Id:" + str);
        c(10701, "show error, please reload");
        return true;
    }

    @Override // com.opos.mobad.q.f, com.opos.mobad.ad.b
    public void a() {
        a(h());
    }

    @Override // com.opos.mobad.q.f, com.opos.mobad.ad.k
    public void a(int i, List<String> list) {
        i.a a2 = i.a(list);
        if (a2.f8319a != 0) {
            com.opos.mobad.c.b.g().c(this.d);
        }
        a(a2.b, i, list);
    }

    @Override // com.opos.mobad.q.f, com.opos.mobad.ad.k
    public void a(List<String> list) {
        a(h(), list);
    }
}
