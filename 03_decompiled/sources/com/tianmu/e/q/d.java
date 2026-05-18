package com.tianmu.e.q;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {
    private ByteBuffer b;
    private c c;

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f10867a = new byte[256];
    private int d = 0;

    private boolean c() {
        return this.c.b != 0;
    }

    private int d() {
        try {
            return this.b.get() & 255;
        } catch (Exception unused) {
            this.c.b = 1;
            return 0;
        }
    }

    private void e() {
        this.c.d.f10865a = l();
        this.c.d.b = l();
        this.c.d.c = l();
        this.c.d.d = l();
        int d = d();
        boolean z = (d & 128) != 0;
        int pow = (int) Math.pow(2.0d, (d & 7) + 1);
        b bVar = this.c.d;
        bVar.e = (d & 64) != 0;
        if (z) {
            bVar.k = a(pow);
        } else {
            bVar.k = null;
        }
        this.c.d.j = this.b.position();
        o();
        if (c()) {
            return;
        }
        c cVar = this.c;
        cVar.c++;
        cVar.e.add(cVar.d);
    }

    private void f() {
        int d = d();
        this.d = d;
        if (d <= 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                i = this.d;
                if (i2 >= i) {
                    return;
                }
                i -= i2;
                this.b.get(this.f10867a, i2, i);
                i2 += i;
            } catch (Exception unused) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Error Reading Block n: ");
                    sb.append(i2);
                    sb.append(" count: ");
                    sb.append(i);
                    sb.append(" blockSize: ");
                    sb.append(this.d);
                }
                this.c.b = 1;
                return;
            }
        }
    }

    private void g() {
        b(Integer.MAX_VALUE);
    }

    private void h() {
        d();
        int d = d();
        b bVar = this.c.d;
        int i = (d & 28) >> 2;
        bVar.g = i;
        if (i == 0) {
            bVar.g = 1;
        }
        bVar.f = (d & 1) != 0;
        int l = l();
        if (l < 2) {
            l = 10;
        }
        b bVar2 = this.c.d;
        bVar2.i = l * 10;
        bVar2.h = d();
        d();
    }

    private void i() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.c.b = 1;
            return;
        }
        j();
        if (!this.c.h || c()) {
            return;
        }
        c cVar = this.c;
        cVar.f10866a = a(cVar.i);
        c cVar2 = this.c;
        cVar2.l = cVar2.f10866a[cVar2.j];
    }

    private void j() {
        this.c.f = l();
        this.c.g = l();
        int d = d();
        c cVar = this.c;
        cVar.h = (d & 128) != 0;
        cVar.i = (int) Math.pow(2.0d, (d & 7) + 1);
        this.c.j = d();
        this.c.k = d();
    }

    private void k() {
        do {
            f();
            byte[] bArr = this.f10867a;
            if (bArr[0] == 1) {
                byte b = bArr[1];
                this.c.m = ((bArr[2] & 255) << 8) | (b & 255);
            }
            if (this.d <= 0) {
                return;
            }
        } while (!c());
    }

    private int l() {
        return this.b.getShort();
    }

    private void m() {
        this.b = null;
        Arrays.fill(this.f10867a, (byte) 0);
        this.c = new c();
        this.d = 0;
    }

    private void n() {
        int d;
        do {
            d = d();
            this.b.position(Math.min(this.b.position() + d, this.b.limit()));
        } while (d > 0);
    }

    private void o() {
        d();
        n();
    }

    public d a(@NonNull ByteBuffer byteBuffer) {
        m();
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.b = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    @NonNull
    public c b() {
        if (this.b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (!c()) {
            i();
            if (!c()) {
                g();
                c cVar = this.c;
                if (cVar.c < 0) {
                    cVar.b = 1;
                }
            }
        }
        return this.c;
    }

    private void b(int i) {
        boolean z = false;
        while (!z && !c() && this.c.c <= i) {
            int d = d();
            if (d == 33) {
                int d2 = d();
                if (d2 != 1) {
                    if (d2 == 249) {
                        this.c.d = new b();
                        h();
                    } else if (d2 != 254 && d2 == 255) {
                        f();
                        StringBuilder sb = new StringBuilder();
                        for (int i2 = 0; i2 < 11; i2++) {
                            sb.append((char) this.f10867a[i2]);
                        }
                        if (sb.toString().equals("NETSCAPE2.0")) {
                            k();
                        }
                    }
                }
                n();
            } else if (d == 44) {
                c cVar = this.c;
                if (cVar.d == null) {
                    cVar.d = new b();
                }
                e();
            } else if (d != 59) {
                this.c.b = 1;
            } else {
                z = true;
            }
        }
    }

    public void a() {
        this.b = null;
        this.c = null;
    }

    @Nullable
    private int[] a(int i) {
        byte[] bArr = new byte[i * 3];
        try {
            this.b.get(bArr);
            int[] iArr = new int[256];
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                byte b = bArr[i2];
                int i4 = i2 + 2;
                byte b2 = bArr[i2 + 1];
                i2 += 3;
                iArr[i3] = ((b2 & 255) << 8) | ((b & 255) << 16) | (-16777216) | (bArr[i4] & 255);
            }
            return iArr;
        } catch (BufferUnderflowException unused) {
            this.c.b = 1;
            return null;
        }
    }
}
