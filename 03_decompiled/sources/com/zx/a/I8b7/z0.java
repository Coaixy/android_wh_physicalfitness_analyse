package com.zx.a.I8b7;

import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zx.a.I8b7.b2;
import com.zx.a.I8b7.c2;
import com.zx.a.I8b7.u0;
import com.zx.a.I8b7.y1;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class z0 implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public y0 f12739a;

    public z0(y0 y0Var, int i) {
        this.f12739a = y0Var;
    }

    @Override // com.zx.a.I8b7.u0
    public b2 a(u0.a aVar) throws IOException {
        r1 r1Var = (r1) aVar;
        y1 y1Var = r1Var.c;
        y1.a aVar2 = new y1.a(y1Var);
        StringBuilder sb = new StringBuilder();
        sb.append(y1Var.b + PPSLabelView.Code + y1Var.f12735a.toString() + PPSLabelView.Code + y1Var.e + "\n");
        a2 a2Var = y1Var.d;
        if (a2Var != null && ((z1) a2Var).f12740a.a() != null) {
            if (((z1) y1Var.d).b > 2147483647L) {
                StringBuilder a2 = q3.a("request body content length: ");
                a2.append(((z1) y1Var.d).b);
                a2.append("\n");
                sb.append(a2.toString());
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                z1 z1Var = (z1) y1Var.d;
                byteArrayOutputStream.write(z1Var.c, z1Var.d, z1Var.b);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                sb.append(new String(byteArray, StandardCharsets.UTF_8) + "\n");
                aVar2.d = a2.a(((z1) y1Var.d).f12740a, byteArray);
            }
        }
        this.f12739a.a(sb.toString());
        b2 a3 = r1Var.a(new y1(aVar2), r1Var.d);
        b2.a aVar3 = new b2.a(a3);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a3.b + PPSLabelView.Code + a3.c + PPSLabelView.Code + y1Var.f12735a.toString() + PPSLabelView.Code + y1Var.e + "\n");
        c2 c2Var = a3.e;
        if (c2Var != null && ((c2.a) c2Var).f12619a.a() != null) {
            c2 c2Var2 = a3.e;
            if (((c2.a) c2Var2).b > 2147483647L) {
                StringBuilder a4 = q3.a("response body content length: ");
                a4.append(((c2.a) a3.e).b);
                a4.append("\n");
                sb2.append(a4.toString());
            } else {
                byte[] a5 = c2Var2.a();
                sb2.append("response body size: ");
                sb2.append(a5.length);
                sb2.append(", ");
                sb2.append(new String(a5, StandardCharsets.UTF_8) + "\n");
                aVar3.e = c2.a(((c2.a) a3.e).f12619a, (long) a5.length, new ByteArrayInputStream(a5));
            }
        }
        this.f12739a.a(sb2.toString());
        return aVar3.a();
    }
}
