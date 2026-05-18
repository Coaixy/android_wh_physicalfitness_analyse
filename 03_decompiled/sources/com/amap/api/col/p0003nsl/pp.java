package com.amap.api.col.p0003nsl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class pp extends ps {

    /* renamed from: a, reason: collision with root package name */
    private StringBuilder f3098a;
    private boolean b;

    public pp() {
        this.f3098a = new StringBuilder();
        this.b = true;
    }

    @Override // com.amap.api.col.p0003nsl.ps
    public final byte[] a(byte[] bArr) {
        byte[] a2 = ms.a(this.f3098a.toString());
        this.d = a2;
        this.b = true;
        StringBuilder sb = this.f3098a;
        sb.delete(0, sb.length());
        return a2;
    }

    @Override // com.amap.api.col.p0003nsl.ps
    public final void b(byte[] bArr) {
        String a2 = ms.a(bArr);
        if (this.b) {
            this.b = false;
        } else {
            this.f3098a.append(",");
        }
        StringBuilder sb = this.f3098a;
        sb.append("{\"log\":\"");
        sb.append(a2);
        sb.append("\"}");
    }

    public pp(ps psVar) {
        super(psVar);
        this.f3098a = new StringBuilder();
        this.b = true;
    }
}
