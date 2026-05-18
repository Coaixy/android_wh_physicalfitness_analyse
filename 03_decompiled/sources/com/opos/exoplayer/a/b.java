package com.opos.exoplayer.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.opos.exoplayer.core.k;
import com.opos.exoplayer.core.q;
import com.opos.exoplayer.core.z;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private final d f7554a;
    private final StringBuilder b;
    private final Formatter c;
    private final z.a d;
    private final z.b e;
    private q f;
    private com.opos.exoplayer.core.c g;
    private a h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private long q;
    private long[] r;
    private boolean[] s;
    private long[] t;
    private boolean[] u;
    private final Runnable v;
    private final Runnable w;

    public interface a {
        void a(int i);
    }

    /* renamed from: com.opos.exoplayer.a.b$b, reason: collision with other inner class name */
    public class RunnableC0873b implements Runnable {
        public RunnableC0873b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.l();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.c();
        }
    }

    public final class d extends q.a implements View.OnClickListener {
        private d() {
        }

        @Override // com.opos.exoplayer.core.q.a, com.opos.exoplayer.core.q.b
        public void a(int i) {
            b.this.i();
            b.this.h();
        }

        @Override // com.opos.exoplayer.core.q.a, com.opos.exoplayer.core.q.b
        public void b(int i) {
            b.this.h();
            b.this.l();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q unused = b.this.f;
            b.this.e();
        }

        public /* synthetic */ d(b bVar, RunnableC0873b runnableC0873b) {
            this();
        }

        @Override // com.opos.exoplayer.core.q.a, com.opos.exoplayer.core.q.b
        public void a(z zVar, Object obj, int i) {
            b.this.h();
            b.this.k();
            b.this.l();
        }

        @Override // com.opos.exoplayer.core.q.a, com.opos.exoplayer.core.q.b
        public void a(boolean z, int i) {
            b.this.g();
            b.this.l();
        }
    }

    static {
        k.a("goog.exo.ui");
    }

    public b(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) {
        super(context, attributeSet, i);
        this.v = new RunnableC0873b();
        this.w = new c();
        this.l = 5000;
        this.m = com.xiaomi.onetrack.g.b.b;
        this.n = 5000;
        this.o = 0;
        this.q = -9223372036854775807L;
        this.p = false;
        this.d = new z.a();
        this.e = new z.b();
        StringBuilder sb = new StringBuilder();
        this.b = sb;
        this.c = new Formatter(sb, Locale.getDefault());
        this.r = new long[0];
        this.s = new boolean[0];
        this.t = new long[0];
        this.u = new boolean[0];
        this.f7554a = new d(this, null);
        this.g = new com.opos.exoplayer.core.d();
        setDescendantFocusability(262144);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        removeCallbacks(this.w);
        if (this.n <= 0) {
            this.q = -9223372036854775807L;
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.n;
        this.q = uptimeMillis + j;
        if (this.i) {
            postDelayed(this.w, j);
        }
    }

    private void f() {
        g();
        h();
        i();
        j();
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (d() && this.i) {
            r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (d() && this.i) {
            q qVar = this.f;
            z h = qVar != null ? qVar.h() : null;
            if (h == null || h.a() || this.f.o()) {
                return;
            }
            h.a(this.f.i(), this.e);
            z.b bVar = this.e;
            if (!bVar.d && bVar.e) {
                this.f.k();
            }
            if (this.e.e) {
                return;
            }
            this.f.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
    }

    private void j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        q qVar = this.f;
        if (qVar == null) {
            return;
        }
        this.k = this.j && a(qVar.h(), this.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        long j;
        long j2;
        long j3;
        int i;
        z.b bVar;
        int i2;
        if (d() && this.i) {
            q qVar = this.f;
            long j4 = 0;
            boolean z = true;
            if (qVar != null) {
                z h = qVar.h();
                if (h.a()) {
                    j2 = 0;
                } else {
                    int i3 = this.f.i();
                    boolean z2 = this.k;
                    int i4 = z2 ? 0 : i3;
                    if (z2) {
                        i = h.b() - 1;
                        j2 = 0;
                        j3 = 0;
                    } else {
                        j2 = 0;
                        j3 = 0;
                        i = i3;
                    }
                    int i5 = 0;
                    while (true) {
                        if (i4 > i) {
                            break;
                        }
                        if (i4 == i3) {
                            j3 = j2;
                        }
                        h.a(i4, this.e);
                        z.b bVar2 = this.e;
                        int i6 = i4;
                        if (bVar2.i == -9223372036854775807L) {
                            com.opos.exoplayer.core.i.a.b(this.k ^ z);
                            break;
                        }
                        int i7 = bVar2.f;
                        while (true) {
                            bVar = this.e;
                            if (i7 <= bVar.g) {
                                h.a(i7, this.d);
                                int d2 = this.d.d();
                                int i8 = 0;
                                while (i8 < d2) {
                                    long a2 = this.d.a(i8);
                                    if (a2 == Long.MIN_VALUE) {
                                        i2 = i3;
                                        long j5 = this.d.d;
                                        if (j5 == -9223372036854775807L) {
                                            i8++;
                                            i3 = i2;
                                        } else {
                                            a2 = j5;
                                        }
                                    } else {
                                        i2 = i3;
                                    }
                                    long c2 = a2 + this.d.c();
                                    if (c2 >= 0 && c2 <= this.e.i) {
                                        long[] jArr = this.r;
                                        if (i5 == jArr.length) {
                                            int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                            this.r = Arrays.copyOf(jArr, length);
                                            this.s = Arrays.copyOf(this.s, length);
                                        }
                                        this.r[i5] = com.opos.exoplayer.core.b.a(j2 + c2);
                                        this.s[i5] = this.d.c(i8);
                                        i5++;
                                    }
                                    i8++;
                                    i3 = i2;
                                }
                                i7++;
                            }
                        }
                        j2 += bVar.i;
                        i4 = i6 + 1;
                        i3 = i3;
                        z = true;
                    }
                    j4 = j3;
                }
                com.opos.exoplayer.core.b.a(j2);
                long a3 = com.opos.exoplayer.core.b.a(j4);
                if (this.f.o()) {
                    j4 = a3 + this.f.p();
                } else {
                    j4 = a3 + this.f.m();
                    this.f.n();
                }
            }
            removeCallbacks(this.v);
            q qVar2 = this.f;
            int c3 = qVar2 == null ? 1 : qVar2.c();
            if (c3 == 1 || c3 == 4) {
                return;
            }
            if (this.f.d() && c3 == 3) {
                float f = this.f.e().b;
                if (f > 0.1f) {
                    if (f <= 5.0f) {
                        long max = 1000 / Math.max(1, Math.round(1.0f / f));
                        j = max - (j4 % max);
                        if (j < max / 5) {
                            j += max;
                        }
                        if (f != 1.0f) {
                            j = (long) (j / f);
                        }
                    } else {
                        j = 200;
                    }
                    postDelayed(this.v, j);
                }
            }
            j = 1000;
            postDelayed(this.v, j);
        }
    }

    private void m() {
        r();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r1.d == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void n() {
        /*
            r5 = this;
            com.opos.exoplayer.core.q r0 = r5.f
            com.opos.exoplayer.core.z r0 = r0.h()
            boolean r1 = r0.a()
            if (r1 == 0) goto Ld
            return
        Ld:
            com.opos.exoplayer.core.q r1 = r5.f
            int r1 = r1.i()
            com.opos.exoplayer.core.z$b r2 = r5.e
            r0.a(r1, r2)
            com.opos.exoplayer.core.q r0 = r5.f
            int r0 = r0.k()
            r1 = -1
            if (r0 == r1) goto L40
            com.opos.exoplayer.core.q r1 = r5.f
            long r1 = r1.m()
            r3 = 3000(0xbb8, double:1.482E-320)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L37
            com.opos.exoplayer.core.z$b r1 = r5.e
            boolean r2 = r1.e
            if (r2 == 0) goto L40
            boolean r1 = r1.d
            if (r1 != 0) goto L40
        L37:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.a(r0, r1)
            goto L45
        L40:
            r0 = 0
            r5.a(r0)
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.a.b.n():void");
    }

    private void o() {
        z h = this.f.h();
        if (h.a()) {
            return;
        }
        int i = this.f.i();
        int j = this.f.j();
        if (j != -1) {
            a(j, -9223372036854775807L);
        } else if (h.a(i, this.e, false).e) {
            a(i, -9223372036854775807L);
        }
    }

    private void p() {
        if (this.l <= 0) {
            return;
        }
        a(Math.max(this.f.m() - this.l, 0L));
    }

    private void q() {
        if (this.m <= 0) {
            return;
        }
        long l = this.f.l();
        long m = this.f.m() + this.m;
        if (l != -9223372036854775807L) {
            m = Math.min(m, l);
        }
        a(m);
    }

    private boolean r() {
        q qVar = this.f;
        return (qVar == null || qVar.c() == 4 || this.f.c() == 1 || !this.f.d()) ? false : true;
    }

    public int a() {
        return this.n;
    }

    public void c() {
        if (d()) {
            setVisibility(8);
            a aVar = this.h;
            if (aVar != null) {
                aVar.a(getVisibility());
            }
            removeCallbacks(this.v);
            removeCallbacks(this.w);
            this.q = -9223372036854775807L;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i = true;
        long j = this.q;
        if (j != -9223372036854775807L) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                c();
            } else {
                postDelayed(this.w, uptimeMillis);
            }
        } else if (d()) {
            e();
        }
        f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i = false;
        removeCallbacks(this.v);
        removeCallbacks(this.w);
    }

    public void a(int i) {
        this.n = i;
        if (d()) {
            e();
        }
    }

    public void b() {
        if (!d()) {
            setVisibility(0);
            a aVar = this.h;
            if (aVar != null) {
                aVar.a(getVisibility());
            }
            f();
            m();
        }
        e();
    }

    public boolean d() {
        return getVisibility() == 0;
    }

    private void a(int i, long j) {
        if (this.g.a(this.f, i, j)) {
            return;
        }
        l();
    }

    @SuppressLint({"InlinedApi"})
    private static boolean b(int i) {
        return i == 90 || i == 89 || i == 85 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    private void a(long j) {
        a(this.f.i(), j);
    }

    public void a(q qVar) {
        q qVar2 = this.f;
        if (qVar2 == qVar) {
            return;
        }
        if (qVar2 != null) {
            qVar2.b(this.f7554a);
        }
        this.f = qVar;
        if (qVar != null) {
            qVar.a(this.f7554a);
        }
        f();
    }

    public boolean a(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.f == null || !b(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 90) {
                q();
            } else if (keyCode == 89) {
                p();
            } else if (keyEvent.getRepeatCount() == 0) {
                if (keyCode == 85) {
                    this.g.a(this.f, !r0.d());
                } else if (keyCode == 87) {
                    o();
                } else if (keyCode == 88) {
                    n();
                } else if (keyCode == 126) {
                    this.g.a(this.f, true);
                } else if (keyCode == 127) {
                    this.g.a(this.f, false);
                }
            }
        }
        return true;
    }

    private static boolean a(z zVar, z.b bVar) {
        if (zVar.b() > 100) {
            return false;
        }
        int b = zVar.b();
        for (int i = 0; i < b; i++) {
            if (zVar.a(i, bVar).i == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }
}
