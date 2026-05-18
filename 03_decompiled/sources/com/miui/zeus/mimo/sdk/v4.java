package com.miui.zeus.mimo.sdk;

import androidx.annotation.NonNull;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.b5;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class v4 {

    /* renamed from: a, reason: collision with root package name */
    public w4 f6907a;
    public final Set<String> b = new CopyOnWriteArraySet();

    public void a(w4 w4Var) {
        this.f6907a = w4Var;
    }

    public void a(String str, @NonNull z4 z4Var, long j, @NonNull d5 d5Var) {
        if (!this.b.isEmpty()) {
            this.b.remove(str);
        }
        w4 w4Var = this.f6907a;
        if (w4Var != null) {
            b5.a aVar = (b5.a) w4Var;
            if (!b5.this.b.isEmpty()) {
                b5.this.b.remove(str);
            }
            b5.this.b(str, false);
            b5.a(b5.this, str, z4Var, j, d5Var);
        }
    }

    public void a(String str, @NonNull z4 z4Var, long j) {
        if (!this.b.isEmpty()) {
            this.b.remove(str);
        }
        w4 w4Var = this.f6907a;
        if (w4Var != null) {
            b5.a aVar = (b5.a) w4Var;
            if (z4Var.b) {
                b5 b5Var = b5.this;
                b5Var.getClass();
                o8.h.execute(new c5(b5Var, str));
            }
            if (!b5.this.b.isEmpty()) {
                b5.this.b.remove(str);
            }
            n4<Boolean> a2 = b5.this.a(str, true);
            if (a2.f6810a != null && a2.b == null && a2.c == null) {
                b5 b5Var2 = b5.this;
                synchronized (b5Var2) {
                    m.a(ijiami_1011.s.s.s.d(new byte[]{33, 90, 65, 86, 91, 11, 0, 1, 87, 66}, "e5687d"), ijiami_1011.s.s.s.d(new byte[]{38, 90, Ascii.SYN, 13, 92, 9, 0, 1, Ascii.DC2, 66, 82, Ascii.NAK, 13, SignedBytes.MAX_POWER_OF_TWO, 19, 0, 85, 70, Ascii.DC2, 16, 81, 83, 82, Ascii.NAK, 17, 83, Ascii.DC4, 15, Ascii.FS, 70, Ascii.DC4, Ascii.ETB, 94, 16, 10, 70}, "b5ac0f") + str + ijiami_1011.s.s.s.d(new byte[]{Ascii.US, 69, 67, SignedBytes.MAX_POWER_OF_TWO, 121, 5, 65, 88, Ascii.DC2}, "3e600a") + z4Var.f7000a + ijiami_1011.s.s.s.d(new byte[]{79, Ascii.DC2, 76, Ascii.DC2, 87, 98, 8, 8, 87, 16, 10, 70}, "c29a26") + (System.currentTimeMillis() - j) + ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 92, 71}, "614056"));
                    b.a(z4Var.f7000a, z4Var.c, ijiami_1011.s.s.s.d(new byte[]{117, Byte.MAX_VALUE, 110, 121, 121, 118, 32, 33}, "109759"), ijiami_1011.s.s.s.d(new byte[]{93, 92, Ascii.DC4, 88, 88, 12, 0, 1, 109, 67, 66, 5, 90, 86, 16, 69}, "93c64c"), j, ijiami_1011.s.s.s.d(new byte[]{1}, "1c7670"), ijiami_1011.s.s.s.d(new byte[]{-42, -118, ByteSourceJsonBootstrapper.UTF8_BOM_3, -119, -123, -119, -121, -19, -94, -43, -67, -7}, "224a84"));
                    Iterator<b5.b> it = b5Var2.f6639a.iterator();
                    while (it.hasNext()) {
                        b5.b next = it.next();
                        if (next != null) {
                            next.b(str);
                        }
                    }
                }
                return;
            }
            b5.a(b5.this, str, z4Var, j, new d5(a2.c, (String) null, new Throwable(a2.b)));
        }
    }
}
