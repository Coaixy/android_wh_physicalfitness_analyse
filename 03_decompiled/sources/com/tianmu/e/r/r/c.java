package com.tianmu.e.r.r;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c implements com.tianmu.e.r.d<ByteBuffer> {
    @Override // com.tianmu.e.r.d
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull File file, @NonNull com.tianmu.e.r.k kVar) {
        try {
            com.tianmu.e.w.a.a(byteBuffer, file);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
