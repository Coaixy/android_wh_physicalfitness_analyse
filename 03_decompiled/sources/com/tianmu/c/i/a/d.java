package com.tianmu.c.i.a;

import android.text.TextUtils;
import com.tianmu.TianmuSDK;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private c f10649a;
    private com.tianmu.c.i.b.b b;
    private long c;

    public d(c cVar, com.tianmu.c.i.b.b bVar, long j) {
        this.f10649a = cVar;
        this.b = bVar;
        this.c = j;
    }

    private String b() {
        try {
            return com.tianmu.c.i.b.a.a(this.f10649a.d(), TianmuSDK.getInstance().getContext());
        } catch (Exception unused) {
            return null;
        }
    }

    private void c() {
        c cVar = this.f10649a;
        if (cVar == null || cVar.h() <= 0) {
            return;
        }
        com.tianmu.c.h.d.b bVar = new com.tianmu.c.h.d.b();
        bVar.h(this.f10649a.a());
        bVar.i(b());
        bVar.a(this.f10649a.h());
        com.tianmu.c.h.f.a.a().a(bVar);
    }

    public c a() {
        return this.f10649a;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar;
        c cVar2;
        try {
            String b = b();
            if (TextUtils.isEmpty(b)) {
                return;
            }
            File file = new File(b);
            if (file.exists() && file.length() == this.c) {
                cVar2 = this.f10649a;
                if (cVar2 == null) {
                    return;
                }
            } else {
                long j = 0;
                if (!file.exists() || this.f10649a.h() <= 0 || this.f10649a.c() != this.f10649a.h()) {
                    if (file.exists() && file.length() == this.f10649a.c() && this.f10649a.c() != 0) {
                        cVar = this.f10649a;
                        j = file.length();
                        cVar.a(j);
                        this.f10649a.k();
                        a(file, this.f10649a.e(), 0);
                        return;
                    }
                    file.delete();
                    cVar = this.f10649a;
                    cVar.a(j);
                    this.f10649a.k();
                    a(file, this.f10649a.e(), 0);
                    return;
                }
                cVar2 = this.f10649a;
                if (cVar2 == null) {
                    return;
                }
            }
            cVar2.m();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0192 A[Catch: IOException -> 0x018e, TryCatch #9 {IOException -> 0x018e, blocks: (B:54:0x018a, B:45:0x0192, B:47:0x0197), top: B:53:0x018a }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0197 A[Catch: IOException -> 0x018e, TRY_LEAVE, TryCatch #9 {IOException -> 0x018e, blocks: (B:54:0x018a, B:45:0x0192, B:47:0x0197), top: B:53:0x018a }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017a A[Catch: IOException -> 0x0094, TRY_ENTER, TryCatch #4 {IOException -> 0x0094, blocks: (B:20:0x008f, B:72:0x017a, B:74:0x017f, B:76:0x0184, B:31:0x014a, B:33:0x014f, B:34:0x0152), top: B:4:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017f A[Catch: IOException -> 0x0094, TryCatch #4 {IOException -> 0x0094, blocks: (B:20:0x008f, B:72:0x017a, B:74:0x017f, B:76:0x0184, B:31:0x014a, B:33:0x014f, B:34:0x0152), top: B:4:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0184 A[Catch: IOException -> 0x0094, TRY_LEAVE, TryCatch #4 {IOException -> 0x0094, blocks: (B:20:0x008f, B:72:0x017a, B:74:0x017f, B:76:0x0184, B:31:0x014a, B:33:0x014f, B:34:0x0152), top: B:4:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r14v0, types: [int] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v17, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.io.File r12, java.lang.String r13, int r14) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.c.i.a.d.a(java.io.File, java.lang.String, int):void");
    }

    public boolean a(int i) {
        return 301 == i || 302 == i || 303 == i;
    }
}
