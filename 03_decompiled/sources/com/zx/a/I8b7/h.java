package com.zx.a.I8b7;

import com.efs.sdk.base.Constants;
import com.google.common.net.HttpHeaders;
import com.zx.a.I8b7.b2;
import com.zx.a.I8b7.c2;
import com.zx.a.I8b7.u0;
import com.zx.a.I8b7.y1;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.zip.GZIPInputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class h implements u0 {
    @Override // com.zx.a.I8b7.u0
    public b2 a(u0.a aVar) throws IOException {
        boolean z;
        c2 c2Var;
        r1 r1Var = (r1) aVar;
        y1 y1Var = r1Var.c;
        y1.a aVar2 = new y1.a(y1Var);
        HttpURLConnection httpURLConnection = (HttpURLConnection) y1Var.f12735a.openConnection();
        a2 a2Var = y1Var.d;
        if (a2Var != null) {
            z1 z1Var = (z1) a2Var;
            e1 e1Var = z1Var.f12740a;
            if (e1Var != null) {
                aVar2.c.put("Content-Type", e1Var.f12630a);
            }
            long j = z1Var.b;
            if (j != -1) {
                aVar2.c.put("Content-Length", Long.toString(j));
                aVar2.c.remove(HttpHeaders.TRANSFER_ENCODING);
            } else {
                aVar2.c.put(HttpHeaders.TRANSFER_ENCODING, "chunked");
                aVar2.c.remove("Content-Length");
            }
        }
        if (y1Var.c.get("Host") == null) {
            aVar2.c.put("Host", y1Var.f12735a.getHost());
        }
        if (y1Var.c.get("Connection") == null) {
            aVar2.c.put("Connection", HttpHeaders.KEEP_ALIVE);
        }
        if (y1Var.c.get("Accept-Encoding") == null && y1Var.c.get("Range") == null) {
            aVar2.c.put("Accept-Encoding", Constants.CP_GZIP);
            z = true;
        } else {
            z = false;
        }
        b2 a2 = r1Var.a(new y1(aVar2), httpURLConnection);
        b2.a aVar3 = new b2.a(a2);
        aVar3.f12614a = y1Var;
        if (z && Constants.CP_GZIP.equalsIgnoreCase(a2.a("Content-Encoding")) && (c2Var = a2.e) != null) {
            aVar3.e = c2.a(((c2.a) c2Var).f12619a, -1L, new GZIPInputStream(((c2.a) a2.e).c));
            aVar3.d.remove("Content-Encoding");
            aVar3.d.remove("Content-Length");
        }
        return aVar3.a();
    }
}
