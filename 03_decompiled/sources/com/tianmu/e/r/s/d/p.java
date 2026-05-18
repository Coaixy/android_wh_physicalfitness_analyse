package com.tianmu.e.r.s.d;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.tianmu.e.r.f;
import java.io.InputStream;
import java.nio.ByteBuffer;

@RequiresApi(27)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class p implements com.tianmu.e.r.f {
    @Override // com.tianmu.e.r.f
    public int a(@NonNull InputStream inputStream, @NonNull com.tianmu.e.r.q.a0.b bVar) {
        return 1;
    }

    @Override // com.tianmu.e.r.f
    public int a(@NonNull ByteBuffer byteBuffer, @NonNull com.tianmu.e.r.q.a0.b bVar) {
        return a(com.tianmu.e.w.a.d(byteBuffer), bVar);
    }

    @Override // com.tianmu.e.r.f
    @NonNull
    public f.b a(@NonNull InputStream inputStream) {
        return f.b.UNKNOWN;
    }

    @Override // com.tianmu.e.r.f
    @NonNull
    public f.b a(@NonNull ByteBuffer byteBuffer) {
        return f.b.UNKNOWN;
    }
}
