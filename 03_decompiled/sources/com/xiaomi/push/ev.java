package com.xiaomi.push;

import android.os.Build;
import com.xiaomi.push.dq;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.Adler32;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ev {

    /* renamed from: a, reason: collision with root package name */
    private int f12189a;

    /* renamed from: a, reason: collision with other field name */
    private ez f446a;

    /* renamed from: a, reason: collision with other field name */
    private OutputStream f447a;

    /* renamed from: a, reason: collision with other field name */
    private byte[] f450a;
    private int b;

    /* renamed from: a, reason: collision with other field name */
    ByteBuffer f448a = ByteBuffer.allocate(2048);

    /* renamed from: b, reason: collision with other field name */
    private ByteBuffer f451b = ByteBuffer.allocate(4);

    /* renamed from: a, reason: collision with other field name */
    private Adler32 f449a = new Adler32();

    public ev(OutputStream outputStream, ez ezVar) {
        this.f447a = new BufferedOutputStream(outputStream);
        this.f446a = ezVar;
        TimeZone timeZone = TimeZone.getDefault();
        this.f12189a = timeZone.getRawOffset() / 3600000;
        this.b = timeZone.useDaylightTime() ? 1 : 0;
    }

    public int a(es esVar) {
        int c = esVar.c();
        if (c > 32768) {
            com.xiaomi.channel.commonutils.logger.b.m131a("Blob size=" + c + " should be less than 32768 Drop blob chid=" + esVar.a() + " id=" + esVar.e());
            return 0;
        }
        this.f448a.clear();
        int i = c + 12;
        if (i > this.f448a.capacity() || this.f448a.capacity() > 4096) {
            this.f448a = ByteBuffer.allocate(i);
        }
        this.f448a.putShort((short) -15618);
        this.f448a.putShort((short) 5);
        this.f448a.putInt(c);
        int position = this.f448a.position();
        this.f448a = esVar.mo474a(this.f448a);
        if (!"CONN".equals(esVar.m473a())) {
            if (this.f450a == null) {
                this.f450a = this.f446a.m491a();
            }
            com.xiaomi.push.service.ar.a(this.f450a, this.f448a.array(), true, position, c);
        }
        this.f449a.reset();
        this.f449a.update(this.f448a.array(), 0, this.f448a.position());
        this.f451b.putInt(0, (int) this.f449a.getValue());
        this.f447a.write(this.f448a.array(), 0, this.f448a.position());
        this.f447a.write(this.f451b.array(), 0, 4);
        this.f447a.flush();
        int position2 = this.f448a.position() + 4;
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] Wrote {cmd=" + esVar.m473a() + ";chid=" + esVar.a() + ";len=" + position2 + com.alipay.sdk.util.f.d);
        return position2;
    }

    public void b() {
        es esVar = new es();
        esVar.a("CLOSE", (String) null);
        a(esVar);
        this.f447a.close();
    }

    public void a() {
        dq.e eVar = new dq.e();
        eVar.a(106);
        eVar.a(k.a());
        eVar.b(s.m721a());
        eVar.c(com.xiaomi.push.service.ax.m789a());
        eVar.b(48);
        eVar.d(this.f446a.m499b());
        eVar.e(this.f446a.mo497a());
        eVar.f(Locale.getDefault().toString());
        int i = Build.VERSION.SDK_INT;
        eVar.c(i);
        eVar.d(g.a(this.f446a.a(), "com.xiaomi.xmsf"));
        byte[] mo505a = this.f446a.m496a().mo505a();
        if (mo505a != null) {
            eVar.a(dq.b.a(mo505a));
        }
        es esVar = new es();
        esVar.a(0);
        esVar.a("CONN", (String) null);
        esVar.a(0L, "xiaomi.com", null);
        esVar.a(eVar.m455a(), (String) null);
        a(esVar);
        com.xiaomi.channel.commonutils.logger.b.m131a("[slim] open conn: andver=" + i + " sdk=48 tz=" + this.f12189a + ":" + this.b + " Model=" + k.a() + " os=" + j.e());
    }
}
