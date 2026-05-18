package com.byazt.gq;

import com.alibaba.idst.nui.FileUtil;
import com.fasterxml.jackson.core.JsonPointer;
import com.obs.services.internal.ObsConstraint;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;
import okhttp3.HttpUrl;

@com.byazt.od.st(st = {0, 1, 277, 105})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class q {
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

    @com.byazt.od.st(st = {0, 1, 277, 1241})
    public static final class st {
        public String dm;
        public String k;
        public List<String> mi;
        public final List<String> re;
        public String st;
        public String ix = "";
        public String l = "";
        public int eb = -1;

        /* renamed from: com.byazt.gq.q$st$st, reason: collision with other inner class name */
        public enum EnumC0163st {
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

        private boolean mi(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private boolean re(String str) {
            return str.equals(FileUtil.FILE_EXTENSION_SEPARATOR) || str.equalsIgnoreCase("%2e");
        }

        public st eb(String str) {
            this.mi = str != null ? q.ix(q.st(str, HttpUrl.QUERY_ENCODE_SET, true, false, true, true)) : null;
            return this;
        }

        public st ix(String str) {
            if (str == null) {
                throw new NullPointerException("username == null");
            }
            this.ix = q.st(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        public st k(String str) {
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

        public st l(String str) {
            if (str == null) {
                throw new NullPointerException("password == null");
            }
            this.l = q.st(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        public st query(String str) {
            this.mi = str != null ? q.ix(q.st(str, HttpUrl.QUERY_ENCODE_SET, false, false, true, true)) : null;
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
            if (st != q.st(this.st)) {
                sb.append(':');
                sb.append(st);
            }
            q.st(sb, this.re);
            if (this.mi != null) {
                sb.append('?');
                q.ix(sb, this.mi);
            }
            if (this.dm != null) {
                sb.append('#');
                sb.append(this.dm);
            }
            return sb.toString();
        }

        private static int re(String str, int i, int i2) {
            int parseInt;
            try {
                parseInt = Integer.parseInt(q.st(str, i, i2, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (parseInt <= 0 || parseInt > 65535) {
                return -1;
            }
            return parseInt;
        }

        private static String eb(String str, int i, int i2) {
            return com.byazt.jj.l.st(q.st(str, i, i2, false));
        }

        public st ix() {
            int size = this.re.size();
            for (int i = 0; i < size; i++) {
                this.re.set(i, q.st(this.re.get(i), HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, true, true, false, true));
            }
            List<String> list = this.mi;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = this.mi.get(i2);
                    if (str != null) {
                        this.mi.set(i2, q.st(str, HttpUrl.QUERY_COMPONENT_ENCODE_SET_URI, true, true, true, true));
                    }
                }
            }
            String str2 = this.dm;
            if (str2 != null) {
                this.dm = q.st(str2, HttpUrl.FRAGMENT_ENCODE_SET_URI, true, true, false, false);
            }
            return this;
        }

        public q l() {
            if (this.st != null) {
                if (this.k != null) {
                    return new q(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        private void k() {
            if (this.re.remove(r0.size() - 1).isEmpty() && !this.re.isEmpty()) {
                this.re.set(r0.size() - 1, "");
            } else {
                this.re.add("");
            }
        }

        public st st(int i) {
            if (i > 0 && i <= 65535) {
                this.eb = i;
                return this;
            }
            throw new IllegalArgumentException("unexpected port: " + i);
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

        public int st() {
            int i = this.eb;
            return i != -1 ? i : q.st(this.st);
        }

        public EnumC0163st st(q qVar, String str) {
            int st;
            int i;
            int st2 = com.byazt.jj.l.st(str, 0, str.length());
            int ix = com.byazt.jj.l.ix(str, st2, str.length());
            if (ix(str, st2, ix) != -1) {
                if (str.regionMatches(true, st2, "https:", 0, 6)) {
                    this.st = "https";
                    st2 += 6;
                } else if (str.regionMatches(true, st2, "http:", 0, 5)) {
                    this.st = "http";
                    st2 += 5;
                } else {
                    return EnumC0163st.UNSUPPORTED_SCHEME;
                }
            } else if (qVar != null) {
                this.st = qVar.st;
            } else {
                return EnumC0163st.MISSING_SCHEME;
            }
            int l = l(str, st2, ix);
            char c = '?';
            char c2 = '#';
            if (l < 2 && qVar != null && qVar.st.equals(this.st)) {
                this.ix = qVar.eb();
                this.l = qVar.re();
                this.k = qVar.ix;
                this.eb = qVar.l;
                this.re.clear();
                this.re.addAll(qVar.m());
                if (st2 == ix || str.charAt(st2) == '#') {
                    eb(qVar.v());
                }
            } else {
                boolean z = false;
                boolean z2 = false;
                int i2 = st2 + l;
                while (true) {
                    st = com.byazt.jj.l.st(str, i2, ix, "@/\\?#");
                    char charAt = st != ix ? str.charAt(st) : (char) 65535;
                    if (charAt == 65535 || charAt == c2 || charAt == '/' || charAt == '\\' || charAt == c) {
                        break;
                    }
                    if (charAt == '@') {
                        if (!z) {
                            int st3 = com.byazt.jj.l.st(str, i2, st, ':');
                            i = st;
                            String st4 = q.st(str, i2, st3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                st4 = this.ix + "%40" + st4;
                            }
                            this.ix = st4;
                            if (st3 != i) {
                                this.l = q.st(str, st3 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i = st;
                            this.l += "%40" + q.st(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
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
                        return EnumC0163st.INVALID_PORT;
                    }
                } else {
                    this.k = eb(str, i2, k);
                    this.eb = q.st(this.st);
                }
                if (this.k == null) {
                    return EnumC0163st.INVALID_HOST;
                }
                st2 = st;
            }
            int st5 = com.byazt.jj.l.st(str, st2, ix, "?#");
            st(str, st2, st5);
            if (st5 < ix && str.charAt(st5) == '?') {
                int st6 = com.byazt.jj.l.st(str, st5, ix, '#');
                this.mi = q.ix(q.st(str, st5 + 1, st6, HttpUrl.QUERY_ENCODE_SET, true, false, true, true, null));
                st5 = st6;
            }
            if (st5 < ix && str.charAt(st5) == '#') {
                this.dm = q.st(str, 1 + st5, ix, "", true, false, false, false, null);
            }
            return EnumC0163st.SUCCESS;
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
                i = com.byazt.jj.l.st(str, i3, i2, "/\\");
                boolean z = i < i2;
                st(str, i3, i, z, true);
                if (z) {
                    i++;
                }
            }
        }

        private void st(String str, int i, int i2, boolean z, boolean z2) {
            String st = q.st(str, i, i2, HttpUrl.PATH_SEGMENT_ENCODE_SET, z2, false, false, true, null);
            if (re(st)) {
                return;
            }
            if (mi(st)) {
                k();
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

    public q(st stVar) {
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

    public st ax() {
        st stVar = new st();
        stVar.st = this.st;
        stVar.ix = eb();
        stVar.l = re();
        stVar.k = this.ix;
        stVar.eb = this.l != st(this.st) ? this.l : -1;
        stVar.re.clear();
        stVar.re.addAll(m());
        stVar.eb(v());
        stVar.dm = sl();
        return stVar;
    }

    public int dm() {
        return this.l;
    }

    public String eb() {
        if (this.eb.isEmpty()) {
            return "";
        }
        int length = this.st.length() + 3;
        String str = this.m;
        return this.m.substring(length, com.byazt.jj.l.st(str, length, str.length(), ":@"));
    }

    public boolean equals(Object obj) {
        return (obj instanceof q) && ((q) obj).m.equals(this.m);
    }

    public int hashCode() {
        return this.m.hashCode();
    }

    public URI ix() {
        String stVar = ax().ix().toString();
        try {
            return new URI(stVar);
        } catch (URISyntaxException e) {
            try {
                return URI.create(stVar.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public boolean k() {
        return this.st.equals("https");
    }

    public String l() {
        return this.st;
    }

    public String lg() {
        int indexOf = this.m.indexOf(47, this.st.length() + 3);
        String str = this.m;
        return this.m.substring(indexOf, com.byazt.jj.l.st(str, indexOf, str.length(), "?#"));
    }

    public List<String> m() {
        int indexOf = this.m.indexOf(47, this.st.length() + 3);
        String str = this.m;
        int st2 = com.byazt.jj.l.st(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < st2) {
            int i = indexOf + 1;
            int st3 = com.byazt.jj.l.st(this.m, i, st2, JsonPointer.SEPARATOR);
            arrayList.add(this.m.substring(i, st3));
            indexOf = st3;
        }
        return arrayList;
    }

    public String mi() {
        return this.ix;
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
        if (this.re.isEmpty()) {
            return "";
        }
        return this.m.substring(this.m.indexOf(58, this.st.length() + 3) + 1, this.m.indexOf(64));
    }

    public String sl() {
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

    public String t() {
        return k("/...").ix("").l("").l().toString();
    }

    public String toString() {
        return this.m;
    }

    public String v() {
        if (this.dm == null) {
            return null;
        }
        int indexOf = this.m.indexOf(63) + 1;
        String str = this.m;
        return this.m.substring(indexOf, com.byazt.jj.l.st(str, indexOf, str.length(), '#'));
    }

    public st k(String str) {
        st stVar = new st();
        if (stVar.st(this, str) == st.EnumC0163st.SUCCESS) {
            return stVar;
        }
        return null;
    }

    public q l(String str) {
        st k2 = k(str);
        if (k2 != null) {
            return k2.l();
        }
        return null;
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

    public static q eb(String str) {
        st stVar = new st();
        if (stVar.st(null, str) == st.EnumC0163st.SUCCESS) {
            return stVar.l();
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

    public static q st(URL url) {
        return eb(url.toString());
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
                com.byazt.iq.l lVar = new com.byazt.iq.l();
                lVar.st(str, i, i3);
                st(lVar, str, i3, i2, z);
                return lVar.ek();
            }
        }
        return str.substring(i, i2);
    }

    public static void st(com.byazt.iq.l lVar, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt == 37 && (i3 = i + 2) < i2) {
                int st2 = com.byazt.jj.l.st(str.charAt(i + 1));
                int st3 = com.byazt.jj.l.st(str.charAt(i3));
                if (st2 != -1 && st3 != -1) {
                    lVar.lg((st2 << 4) + st3);
                    i = i3;
                }
                lVar.st(codePointAt);
            } else {
                if (codePointAt == 43 && z) {
                    lVar.lg(32);
                }
                lVar.st(codePointAt);
            }
            i += Character.charCount(codePointAt);
        }
    }

    public static boolean st(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && com.byazt.jj.l.st(str.charAt(i + 1)) != -1 && com.byazt.jj.l.st(str.charAt(i3)) != -1;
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
            com.byazt.iq.l lVar = new com.byazt.iq.l();
            lVar.st(str, i, i3);
            st(lVar, str, i3, i2, str2, z, z2, z3, z4, charset);
            return lVar.ek();
        }
        return str.substring(i, i2);
    }

    public static void st(com.byazt.iq.l lVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        com.byazt.iq.l lVar2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt == 43 && z3) {
                    lVar.ix(z ? "+" : "%2B");
                } else if (codePointAt >= 32 && codePointAt != 127 && ((codePointAt < 128 || !z4) && str2.indexOf(codePointAt) == -1 && (codePointAt != 37 || (z && (!z2 || st(str, i, i2)))))) {
                    lVar.st(codePointAt);
                } else {
                    if (lVar2 == null) {
                        lVar2 = new com.byazt.iq.l();
                    }
                    if (charset != null && !charset.equals(com.byazt.jj.l.eb)) {
                        lVar2.st(str, i, Character.charCount(codePointAt) + i, charset);
                    } else {
                        lVar2.st(codePointAt);
                    }
                    while (!lVar2.eb()) {
                        byte dm = lVar2.dm();
                        lVar.lg(37);
                        char[] cArr = k;
                        lVar.lg((int) cArr[((dm & 255) >> 4) & 15]);
                        lVar.lg((int) cArr[dm & 15]);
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
