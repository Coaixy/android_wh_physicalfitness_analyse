package com.tianmu.e.q;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface a {

    /* renamed from: com.tianmu.e.q.a$a, reason: collision with other inner class name */
    public interface InterfaceC1106a {
        @NonNull
        Bitmap a(int i, int i2, @NonNull Bitmap.Config config);

        void a(@NonNull Bitmap bitmap);

        void a(@NonNull byte[] bArr);

        void a(@NonNull int[] iArr);

        @NonNull
        byte[] a(int i);

        @NonNull
        int[] b(int i);
    }

    @NonNull
    ByteBuffer a();

    void a(@NonNull Bitmap.Config config);

    int b();

    int c();

    void clear();

    int d();

    int e();

    @Nullable
    Bitmap f();

    void g();

    void h();
}
