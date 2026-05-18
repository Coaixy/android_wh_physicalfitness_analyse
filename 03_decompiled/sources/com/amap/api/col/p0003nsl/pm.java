package com.amap.api.col.p0003nsl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class pm extends ps {

    /* renamed from: a, reason: collision with root package name */
    ByteArrayOutputStream f3095a;

    public pm() {
        this.f3095a = new ByteArrayOutputStream();
    }

    @Override // com.amap.api.col.p0003nsl.ps
    public final byte[] a(byte[] bArr) {
        byte[] byteArray = this.f3095a.toByteArray();
        try {
            this.f3095a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.f3095a = new ByteArrayOutputStream();
        return byteArray;
    }

    @Override // com.amap.api.col.p0003nsl.ps
    public final void b(byte[] bArr) {
        try {
            this.f3095a.write(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public pm(ps psVar) {
        super(psVar);
        this.f3095a = new ByteArrayOutputStream();
    }
}
