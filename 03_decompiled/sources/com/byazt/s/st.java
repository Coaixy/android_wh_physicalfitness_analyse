package com.byazt.s;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.f.l;
import com.byazt.hd.ax;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.t.k;
import com.byazt.t.re;
import com.byazt.y.eb;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.common.net.HttpHeaders;
import com.obs.services.internal.utils.Mimetypes;
import com.tianmu.http.constant.HttpConstant;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class st {
    public static final Handler ix = new Handler(Looper.getMainLooper());
    public static final Charset st = Charset.forName("UTF-8");

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME, 146})
    /* renamed from: com.byazt.s.st$1, reason: invalid class name */
    public static class AnonymousClass1 implements FilenameFilter {
        public Pattern st = Pattern.compile("^cpu[0-9]+$");

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.st.matcher(str).matches();
        }
    }

    public static String ix(int i, int i2) {
        if (i >= 0 && i2 > 0) {
            return i + "-" + i2;
        }
        if (i > 0) {
            return i + "-";
        }
        if (i >= 0 || i2 <= 0) {
            return null;
        }
        return "-" + i2;
    }

    public static void st(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void st(RandomAccessFile randomAccessFile) {
        if (randomAccessFile != null) {
            try {
                randomAccessFile.getFD().sync();
                randomAccessFile.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean st(String str) {
        if (str != null) {
            return str.startsWith("http://") || str.startsWith(HttpConstant.HTTPS);
        }
        return false;
    }

    public static boolean ix(String str) {
        if (str != null) {
            return str.startsWith("video/") || Mimetypes.MIMETYPE_OCTET_STREAM.equals(str) || Mimetypes.MIMETYPE_BINARY_OCTET_STREAM.equals(str);
        }
        return false;
    }

    public static int st(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static boolean ix() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public static String ix(List<re.ix> list) {
        if (list != null && list.size() != 0) {
            StringBuilder sb = new StringBuilder();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                re.ix ixVar = list.get(0);
                if (ixVar != null) {
                    sb.append(ixVar.st);
                    sb.append(": ");
                    sb.append(ixVar.ix);
                    sb.append("\r\n");
                }
            }
            return sb.toString();
        }
        return "";
    }

    public static String st(int i, int i2) {
        String ix2 = ix(i, i2);
        if (ix2 == null) {
            return null;
        }
        return "bytes=" + ix2;
    }

    public static List<String> st(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (st(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static String ix(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append((Object) entry.getKey());
                sb.append(": ");
                sb.append((Object) entry.getValue());
                sb.append("\r\n");
            }
            return sb.toString();
        }
        return "";
    }

    public static int st() {
        return Math.max(Runtime.getRuntime().availableProcessors(), 1);
    }

    public static int st(com.byazt.y.st stVar) {
        int lastIndexOf;
        if (stVar == null) {
            return -1;
        }
        if (stVar.st() == 200) {
            return st(stVar.st("Content-Length", null), -1);
        }
        if (stVar.st() == 206) {
            String st2 = stVar.st(HttpHeaders.CONTENT_RANGE, null);
            if (!TextUtils.isEmpty(st2) && (lastIndexOf = st2.lastIndexOf("/")) >= 0 && lastIndexOf < st2.length() - 1) {
                return st(st2.substring(lastIndexOf + 1), -1);
            }
        }
        return -1;
    }

    public static String st(com.byazt.y.st stVar, boolean z, boolean z2) {
        String st2;
        if (stVar == null) {
            if (k.eb) {
                ax.k("TAG_PROXY_Response", "response null");
            }
            return "response null";
        }
        if (!stVar.ix()) {
            if (k.eb) {
                ax.k("TAG_PROXY_Response", "response code: " + stVar.st());
            }
            return "response code: " + stVar.st();
        }
        String st3 = stVar.st("Content-Type", null);
        if (!ix(st3)) {
            if (k.eb) {
                ax.k("TAG_PROXY_Response", "Content-Type: " + st3);
            }
            return "Content-Type: " + st3;
        }
        int st4 = st(stVar);
        if (st4 <= 0) {
            if (k.eb) {
                ax.k("TAG_PROXY_Response", "Content-Length: " + st4);
            }
            return "Content-Length: " + st4;
        }
        if (z && ((st2 = stVar.st(HttpHeaders.ACCEPT_RANGES, null)) == null || !st2.contains("bytes"))) {
            if (k.eb) {
                ax.k("TAG_PROXY_Response", "Accept-Ranges: " + st2);
            }
            return "Accept-Ranges: " + st2;
        }
        if (!z2 || stVar.k() != null) {
            return null;
        }
        if (k.eb) {
            ax.k("TAG_PROXY_Response", "response body null");
        }
        return "response body null";
    }

    public static void st(lg lgVar) {
        if (lgVar != null) {
            if (ix()) {
                mi.ix(lgVar);
                if (k.eb) {
                    ax.k("TAG_PROXY_UTIL", "invoke in pool thread");
                    return;
                }
                return;
            }
            lgVar.run();
            if (k.eb) {
                ax.k("TAG_PROXY_UTIL", "invoke calling thread");
            }
        }
    }

    public static void st(Runnable runnable) {
        if (runnable != null) {
            if (ix()) {
                runnable.run();
            } else {
                ix.post(runnable);
            }
        }
    }

    public static List<re.ix> st(List<re.ix> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        if (k.eb) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                re.ix ixVar = list.get(i);
                if (ixVar != null) {
                    ax.st("TAG_PROXY_PRE_FILTER", ixVar.st + ": " + ixVar.st);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (re.ix ixVar2 : list) {
            if ("Host".equals(ixVar2.st) || HttpHeaders.KEEP_ALIVE.equals(ixVar2.st) || "Connection".equals(ixVar2.st) || "Proxy-Connection".equals(ixVar2.st)) {
                arrayList.add(ixVar2);
            }
        }
        list.removeAll(arrayList);
        if (k.eb) {
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                re.ix ixVar3 = list.get(i2);
                if (ixVar3 != null) {
                    ax.st("TAG_PROXY_POST_FILTER", ixVar3.st + ": " + ixVar3.ix);
                }
            }
        }
        return list;
    }

    public static List<re.ix> st(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            try {
                Set<Map.Entry<String, String>> entrySet = map.entrySet();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : entrySet) {
                    arrayList.add(new re.ix(entry.getKey(), entry.getValue()));
                }
                return arrayList;
            } catch (Throwable th) {
                ax.st(th);
            }
        }
        return null;
    }

    public static com.byazt.f.st st(com.byazt.y.st stVar, l lVar, String str, int i) {
        String str2;
        String str3;
        String str4;
        com.byazt.f.st query = lVar.query(str, i);
        if (query != null) {
            return query;
        }
        int st2 = st(stVar);
        String st3 = stVar.st("Content-Type", null);
        if (st2 <= 0 || TextUtils.isEmpty(st3)) {
            return query;
        }
        eb eb = stVar.eb();
        if (eb == null) {
            str2 = "";
            str3 = str2;
        } else {
            str3 = eb.ix;
            str2 = ix(eb.eb);
        }
        String ix2 = ix(stVar.l());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("requestUrl", str3);
            jSONObject.put("requestHeaders", str2);
            jSONObject.put("responseHeaders", ix2);
            str4 = jSONObject.toString();
        } catch (Throwable unused) {
            str4 = "";
        }
        com.byazt.f.st stVar2 = new com.byazt.f.st(str, st3, st2, i, str4);
        lVar.insert(stVar2);
        return stVar2;
    }
}
