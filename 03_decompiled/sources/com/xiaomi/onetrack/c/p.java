package com.xiaomi.onetrack.c;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class p extends Handler {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11947a = ijiami_1011.s.s.s.d(new byte[]{51, 69, 93, 13, 88, 84, 53, 12, 95, 85, 69}, "f51b90");
    private static final int b = 5000;
    private static final int c = 15000;
    private static final int d = 1200000;
    private final int e;
    private final int f;
    private final int g;
    private int h;
    private AtomicBoolean i;

    public p(Looper looper) {
        super(looper);
        this.e = 1000;
        this.f = 10000;
        this.g = d;
        this.h = 10000;
        this.i = new AtomicBoolean(false);
    }

    private void b() {
        if (s.a().a(2)) {
            this.h = 10000;
            com.xiaomi.onetrack.util.p.a(f11947a, ijiami_1011.s.s.s.d(new byte[]{68, 0, 66, 74, 78, 68, Ascii.DC2, 16, 81, 83, 82, Ascii.NAK, 69}, "6e687d"));
            return;
        }
        removeMessages(1000);
        int i = this.h * 2;
        this.h = i;
        if (i > d) {
            this.h = d;
        }
        com.xiaomi.onetrack.util.p.a(f11947a, ijiami_1011.s.s.s.d(new byte[]{68, 91, 9, 9, 66, 65, 4, Ascii.SYN, 70, 81, 69, Ascii.DC2, 19, SignedBytes.MAX_POWER_OF_TWO, 0, 17, 16, 74, 65, 8, 65, 87, Ascii.ETB, 7, 85, 70, 0, Ascii.ETB, 66}, "32eeb3") + this.h);
        sendEmptyMessageDelayed(1000, (long) this.h);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        if (!com.xiaomi.onetrack.b.n.a() || !com.xiaomi.onetrack.g.c.a() || com.xiaomi.onetrack.b.n.b()) {
            com.xiaomi.onetrack.util.p.a(f11947a, ijiami_1011.s.s.s.d(new byte[]{-36, -37, ByteSourceJsonBootstrapper.UTF8_BOM_1, -46, -91, -98, -124, -63, -74, -41, -89, -32, -34, -43, -22, -45, -80, -103, 77, 69, 83, 70, 86, 15, 84, 2, 0, 89, 84, 11}, "8cb516") + com.xiaomi.onetrack.b.n.a() + ijiami_1011.s.s.s.d(new byte[]{Ascii.US, Ascii.SYN, -124, -81, -52, -124, -15, -61, -44, -84, -66, -127, -114, -89, 95}, "36b7ca") + com.xiaomi.onetrack.g.c.a() + ijiami_1011.s.s.s.d(new byte[]{73, Ascii.CAN, -46, -15, -126, -126, -20, -53, -41, -118, -92, Byte.MIN_VALUE, -3, -105, -47, -12, -108, Byte.MIN_VALUE, -39, -33, -43, -103, -115, 91}, "e84d2d") + com.xiaomi.onetrack.b.n.b());
            return;
        }
        int i = message.what;
        if (i == 1000) {
            b();
            return;
        }
        boolean a2 = s.a().a(i);
        String str = ijiami_1011.s.s.s.d(new byte[]{81, 81, 12, 6, 15, 1, 34, 13, 87, 83, 92, 51, 73, 92, 13, 3, 7, 68, 19, 0, 70, 13}, "90bbcd") + a2 + ijiami_1011.s.s.s.d(new byte[]{Ascii.FS, Ascii.ETB, 65, 65, 13, 93, 92}, "0713d2") + i;
        String str2 = f11947a;
        com.xiaomi.onetrack.util.p.a(str2, str);
        if (a2) {
            return;
        }
        com.xiaomi.onetrack.util.p.a(str2, ijiami_1011.s.s.s.d(new byte[]{92, 84, 91, 84, 14, 7, 34, 13, 87, 83, 92, 51, 68, 89, 90, 81, 6, 66, 7, 4, 91, 92, 82, 2, Ascii.CAN, Ascii.NAK, 66, 89, 14, 14, 65, 6, 90, 85, 84, 13, Ascii.DC4, 92, 83, 16, 12, 7, 4, 1, Ascii.DC2, 68, 88, 70, 71, 80, 91, 84, 66, 16, 4, 17, SignedBytes.MAX_POWER_OF_TWO, 73, Ascii.ETB, 11, 71, 82}, "4550bb"));
        if (hasMessages(1000)) {
            return;
        }
        sendEmptyMessageDelayed(1000, this.h);
        com.xiaomi.onetrack.util.p.a(str2, ijiami_1011.s.s.s.d(new byte[]{2, 89, Ascii.DC4, 87, Ascii.CAN, 65, 4, 17, SignedBytes.MAX_POWER_OF_TWO, 73, Ascii.ETB, Ascii.DC2, 13, 93, 3, SignedBytes.MAX_POWER_OF_TWO, Ascii.CAN, 82, 7, 17, 87, 66, Ascii.ETB}, "d0f283") + this.h);
    }

    public void a() {
        com.xiaomi.onetrack.util.i.a(new r(this));
    }

    private void a(int i, long j) {
        removeMessages(i);
        com.xiaomi.onetrack.util.p.a(f11947a, ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 91, 9, 92, Ascii.NAK, 72, 14, Ascii.SYN, 70, 16, 90, Ascii.NAK, 6, Ascii.RS, 69, SignedBytes.MAX_POWER_OF_TWO, 71, 81, 14, 88}, "a2e058") + i + ijiami_1011.s.s.s.d(new byte[]{Ascii.FS, 66, 0, 84, 14, 2, Ascii.CAN, 88}, "0bd1bc") + j);
        sendEmptyMessageDelayed(i, j);
    }

    public void a(int i, boolean z) {
        if (hasMessages(1000)) {
            com.xiaomi.onetrack.util.p.a(f11947a, ijiami_1011.s.s.s.d(new byte[]{15, 90, 16, 16, 4, 77, 19, Ascii.FS, Ascii.DC2, 93, 88, 2, 3, Ascii.CAN, 16, 16, 4, 77, Ascii.DC4, Ascii.ETB, 92, Ascii.FS, Ascii.ETB, Ascii.SYN, Ascii.DC4, 93, 95, 95}, "f40ba9") + i);
            return;
        }
        if (z) {
            removeMessages(i);
        }
        if (hasMessages(i)) {
            return;
        }
        long a2 = z ? 0L : com.xiaomi.onetrack.b.n.a(i);
        com.xiaomi.onetrack.util.p.a(f11947a, ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 81, 95, 94, 66, 81, 9, 0, 81, 91, Ascii.ETB, Ascii.SYN, 19, 81, 92, 15}, "a832b2") + i + ijiami_1011.s.s.s.d(new byte[]{26, 67, 93, 1, 88, 81, Ascii.CAN, 88}, "6c9d40") + a2);
        a(i, a2);
    }

    public void a(boolean z) {
        a.a(new q(this, z));
    }
}
