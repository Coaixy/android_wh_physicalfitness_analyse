package com.miui.zeus.mimo.sdk;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.common.XiaomiVideoPlayerCache;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ File f6679a;
    public final /* synthetic */ XiaomiVideoPlayerCache b;

    public d4(XiaomiVideoPlayerCache xiaomiVideoPlayerCache, File file) {
        this.b = xiaomiVideoPlayerCache;
        this.f6679a = file;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b.b(this.f6679a)) {
            m.d(ijiami_1011.s.s.s.d(new byte[]{107, 88, 81, 88, 12, 13, 55, 12, 86, 85, 88, 54, 95, 80, 73, 82, 19, 39, 0, 6, 90, 85}, "3107ad"), ijiami_1011.s.s.s.d(new byte[]{97, 1, 83, 82, Ascii.FS, Ascii.EM, 0, 9, 94, 16, 68, 9, 19, 2, 91, 90, 0, Ascii.EM, Ascii.DC2, 16, 81, 83, 82, Ascii.NAK, SignedBytes.MAX_POWER_OF_TWO}, "3d26e9"));
        } else {
            m.a(ijiami_1011.s.s.s.d(new byte[]{104, 11, 80, 86, 91, 12, 55, 12, 86, 85, 88, 54, 92, 3, 72, 92, 68, 38, 0, 6, 90, 85}, "0b196e"), ijiami_1011.s.s.s.d(new byte[]{102, 80, 4, 87, Ascii.GS, Ascii.DC2, Ascii.DC2, 10, Ascii.DC2, 86, 94, 10, 81, Ascii.NAK, 3, 82, 13, 94}, "45e3d2"));
        }
    }
}
