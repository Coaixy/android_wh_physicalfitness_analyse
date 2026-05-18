package com.opos.exoplayer.core.a;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface d {

    /* renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f7569a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class a extends com.opos.exoplayer.core.i.b {
        public a(int i, int i2, int i3) {
            super("Unhandled format: " + i + " Hz, " + i2 + " channels in encoding " + i3);
        }

        @Override // com.opos.exoplayer.core.i.b
        public String a() {
            return "UnhandledFormatException";
        }
    }

    void a(ByteBuffer byteBuffer);

    boolean a();

    boolean a(int i, int i2, int i3);

    int b();

    int c();

    int d();

    void e();

    ByteBuffer f();

    boolean g();

    void h();

    void i();
}
