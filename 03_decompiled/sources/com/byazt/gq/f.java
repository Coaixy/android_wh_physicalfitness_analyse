package com.byazt.gq;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

@com.byazt.od.st(st = {0, 1, 277, 107})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class f {
    public final String[] st;

    public f(st stVar) {
        List<String> list = stVar.st;
        this.st = (String[]) list.toArray(new String[list.size()]);
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && Arrays.equals(((f) obj).st, this.st);
    }

    public int hashCode() {
        return Arrays.hashCode(this.st);
    }

    public String ix(int i) {
        return this.st[(i * 2) + 1];
    }

    public Map<String, List<String>> l() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int st2 = st();
        for (int i = 0; i < st2; i++) {
            String lowerCase = st(i).toLowerCase(Locale.US);
            List list = (List) treeMap.get(lowerCase);
            if (list == null) {
                list = new ArrayList(2);
                treeMap.put(lowerCase, list);
            }
            list.add(ix(i));
        }
        return treeMap;
    }

    public String st(String str) {
        return st(this.st, str);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int st2 = st();
        for (int i = 0; i < st2; i++) {
            sb.append(st(i));
            sb.append(": ");
            sb.append(ix(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    @com.byazt.od.st(st = {0, 1, 277, 1779})
    public static final class st {
        public final List<String> st = new ArrayList(20);

        private void k(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (charAt <= ' ' || charAt >= 127) {
                    throw new IllegalArgumentException(com.byazt.jj.l.st("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str));
                }
            }
            if (str2 == null) {
                throw new NullPointerException("value for name " + str + " == null");
            }
            int length2 = str2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                char charAt2 = str2.charAt(i2);
                if ((charAt2 <= 31 && charAt2 != '\t') || charAt2 >= 127) {
                    throw new IllegalArgumentException(com.byazt.jj.l.st("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt2), Integer.valueOf(i2), str, str2));
                }
            }
        }

        public st ix(String str, String str2) {
            this.st.add(str);
            this.st.add(str2.trim());
            return this;
        }

        public st l(String str, String str2) {
            try {
                k(str, str2);
            } catch (Throwable unused) {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        int length = str2.length();
                        for (int i = 0; i < length; i++) {
                            char charAt = str2.charAt(i);
                            if ((charAt > 31 || charAt == '\t') && charAt < 127) {
                                sb.append(charAt);
                            } else {
                                sb.append(URLEncoder.encode(String.valueOf(charAt), "UTF-8"));
                            }
                        }
                        str2 = sb.toString();
                    } catch (UnsupportedEncodingException e) {
                        com.byazt.hd.ax.st(e);
                        return this;
                    }
                }
                return this;
            }
            ix(str);
            ix(str, str2);
            return this;
        }

        public st st(String str) {
            int indexOf = str.indexOf(":", 1);
            return indexOf != -1 ? ix(str.substring(0, indexOf), str.substring(indexOf + 1)) : str.startsWith(":") ? ix("", str.substring(1)) : ix("", str);
        }

        public st ix(String str) {
            int i = 0;
            while (i < this.st.size()) {
                if (str.equalsIgnoreCase(this.st.get(i))) {
                    this.st.remove(i);
                    this.st.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        public st st(String str, String str2) {
            try {
                k(str, str2);
            } catch (Throwable unused) {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        int length = str2.length();
                        for (int i = 0; i < length; i++) {
                            char charAt = str2.charAt(i);
                            if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                                sb.append(URLEncoder.encode(String.valueOf(charAt), "UTF-8"));
                            } else {
                                sb.append(charAt);
                            }
                        }
                        str2 = sb.toString();
                    } catch (UnsupportedEncodingException e) {
                        com.byazt.hd.ax.st(e);
                        return this;
                    }
                }
                return this;
            }
            return ix(str, str2);
        }

        public f st() {
            return new f(this);
        }
    }

    public List<String> ix(String str) {
        int st2 = st();
        ArrayList arrayList = null;
        for (int i = 0; i < st2; i++) {
            if (str.equalsIgnoreCase(st(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(ix(i));
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.emptyList();
    }

    public int st() {
        return this.st.length / 2;
    }

    private f(String[] strArr) {
        this.st = strArr;
    }

    public String st(int i) {
        return this.st[i * 2];
    }

    private static String st(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public static f st(String... strArr) {
        if (strArr != null) {
            if (strArr.length % 2 == 0) {
                String[] strArr2 = (String[]) strArr.clone();
                for (int i = 0; i < strArr2.length; i++) {
                    String str = strArr2[i];
                    if (str != null) {
                        strArr2[i] = str.trim();
                    } else {
                        throw new IllegalArgumentException("Headers cannot be null");
                    }
                }
                for (int i2 = 0; i2 < strArr2.length; i2 += 2) {
                    String str2 = strArr2[i2];
                    String str3 = strArr2[i2 + 1];
                    if (str2.length() == 0 || str2.indexOf(0) != -1 || str3.indexOf(0) != -1) {
                        throw new IllegalArgumentException("Unexpected header: " + str2 + ": " + str3);
                    }
                }
                return new f(strArr2);
            }
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        throw new NullPointerException("namesAndValues == null");
    }

    public st ix() {
        st stVar = new st();
        Collections.addAll(stVar.st, this.st);
        return stVar;
    }
}
