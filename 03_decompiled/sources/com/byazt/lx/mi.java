package com.byazt.lx;

import com.alibaba.idst.nui.FileUtil;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.fasterxml.jackson.core.JsonPointer;
import com.obs.services.internal.ObsConstraint;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;
import okhttp3.HttpUrl;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEIDA_PLAYER_OPTION_NATIVE_RENDER_ROTATION_ADAPT, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class mi {
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final List<String> dm;
    public final String eb;
    public final String ix;
    public final int l;
    public final String lg;
    public final String m;
    public final List<String> mi;
    public final String re;
    public final String st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEIDA_PLAYER_OPTION_NATIVE_RENDER_ROTATION_ADAPT, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static final class st {
        public String dm;
        public String k;
        public List<String> mi;
        public final List<String> re;
        public String st;
        public String ix = "";
        public String l = "";
        public int eb = -1;

        /* renamed from: com.byazt.lx.mi$st$st, reason: collision with other inner class name */
        public enum EnumC0212st {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public st() {
            ArrayList arrayList = new ArrayList();
            this.re = arrayList;
            arrayList.add("");
        }

        private boolean eb(String str) {
            return str.equals(FileUtil.FILE_EXTENSION_SEPARATOR) || str.equalsIgnoreCase("%2e");
        }

        private boolean re(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        public st ix(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String eb = eb(str, 0, str.length());
            if (eb != null) {
                this.k = eb;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        public st k(String str) {
            this.mi = str != null ? mi.ix(mi.st(str, HttpUrl.QUERY_ENCODE_SET, true, false, true, true)) : null;
            return this;
        }

        public st l(String str) {
            if (str != null) {
                return st(str, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        public st query(String str) {
            this.mi = str != null ? mi.ix(mi.st(str, HttpUrl.QUERY_ENCODE_SET, false, false, true, true)) : null;
            return this;
        }

        public st st(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            if (str.equalsIgnoreCase("http")) {
                this.st = "http";
            } else {
                if (!str.equalsIgnoreCase("https")) {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
                this.st = "https";
            }
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.st);
            sb.append("://");
            if (!this.ix.isEmpty() || !this.l.isEmpty()) {
                sb.append(this.ix);
                if (!this.l.isEmpty()) {
                    sb.append(':');
                    sb.append(this.l);
                }
                sb.append('@');
            }
            if (this.k.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.k);
                sb.append(']');
            } else {
                sb.append(this.k);
            }
            int st = st();
            if (st != mi.st(this.st)) {
                sb.append(':');
                sb.append(st);
            }
            mi.st(sb, this.re);
            if (this.mi != null) {
                sb.append('?');
                mi.ix(sb, this.mi);
            }
            if (this.dm != null) {
                sb.append('#');
                sb.append(this.dm);
            }
            return sb.toString();
        }

        private static String eb(String str, int i, int i2) {
            return com.byazt.em.m.st(mi.st(str, i, i2, false));
        }

        private static int k(String str, int i, int i2) {
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt == ':') {
                    return i;
                }
                if (charAt == '[') {
                    do {
                        i++;
                        if (i < i2) {
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        private void l() {
            if (this.re.remove(r0.size() - 1).isEmpty() && !this.re.isEmpty()) {
                this.re.set(r0.size() - 1, "");
            } else {
                this.re.add("");
            }
        }

        private static int re(String str, int i, int i2) {
            int parseInt;
            try {
                parseInt = Integer.parseInt(mi.st(str, i, i2, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (parseInt <= 0 || parseInt > 65535) {
                return -1;
            }
            return parseInt;
        }

        public mi ix() {
            if (this.st != null) {
                if (this.k != null) {
                    return new mi(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        private static int l(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt != '\\' && charAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        public int st() {
            int i = this.eb;
            return i != -1 ? i : mi.st(this.st);
        }

        private st st(String str, boolean z) {
            int i = 0;
            do {
                int st = com.byazt.em.m.st(str, i, str.length(), "/\\");
                st(str, i, st, st < str.length(), z);
                i = st + 1;
            } while (i <= str.length());
            return this;
        }

        private static int ix(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char charAt = str.charAt(i);
            if ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char charAt2 = str.charAt(i);
                    if (charAt2 < 'a' || charAt2 > 'z') {
                        if (charAt2 < 'A' || charAt2 > 'Z') {
                            if (charAt2 < '0' || charAt2 > '9') {
                                if (charAt2 != '+' && charAt2 != '-' && charAt2 != '.') {
                                    if (charAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        public st st(String str, String str2) {
            if (str != null) {
                if (this.mi == null) {
                    this.mi = new ArrayList();
                }
                this.mi.add(mi.st(str, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, true));
                this.mi.add(str2 != null ? mi.st(str2, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        public EnumC0212st st(mi miVar, String str) {
            int st;
            int i;
            int st2 = com.byazt.em.m.st(str, 0, str.length());
            int ix = com.byazt.em.m.ix(str, st2, str.length());
            if (ix(str, st2, ix) != -1) {
                if (str.regionMatches(true, st2, "https:", 0, 6)) {
                    this.st = "https";
                    st2 += 6;
                } else if (str.regionMatches(true, st2, "http:", 0, 5)) {
                    this.st = "http";
                    st2 += 5;
                } else {
                    return EnumC0212st.UNSUPPORTED_SCHEME;
                }
            } else if (miVar != null) {
                this.st = miVar.st;
            } else {
                return EnumC0212st.MISSING_SCHEME;
            }
            int l = l(str, st2, ix);
            char c = '?';
            char c2 = '#';
            if (l < 2 && miVar != null && miVar.st.equals(this.st)) {
                this.ix = miVar.ix();
                this.l = miVar.l();
                this.k = miVar.ix;
                this.eb = miVar.l;
                this.re.clear();
                this.re.addAll(miVar.k());
                if (st2 == ix || str.charAt(st2) == '#') {
                    k(miVar.eb());
                }
            } else {
                boolean z = false;
                boolean z2 = false;
                int i2 = st2 + l;
                while (true) {
                    st = com.byazt.em.m.st(str, i2, ix, "@/\\?#");
                    char charAt = st != ix ? str.charAt(st) : (char) 65535;
                    if (charAt == 65535 || charAt == c2 || charAt == '/' || charAt == '\\' || charAt == c) {
                        break;
                    }
                    if (charAt == '@') {
                        if (!z) {
                            int st3 = com.byazt.em.m.st(str, i2, st, ':');
                            i = st;
                            String st4 = mi.st(str, i2, st3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                st4 = this.ix + "%40" + st4;
                            }
                            this.ix = st4;
                            if (st3 != i) {
                                this.l = mi.st(str, st3 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i = st;
                            this.l += "%40" + mi.st(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i2 = i + 1;
                        c = '?';
                        c2 = '#';
                    }
                }
                int k = k(str, i2, st);
                int i3 = k + 1;
                if (i3 < st) {
                    this.k = eb(str, i2, k);
                    int re = re(str, i3, st);
                    this.eb = re;
                    if (re == -1) {
                        return EnumC0212st.INVALID_PORT;
                    }
                } else {
                    this.k = eb(str, i2, k);
                    this.eb = mi.st(this.st);
                }
                if (this.k == null) {
                    return EnumC0212st.INVALID_HOST;
                }
                st2 = st;
            }
            int st5 = com.byazt.em.m.st(str, st2, ix, "?#");
            st(str, st2, st5);
            if (st5 < ix && str.charAt(st5) == '?') {
                int st6 = com.byazt.em.m.st(str, st5, ix, '#');
                this.mi = mi.ix(mi.st(str, st5 + 1, st6, HttpUrl.QUERY_ENCODE_SET, true, false, true, true, null));
                st5 = st6;
            }
            if (st5 < ix && str.charAt(st5) == '#') {
                this.dm = mi.st(str, 1 + st5, ix, "", true, false, false, false, null);
            }
            return EnumC0212st.SUCCESS;
        }

        private void st(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char charAt = str.charAt(i);
            if (charAt != '/' && charAt != '\\') {
                List<String> list = this.re;
                list.set(list.size() - 1, "");
            } else {
                this.re.clear();
                this.re.add("");
                i++;
            }
            while (true) {
                int i3 = i;
                if (i3 >= i2) {
                    return;
                }
                i = com.byazt.em.m.st(str, i3, i2, "/\\");
                boolean z = i < i2;
                st(str, i3, i, z, true);
                if (z) {
                    i++;
                }
            }
        }

        private void st(String str, int i, int i2, boolean z, boolean z2) {
            String st = mi.st(str, i, i2, HttpUrl.PATH_SEGMENT_ENCODE_SET, z2, false, false, true, null);
            if (eb(st)) {
                return;
            }
            if (re(st)) {
                l();
                return;
            }
            if (this.re.get(r11.size() - 1).isEmpty()) {
                this.re.set(r11.size() - 1, st);
            } else {
                this.re.add(st);
            }
            if (z) {
                this.re.add("");
            }
        }
    }

    public mi(st stVar) {
        this.st = stVar.st;
        this.eb = st(stVar.ix, false);
        this.re = st(stVar.l, false);
        this.ix = stVar.k;
        this.l = stVar.st();
        this.mi = st(stVar.re, false);
        List<String> list = stVar.mi;
        this.dm = list != null ? st(list, true) : null;
        String str = stVar.dm;
        this.lg = str != null ? st(str, false) : null;
        this.m = stVar.toString();
    }

    public String eb() {
        if (this.dm == null) {
            return null;
        }
        int indexOf = this.m.indexOf(63) + 1;
        String str = this.m;
        return this.m.substring(indexOf, com.byazt.em.m.st(str, indexOf, str.length(), '#'));
    }

    public boolean equals(Object obj) {
        return (obj instanceof mi) && ((mi) obj).m.equals(this.m);
    }

    public int hashCode() {
        return this.m.hashCode();
    }

    public String ix() {
        if (this.eb.isEmpty()) {
            return "";
        }
        int length = this.st.length() + 3;
        String str = this.m;
        return this.m.substring(length, com.byazt.em.m.st(str, length, str.length(), ":@"));
    }

    public List<String> k() {
        int indexOf = this.m.indexOf(47, this.st.length() + 3);
        String str = this.m;
        int st2 = com.byazt.em.m.st(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < st2) {
            int i = indexOf + 1;
            int st3 = com.byazt.em.m.st(this.m, i, st2, JsonPointer.SEPARATOR);
            arrayList.add(this.m.substring(i, st3));
            indexOf = st3;
        }
        return arrayList;
    }

    public String l() {
        if (this.re.isEmpty()) {
            return "";
        }
        return this.m.substring(this.m.indexOf(58, this.st.length() + 3) + 1, this.m.indexOf(64));
    }

    public st mi() {
        st stVar = new st();
        stVar.st = this.st;
        stVar.ix = ix();
        stVar.l = l();
        stVar.k = this.ix;
        stVar.eb = this.l != st(this.st) ? this.l : -1;
        stVar.re.clear();
        stVar.re.addAll(k());
        stVar.k(eb());
        stVar.dm = re();
        return stVar;
    }

    public String query() {
        if (this.dm == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        ix(sb, this.dm);
        return sb.toString();
    }

    public String re() {
        if (this.lg == null) {
            return null;
        }
        return this.m.substring(this.m.indexOf(35) + 1);
    }

    public URL st() {
        try {
            return new URL(this.m);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public String toString() {
        return this.m;
    }

    public static int st(String str) {
        if (str.equals("http")) {
            return 80;
        }
        if (str.equals("https")) {
            return ObsConstraint.HTTPS_PORT_VALUE;
        }
        return -1;
    }

    public static void ix(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append(Typography.amp);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public static mi l(String str) {
        st stVar = new st();
        if (stVar.st((mi) null, str) == st.EnumC0212st.SUCCESS) {
            return stVar.ix();
        }
        return null;
    }

    public static void st(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append(JsonPointer.SEPARATOR);
            sb.append(list.get(i));
        }
    }

    public static String st(String str, boolean z) {
        return st(str, 0, str.length(), z);
    }

    private List<String> st(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? st(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static List<String> ix(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int indexOf = str.indexOf(38, i);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i);
            if (indexOf2 != -1 && indexOf2 <= indexOf) {
                arrayList.add(str.substring(i, indexOf2));
                arrayList.add(str.substring(indexOf2 + 1, indexOf));
            } else {
                arrayList.add(str.substring(i, indexOf));
                arrayList.add(null);
            }
            i = indexOf + 1;
        }
        return arrayList;
    }

    public static String st(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char charAt = str.charAt(i3);
            if (charAt == '%' || (charAt == '+' && z)) {
                com.byazt.em.st stVar = new com.byazt.em.st();
                stVar.st(str, i, i3);
                st(stVar, str, i3, i2, z);
                return stVar.l();
            }
        }
        return str.substring(i, i2);
    }

    public static void st(com.byazt.em.st stVar, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt == 37 && (i3 = i + 2) < i2) {
                int st2 = com.byazt.em.m.st(str.charAt(i + 1));
                int st3 = com.byazt.em.m.st(str.charAt(i3));
                if (st2 != -1 && st3 != -1) {
                    stVar.ix((st2 << 4) + st3);
                    i = i3;
                }
                stVar.st(codePointAt);
            } else {
                if (codePointAt == 43 && z) {
                    stVar.ix(32);
                }
                stVar.st(codePointAt);
            }
            i += Character.charCount(codePointAt);
        }
    }

    public static boolean st(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && com.byazt.em.m.st(str.charAt(i + 1)) != -1 && com.byazt.em.m.st(str.charAt(i3)) != -1;
    }

    public static String st(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int i3 = i;
        while (i3 < i2) {
            int codePointAt = str.codePointAt(i3);
            if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || !z4)) {
                if (str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z && (!z2 || st(str, i3, i2)))) && (codePointAt != 43 || !z3))) {
                    i3 += Character.charCount(codePointAt);
                }
            }
            com.byazt.em.st stVar = new com.byazt.em.st();
            stVar.st(str, i, i3);
            st(stVar, str, i3, i2, str2, z, z2, z3, z4, charset);
            return stVar.l();
        }
        return str.substring(i, i2);
    }

    public static void st(com.byazt.em.st stVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        com.byazt.em.st stVar2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt == 43 && z3) {
                    stVar.st(z ? "+" : "%2B");
                } else if (codePointAt >= 32 && codePointAt != 127 && ((codePointAt < 128 || !z4) && str2.indexOf(codePointAt) == -1 && (codePointAt != 37 || (z && (!z2 || st(str, i, i2)))))) {
                    stVar.st(codePointAt);
                } else {
                    if (stVar2 == null) {
                        stVar2 = new com.byazt.em.st();
                    }
                    if (charset != null && !charset.equals(com.byazt.em.m.st)) {
                        stVar2.st(str, i, Character.charCount(codePointAt) + i, charset);
                    } else {
                        stVar2.st(codePointAt);
                    }
                    while (!stVar2.st()) {
                        byte ix = stVar2.ix();
                        stVar.ix(37);
                        char[] cArr = k;
                        stVar.ix((int) cArr[((ix & 255) >> 4) & 15]);
                        stVar.ix((int) cArr[ix & 15]);
                    }
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    public static String st(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return st(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
