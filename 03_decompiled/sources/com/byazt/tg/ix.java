package com.byazt.tg;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 149, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static String ix;
    public static Map<String, Integer> l = new HashMap();
    public static String st;

    static {
        if (k.st()) {
            ix = Build.SUPPORTED_ABIS[0];
        } else {
            ix = Build.CPU_ABI;
        }
        l.put("arm64-v8a", 64);
        l.put("armeabi-v7a", 32);
        l.put("armeabi", 32);
        l.put("x86_64", 64);
        l.put("x86", 32);
        l.put("mips64", 64);
        l.put("mips", 32);
        st = ix();
    }

    private static String ix() {
        JSONObject l2 = l();
        String st2 = st(l2);
        return st2 == null ? ix(l2) : st2;
    }

    private static JSONObject l() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("primaryCpuAbi", "0");
            jSONObject.put("processMode", "0");
            jSONObject.put("supportedABI0", "0");
            jSONObject.put("matchCpuAbi", "0");
            jSONObject.put("defaultABI0", "0");
            jSONObject.put("defaultABI", "0");
            jSONObject.put("autoError", "0");
            jSONObject.put("manualError", "0");
        } catch (JSONException e) {
            ax.st(e);
        }
        return jSONObject;
    }

    private static Map<String, List<ZipEntry>> st(ZipFile zipFile) {
        String[] split;
        HashMap hashMap = new HashMap();
        Enumeration<? extends ZipEntry> entries = zipFile.entries();
        Pattern compile = Pattern.compile("^lib/[^/]+/lib[^/]+.so$");
        while (entries.hasMoreElements()) {
            ZipEntry nextElement = entries.nextElement();
            if (!nextElement.isDirectory() && compile.matcher(nextElement.getName()).matches() && (split = nextElement.getName().split(File.separator)) != null && split.length >= 2) {
                String str = split[split.length - 2];
                if (l.containsKey(str)) {
                    if (hashMap.get(str) == null) {
                        hashMap.put(str, new LinkedList());
                    }
                    ((List) hashMap.get(str)).add(nextElement);
                }
            }
        }
        ax.st("NativeLibHelper", "NativeLibHelper getAllSoZipEntries, zipFile=" + zipFile.getName() + ", soEntries=" + hashMap.toString());
        return hashMap;
    }

    private static String ix(JSONObject jSONObject) {
        HashSet hashSet;
        String[] strArr;
        try {
            Context context = jf.getContext();
            ZipFile zipFile = new ZipFile(new File(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.sourceDir));
            hashSet = new HashSet(st(zipFile).keySet());
            try {
                zipFile.close();
            } catch (IOException unused) {
                ax.ix("NativeLibHelper", "NativeLibHelper inferHostAbiManual, close sourceApkZipFile error!");
            }
            if (k.st()) {
                strArr = Build.SUPPORTED_ABIS;
            } else {
                strArr = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            }
        } catch (Throwable th) {
            ax.l("NativeLibHelper", "NativeLibHelper inferHostAbiManual failed!", th);
            st(jSONObject, "manualError", "1");
        }
        if (hashSet.isEmpty()) {
            ax.ix("NativeLibHelper", "NativeLibHelper inferHostAbiManual, host source apk .so is empty, use supportedABIs[0]=" + strArr[0]);
            st(jSONObject, "supportedABI0", strArr[0]);
            return strArr[0];
        }
        for (String str : strArr) {
            if (hashSet.contains(str)) {
                ax.ix("NativeLibHelper", "NativeLibHelper inferHostAbiManual, match cpuAbi=".concat(String.valueOf(str)));
                st(jSONObject, "matchCpuAbi", str);
                return str;
            }
        }
        if (k.st()) {
            String[] strArr2 = Build.SUPPORTED_ABIS;
            st(jSONObject, "defaultABI0", strArr2[0]);
            return strArr2[0];
        }
        String str2 = Build.CPU_ABI;
        st(jSONObject, "defaultABI", str2);
        return str2;
    }

    public static String st() {
        String str = st;
        if (str != null) {
            return str;
        }
        String ix2 = ix();
        st = ix2;
        return ix2;
    }

    private static String st(JSONObject jSONObject) {
        if (!k.st()) {
            return null;
        }
        try {
            String str = (String) st.st(jf.getContext().getApplicationInfo(), "primaryCpuAbi");
            ax.ix("NativeLibHelper", "NativeLibHelper inferHostAbiAuto, primaryCpuAbi=".concat(String.valueOf(str)));
            st(jSONObject, "primaryCpuAbi", str);
            if (str == null) {
                return null;
            }
            int i = 0;
            if (k.ix()) {
                try {
                    i = Process.is64Bit() ? 64 : 32;
                    ax.ix("NativeLibHelper", "NativeLibHelper inferHostAbiAuto, processMode=".concat(String.valueOf(i)));
                } catch (Exception unused) {
                    ax.ix("NativeLibHelper", "NativeLibHelper inferHostAbiAuto, processMode exception default=".concat(String.valueOf(i)));
                }
            } else {
                ax.ix("NativeLibHelper", "NativeLibHelper inferHostAbiAuto, processMode default=0");
            }
            st(jSONObject, "processMode", String.valueOf(i));
            if (i != 0) {
                if (l.get(str).intValue() != i) {
                    return null;
                }
                ax.ix("NativeLibHelper", "NativeLibHelper inferHostAbiAuto2, sHostAbi=".concat(str));
                return str;
            }
            ax.ix("NativeLibHelper", "NativeLibHelper inferHostAbiAuto1, sHostAbi=".concat(str));
            return str;
        } catch (Exception e) {
            ax.l("NativeLibHelper", "NativeLibHelper inferHostAbiAuto failed!", e);
            st(jSONObject, "autoError", "1");
            return null;
        }
    }

    private static void st(JSONObject jSONObject, String str, String str2) {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            ax.st(e);
        }
    }
}
