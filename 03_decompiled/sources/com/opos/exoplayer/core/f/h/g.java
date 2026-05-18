package com.opos.exoplayer.core.f.h;

import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.opos.exoplayer.core.i.p;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class g {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f7790a = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    private final p b = new p();
    private final StringBuilder c = new StringBuilder();

    private static char a(p pVar, int i) {
        return (char) pVar.f7840a[i];
    }

    private static String b(p pVar, StringBuilder sb) {
        a(pVar);
        if (pVar.b() < 5 || !"::cue".equals(pVar.e(5))) {
            return null;
        }
        int d = pVar.d();
        String a2 = a(pVar, sb);
        if (a2 == null) {
            return null;
        }
        if ("{".equals(a2)) {
            pVar.c(d);
            return "";
        }
        String d2 = "(".equals(a2) ? d(pVar) : null;
        String a3 = a(pVar, sb);
        if (!")".equals(a3) || a3 == null) {
            return null;
        }
        return d2;
    }

    private static String d(p pVar) {
        int d = pVar.d();
        int c = pVar.c();
        boolean z = false;
        while (d < c && !z) {
            int i = d + 1;
            z = ((char) pVar.f7840a[d]) == ')';
            d = i;
        }
        return pVar.e((d - 1) - pVar.d()).trim();
    }

    private static boolean e(p pVar) {
        char a2 = a(pVar, pVar.d());
        if (a2 != '\t' && a2 != '\n' && a2 != '\f' && a2 != '\r' && a2 != ' ') {
            return false;
        }
        pVar.d(1);
        return true;
    }

    private static boolean f(p pVar) {
        int d = pVar.d();
        int c = pVar.c();
        byte[] bArr = pVar.f7840a;
        if (d + 2 > c) {
            return false;
        }
        int i = d + 1;
        if (bArr[d] != 47) {
            return false;
        }
        int i2 = d + 2;
        if (bArr[i] != 42) {
            return false;
        }
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= c) {
                pVar.d(c - pVar.d());
                return true;
            }
            if (((char) bArr[i2]) == '*' && ((char) bArr[i3]) == '/') {
                i2 += 2;
                c = i2;
            } else {
                i2 = i3;
            }
        }
    }

    public b c(p pVar) {
        this.c.setLength(0);
        int d = pVar.d();
        b(pVar);
        this.b.a(pVar.f7840a, pVar.d());
        this.b.c(d);
        String b = b(this.b, this.c);
        if (b == null || !"{".equals(a(this.b, this.c))) {
            return null;
        }
        b bVar = new b();
        a(bVar, b);
        String str = null;
        boolean z = false;
        while (!z) {
            int d2 = this.b.d();
            str = a(this.b, this.c);
            boolean z2 = str == null || com.alipay.sdk.util.f.d.equals(str);
            if (!z2) {
                this.b.c(d2);
                a(this.b, bVar, this.c);
            }
            z = z2;
        }
        if (com.alipay.sdk.util.f.d.equals(str)) {
            return bVar;
        }
        return null;
    }

    public static String a(p pVar, StringBuilder sb) {
        a(pVar);
        if (pVar.b() == 0) {
            return null;
        }
        String d = d(pVar, sb);
        if (!"".equals(d)) {
            return d;
        }
        return "" + ((char) pVar.g());
    }

    public static void b(p pVar) {
        while (!TextUtils.isEmpty(pVar.z())) {
        }
    }

    private static String c(p pVar, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int d = pVar.d();
            String a2 = a(pVar, sb);
            if (a2 == null) {
                return null;
            }
            if (com.alipay.sdk.util.f.d.equals(a2) || ";".equals(a2)) {
                pVar.c(d);
                z = true;
            } else {
                sb2.append(a2);
            }
        }
        return sb2.toString();
    }

    private static String d(p pVar, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int d = pVar.d();
        int c = pVar.c();
        while (d < c && !z) {
            char c2 = (char) pVar.f7840a[d];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                d++;
                sb.append(c2);
            }
        }
        pVar.d(d - pVar.d());
        return sb.toString();
    }

    private void a(b bVar, String str) {
        if ("".equals(str)) {
            return;
        }
        int indexOf = str.indexOf(91);
        if (indexOf != -1) {
            Matcher matcher = f7790a.matcher(str.substring(indexOf));
            if (matcher.matches()) {
                bVar.c(matcher.group(1));
            }
            str = str.substring(0, indexOf);
        }
        String[] split = str.split("\\.");
        String str2 = split[0];
        int indexOf2 = str2.indexOf(35);
        if (indexOf2 != -1) {
            bVar.b(str2.substring(0, indexOf2));
            bVar.a(str2.substring(indexOf2 + 1));
        } else {
            bVar.b(str2);
        }
        if (split.length > 1) {
            bVar.a((String[]) Arrays.copyOfRange(split, 1, split.length));
        }
    }

    public static void a(p pVar) {
        while (true) {
            for (boolean z = true; pVar.b() > 0 && z; z = false) {
                if (!e(pVar) && !f(pVar)) {
                }
            }
            return;
        }
    }

    private static void a(p pVar, b bVar, StringBuilder sb) {
        a(pVar);
        String d = d(pVar, sb);
        if (!"".equals(d) && ":".equals(a(pVar, sb))) {
            a(pVar);
            String c = c(pVar, sb);
            if (c == null || "".equals(c)) {
                return;
            }
            int d2 = pVar.d();
            String a2 = a(pVar, sb);
            if (!";".equals(a2)) {
                if (!com.alipay.sdk.util.f.d.equals(a2)) {
                    return;
                } else {
                    pVar.c(d2);
                }
            }
            if ("color".equals(d)) {
                bVar.a(com.opos.exoplayer.core.i.g.b(c));
                return;
            }
            if ("background-color".equals(d)) {
                bVar.b(com.opos.exoplayer.core.i.g.b(c));
                return;
            }
            if ("text-decoration".equals(d)) {
                if (TtmlNode.UNDERLINE.equals(c)) {
                    bVar.a(true);
                }
            } else {
                if ("font-family".equals(d)) {
                    bVar.d(c);
                    return;
                }
                if ("font-weight".equals(d)) {
                    if (TtmlNode.BOLD.equals(c)) {
                        bVar.b(true);
                    }
                } else if ("font-style".equals(d) && TtmlNode.ITALIC.equals(c)) {
                    bVar.c(true);
                }
            }
        }
    }
}
