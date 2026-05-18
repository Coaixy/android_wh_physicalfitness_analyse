package com.getui.gtc.h;

import com.getui.gtc.base.http.Request;
import com.getui.gtc.base.http.Response;
import com.getui.gtc.e.c;
import com.getui.gtc.entity.a;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b {
    public static void a(a.C0407a c0407a, String str) throws Exception {
        if (a(c0407a)) {
            throw new RuntimeException("The download request is unusual, too many times in a short time");
        }
        Response execute = d.f4758a.newCall(new Request.Builder().url(c0407a.h).method("GET").logFlags(1).build()).execute();
        if (execute.body() == null) {
            throw new RuntimeException("can not save file, body is null");
        }
        execute.body().file(new File(str));
    }

    private static boolean a(a.C0407a c0407a) {
        com.getui.gtc.e.c cVar;
        com.getui.gtc.e.c cVar2;
        com.getui.gtc.e.c cVar3;
        cVar = c.a.f4735a;
        int c = cVar.b.c(c0407a.f4739a);
        cVar2 = c.a.f4735a;
        long b = cVar2.b.b(c0407a.f4739a);
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (c >= 10) {
            c = -1;
            b = currentTimeMillis;
        } else {
            long j = currentTimeMillis - b;
            if (c < 0) {
                if (j > 3600000) {
                    b = currentTimeMillis;
                    c = 0;
                }
            } else if (j > 3600000) {
                b = currentTimeMillis;
                c = 0;
                z = false;
            } else {
                c++;
                z = false;
            }
        }
        cVar3 = c.a.f4735a;
        cVar3.b.a(c0407a.f4739a, b, c);
        return z;
    }
}
