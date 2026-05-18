package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.push.dq;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class es {

    /* renamed from: a, reason: collision with other field name */
    int f434a;

    /* renamed from: a, reason: collision with other field name */
    private dq.a f435a;

    /* renamed from: a, reason: collision with other field name */
    String f436a;

    /* renamed from: a, reason: collision with other field name */
    private short f437a;

    /* renamed from: b, reason: collision with other field name */
    private final long f438b;

    /* renamed from: b, reason: collision with other field name */
    private byte[] f439b;
    private static String b = fy.a(5) + "-";

    /* renamed from: a, reason: collision with root package name */
    private static long f12186a = 0;

    /* renamed from: a, reason: collision with other field name */
    private static final byte[] f433a = new byte[0];

    public es() {
        this.f437a = (short) 2;
        this.f439b = f433a;
        this.f436a = null;
        this.f438b = System.currentTimeMillis();
        this.f435a = new dq.a();
        this.f434a = 1;
    }

    public static synchronized String d() {
        String sb;
        synchronized (es.class) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(b);
            long j = f12186a;
            f12186a = 1 + j;
            sb2.append(Long.toString(j));
            sb = sb2.toString();
        }
        return sb;
    }

    public int a() {
        return this.f435a.c();
    }

    public int b() {
        return this.f435a.f();
    }

    public int c() {
        return this.f435a.b() + 8 + this.f439b.length;
    }

    public String e() {
        String m376e = this.f435a.m376e();
        if ("ID_NOT_AVAILABLE".equals(m376e)) {
            return null;
        }
        if (this.f435a.g()) {
            return m376e;
        }
        String d = d();
        this.f435a.e(d);
        return d;
    }

    public String f() {
        return this.f436a;
    }

    public String g() {
        if (!this.f435a.m370b()) {
            return null;
        }
        return Long.toString(this.f435a.m364a()) + "@" + this.f435a.m366a() + "/" + this.f435a.m369b();
    }

    public String toString() {
        return "Blob [chid=" + a() + "; Id=" + com.xiaomi.push.service.aj.a(e()) + "; cmd=" + m473a() + "; type=" + ((int) m475a()) + "; from=" + g() + " ]";
    }

    public es(dq.a aVar, short s, byte[] bArr) {
        this.f437a = (short) 2;
        this.f439b = f433a;
        this.f436a = null;
        this.f438b = System.currentTimeMillis();
        this.f435a = aVar;
        this.f437a = s;
        this.f439b = bArr;
        this.f434a = 2;
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m472a() {
        return this.f438b;
    }

    /* renamed from: b, reason: collision with other method in class */
    public long m479b() {
        return this.f435a.m368b();
    }

    /* renamed from: c, reason: collision with other method in class */
    public long m482c() {
        return this.f435a.m364a();
    }

    @Deprecated
    public static es a(fp fpVar, String str) {
        int i;
        es esVar = new es();
        try {
            i = Integer.parseInt(fpVar.k());
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a("Blob parse chid err " + e.getMessage());
            i = 1;
        }
        esVar.a(i);
        esVar.a(fpVar.j());
        esVar.c(fpVar.m());
        esVar.b(fpVar.n());
        esVar.a("XMLMSG", (String) null);
        try {
            esVar.a(fpVar.mo514a().getBytes("utf8"), str);
            if (TextUtils.isEmpty(str)) {
                esVar.a((short) 3);
            } else {
                esVar.a((short) 2);
                esVar.a("SECMSG", (String) null);
            }
        } catch (UnsupportedEncodingException e2) {
            com.xiaomi.channel.commonutils.logger.b.m131a("Blob setPayload err： " + e2.getMessage());
        }
        return esVar;
    }

    /* renamed from: b, reason: collision with other method in class */
    public String m480b() {
        return this.f435a.m374d();
    }

    /* renamed from: c, reason: collision with other method in class */
    public String m483c() {
        return this.f435a.m378f();
    }

    public static es a(ByteBuffer byteBuffer) {
        try {
            ByteBuffer slice = byteBuffer.slice();
            short s = slice.getShort(0);
            short s2 = slice.getShort(2);
            int i = slice.getInt(4);
            dq.a aVar = new dq.a();
            aVar.a(slice.array(), slice.arrayOffset() + 8, (int) s2);
            byte[] bArr = new byte[i];
            slice.position(s2 + 8);
            slice.get(bArr, 0, i);
            return new es(aVar, s, bArr);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a("read Blob err :" + e.getMessage());
            throw new IOException("Malformed Input");
        }
    }

    public void b(long j) {
        this.f435a.b(j);
    }

    public void c(long j) {
        this.f435a.c(j);
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m473a() {
        return this.f435a.m372c();
    }

    public void b(String str) {
        this.f436a = str;
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int indexOf = str.indexOf("@");
        try {
            long parseLong = Long.parseLong(str.substring(0, indexOf));
            int indexOf2 = str.indexOf("/", indexOf);
            String substring = str.substring(indexOf + 1, indexOf2);
            String substring2 = str.substring(indexOf2 + 1);
            this.f435a.a(parseLong);
            this.f435a.a(substring);
            this.f435a.b(substring2);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a("Blob parse user err " + e.getMessage());
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public ByteBuffer mo474a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocate(c());
        }
        byteBuffer.putShort(this.f437a);
        byteBuffer.putShort((short) this.f435a.a());
        byteBuffer.putInt(this.f439b.length);
        int position = byteBuffer.position();
        this.f435a.m454a(byteBuffer.array(), byteBuffer.arrayOffset() + position, this.f435a.a());
        byteBuffer.position(position + this.f435a.a());
        byteBuffer.put(this.f439b);
        return byteBuffer;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m481b() {
        return this.f435a.l();
    }

    /* renamed from: a, reason: collision with other method in class */
    public short m475a() {
        return this.f437a;
    }

    public void a(int i) {
        this.f435a.a(i);
    }

    public void a(long j) {
        this.f435a.a(j);
    }

    public void a(long j, String str, String str2) {
        if (j != 0) {
            this.f435a.a(j);
        }
        if (!TextUtils.isEmpty(str)) {
            this.f435a.a(str);
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f435a.b(str2);
    }

    public void a(String str) {
        this.f435a.e(str);
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("command should not be empty");
        }
        this.f435a.c(str);
        this.f435a.m365a();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f435a.d(str2);
    }

    public void a(short s) {
        this.f437a = s;
    }

    public void a(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            this.f435a.c(0);
            this.f439b = bArr;
        } else {
            this.f435a.c(1);
            this.f439b = com.xiaomi.push.service.ar.a(com.xiaomi.push.service.ar.a(str, e()), bArr);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m476a() {
        return this.f435a.j();
    }

    /* renamed from: a, reason: collision with other method in class */
    public byte[] m477a() {
        return et.a(this, this.f439b);
    }

    /* renamed from: a, reason: collision with other method in class */
    public byte[] m478a(String str) {
        if (this.f435a.e() == 1) {
            return et.a(this, com.xiaomi.push.service.ar.a(com.xiaomi.push.service.ar.a(str, e()), this.f439b));
        }
        if (this.f435a.e() == 0) {
            return et.a(this, this.f439b);
        }
        com.xiaomi.channel.commonutils.logger.b.m131a("unknow cipher = " + this.f435a.e());
        return et.a(this, this.f439b);
    }
}
