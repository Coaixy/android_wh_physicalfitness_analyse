package com.opos.cmn.an.f.b.a;

import android.util.Log;
import com.opos.cmn.an.f.c.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a implements b {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.cmn.an.f.a.b f7223a;
    private int b = -1;

    @Override // com.opos.cmn.an.f.b.a.b
    public void a() {
    }

    @Override // com.opos.cmn.an.f.b.a.b
    public void b(int i) {
    }

    @Override // com.opos.cmn.an.f.b.a.b
    public void a(int i) {
        if (f.b()) {
            i = 1;
        }
        this.b = i;
    }

    private void a(int i, String str, String str2) {
        if (i != 5) {
            return;
        }
        Log.e(str, str2);
    }

    @Override // com.opos.cmn.an.f.b.a.b
    public void a(com.opos.cmn.an.f.a.b bVar) {
        int i;
        this.f7223a = bVar;
        try {
            f.a();
            if (f.b()) {
                com.opos.cmn.an.f.b.c.a();
                f.c();
                i = 1;
            } else {
                i = this.f7223a.c;
            }
            this.b = i;
        } catch (Throwable unused) {
        }
    }

    @Override // com.opos.cmn.an.f.b.a.b
    public void a(com.opos.cmn.an.f.a.c cVar, com.opos.cmn.an.f.a.a aVar) {
        if (aVar != null) {
            aVar.onDontNeedUpload("basicLog cannot support upload log!");
        }
    }

    @Override // com.opos.cmn.an.f.b.a.b
    public void a(com.opos.cmn.an.f.b.b.d dVar) {
        int i;
        if (dVar == null || dVar.b == null || dVar.f7233a == null) {
            return;
        }
        int i2 = dVar.d;
        try {
            if (!com.opos.cmn.an.f.b.c.b() || (i = this.b) == -1 || i2 < i) {
                return;
            }
            String a2 = f.a(dVar);
            if (a2.length() <= 3072) {
                a(i2, this.f7223a.f7216a, a2);
                return;
            }
            int length = a2.length();
            int i3 = 0;
            while (length > i3) {
                int i4 = i3 + 3072;
                if (length <= i4) {
                    i4 = length;
                }
                a(i2, this.f7223a.f7216a, a2.substring(i3, i4));
                i3 = i4;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.opos.cmn.an.f.b.a.b
    public void a(boolean z) {
    }
}
