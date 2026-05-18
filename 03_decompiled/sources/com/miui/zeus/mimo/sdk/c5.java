package com.miui.zeus.mimo.sdk;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.server.cache.MsaDiskLruCacheProxyService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c5 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6656a;
    public final /* synthetic */ b5 b;

    public c5(b5 b5Var, String str) {
        this.b = b5Var;
        this.f6656a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            MsaDiskLruCacheProxyService msaDiskLruCacheProxyService = new MsaDiskLruCacheProxyService(p8.f6839a);
            y4 y4Var = this.b.d;
            String str = this.f6656a;
            ((a5) y4Var).getClass();
            int a2 = msaDiskLruCacheProxyService.a(q8.a(str) + ijiami_1011.s.s.s.d(new byte[]{Ascii.ESC, 6}, "5667a2"));
            if (a2 == 0) {
                m.d(ijiami_1011.s.s.s.d(new byte[]{112, 10, 67, 13, 91, 14, 0, 1, 87, 66}, "4e4c7a"), ijiami_1011.s.s.s.d(new byte[]{122, 92, 69, 74, Ascii.SYN, 0, 0, 6, 90, 85, Ascii.ETB, Ascii.DC4, 92, SignedBytes.MAX_POWER_OF_TWO, 90, 70, 68, 0, 4, 69, 70, 95, Ascii.ETB, 11, 74, 82, Ascii.NAK, SignedBytes.MAX_POWER_OF_TWO, 67, 0, 2, 0, 65, 67}, "93536c"));
            } else {
                m.d(ijiami_1011.s.s.s.d(new byte[]{33, 86, 71, 93, 95, 94, 0, 1, 87, 66}, "e90331"), ijiami_1011.s.s.s.d(new byte[]{33, 10, 68, 73, Ascii.DC2, 91, 0, 6, 90, 85, Ascii.ETB, Ascii.DC4, 7, Ascii.SYN, 91, 69, SignedBytes.MAX_POWER_OF_TWO, 91, 4, 69, 70, 95, Ascii.ETB, 11, 17, 4, Ascii.DC4, 86, 83, 81, 13, 73, Ascii.DC2}, "be4028") + a2);
            }
        } catch (Throwable th) {
            m.d(ijiami_1011.s.s.s.d(new byte[]{117, 95, 71, 92, 10, 94, 0, 1, 87, 66}, "1002f1"), ijiami_1011.s.s.s.d(new byte[]{32, 94, 70, 26, 16, 90, 0, 6, 90, 85, Ascii.ETB, Ascii.DC4, 6, 66, 89, Ascii.SYN, 66, 90, 4, 69, 70, 95, Ascii.ETB, 11, 16, 80, Ascii.SYN, 5, 81, 80, 13, 73, Ascii.DC2}, "c16c09") + th.getMessage());
        }
    }
}
