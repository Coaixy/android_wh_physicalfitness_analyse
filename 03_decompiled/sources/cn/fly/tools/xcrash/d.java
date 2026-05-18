package cn.fly.tools.xcrash;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import cn.fly.commons.n;
import com.google.android.exoplayer2.offline.DownloadService;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.uc.crashsdk.export.LogType;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.StringReader;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f1577a = Pattern.compile("^(.*):\\s'(.*?)'$");
    private static final Pattern b = Pattern.compile("^pid:\\s(.*),\\stid:\\s(.*),\\sname:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");
    private static final Pattern c = Pattern.compile("^pid:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");
    private static final Pattern d = Pattern.compile("^signal\\s(.*),\\scode\\s(.*),\\sfault\\saddr\\s(.*)$");
    private static final Pattern e = Pattern.compile("^(\\d{20})_(.*)__(.*)$");
    private static final Set<String> f = new HashSet(Arrays.asList("Tombstone maker", "Crash type", "Start time", "Crash time", "App ID", "App version", "Rooted", "API level", "OS version", "Kernel version", "ABI list", "Manuf", "Brd", ExifInterface.TAG_MODEL, "Build_f", "ABI"));
    private static final Set<String> g = new HashSet(Arrays.asList("backtrace", "java stacktrace", "xcrash error", "xcrash error debug"));
    private static final Set<String> h = new HashSet(Arrays.asList(DownloadService.KEY_FOREGROUND));

    /* renamed from: cn.fly.tools.xcrash.d$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1578a;

        static {
            int[] iArr = new int[a.values().length];
            f1578a = iArr;
            try {
                iArr[a.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1578a[a.HEAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1578a[a.SECTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum a {
        UNKNOWN,
        HEAD,
        SECTION
    }

    public static Map<String, String> a(String str, String str2) throws IOException {
        HashMap hashMap = new HashMap();
        if (str != null) {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
            a((Map<String, String>) hashMap, bufferedReader, true);
            bufferedReader.close();
        }
        if (str2 != null) {
            BufferedReader bufferedReader2 = new BufferedReader(new StringReader(str2));
            a((Map<String, String>) hashMap, bufferedReader2, false);
            bufferedReader2.close();
        }
        a(hashMap, str);
        if (TextUtils.isEmpty((String) hashMap.get("App version"))) {
            String appVersion = XCrash.getAppVersion();
            if (TextUtils.isEmpty(appVersion)) {
                appVersion = n.a("007^be7c[cf8c<bide'c");
            }
            hashMap.put("App version", appVersion);
        }
        return hashMap;
    }

    private static void a(Map<String, String> map, String str) {
        String substring;
        if (str == null) {
            return;
        }
        if (TextUtils.isEmpty(map.get("Crash time"))) {
            map.put("Crash time", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US).format(new Date(new File(str).lastModified())));
        }
        String str2 = map.get("Start time");
        String str3 = map.get("App version");
        String str4 = map.get("pname");
        String str5 = map.get("Crash type");
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5)) {
            String substring2 = str.substring(str.lastIndexOf(47) + 1);
            if (!substring2.isEmpty() && substring2.startsWith("tombstone_")) {
                String substring3 = substring2.substring(10);
                if (substring3.endsWith(".java.xcrash")) {
                    if (TextUtils.isEmpty(str5)) {
                        map.put("Crash type", LogType.JAVA_TYPE);
                    }
                    substring = substring3.substring(0, substring3.length() - 12);
                } else if (substring3.endsWith(".native.xcrash")) {
                    if (TextUtils.isEmpty(str5)) {
                        map.put("Crash type", "native");
                    }
                    substring = substring3.substring(0, substring3.length() - 14);
                } else {
                    if (!substring3.endsWith(".anr.xcrash")) {
                        return;
                    }
                    if (TextUtils.isEmpty(str5)) {
                        map.put("Crash type", LogType.ANR_TYPE);
                    }
                    substring = substring3.substring(0, substring3.length() - 11);
                }
                if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                    Matcher matcher = e.matcher(substring);
                    if (matcher.find() && matcher.groupCount() == 3) {
                        if (TextUtils.isEmpty(str2)) {
                            map.put("Start time", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US).format(new Date(Long.parseLong(matcher.group(1), 10) / 1000)));
                        }
                        if (TextUtils.isEmpty(str3)) {
                            map.put("App version", matcher.group(2));
                        }
                        if (TextUtils.isEmpty(str4)) {
                            map.put("pname", matcher.group(3));
                        }
                    }
                }
            }
        }
    }

    private static String a(BufferedReader bufferedReader) throws IOException {
        try {
            bufferedReader.mark(2);
            for (int i = 0; i < 2; i++) {
                try {
                    int read = bufferedReader.read();
                    if (read == -1) {
                        bufferedReader.reset();
                        return null;
                    }
                    if (read > 0) {
                        bufferedReader.reset();
                        return bufferedReader.readLine();
                    }
                } catch (Exception unused) {
                    bufferedReader.reset();
                    return bufferedReader.readLine();
                }
            }
            bufferedReader.reset();
            return null;
        } catch (Exception unused2) {
            return bufferedReader.readLine();
        }
    }

    private static void a(Map<String, String> map, BufferedReader bufferedReader, boolean z) throws IOException {
        int i;
        StringBuilder sb = new StringBuilder();
        a aVar = a.UNKNOWN;
        String a2 = z ? a(bufferedReader) : bufferedReader.readLine();
        int i2 = 1;
        int i3 = a2 == null ? 1 : 0;
        String str = null;
        String str2 = "";
        boolean z2 = false;
        boolean z3 = false;
        while (i3 == 0) {
            String a3 = z ? a(bufferedReader) : bufferedReader.readLine();
            int i4 = a3 == null ? i2 : 0;
            int i5 = AnonymousClass1.f1578a[aVar.ordinal()];
            if (i5 != i2) {
                if (i5 == 2) {
                    if (a2.startsWith("pid: ")) {
                        Matcher matcher = b.matcher(a2);
                        if (matcher.find() && matcher.groupCount() == 4) {
                            a(map, "pname", matcher.group(4));
                        } else {
                            Matcher matcher2 = c.matcher(a2);
                            if (matcher2.find() && matcher2.groupCount() == 2) {
                                a(map, "pname", matcher2.group(2));
                            }
                        }
                    } else if (!a2.startsWith("signal ")) {
                        Matcher matcher3 = f1577a.matcher(a2);
                        if (matcher3.find() && matcher3.groupCount() == 2 && f.contains(matcher3.group(1))) {
                            a(map, matcher3.group(1), matcher3.group(2));
                        }
                    }
                    if (a3 != null && (a3.startsWith("    r0 ") || a3.startsWith("    x0 ") || a3.startsWith("    eax ") || a3.startsWith("    rax "))) {
                        aVar = a.SECTION;
                        str = "registers";
                        str2 = "";
                        z2 = true;
                        z3 = false;
                    }
                    if (a3 == null || a3.isEmpty()) {
                        aVar = a.UNKNOWN;
                    }
                } else if (i5 == 3) {
                    if (!a2.equals(str2) && i4 == 0) {
                        if (z2) {
                            if (str.equals("java stacktrace") && a2.startsWith(PPSLabelView.Code)) {
                                a2 = a2.trim();
                            } else if (a2.startsWith("    ")) {
                                a2 = a2.substring(4);
                            }
                        }
                        sb.append(a2);
                        sb.append('\n');
                    } else {
                        if (h.contains(str) && sb.length() > 0 && sb.charAt(sb.length() - 1) == '\n') {
                            sb.deleteCharAt(sb.length() - 1);
                        }
                        a(map, str, sb.toString(), z3);
                        sb.setLength(0);
                        aVar = a.UNKNOWN;
                    }
                }
            } else if (a2.equals("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***")) {
                aVar = a.HEAD;
            } else {
                if (a2.equals("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---")) {
                    aVar = a.SECTION;
                    sb.append(a2);
                    sb.append('\n');
                    str2 = "+++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++";
                    i = 1;
                    z2 = false;
                    z3 = false;
                } else {
                    i = 1;
                    if (a2.length() > 1 && a2.endsWith(":")) {
                        aVar = a.SECTION;
                        String substring = a2.substring(0, a2.length() - 1);
                        if (g.contains(substring)) {
                            z2 = substring.equals("backtrace") || substring.equals("java stacktrace") || substring.equals("xcrash error debug");
                            z3 = substring.equals("xcrash error");
                        } else if (!substring.equals("meminfo") && !substring.startsWith("memory near ")) {
                            str = substring;
                            str2 = "";
                            z2 = false;
                            z3 = false;
                            i2 = i;
                            a2 = a3;
                            i3 = i4;
                        }
                        str = substring;
                        str2 = "";
                        i2 = i;
                        a2 = a3;
                        i3 = i4;
                    }
                }
                i2 = i;
                a2 = a3;
                i3 = i4;
            }
            i = 1;
            i2 = i;
            a2 = a3;
            i3 = i4;
        }
    }

    private static void a(Map<String, String> map, String str, String str2) {
        a(map, str, str2, false);
    }

    private static void a(Map<String, String> map, String str, String str2, boolean z) {
        if (str == null || str.isEmpty() || str2 == null) {
            return;
        }
        String str3 = map.get(str);
        if (!z) {
            if (str3 == null || (str3.isEmpty() && !str2.isEmpty())) {
                map.put(str, str2);
                return;
            }
            return;
        }
        if (str3 != null) {
            str2 = str3 + str2;
        }
        map.put(str, str2);
    }
}
