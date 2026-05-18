package com.tianmu.d.a;

import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class c {

    /* renamed from: a, reason: collision with root package name */
    public final File f10823a;
    public final com.tianmu.d.a.s.c b;
    public final com.tianmu.d.a.s.a c;
    public final com.tianmu.d.a.u.c d;
    public final com.tianmu.d.a.t.b e;

    public c(File file, com.tianmu.d.a.s.c cVar, com.tianmu.d.a.s.a aVar, com.tianmu.d.a.u.c cVar2, com.tianmu.d.a.t.b bVar) {
        this.f10823a = file;
        this.b = cVar;
        this.c = aVar;
        this.d = cVar2;
        this.e = bVar;
    }

    public File a(String str) {
        return new File(this.f10823a, this.b.a(str));
    }
}
