package com.xiaomi.push;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hx extends ib {

    /* renamed from: a, reason: collision with root package name */
    private static final ig f12273a = new ig();

    /* renamed from: a, reason: collision with other field name */
    protected int f863a;

    /* renamed from: a, reason: collision with other field name */
    protected boolean f864a;

    /* renamed from: a, reason: collision with other field name */
    private byte[] f865a;
    protected boolean b;

    /* renamed from: b, reason: collision with other field name */
    private byte[] f866b;
    protected boolean c;

    /* renamed from: c, reason: collision with other field name */
    private byte[] f867c;
    private byte[] d;
    private byte[] e;
    private byte[] f;
    private byte[] g;
    private byte[] h;

    public static class a implements id {

        /* renamed from: a, reason: collision with root package name */
        protected int f12274a;

        /* renamed from: a, reason: collision with other field name */
        protected boolean f868a;
        protected boolean b;

        public a() {
            this(false, true);
        }

        @Override // com.xiaomi.push.id
        public ib a(il ilVar) {
            hx hxVar = new hx(ilVar, this.f868a, this.b);
            int i = this.f12274a;
            if (i != 0) {
                hxVar.b(i);
            }
            return hxVar;
        }

        public a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public a(boolean z, boolean z2, int i) {
            this.f868a = z;
            this.b = z2;
            this.f12274a = i;
        }
    }

    public hx(il ilVar, boolean z, boolean z2) {
        super(ilVar);
        this.c = false;
        this.f865a = new byte[1];
        this.f866b = new byte[2];
        this.f867c = new byte[4];
        this.d = new byte[8];
        this.e = new byte[1];
        this.f = new byte[2];
        this.g = new byte[4];
        this.h = new byte[8];
        this.f864a = z;
        this.b = z2;
    }

    @Override // com.xiaomi.push.ib
    public byte a() {
        if (((ib) this).f12279a.b() <= 0) {
            a(this.e, 0, 1);
            return this.e[0];
        }
        byte b = ((ib) this).f12279a.a()[((ib) this).f12279a.a_()];
        ((ib) this).f12279a.a(1);
        return b;
    }

    @Override // com.xiaomi.push.ib
    public void b() {
    }

    @Override // com.xiaomi.push.ib
    public void c() {
        a((byte) 0);
    }

    @Override // com.xiaomi.push.ib
    public void d() {
    }

    @Override // com.xiaomi.push.ib
    public void e() {
    }

    @Override // com.xiaomi.push.ib
    public void f() {
    }

    @Override // com.xiaomi.push.ib
    public void g() {
    }

    @Override // com.xiaomi.push.ib
    public void h() {
    }

    @Override // com.xiaomi.push.ib
    public void i() {
    }

    @Override // com.xiaomi.push.ib
    public void j() {
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a, reason: collision with other method in class */
    public double mo682a() {
        return Double.longBitsToDouble(mo684a());
    }

    public void b(int i) {
        this.f863a = i;
        this.c = true;
    }

    public void c(int i) {
        if (i < 0) {
            throw new hv("Negative length: ".concat(String.valueOf(i)));
        }
        if (this.c) {
            int i2 = this.f863a - i;
            this.f863a = i2;
            if (i2 < 0) {
                throw new hv("Message length exceeded: ".concat(String.valueOf(i)));
            }
        }
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a, reason: collision with other method in class */
    public int mo683a() {
        int i;
        byte[] bArr = this.g;
        if (((ib) this).f12279a.b() >= 4) {
            bArr = ((ib) this).f12279a.a();
            i = ((ib) this).f12279a.a_();
            ((ib) this).f12279a.a(4);
        } else {
            a(this.g, 0, 4);
            i = 0;
        }
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    private int a(byte[] bArr, int i, int i2) {
        c(i2);
        return ((ib) this).f12279a.b(bArr, i, i2);
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a, reason: collision with other method in class */
    public long mo684a() {
        int i;
        byte[] bArr = this.h;
        if (((ib) this).f12279a.b() >= 8) {
            bArr = ((ib) this).f12279a.a();
            i = ((ib) this).f12279a.a_();
            ((ib) this).f12279a.a(8);
        } else {
            a(this.h, 0, 8);
            i = 0;
        }
        return (bArr[i + 7] & 255) | ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a, reason: collision with other method in class */
    public hy mo685a() {
        byte a2 = a();
        return new hy("", a2, a2 == 0 ? (short) 0 : mo692a());
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a, reason: collision with other method in class */
    public hz mo686a() {
        return new hz(a(), mo683a());
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a, reason: collision with other method in class */
    public ia mo687a() {
        return new ia(a(), a(), mo683a());
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a, reason: collision with other method in class */
    public Cif mo688a() {
        return new Cif(a(), mo683a());
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a, reason: collision with other method in class */
    public ig mo689a() {
        return f12273a;
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a, reason: collision with other method in class */
    public String mo690a() {
        int mo683a = mo683a();
        if (((ib) this).f12279a.b() < mo683a) {
            return a(mo683a);
        }
        try {
            String str = new String(((ib) this).f12279a.a(), ((ib) this).f12279a.a_(), mo683a, "UTF-8");
            ((ib) this).f12279a.a(mo683a);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new hv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    public String a(int i) {
        try {
            c(i);
            byte[] bArr = new byte[i];
            ((ib) this).f12279a.b(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new hv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a, reason: collision with other method in class */
    public ByteBuffer mo691a() {
        int mo683a = mo683a();
        c(mo683a);
        if (((ib) this).f12279a.b() >= mo683a) {
            ByteBuffer wrap = ByteBuffer.wrap(((ib) this).f12279a.a(), ((ib) this).f12279a.a_(), mo683a);
            ((ib) this).f12279a.a(mo683a);
            return wrap;
        }
        byte[] bArr = new byte[mo683a];
        ((ib) this).f12279a.b(bArr, 0, mo683a);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a, reason: collision with other method in class */
    public short mo692a() {
        int i;
        byte[] bArr = this.f;
        if (((ib) this).f12279a.b() >= 2) {
            bArr = ((ib) this).f12279a.a();
            i = ((ib) this).f12279a.a_();
            ((ib) this).f12279a.a(2);
        } else {
            a(this.f, 0, 2);
            i = 0;
        }
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a, reason: collision with other method in class */
    public void mo693a() {
    }

    @Override // com.xiaomi.push.ib
    public void a(byte b) {
        byte[] bArr = this.f865a;
        bArr[0] = b;
        ((ib) this).f12279a.mo703a(bArr, 0, 1);
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a, reason: collision with other method in class */
    public void mo694a(int i) {
        byte[] bArr = this.f867c;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        ((ib) this).f12279a.mo703a(bArr, 0, 4);
    }

    @Override // com.xiaomi.push.ib
    public void a(long j) {
        byte[] bArr = this.d;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        ((ib) this).f12279a.mo703a(bArr, 0, 8);
    }

    @Override // com.xiaomi.push.ib
    public void a(hy hyVar) {
        a(hyVar.f12275a);
        a(hyVar.f870a);
    }

    @Override // com.xiaomi.push.ib
    public void a(hz hzVar) {
        a(hzVar.f12276a);
        mo694a(hzVar.f871a);
    }

    @Override // com.xiaomi.push.ib
    public void a(ia iaVar) {
        a(iaVar.f12278a);
        a(iaVar.b);
        mo694a(iaVar.f874a);
    }

    @Override // com.xiaomi.push.ib
    public void a(ig igVar) {
    }

    @Override // com.xiaomi.push.ib
    public void a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo694a(bytes.length);
            ((ib) this).f12279a.mo703a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new hv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.ib
    public void a(ByteBuffer byteBuffer) {
        int limit = (byteBuffer.limit() - byteBuffer.position()) - byteBuffer.arrayOffset();
        mo694a(limit);
        ((ib) this).f12279a.mo703a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), limit);
    }

    @Override // com.xiaomi.push.ib
    public void a(short s) {
        byte[] bArr = this.f866b;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        ((ib) this).f12279a.mo703a(bArr, 0, 2);
    }

    @Override // com.xiaomi.push.ib
    public void a(boolean z) {
        a(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.xiaomi.push.ib
    /* renamed from: a, reason: collision with other method in class */
    public boolean mo695a() {
        return a() == 1;
    }
}
