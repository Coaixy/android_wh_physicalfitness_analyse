package com.tencent.bugly.proguard;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class bn extends m implements Cloneable {
    static byte[] d;

    /* renamed from: a, reason: collision with root package name */
    public byte f9927a;
    public String b;
    public byte[] c;

    public bn() {
        this.f9927a = (byte) 0;
        this.b = "";
        this.c = null;
    }

    @Override // com.tencent.bugly.proguard.m
    public final void a(StringBuilder sb, int i) {
    }

    @Override // com.tencent.bugly.proguard.m
    public final void a(l lVar) {
        lVar.a(this.f9927a, 0);
        lVar.a(this.b, 1);
        byte[] bArr = this.c;
        if (bArr != null) {
            lVar.a(bArr, 2);
        }
    }

    public bn(byte b, String str, byte[] bArr) {
        this.f9927a = b;
        this.b = str;
        this.c = bArr;
    }

    @Override // com.tencent.bugly.proguard.m
    public final void a(k kVar) {
        this.f9927a = kVar.a(this.f9927a, 0, true);
        this.b = kVar.b(1, true);
        if (d == null) {
            d = new byte[]{0};
        }
        this.c = kVar.c(2, false);
    }
}
