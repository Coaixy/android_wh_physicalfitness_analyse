package com.opos.exoplayer.core.f.e;

import android.text.Html;
import android.text.TextUtils;
import com.opos.exoplayer.core.f.c;
import com.opos.exoplayer.core.i.k;
import com.opos.exoplayer.core.i.p;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends c {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f7770a = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))?\\s*");
    private final StringBuilder b;

    public a() {
        super("SubripDecoder");
        this.b = new StringBuilder();
    }

    private static long a(Matcher matcher, int i) {
        return ((Long.parseLong(matcher.group(i + 1)) * 3600000) + (Long.parseLong(matcher.group(i + 2)) * 60000) + (Long.parseLong(matcher.group(i + 3)) * 1000) + Long.parseLong(matcher.group(i + 4))) * 1000;
    }

    @Override // com.opos.exoplayer.core.f.c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b a(byte[] bArr, int i, boolean z) {
        StringBuilder sb;
        String str;
        ArrayList arrayList = new ArrayList();
        k kVar = new k();
        p pVar = new p(bArr, i);
        while (true) {
            String z2 = pVar.z();
            if (z2 == null) {
                break;
            }
            if (z2.length() != 0) {
                try {
                    Integer.parseInt(z2);
                    z2 = pVar.z();
                } catch (NumberFormatException unused) {
                    sb = new StringBuilder();
                    str = "Skipping invalid index: ";
                }
                if (z2 == null) {
                    com.opos.cmn.an.f.a.c("SubripDecoder", "Unexpected end");
                    break;
                }
                Matcher matcher = f7770a.matcher(z2);
                if (matcher.matches()) {
                    boolean z3 = true;
                    kVar.a(a(matcher, 1));
                    if (TextUtils.isEmpty(matcher.group(6))) {
                        z3 = false;
                    } else {
                        kVar.a(a(matcher, 6));
                    }
                    this.b.setLength(0);
                    while (true) {
                        String z4 = pVar.z();
                        if (TextUtils.isEmpty(z4)) {
                            break;
                        }
                        if (this.b.length() > 0) {
                            this.b.append("<br>");
                        }
                        this.b.append(z4.trim());
                    }
                    arrayList.add(new com.opos.exoplayer.core.f.b(Html.fromHtml(this.b.toString())));
                    if (z3) {
                        arrayList.add(null);
                    }
                } else {
                    sb = new StringBuilder();
                    str = "Skipping invalid timing: ";
                    sb.append(str);
                    sb.append(z2);
                    com.opos.cmn.an.f.a.c("SubripDecoder", sb.toString());
                }
            }
        }
        com.opos.exoplayer.core.f.b[] bVarArr = new com.opos.exoplayer.core.f.b[arrayList.size()];
        arrayList.toArray(bVarArr);
        return new b(bVarArr, kVar.b());
    }
}
