package com.tianmu.f.d;

import android.text.TextUtils;
import com.tianmu.http.constant.HttpConstant;
import java.io.Closeable;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    protected boolean f11130a;
    protected int c;
    protected int d;
    protected String e;
    protected com.tianmu.f.b.a f;
    private int b = 0;
    protected Map<String, List<String>> g = null;

    public b(com.tianmu.f.b.a aVar) {
        this.f = aVar;
        if (aVar != null) {
            try {
                if (aVar.a() != null) {
                    String str = aVar.a().get(HttpConstant.CIBA_RESPONSE_HEADER);
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    this.f11130a = "1".equals(str);
                    aVar.a().remove(HttpConstant.CIBA_RESPONSE_HEADER);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0215 A[Catch: all -> 0x0226, TryCatch #1 {all -> 0x0226, blocks: (B:43:0x0211, B:45:0x0215, B:47:0x0219, B:50:0x021e, B:56:0x0228), top: B:42:0x0211 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014a A[Catch: all -> 0x0150, Exception -> 0x0152, TRY_LEAVE, TryCatch #13 {Exception -> 0x0152, all -> 0x0150, blocks: (B:69:0x0144, B:71:0x014a), top: B:68:0x0144 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a() {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.f.d.b.a():java.lang.String");
    }

    private void a(int i, String str) {
        this.c = i;
        this.e = str;
    }

    private void a(Closeable... closeableArr) {
        if (closeableArr == null || closeableArr.length <= 0) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
