package com.opos.exoplayer.core.a;

import androidx.annotation.Nullable;
import com.opos.exoplayer.core.p;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface f {

    public static final class a extends com.opos.exoplayer.core.i.b {
        public a(String str) {
            super(str);
        }

        @Override // com.opos.exoplayer.core.i.b
        public String a() {
            return "ConfigurationException";
        }

        public a(Throwable th) {
            super(th);
        }
    }

    public static final class b extends com.opos.exoplayer.core.i.b {

        /* renamed from: a, reason: collision with root package name */
        public final int f7577a;

        public b(int i, int i2, int i3, int i4) {
            super("AudioTrack init failed: " + i + ", Config(" + i2 + ", " + i3 + ", " + i4 + ")");
            this.f7577a = i;
        }

        @Override // com.opos.exoplayer.core.i.b
        public String a() {
            return "InitializationException";
        }
    }

    public interface c {
        void a();

        void a(int i);

        void a(int i, long j, long j2);
    }

    public static final class d extends com.opos.exoplayer.core.i.b {

        /* renamed from: a, reason: collision with root package name */
        public final int f7578a;

        public d(int i) {
            super("AudioTrack write failed: " + i);
            this.f7578a = i;
        }

        @Override // com.opos.exoplayer.core.i.b
        public String a() {
            return "WriteException";
        }
    }

    long a(boolean z);

    p a(p pVar);

    void a();

    void a(float f);

    void a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, int i6);

    void a(com.opos.exoplayer.core.a.b bVar);

    void a(c cVar);

    boolean a(int i);

    boolean a(ByteBuffer byteBuffer, long j);

    void b();

    void b(int i);

    void c();

    boolean d();

    boolean e();

    p f();

    void g();

    void h();

    void i();

    void j();
}
