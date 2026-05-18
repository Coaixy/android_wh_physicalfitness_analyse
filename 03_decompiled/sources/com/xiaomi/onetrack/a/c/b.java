package com.xiaomi.onetrack.a.c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.b.n;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11866a = s.d(new byte[]{119, 0, 126, 90, 92, 10, Ascii.NAK, 10, SignedBytes.MAX_POWER_OF_TWO, 101, 71, 10, 89, 5, 87, 97, 91, 14, 4, Ascii.ETB}, "6d352c");
    private static volatile b b;
    private a c;

    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        public void a(int i) {
            if (hasMessages(i)) {
                p.a(s.d(new byte[]{121, 2, 120, 10, 8, 8, Ascii.NAK, 10, SignedBytes.MAX_POWER_OF_TWO, 101, 71, 10, 87, 7, 81, 49, 15, 12, 4, Ascii.ETB}, "8f5efa"), s.d(new byte[]{91, 80, 67, 68, 15, 87, Ascii.DC2, Ascii.SYN, 83, 87, 82, -123, -77, -79, SignedBytes.MAX_POWER_OF_TWO, Ascii.SYN, 11, 93, 92}, "310db2") + i);
                return;
            }
            long a2 = n.a(i);
            p.a(s.d(new byte[]{119, 85, 47, 88, 94, 94, Ascii.NAK, 10, SignedBytes.MAX_POWER_OF_TWO, 101, 71, 10, 89, 80, 6, 99, 89, 90, 4, Ascii.ETB}, "61b707"), s.d(new byte[]{66, 94, 93, 93, 70, 85, 9, 0, 81, 91, Ascii.ETB, Ascii.SYN, 71, 94, 94, 12}, "5711f6") + i + s.d(new byte[]{26, 66, 5, 82, 93, 82, Ascii.CAN, 88}, "6ba713") + a2);
            a(i, a2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            p.a(s.d(new byte[]{37, 83, 122, 86, 10, 88, Ascii.NAK, 10, SignedBytes.MAX_POWER_OF_TWO, 101, 71, 10, 11, 86, 83, 109, 13, 92, 4, Ascii.ETB}, "d779d1"), s.d(new byte[]{113, 83, 117, 90, 91, 13, Ascii.NAK, 10, SignedBytes.MAX_POWER_OF_TWO, 101, 71, 10, 95, 86, 92, 97, 92, 9, 4, Ascii.ETB, Ascii.FS, 88, 86, 8, 84, 91, 93, 120, 80, Ascii.ETB, Ascii.DC2, 4, 85, 85, Ascii.ESC, 70, 93, 68, 95, Ascii.ESC, 66, 12, 0, 17, 15}, "07855d") + message.what);
            c.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i, long j) {
            removeMessages(i);
            p.a(s.d(new byte[]{113, 6, 41, 90, 87, 95, Ascii.NAK, 10, SignedBytes.MAX_POWER_OF_TWO, 101, 71, 10, 95, 3, 0, 97, 80, 91, 4, Ascii.ETB}, "0bd596"), s.d(new byte[]{65, 10, 92, 13, 66, 69, 14, Ascii.SYN, 70, 16, 90, Ascii.NAK, 81, 79, 16, 17, 16, 92, 14, 88}, "6c0ab5") + i + s.d(new byte[]{72, Ascii.DC4, 1, 85, 93, 85, Ascii.CAN, 88}, "d4e014") + j);
            sendEmptyMessageDelayed(i, j);
        }
    }

    private b() {
        HandlerThread handlerThread = new HandlerThread(s.d(new byte[]{86, 13, 87, 17, 66, 80, 2, 14, 109, 81, 83, 57, 84, 12, 92, 12, 68, 94, 19, 58, 71, SignedBytes.MAX_POWER_OF_TWO, 91, 9, 88, 7, 87, Ascii.ETB}, "9c2e01"));
        handlerThread.start();
        this.c = new a(handlerThread.getLooper());
    }

    public static b a() {
        if (b == null) {
            synchronized (b.class) {
                try {
                    if (b == null) {
                        b = new b();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void b() {
        this.c.a(0);
    }

    public void a(boolean z) {
        a aVar;
        if (!z || (aVar = this.c) == null) {
            return;
        }
        aVar.a(0, 1000L);
    }
}
