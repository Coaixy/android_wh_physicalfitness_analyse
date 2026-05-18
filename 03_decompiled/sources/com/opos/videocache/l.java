package com.opos.videocache;

import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class l {

    /* renamed from: a, reason: collision with root package name */
    public final File f9768a;
    public final com.opos.videocache.a.c b;
    public final com.opos.videocache.a.a c;
    public final com.opos.videocache.c.b d;
    public final com.opos.videocache.b.b e;

    public l(File file, com.opos.videocache.a.c cVar, com.opos.videocache.a.a aVar, com.opos.videocache.c.b bVar, com.opos.videocache.b.b bVar2) {
        this.f9768a = file;
        this.b = cVar;
        this.c = aVar;
        this.d = bVar;
        this.e = bVar2;
    }

    public File a(String str) {
        return new File(this.f9768a, this.b.a(str));
    }
}
