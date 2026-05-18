package com.tianmu.e.r.s.e;

import androidx.annotation.NonNull;
import com.tianmu.e.r.p.e;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a implements e<ByteBuffer> {

    /* renamed from: a, reason: collision with root package name */
    private final ByteBuffer f11059a;

    /* renamed from: com.tianmu.e.r.s.e.a$a, reason: collision with other inner class name */
    public static class C1124a implements e.a<ByteBuffer> {
        @Override // com.tianmu.e.r.p.e.a
        @NonNull
        public e<ByteBuffer> a(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }

        @Override // com.tianmu.e.r.p.e.a
        @NonNull
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f11059a = byteBuffer;
    }

    @Override // com.tianmu.e.r.p.e
    public void b() {
    }

    @Override // com.tianmu.e.r.p.e
    @NonNull
    public ByteBuffer a() {
        this.f11059a.position(0);
        return this.f11059a;
    }
}
