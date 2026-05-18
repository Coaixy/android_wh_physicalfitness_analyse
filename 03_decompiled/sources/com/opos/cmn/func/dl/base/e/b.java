package com.opos.cmn.func.dl.base.e;

import java.io.File;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public File f7460a;
    public File b;
    public com.opos.cmn.func.dl.base.a.b c;
    public List<c> d;
    public a e;

    public b(com.opos.cmn.func.dl.base.a.b bVar) {
        this.c = bVar;
        File file = bVar.i;
        this.f7460a = file;
        File file2 = bVar.j;
        this.b = file2;
        this.e = new d(file, file2);
    }
}
