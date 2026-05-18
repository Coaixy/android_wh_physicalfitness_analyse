package com.opos.exoplayer.core.f.f;

import android.text.Layout;
import com.alibaba.idst.nui.FileUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.opos.exoplayer.core.i.g;
import com.opos.exoplayer.core.i.y;
import com.opos.exoplayer.core.i.z;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.opos.exoplayer.core.f.c {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f7772a = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern b = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern c = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    private static final Pattern d = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    private static final C0899a e = new C0899a(30.0f, 1, 1);
    private final XmlPullParserFactory f;

    /* renamed from: com.opos.exoplayer.core.f.f.a$a, reason: collision with other inner class name */
    public static final class C0899a {

        /* renamed from: a, reason: collision with root package name */
        final float f7773a;
        final int b;
        final int c;

        public C0899a(float f, int i, int i2) {
            this.f7773a = f;
            this.b = i;
            this.c = i2;
        }
    }

    public a() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.f = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009d, code lost:
    
        if (r13.equals("ms") == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static long a(java.lang.String r13, com.opos.exoplayer.core.f.f.a.C0899a r14) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.f.f.a.a(java.lang.String, com.opos.exoplayer.core.f.f.a$a):long");
    }

    private d b(XmlPullParser xmlPullParser) {
        String str;
        StringBuilder sb;
        String str2;
        float f;
        String c2 = z.c(xmlPullParser, "id");
        if (c2 == null) {
            return null;
        }
        String c3 = z.c(xmlPullParser, "origin");
        if (c3 != null) {
            Pattern pattern = d;
            Matcher matcher = pattern.matcher(c3);
            if (matcher.matches()) {
                int i = 1;
                try {
                    float parseFloat = Float.parseFloat(matcher.group(1)) / 100.0f;
                    float parseFloat2 = Float.parseFloat(matcher.group(2)) / 100.0f;
                    String c4 = z.c(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
                    if (c4 != null) {
                        Matcher matcher2 = pattern.matcher(c4);
                        if (matcher2.matches()) {
                            try {
                                float parseFloat3 = Float.parseFloat(matcher2.group(1)) / 100.0f;
                                float parseFloat4 = Float.parseFloat(matcher2.group(2)) / 100.0f;
                                String c5 = z.c(xmlPullParser, TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
                                if (c5 != null) {
                                    String d2 = y.d(c5);
                                    d2.hashCode();
                                    if (d2.equals(TtmlNode.ANNOTATION_POSITION_AFTER)) {
                                        f = parseFloat2 + parseFloat4;
                                        i = 2;
                                        return new d(c2, parseFloat, f, 0, i, parseFloat3);
                                    }
                                    if (d2.equals("center")) {
                                        parseFloat2 += parseFloat4 / 2.0f;
                                        f = parseFloat2;
                                        return new d(c2, parseFloat, f, 0, i, parseFloat3);
                                    }
                                }
                                i = 0;
                                f = parseFloat2;
                                return new d(c2, parseFloat, f, 0, i, parseFloat3);
                            } catch (NumberFormatException unused) {
                                sb = new StringBuilder();
                                str2 = "Ignoring region with malformed extent: ";
                            }
                        } else {
                            sb = new StringBuilder();
                            str2 = "Ignoring region with unsupported extent: ";
                        }
                    } else {
                        str = "Ignoring region without an extent";
                    }
                } catch (NumberFormatException unused2) {
                    sb = new StringBuilder();
                    str2 = "Ignoring region with malformed origin: ";
                }
            } else {
                sb = new StringBuilder();
                str2 = "Ignoring region with unsupported origin: ";
            }
            sb.append(str2);
            sb.append(c3);
            str = sb.toString();
        } else {
            str = "Ignoring region without an origin";
        }
        com.opos.cmn.an.f.a.c("TtmlDecoder", str);
        return null;
    }

    @Override // com.opos.exoplayer.core.f.c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f a(byte[] bArr, int i, boolean z) {
        try {
            XmlPullParser newPullParser = this.f.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            f fVar = null;
            hashMap2.put("", new d(null));
            int i2 = 0;
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            LinkedList linkedList = new LinkedList();
            C0899a c0899a = e;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                c cVar = (c) linkedList.peekLast();
                if (i2 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if (TtmlNode.TAG_TT.equals(name)) {
                            c0899a = a(newPullParser);
                        }
                        if (!b(name)) {
                            com.opos.cmn.an.f.a.a("TtmlDecoder", "Ignoring unsupported tag: " + newPullParser.getName());
                        } else if (TtmlNode.TAG_HEAD.equals(name)) {
                            a(newPullParser, hashMap, hashMap2);
                        } else {
                            try {
                                c a2 = a(newPullParser, cVar, hashMap2, c0899a);
                                linkedList.addLast(a2);
                                if (cVar != null) {
                                    cVar.a(a2);
                                }
                            } catch (com.opos.exoplayer.core.f.f e2) {
                                com.opos.cmn.an.f.a.c("TtmlDecoder", "Suppressing parser error", e2);
                            }
                        }
                        i2++;
                    } else if (eventType == 4) {
                        cVar.a(c.a(newPullParser.getText()));
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals(TtmlNode.TAG_TT)) {
                            fVar = new f((c) linkedList.getLast(), hashMap, hashMap2);
                        }
                        linkedList.removeLast();
                    }
                } else {
                    if (eventType != 2) {
                        if (eventType == 3) {
                            i2--;
                        }
                    }
                    i2++;
                }
                newPullParser.next();
            }
            return fVar;
        } catch (IOException e3) {
            throw new IllegalStateException("Unexpected error when reading input.", e3);
        } catch (XmlPullParserException e4) {
            throw new com.opos.exoplayer.core.f.f("Unable to decode source", e4);
        }
    }

    private C0899a a(XmlPullParser xmlPullParser) {
        float f;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            if (attributeValue2.split(PPSLabelView.Code).length != 2) {
                throw new com.opos.exoplayer.core.f.f("frameRateMultiplier doesn't have 2 parts");
            }
            f = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f = 1.0f;
        }
        C0899a c0899a = e;
        int i = c0899a.b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i = Integer.parseInt(attributeValue3);
        }
        int i2 = c0899a.c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i2 = Integer.parseInt(attributeValue4);
        }
        return new C0899a(parseInt * f, i, i2);
    }

    private static boolean b(String str) {
        return str.equals(TtmlNode.TAG_TT) || str.equals(TtmlNode.TAG_HEAD) || str.equals(TtmlNode.TAG_BODY) || str.equals(TtmlNode.TAG_DIV) || str.equals("p") || str.equals(TtmlNode.TAG_SPAN) || str.equals(TtmlNode.TAG_BR) || str.equals("style") || str.equals(TtmlNode.TAG_STYLING) || str.equals(TtmlNode.TAG_LAYOUT) || str.equals("region") || str.equals(TtmlNode.TAG_METADATA) || str.equals("smpte:image") || str.equals("smpte:data") || str.equals("smpte:information");
    }

    private b a(b bVar) {
        return bVar == null ? new b() : bVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private b a(XmlPullParser xmlPullParser, b bVar) {
        char c2;
        StringBuilder sb;
        String str;
        boolean z;
        b a2;
        Layout.Alignment alignment;
        boolean z2;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            attributeName.hashCode();
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_STYLE)) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1224696685:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_FAMILY)) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1065511464:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -879295043:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_TEXT_DECORATION)) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -734428249:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_WEIGHT)) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 365601008:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_SIZE)) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1287124693:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    bVar = a(bVar).d(TtmlNode.ITALIC.equalsIgnoreCase(attributeValue));
                    continue;
                case 1:
                    bVar = a(bVar).a(attributeValue);
                    continue;
                case 2:
                    String d2 = y.d(attributeValue);
                    d2.hashCode();
                    switch (d2.hashCode()) {
                        case -1364013995:
                            if (d2.equals("center")) {
                                z = false;
                                break;
                            }
                            z = -1;
                            break;
                        case 100571:
                            if (d2.equals(TtmlNode.END)) {
                                z = true;
                                break;
                            }
                            z = -1;
                            break;
                        case 3317767:
                            if (d2.equals(TtmlNode.LEFT)) {
                                z = 2;
                                break;
                            }
                            z = -1;
                            break;
                        case 108511772:
                            if (d2.equals("right")) {
                                z = 3;
                                break;
                            }
                            z = -1;
                            break;
                        case 109757538:
                            if (d2.equals("start")) {
                                z = 4;
                                break;
                            }
                            z = -1;
                            break;
                        default:
                            z = -1;
                            break;
                    }
                    switch (z) {
                        case false:
                            a2 = a(bVar);
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            bVar = a2.a(alignment);
                            continue;
                        case true:
                        case true:
                            a2 = a(bVar);
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            bVar = a2.a(alignment);
                            continue;
                        case true:
                        case true:
                            a2 = a(bVar);
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            bVar = a2.a(alignment);
                            continue;
                    }
                case 3:
                    String d3 = y.d(attributeValue);
                    d3.hashCode();
                    switch (d3.hashCode()) {
                        case -1461280213:
                            if (d3.equals(TtmlNode.NO_UNDERLINE)) {
                                z2 = false;
                                break;
                            }
                            z2 = -1;
                            break;
                        case -1026963764:
                            if (d3.equals(TtmlNode.UNDERLINE)) {
                                z2 = true;
                                break;
                            }
                            z2 = -1;
                            break;
                        case 913457136:
                            if (d3.equals(TtmlNode.NO_LINETHROUGH)) {
                                z2 = 2;
                                break;
                            }
                            z2 = -1;
                            break;
                        case 1679736913:
                            if (d3.equals(TtmlNode.LINETHROUGH)) {
                                z2 = 3;
                                break;
                            }
                            z2 = -1;
                            break;
                        default:
                            z2 = -1;
                            break;
                    }
                    switch (z2) {
                        case false:
                            bVar = a(bVar).b(false);
                            break;
                        case true:
                            bVar = a(bVar).b(true);
                            break;
                        case true:
                            bVar = a(bVar).a(false);
                            break;
                        case true:
                            bVar = a(bVar).a(true);
                            continue;
                    }
                case 4:
                    bVar = a(bVar).c(TtmlNode.BOLD.equalsIgnoreCase(attributeValue));
                    continue;
                case 5:
                    if ("style".equals(xmlPullParser.getName())) {
                        bVar = a(bVar).b(attributeValue);
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    bVar = a(bVar);
                    try {
                        bVar.a(g.a(attributeValue));
                        continue;
                    } catch (IllegalArgumentException unused) {
                        sb = new StringBuilder();
                        str = "Failed parsing color value: ";
                        break;
                    }
                case 7:
                    try {
                        bVar = a(bVar);
                        a(attributeValue, bVar);
                        continue;
                    } catch (com.opos.exoplayer.core.f.f unused2) {
                        sb = new StringBuilder();
                        str = "Failed parsing fontSize value: ";
                        break;
                    }
                case '\b':
                    bVar = a(bVar);
                    try {
                        bVar.b(g.a(attributeValue));
                        continue;
                    } catch (IllegalArgumentException unused3) {
                        sb = new StringBuilder();
                        str = "Failed parsing background value: ";
                        break;
                    }
            }
            sb.append(str);
            sb.append(attributeValue);
            com.opos.cmn.an.f.a.c("TtmlDecoder", sb.toString());
        }
        return bVar;
    }

    private c a(XmlPullParser xmlPullParser, c cVar, Map<String, d> map, C0899a c0899a) {
        long j;
        String attributeValue;
        int attributeCount = xmlPullParser.getAttributeCount();
        b a2 = a(xmlPullParser, (b) null);
        String[] strArr = null;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        long j4 = -9223372036854775807L;
        String str = "";
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            attributeValue = xmlPullParser.getAttributeValue(i);
            attributeName.hashCode();
            switch (attributeName) {
                case "region":
                    if (!map.containsKey(attributeValue)) {
                        break;
                    } else {
                        str = attributeValue;
                        continue;
                    }
                case "dur":
                    j4 = a(attributeValue, c0899a);
                    break;
                case "end":
                    j3 = a(attributeValue, c0899a);
                    break;
                case "begin":
                    j2 = a(attributeValue, c0899a);
                    break;
                case "style":
                    String[] a3 = a(attributeValue);
                    if (a3.length > 0) {
                        strArr = a3;
                        break;
                    }
                    break;
            }
        }
        if (cVar != null) {
            long j5 = cVar.d;
            if (j5 != -9223372036854775807L) {
                if (j2 != -9223372036854775807L) {
                    j2 += j5;
                }
                if (j3 != -9223372036854775807L) {
                    j3 += j5;
                }
            }
        }
        if (j3 == -9223372036854775807L) {
            if (j4 != -9223372036854775807L) {
                j = j2 + j4;
            } else if (cVar != null) {
                long j6 = cVar.e;
                if (j6 != -9223372036854775807L) {
                    j = j6;
                }
            }
            return c.a(xmlPullParser.getName(), j2, j, a2, strArr, str);
        }
        j = j3;
        return c.a(xmlPullParser.getName(), j2, j, a2, strArr, str);
    }

    private Map<String, b> a(XmlPullParser xmlPullParser, Map<String, b> map, Map<String, d> map2) {
        d b2;
        do {
            xmlPullParser.next();
            if (z.b(xmlPullParser, "style")) {
                String c2 = z.c(xmlPullParser, "style");
                b a2 = a(xmlPullParser, new b());
                if (c2 != null) {
                    for (String str : a(c2)) {
                        a2.a(map.get(str));
                    }
                }
                if (a2.i() != null) {
                    map.put(a2.i(), a2);
                }
            } else if (z.b(xmlPullParser, "region") && (b2 = b(xmlPullParser)) != null) {
                map2.put(b2.f7776a, b2);
            }
        } while (!z.a(xmlPullParser, TtmlNode.TAG_HEAD));
        return map;
    }

    private static void a(String str, b bVar) {
        Matcher matcher;
        String group;
        String[] split = str.split("\\s+");
        if (split.length == 1) {
            matcher = c.matcher(str);
        } else {
            if (split.length != 2) {
                throw new com.opos.exoplayer.core.f.f("Invalid number of entries for fontSize: " + split.length + FileUtil.FILE_EXTENSION_SEPARATOR);
            }
            matcher = c.matcher(split[1]);
            com.opos.cmn.an.f.a.c("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new com.opos.exoplayer.core.f.f("Invalid expression for fontSize: '" + str + "'.");
        }
        group = matcher.group(3);
        group.hashCode();
        switch (group) {
            case "%":
                bVar.c(3);
                break;
            case "em":
                bVar.c(2);
                break;
            case "px":
                bVar.c(1);
                break;
            default:
                throw new com.opos.exoplayer.core.f.f("Invalid unit for fontSize: '" + group + "'.");
        }
        bVar.a(Float.valueOf(matcher.group(1)).floatValue());
    }

    private String[] a(String str) {
        return str.split("\\s+");
    }
}
