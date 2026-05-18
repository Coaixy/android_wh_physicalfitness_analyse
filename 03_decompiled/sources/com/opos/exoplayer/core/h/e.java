package com.opos.exoplayer.core.h;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e implements g {

    /* renamed from: a, reason: collision with root package name */
    private final ContentResolver f7810a;
    private final t<? super e> b;
    private Uri c;
    private AssetFileDescriptor d;
    private FileInputStream e;
    private long f;
    private boolean g;

    public static class a extends com.opos.exoplayer.core.i.c {
        public a(IOException iOException) {
            super(iOException);
        }

        @Override // com.opos.exoplayer.core.i.c
        public String a() {
            return "ContentDataSourceException";
        }
    }

    public e(Context context, t<? super e> tVar) {
        this.f7810a = context.getContentResolver();
        this.b = tVar;
    }

    @Override // com.opos.exoplayer.core.h.g
    public int a(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new a(e);
            }
        }
        int read = this.e.read(bArr, i, i2);
        if (read == -1) {
            if (this.f == -1) {
                return -1;
            }
            throw new a(new EOFException());
        }
        long j2 = this.f;
        if (j2 != -1) {
            this.f = j2 - read;
        }
        t<? super e> tVar = this.b;
        if (tVar != null) {
            tVar.a((t<? super e>) this, read);
        }
        return read;
    }

    @Override // com.opos.exoplayer.core.h.g
    public void b() {
        this.c = null;
        try {
            try {
                FileInputStream fileInputStream = this.e;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.e = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.d;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e) {
                        throw new a(e);
                    }
                } finally {
                    this.d = null;
                    if (this.g) {
                        this.g = false;
                        t<? super e> tVar = this.b;
                        if (tVar != null) {
                            tVar.a(this);
                        }
                    }
                }
            } catch (IOException e2) {
                throw new a(e2);
            }
        } catch (Throwable th) {
            this.e = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.d;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.d = null;
                    if (this.g) {
                        this.g = false;
                        t<? super e> tVar2 = this.b;
                        if (tVar2 != null) {
                            tVar2.a(this);
                        }
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new a(e3);
                }
            } finally {
                this.d = null;
                if (this.g) {
                    this.g = false;
                    t<? super e> tVar3 = this.b;
                    if (tVar3 != null) {
                        tVar3.a(this);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006d  */
    @Override // com.opos.exoplayer.core.h.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long a(com.opos.exoplayer.core.h.i r9) {
        /*
            r8 = this;
            android.net.Uri r0 = r9.f7813a     // Catch: java.io.IOException -> L3e
            r8.c = r0     // Catch: java.io.IOException -> L3e
            android.content.ContentResolver r1 = r8.f7810a     // Catch: java.io.IOException -> L3e
            java.lang.String r2 = "r"
            android.content.res.AssetFileDescriptor r0 = r1.openAssetFileDescriptor(r0, r2)     // Catch: java.io.IOException -> L3e
            r8.d = r0     // Catch: java.io.IOException -> L3e
            if (r0 == 0) goto L79
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.io.IOException -> L3e
            android.content.res.AssetFileDescriptor r1 = r8.d     // Catch: java.io.IOException -> L3e
            java.io.FileDescriptor r1 = r1.getFileDescriptor()     // Catch: java.io.IOException -> L3e
            r0.<init>(r1)     // Catch: java.io.IOException -> L3e
            r8.e = r0     // Catch: java.io.IOException -> L3e
            android.content.res.AssetFileDescriptor r0 = r8.d     // Catch: java.io.IOException -> L3e
            long r0 = r0.getStartOffset()     // Catch: java.io.IOException -> L3e
            java.io.FileInputStream r2 = r8.e     // Catch: java.io.IOException -> L3e
            long r3 = r9.d     // Catch: java.io.IOException -> L3e
            long r3 = r3 + r0
            long r2 = r2.skip(r3)     // Catch: java.io.IOException -> L3e
            long r2 = r2 - r0
            long r0 = r9.d     // Catch: java.io.IOException -> L3e
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L73
            long r0 = r9.e     // Catch: java.io.IOException -> L3e
            r4 = -1
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 == 0) goto L40
        L3b:
            r8.f = r0     // Catch: java.io.IOException -> L3e
            goto L66
        L3e:
            r9 = move-exception
            goto L92
        L40:
            android.content.res.AssetFileDescriptor r0 = r8.d     // Catch: java.io.IOException -> L3e
            long r0 = r0.getLength()     // Catch: java.io.IOException -> L3e
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 != 0) goto L64
            java.io.FileInputStream r0 = r8.e     // Catch: java.io.IOException -> L3e
            java.nio.channels.FileChannel r0 = r0.getChannel()     // Catch: java.io.IOException -> L3e
            long r1 = r0.size()     // Catch: java.io.IOException -> L3e
            r6 = 0
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 != 0) goto L5b
            goto L61
        L5b:
            long r3 = r0.position()     // Catch: java.io.IOException -> L3e
            long r4 = r1 - r3
        L61:
            r8.f = r4     // Catch: java.io.IOException -> L3e
            goto L66
        L64:
            long r0 = r0 - r2
            goto L3b
        L66:
            r0 = 1
            r8.g = r0
            com.opos.exoplayer.core.h.t<? super com.opos.exoplayer.core.h.e> r0 = r8.b
            if (r0 == 0) goto L70
            r0.a(r8, r9)
        L70:
            long r0 = r8.f
            return r0
        L73:
            java.io.EOFException r9 = new java.io.EOFException     // Catch: java.io.IOException -> L3e
            r9.<init>()     // Catch: java.io.IOException -> L3e
            throw r9     // Catch: java.io.IOException -> L3e
        L79:
            java.io.FileNotFoundException r9 = new java.io.FileNotFoundException     // Catch: java.io.IOException -> L3e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L3e
            r0.<init>()     // Catch: java.io.IOException -> L3e
            java.lang.String r1 = "Could not open file descriptor for: "
            r0.append(r1)     // Catch: java.io.IOException -> L3e
            android.net.Uri r1 = r8.c     // Catch: java.io.IOException -> L3e
            r0.append(r1)     // Catch: java.io.IOException -> L3e
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L3e
            r9.<init>(r0)     // Catch: java.io.IOException -> L3e
            throw r9     // Catch: java.io.IOException -> L3e
        L92:
            com.opos.exoplayer.core.h.e$a r0 = new com.opos.exoplayer.core.h.e$a
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.h.e.a(com.opos.exoplayer.core.h.i):long");
    }

    @Override // com.opos.exoplayer.core.h.g
    public Uri a() {
        return this.c;
    }
}
