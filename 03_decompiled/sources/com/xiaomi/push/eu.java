package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.push.dq;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.Adler32;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class eu {

    /* renamed from: a, reason: collision with other field name */
    private ez f440a;

    /* renamed from: a, reason: collision with other field name */
    private InputStream f441a;

    /* renamed from: a, reason: collision with other field name */
    private volatile boolean f444a;

    /* renamed from: a, reason: collision with other field name */
    private byte[] f445a;

    /* renamed from: a, reason: collision with other field name */
    private ByteBuffer f442a = ByteBuffer.allocate(2048);
    private ByteBuffer b = ByteBuffer.allocate(4);

    /* renamed from: a, reason: collision with other field name */
    private Adler32 f443a = new Adler32();

    /* renamed from: a, reason: collision with root package name */
    private ex f12188a = new ex();

    public eu(InputStream inputStream, ez ezVar) {
        this.f441a = new BufferedInputStream(inputStream);
        this.f440a = ezVar;
    }

    private void c() {
        String str;
        StringBuilder sb;
        boolean z = false;
        this.f444a = false;
        es m484a = m484a();
        if ("CONN".equals(m484a.m473a())) {
            dq.f a2 = dq.f.a(m484a.m477a());
            if (a2.m415a()) {
                this.f440a.a(a2.m414a());
                z = true;
            }
            if (a2.c()) {
                dq.b m413a = a2.m413a();
                es esVar = new es();
                esVar.a("SYNC", "CONF");
                esVar.a(m413a.m455a(), (String) null);
                this.f440a.a(esVar);
            }
            com.xiaomi.channel.commonutils.logger.b.m131a("[Slim] CONN: host = " + a2.m416b());
        }
        if (!z) {
            com.xiaomi.channel.commonutils.logger.b.m131a("[Slim] Invalid CONN");
            throw new IOException("Invalid Connection");
        }
        this.f445a = this.f440a.m491a();
        while (!this.f444a) {
            es m484a2 = m484a();
            long currentTimeMillis = System.currentTimeMillis();
            this.f440a.c();
            short m475a = m484a2.m475a();
            if (m475a != 1) {
                if (m475a != 2) {
                    if (m475a != 3) {
                        str = "[Slim] unknow blob type " + ((int) m484a2.m475a());
                        com.xiaomi.channel.commonutils.logger.b.m131a(str);
                    } else {
                        try {
                            this.f440a.b(this.f12188a.a(m484a2.m477a(), this.f440a));
                        } catch (Exception e) {
                            e = e;
                            sb = new StringBuilder("[Slim] Parse packet from Blob chid=");
                            sb.append(m484a2.a());
                            sb.append("; Id=");
                            sb.append(m484a2.e());
                            sb.append(" failure:");
                            sb.append(e.getMessage());
                            str = sb.toString();
                            com.xiaomi.channel.commonutils.logger.b.m131a(str);
                        }
                    }
                } else if ("SECMSG".equals(m484a2.m473a()) && ((m484a2.a() == 2 || m484a2.a() == 3) && TextUtils.isEmpty(m484a2.m480b()))) {
                    try {
                        fp a3 = this.f12188a.a(m484a2.m478a(com.xiaomi.push.service.am.a().a(Integer.valueOf(m484a2.a()).toString(), m484a2.g()).h), this.f440a);
                        a3.f501a = currentTimeMillis;
                        this.f440a.b(a3);
                    } catch (Exception e2) {
                        e = e2;
                        sb = new StringBuilder("[Slim] Parse packet from Blob chid=");
                        sb.append(m484a2.a());
                        sb.append("; Id=");
                        sb.append(m484a2.e());
                        sb.append(" failure:");
                        sb.append(e.getMessage());
                        str = sb.toString();
                        com.xiaomi.channel.commonutils.logger.b.m131a(str);
                    }
                }
            }
            this.f440a.a(m484a2);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public es m484a() {
        int i;
        try {
            ByteBuffer a2 = a();
            i = a2.position();
            try {
                a2.flip();
                a2.position(8);
                es eyVar = i == 8 ? new ey() : es.a(a2.slice());
                com.xiaomi.channel.commonutils.logger.b.c("[Slim] Read {cmd=" + eyVar.m473a() + ";chid=" + eyVar.a() + ";len=" + i + com.alipay.sdk.util.f.d);
                return eyVar;
            } catch (IOException e) {
                e = e;
                if (i == 0) {
                    i = this.f442a.position();
                }
                StringBuilder sb = new StringBuilder("[Slim] read Blob [");
                byte[] array = this.f442a.array();
                if (i > 128) {
                    i = 128;
                }
                sb.append(ac.a(array, 0, i));
                sb.append("] Err:");
                sb.append(e.getMessage());
                com.xiaomi.channel.commonutils.logger.b.m131a(sb.toString());
                throw e;
            }
        } catch (IOException e2) {
            e = e2;
            i = 0;
        }
    }

    public void b() {
        this.f444a = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.nio.ByteBuffer a() {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.eu.a():java.nio.ByteBuffer");
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m485a() {
        try {
            c();
        } catch (IOException e) {
            if (!this.f444a) {
                throw e;
            }
        }
    }

    private void a(ByteBuffer byteBuffer, int i) {
        int position = byteBuffer.position();
        do {
            int read = this.f441a.read(byteBuffer.array(), position, i);
            if (read == -1) {
                throw new EOFException();
            }
            i -= read;
            position += read;
        } while (i > 0);
        byteBuffer.position(position);
    }
}
