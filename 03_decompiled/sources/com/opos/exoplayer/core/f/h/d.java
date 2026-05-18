package com.opos.exoplayer.core.f.h;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.NonNull;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.opos.exoplayer.core.f.h.c;
import com.opos.exoplayer.core.i.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.Typography;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f7785a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
    private static final Pattern b = Pattern.compile("(\\S+?):(\\S+)");
    private final StringBuilder c = new StringBuilder();

    public static final class a {
        private static final String[] e = new String[0];

        /* renamed from: a, reason: collision with root package name */
        public final String f7786a;
        public final int b;
        public final String c;
        public final String[] d;

        private a(String str, int i, String str2, String[] strArr) {
            this.b = i;
            this.f7786a = str;
            this.c = str2;
            this.d = strArr;
        }

        public static a a() {
            return new a("", 0, "", new String[0]);
        }

        public static a a(String str, int i) {
            String str2;
            String trim = str.trim();
            if (trim.isEmpty()) {
                return null;
            }
            int indexOf = trim.indexOf(PPSLabelView.Code);
            if (indexOf == -1) {
                str2 = "";
            } else {
                String trim2 = trim.substring(indexOf).trim();
                trim = trim.substring(0, indexOf);
                str2 = trim2;
            }
            String[] split = trim.split("\\.");
            return new a(split[0], i, str2, split.length > 1 ? (String[]) Arrays.copyOfRange(split, 1, split.length) : e);
        }
    }

    public static final class b implements Comparable<b> {

        /* renamed from: a, reason: collision with root package name */
        public final int f7787a;
        public final com.opos.exoplayer.core.f.h.b b;

        public b(int i, com.opos.exoplayer.core.f.h.b bVar) {
            this.f7787a = i;
            this.b = bVar;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NonNull b bVar) {
            return this.f7787a - bVar.f7787a;
        }
    }

    private static int a(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                com.opos.cmn.an.f.a.c("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    private static Layout.Alignment b(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                com.opos.cmn.an.f.a.c("WebvttCueParser", "Invalid alignment value: " + str);
                return null;
        }
    }

    private static void c(String str, c.a aVar) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            aVar.c(a(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        } else {
            aVar.c(Integer.MIN_VALUE);
        }
        aVar.b(f.b(str));
    }

    private static String d(String str) {
        String trim = str.trim();
        if (trim.isEmpty()) {
            return null;
        }
        return trim.split("[ \\.]")[0];
    }

    private static int a(String str, int i) {
        int indexOf = str.indexOf(62, i);
        return indexOf == -1 ? str.length() : indexOf + 1;
    }

    private static void b(String str, c.a aVar) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            aVar.b(a(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        } else {
            aVar.b(Integer.MIN_VALUE);
        }
        if (str.endsWith("%")) {
            aVar.a(f.b(str)).a(0);
            return;
        }
        int parseInt = Integer.parseInt(str);
        if (parseInt < 0) {
            parseInt--;
        }
        aVar.a(parseInt).a(1);
    }

    private static boolean c(String str) {
        str.hashCode();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "lang":
                return true;
            default:
                return false;
        }
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, com.opos.exoplayer.core.f.h.b bVar, int i, int i2) {
        Object absoluteSizeSpan;
        if (bVar == null) {
            return;
        }
        if (bVar.b() != -1) {
            spannableStringBuilder.setSpan(new StyleSpan(bVar.b()), i, i2, 33);
        }
        if (bVar.c()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (bVar.d()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (bVar.g()) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(bVar.f()), i, i2, 33);
        }
        if (bVar.i()) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(bVar.h()), i, i2, 33);
        }
        if (bVar.e() != null) {
            spannableStringBuilder.setSpan(new TypefaceSpan(bVar.e()), i, i2, 33);
        }
        if (bVar.j() != null) {
            spannableStringBuilder.setSpan(new AlignmentSpan.Standard(bVar.j()), i, i2, 33);
        }
        int k = bVar.k();
        if (k == 1) {
            absoluteSizeSpan = new AbsoluteSizeSpan((int) bVar.l(), true);
        } else if (k == 2) {
            absoluteSizeSpan = new RelativeSizeSpan(bVar.l());
        } else if (k != 3) {
            return;
        } else {
            absoluteSizeSpan = new RelativeSizeSpan(bVar.l() / 100.0f);
        }
        spannableStringBuilder.setSpan(absoluteSizeSpan, i, i2, 33);
    }

    private static void a(String str, SpannableStringBuilder spannableStringBuilder) {
        char c;
        str.hashCode();
        switch (str) {
            case "gt":
                c = Typography.greater;
                break;
            case "lt":
                c = Typography.less;
                break;
            case "amp":
                c = Typography.amp;
                break;
            case "nbsp":
                c = ' ';
                break;
            default:
                com.opos.cmn.an.f.a.c("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                return;
        }
        spannableStringBuilder.append(c);
    }

    public static void a(String str, c.a aVar) {
        Matcher matcher = b.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            try {
                if ("line".equals(group)) {
                    b(group2, aVar);
                } else if ("align".equals(group)) {
                    aVar.a(b(group2));
                } else if ("position".equals(group)) {
                    c(group2, aVar);
                } else if (OapsKey.KEY_SIZE.equals(group)) {
                    aVar.c(f.b(group2));
                } else {
                    com.opos.cmn.an.f.a.c("WebvttCueParser", "Unknown cue setting " + group + ":" + group2);
                }
            } catch (NumberFormatException unused) {
                com.opos.cmn.an.f.a.c("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c A[LOOP:0: B:32:0x008a->B:33:0x008c, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(java.lang.String r9, com.opos.exoplayer.core.f.h.d.a r10, android.text.SpannableStringBuilder r11, java.util.List<com.opos.exoplayer.core.f.h.b> r12, java.util.List<com.opos.exoplayer.core.f.h.d.b> r13) {
        /*
            r0 = 2
            r1 = 0
            r2 = 1
            int r3 = r10.b
            int r4 = r11.length()
            java.lang.String r5 = r10.f7786a
            r5.hashCode()
            r6 = 33
            r7 = -1
            int r8 = r5.hashCode()
            switch(r8) {
                case 0: goto L5b;
                case 98: goto L50;
                case 99: goto L45;
                case 105: goto L3a;
                case 117: goto L2f;
                case 118: goto L24;
                case 3314158: goto L19;
                default: goto L18;
            }
        L18:
            goto L65
        L19:
            java.lang.String r8 = "lang"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L22
            goto L65
        L22:
            r7 = 6
            goto L65
        L24:
            java.lang.String r8 = "v"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L2d
            goto L65
        L2d:
            r7 = 5
            goto L65
        L2f:
            java.lang.String r8 = "u"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L38
            goto L65
        L38:
            r7 = 4
            goto L65
        L3a:
            java.lang.String r8 = "i"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L43
            goto L65
        L43:
            r7 = 3
            goto L65
        L45:
            java.lang.String r8 = "c"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L4e
            goto L65
        L4e:
            r7 = r0
            goto L65
        L50:
            java.lang.String r8 = "b"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L59
            goto L65
        L59:
            r7 = r2
            goto L65
        L5b:
            java.lang.String r8 = ""
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L64
            goto L65
        L64:
            r7 = r1
        L65:
            switch(r7) {
                case 0: goto L80;
                case 1: goto L78;
                case 2: goto L80;
                case 3: goto L6f;
                case 4: goto L69;
                case 5: goto L80;
                case 6: goto L80;
                default: goto L68;
            }
        L68:
            return
        L69:
            android.text.style.UnderlineSpan r0 = new android.text.style.UnderlineSpan
            r0.<init>()
            goto L7d
        L6f:
            android.text.style.StyleSpan r5 = new android.text.style.StyleSpan
            r5.<init>(r0)
            r11.setSpan(r5, r3, r4, r6)
            goto L80
        L78:
            android.text.style.StyleSpan r0 = new android.text.style.StyleSpan
            r0.<init>(r2)
        L7d:
            r11.setSpan(r0, r3, r4, r6)
        L80:
            r13.clear()
            a(r12, r9, r10, r13)
            int r9 = r13.size()
        L8a:
            if (r1 >= r9) goto L99
            java.lang.Object r10 = r13.get(r1)
            com.opos.exoplayer.core.f.h.d$b r10 = (com.opos.exoplayer.core.f.h.d.b) r10
            com.opos.exoplayer.core.f.h.b r10 = r10.b
            a(r11, r10, r3, r4)
            int r1 = r1 + r2
            goto L8a
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.f.h.d.a(java.lang.String, com.opos.exoplayer.core.f.h.d$a, android.text.SpannableStringBuilder, java.util.List, java.util.List):void");
    }

    public static void a(String str, String str2, c.a aVar, List<com.opos.exoplayer.core.f.h.b> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Stack stack = new Stack();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str2.length()) {
            char charAt = str2.charAt(i);
            if (charAt == '&') {
                i++;
                int indexOf = str2.indexOf(59, i);
                int indexOf2 = str2.indexOf(32, i);
                if (indexOf == -1) {
                    indexOf = indexOf2;
                } else if (indexOf2 != -1) {
                    indexOf = Math.min(indexOf, indexOf2);
                }
                if (indexOf != -1) {
                    a(str2.substring(i, indexOf), spannableStringBuilder);
                    if (indexOf == indexOf2) {
                        spannableStringBuilder.append(PPSLabelView.Code);
                    }
                    i = indexOf + 1;
                } else {
                    spannableStringBuilder.append(charAt);
                }
            } else if (charAt != '<') {
                spannableStringBuilder.append(charAt);
                i++;
            } else {
                int i2 = i + 1;
                if (i2 < str2.length()) {
                    boolean z = str2.charAt(i2) == '/';
                    i2 = a(str2, i2);
                    int i3 = i2 - 2;
                    boolean z2 = str2.charAt(i3) == '/';
                    int i4 = i + (z ? 2 : 1);
                    if (!z2) {
                        i3 = i2 - 1;
                    }
                    String substring = str2.substring(i4, i3);
                    String d = d(substring);
                    if (d != null && c(d)) {
                        if (z) {
                            while (!stack.isEmpty()) {
                                a aVar2 = (a) stack.pop();
                                a(str, aVar2, spannableStringBuilder, list, arrayList);
                                if (aVar2.f7786a.equals(d)) {
                                    break;
                                }
                            }
                        } else if (!z2) {
                            stack.push(a.a(substring, spannableStringBuilder.length()));
                        }
                    }
                }
                i = i2;
            }
        }
        while (!stack.isEmpty()) {
            a(str, (a) stack.pop(), spannableStringBuilder, list, arrayList);
        }
        a(str, a.a(), spannableStringBuilder, list, arrayList);
        aVar.a(spannableStringBuilder);
    }

    private static void a(List<com.opos.exoplayer.core.f.h.b> list, String str, a aVar, List<b> list2) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            com.opos.exoplayer.core.f.h.b bVar = list.get(i);
            int a2 = bVar.a(str, aVar.f7786a, aVar.d, aVar.c);
            if (a2 > 0) {
                list2.add(new b(a2, bVar));
            }
        }
        Collections.sort(list2);
    }

    public boolean a(p pVar, c.a aVar, List<com.opos.exoplayer.core.f.h.b> list) {
        String z = pVar.z();
        if (z == null) {
            return false;
        }
        Pattern pattern = f7785a;
        Matcher matcher = pattern.matcher(z);
        if (matcher.matches()) {
            return a(null, matcher, pVar, aVar, this.c, list);
        }
        String z2 = pVar.z();
        if (z2 == null) {
            return false;
        }
        Matcher matcher2 = pattern.matcher(z2);
        if (matcher2.matches()) {
            return a(z.trim(), matcher2, pVar, aVar, this.c, list);
        }
        return false;
    }

    private static boolean a(String str, Matcher matcher, p pVar, c.a aVar, StringBuilder sb, List<com.opos.exoplayer.core.f.h.b> list) {
        try {
            aVar.a(f.a(matcher.group(1))).b(f.a(matcher.group(2)));
            a(matcher.group(3), aVar);
            sb.setLength(0);
            while (true) {
                String z = pVar.z();
                if (TextUtils.isEmpty(z)) {
                    a(str, sb.toString(), aVar, list);
                    return true;
                }
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(z.trim());
            }
        } catch (NumberFormatException unused) {
            com.opos.cmn.an.f.a.c("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return false;
        }
    }
}
