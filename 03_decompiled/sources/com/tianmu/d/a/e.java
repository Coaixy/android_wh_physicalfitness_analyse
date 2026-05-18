package com.tianmu.d.a;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class e extends m {
    private final h i;
    private final com.tianmu.d.a.s.b j;
    private b k;

    public e(h hVar, com.tianmu.d.a.s.b bVar) {
        super(hVar, bVar);
        this.j = bVar;
        this.i = hVar;
    }

    private String a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    private String b(d dVar) {
        String b = this.i.b();
        boolean isEmpty = TextUtils.isEmpty(b);
        long b2 = this.j.c() ? this.j.b() : this.i.a();
        boolean z = false;
        boolean z2 = b2 >= 0;
        boolean z3 = dVar.c;
        long j = z3 ? b2 - dVar.b : b2;
        if (z2 && z3) {
            z = true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        sb.append(z2 ? a("Content-Length: %d\n", Long.valueOf(j)) : "");
        sb.append(z ? a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(dVar.b), Long.valueOf(b2 - 1), Long.valueOf(b2)) : "");
        sb.append(isEmpty ^ true ? a("Content-Type: %s\n", b) : "");
        sb.append("\n");
        return sb.toString();
    }

    private void b(OutputStream outputStream, long j) {
        h hVar = new h(this.i);
        try {
            hVar.a((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int a2 = hVar.a(bArr);
                if (a2 == -1) {
                    outputStream.flush();
                    hVar.close();
                    return;
                }
                outputStream.write(bArr, 0, a2);
            }
        } catch (Throwable th) {
            hVar.close();
            throw th;
        }
    }

    @Override // com.tianmu.d.a.m
    public void a(int i) {
        b bVar = this.k;
        if (bVar != null) {
            bVar.a(this.j.b, this.i.c(), i);
        }
    }

    public void a(b bVar) {
        this.k = bVar;
    }

    public void a(d dVar, Socket socket) {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(b(dVar).getBytes("UTF-8"));
        long j = dVar.b;
        if (a(dVar)) {
            a(bufferedOutputStream, j);
        } else {
            b(bufferedOutputStream, j);
        }
    }

    private void a(OutputStream outputStream, long j) {
        byte[] bArr = new byte[8192];
        while (true) {
            int a2 = a(bArr, j, 8192);
            if (a2 == -1) {
                outputStream.flush();
                return;
            } else {
                outputStream.write(bArr, 0, a2);
                j += a2;
            }
        }
    }

    private boolean a(d dVar) {
        long a2 = this.i.a();
        return (((a2 > 0L ? 1 : (a2 == 0L ? 0 : -1)) > 0) && dVar.c && ((float) dVar.b) > ((float) this.j.b()) + (((float) a2) * 0.2f)) ? false : true;
    }
}
