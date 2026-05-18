package com.amap.api.col.p0003nsl;

import com.alibaba.idst.nui.FileUtil;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class pd {

    /* renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f3084a = true;
    private static pd b;
    private final Map<String, Map<String, List<String>>> c = new HashMap();
    private final Map<String, List<String>> d = new HashMap();
    private final List<String> e = new ArrayList();

    public static synchronized pd a() {
        pd pdVar;
        synchronized (pd.class) {
            try {
                if (b == null) {
                    b = new pd();
                }
                pdVar = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pdVar;
    }

    private static a b(String str) {
        try {
            return new a(new URL(str));
        } catch (MalformedURLException unused) {
            String str2 = null;
            if (str.contains("://")) {
                return null;
            }
            while (str.startsWith("/")) {
                str = str.substring(1);
            }
            String[] split = str.split("/");
            int i = 0;
            if (split[0].contains(FileUtil.FILE_EXTENSION_SEPARATOR)) {
                str2 = split[0];
                i = 1;
            }
            StringBuilder sb = new StringBuilder();
            while (i < split.length) {
                if (sb.length() > 0) {
                    sb.append("/");
                }
                sb.append(split[i]);
                i++;
            }
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == '/') {
                sb.deleteCharAt(sb.length() - 1);
            }
            return new a(str2, sb.toString());
        }
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public String f3085a;
        public String b;
        public String c;

        public a(URL url) {
            this.f3085a = url.getProtocol();
            this.b = url.getHost();
            this.c = url.getPath();
        }

        public a(String str, String str2) {
            this.f3085a = null;
            this.b = str;
            this.c = str2;
        }
    }

    public final boolean a(String str) {
        a a2;
        if (str == null || str.length() == 0 || (a2 = a(b(str))) == null) {
            return false;
        }
        return b(a2);
    }

    private static a a(a aVar) {
        if (aVar == null) {
            return null;
        }
        String str = aVar.c;
        if (str == null || str.length() == 0) {
            return aVar;
        }
        while (true) {
            String str2 = aVar.c;
            if (str2.charAt(str2.length() - 1) != '/') {
                break;
            }
            String str3 = aVar.c;
            aVar.c = str3.substring(0, str3.length() - 1);
        }
        while (aVar.c.charAt(0) == '/') {
            aVar.c = aVar.c.substring(1);
        }
        return aVar;
    }

    private static boolean a(String str, String str2) {
        String[] split = str.split("/");
        String[] split2 = str2.split("/");
        if (split2.length < split.length) {
            return false;
        }
        for (int i = 0; i < split.length; i++) {
            if (!split[i].equals("*") && !split[i].equals(split2[i])) {
                return false;
            }
        }
        return true;
    }

    private synchronized boolean b(a aVar) {
        if (aVar != null) {
            try {
                if (aVar.c.length() != 0) {
                    Map<String, List<String>> map = this.d;
                    String str = aVar.f3085a;
                    if (str != null && this.c.containsKey(str)) {
                        map = this.c.get(aVar.f3085a);
                    }
                    List<String> list = this.e;
                    boolean z = f3084a;
                    if (!z && map == null) {
                        throw new AssertionError();
                    }
                    String str2 = aVar.b;
                    if (str2 != null && map.containsKey(str2)) {
                        list = map.get(aVar.b);
                    }
                    if (!z && list == null) {
                        throw new AssertionError();
                    }
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        if (a(it.next(), aVar.c)) {
                            return true;
                        }
                    }
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return false;
    }
}
