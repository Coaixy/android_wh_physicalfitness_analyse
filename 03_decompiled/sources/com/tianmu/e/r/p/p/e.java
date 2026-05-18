package com.tianmu.e.r.p.p;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.tianmu.e.r.f;
import com.tianmu.e.r.g;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class e {
    private static final a f = new a();

    /* renamed from: a, reason: collision with root package name */
    private final a f10897a;
    private final d b;
    private final com.tianmu.e.r.q.a0.b c;
    private final ContentResolver d;
    private final List<f> e;

    public e(List<f> list, a aVar, d dVar, com.tianmu.e.r.q.a0.b bVar, ContentResolver contentResolver) {
        this.f10897a = aVar;
        this.b = dVar;
        this.c = bVar;
        this.d = contentResolver;
        this.e = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String c(@androidx.annotation.NonNull android.net.Uri r5) {
        /*
            r4 = this;
            r0 = 0
            com.tianmu.e.r.p.p.d r1 = r4.b     // Catch: java.lang.Throwable -> L23 java.lang.SecurityException -> L25
            android.database.Cursor r1 = r1.a(r5)     // Catch: java.lang.Throwable -> L23 java.lang.SecurityException -> L25
            if (r1 == 0) goto L1d
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L1a java.lang.SecurityException -> L26
            if (r2 != 0) goto L10
            goto L1d
        L10:
            r2 = 0
            java.lang.String r2 = r1.getString(r2)     // Catch: java.lang.Throwable -> L1a java.lang.SecurityException -> L26
            r1.close()     // Catch: java.lang.Throwable -> L1a java.lang.SecurityException -> L26
            r0 = r2
            goto L41
        L1a:
            r5 = move-exception
            r0 = r1
            goto L42
        L1d:
            if (r1 == 0) goto L41
            r1.close()     // Catch: java.lang.Throwable -> L1a java.lang.SecurityException -> L26
            goto L41
        L23:
            r5 = move-exception
            goto L42
        L25:
            r1 = r0
        L26:
            java.lang.String r2 = "ThumbStreamOpener"
            r3 = 3
            boolean r2 = android.util.Log.isLoggable(r2, r3)     // Catch: java.lang.Throwable -> L1a
            if (r2 == 0) goto L3c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1a
            r2.<init>()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = "Failed to query for thumbnail for Uri: "
            r2.append(r3)     // Catch: java.lang.Throwable -> L1a
            r2.append(r5)     // Catch: java.lang.Throwable -> L1a
        L3c:
            if (r1 == 0) goto L41
            r1.close()     // Catch: java.lang.Throwable -> L1a
        L41:
            return r0
        L42:
            if (r0 == 0) goto L47
            r0.close()
        L47:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.e.r.p.p.e.c(android.net.Uri):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    public int a(Uri uri) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = this.d.openInputStream(uri);
                th = g.a(this.e, inputStream, this.c);
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable th) {
                th = th;
                if (inputStream != null) {
                    try {
                        try {
                            inputStream.close();
                        } catch (IOException | NullPointerException unused) {
                            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("Failed to open uri: ");
                                sb.append(uri);
                            }
                            th = -1;
                            th = -1;
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        }
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (IOException unused3) {
        }
        return th;
    }

    public InputStream b(Uri uri) {
        String c = c(uri);
        if (!TextUtils.isEmpty(c)) {
            File a2 = this.f10897a.a(c);
            if (a(a2)) {
                Uri fromFile = Uri.fromFile(a2);
                try {
                    return this.d.openInputStream(fromFile);
                } catch (NullPointerException e) {
                    throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + fromFile).initCause(e));
                }
            }
        }
        return null;
    }

    public e(List<f> list, d dVar, com.tianmu.e.r.q.a0.b bVar, ContentResolver contentResolver) {
        this(list, f, dVar, bVar, contentResolver);
    }

    private boolean a(File file) {
        return this.f10897a.a(file) && 0 < this.f10897a.b(file);
    }
}
