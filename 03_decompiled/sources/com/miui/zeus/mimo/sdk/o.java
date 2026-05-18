package com.miui.zeus.mimo.sdk;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public int f6816a;
    public int b;

    public o(int i, int i2) {
        this.b = i;
        this.f6816a = i2;
    }

    public String toString() {
        return ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, 17, 1, 11, 78, 88, 13, 10, 83, 84, 103, Ascii.DC4, 9, 84, Ascii.ETB, 1, 74, 69, 67, 95}, "f3ed96") + this.f6816a + ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, Ascii.DC2, 71, 80, Ascii.DC4, 72, 40, 11, 65, 68, 86, 10, 88, 87, 1, 19, 94}, "42e1d8") + true + ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 69, SignedBytes.MAX_POWER_OF_TWO, 5, 9, 78, 15, 9, 93, 81, 83, 53, 76, 4, Ascii.SYN, Ascii.DC4, Ascii.NAK, Ascii.ESC, 91}, "8ebaf9") + this.b + '}';
    }
}
