package com.geetest.core;

import android.content.Context;
import android.webkit.URLUtil;
import com.geetest.core.GeeGuard;
import com.geetest.core.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public String f4289a;
    public String b = "https://riskct.geetest.com/g2/api/v1/client_report";

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final e f4290a = new e();
    }

    public void a(final Context context, String str, String str2, final GeeGuard.CallbackHandler callbackHandler) {
        if (str != null && !str.isEmpty()) {
            this.f4289a = str;
        }
        if (str2 != null && !str2.isEmpty() && URLUtil.isValidUrl(str2)) {
            this.b = str2;
        }
        if (this.b.equals("https://riskct.geetest.com/g2/api/v1/client_report")) {
            new Thread(new Runnable() { // from class: ln1
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.a(context, callbackHandler);
                }
            }).start();
        } else {
            new Thread(new Runnable() { // from class: hn1
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.a(context);
                }
            }).start();
        }
    }

    public void b(final Context context, final String str, final int i, final GeeGuard.CallbackHandler callbackHandler) {
        new Thread(new Runnable() { // from class: dn1
            @Override // java.lang.Runnable
            public final void run() {
                e.this.a(context, str, i, callbackHandler);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context) {
        b(context, null, 5000, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x032d, code lost:
    
        if (r3.equalsIgnoreCase("CDMA2000") == false) goto L164;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02c1  */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.geetest.core.b, com.geetest.core.d6] */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.content.Context r22, com.geetest.core.GeeGuard.CallbackHandler r23) {
        /*
            Method dump skipped, instructions count: 1262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geetest.core.e.a(android.content.Context, com.geetest.core.GeeGuard$CallbackHandler):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context, String str, int i, GeeGuard.CallbackHandler callbackHandler) {
        c.a(context, this.f4289a, str, i, this.b, callbackHandler);
    }
}
