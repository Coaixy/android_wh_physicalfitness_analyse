package com.tianmu.e.r.r;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class v implements com.tianmu.e.r.d<InputStream> {

    /* renamed from: a, reason: collision with root package name */
    private final com.tianmu.e.r.q.a0.b f11014a;

    public v(com.tianmu.e.r.q.a0.b bVar) {
        this.f11014a = bVar;
    }

    @Override // com.tianmu.e.r.d
    public boolean a(@NonNull InputStream inputStream, @NonNull File file, @NonNull com.tianmu.e.r.k kVar) {
        byte[] bArr = (byte[]) this.f11014a.a(65536, byte[].class);
        FileOutputStream fileOutputStream = null;
        boolean z = false;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        try {
                            int read = inputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream2.write(bArr, 0, read);
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            this.f11014a.a((com.tianmu.e.r.q.a0.b) bArr);
                            throw th;
                        }
                    } catch (IOException unused2) {
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        this.f11014a.a((com.tianmu.e.r.q.a0.b) bArr);
                        return z;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused4) {
                }
                z = true;
                this.f11014a.a((com.tianmu.e.r.q.a0.b) bArr);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused5) {
        }
        return z;
    }
}
