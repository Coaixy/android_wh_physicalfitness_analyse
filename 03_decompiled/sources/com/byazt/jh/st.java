package com.byazt.jh;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.byazt.ad.ix;
import com.byazt.hv.jf;
import com.byazt.iv.uh;
import com.byazt.pw.BaseConstants;
import com.byazt.rf.l;
import com.byazt.vl.ax;
import com.byazt.xn.eb;
import com.byazt.zx.k;
import com.google.android.exoplayer2.ExoPlayer;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1107, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements ix {
    public static final FileFilter ix = new FileFilter() { // from class: com.byazt.jh.st.1
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i = 3; i < name.length(); i++) {
                if (!Character.isDigit(name.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
    };
    public static volatile st st;

    private void dm() {
        try {
            l l = eb.st().ix().l();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("os", "android");
            jSONObject.put("device_model", Build.MODEL);
            l.st(Uri.parse(uh.m("/api/ad/union/sdk/device_score")).buildUpon().appendQueryParameter("is_bidding", "1").appendQueryParameter(BaseConstants.EVENT_LABEL_EXTRA, com.byazt.hd.st.ix(jSONObject.toString())).toString());
            com.byazt.kf.ix st2 = l.st();
            if (st2 == null || !st2.lg()) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(st2.eb());
            if (jSONObject2.optInt("code") != 200) {
                st("bytebench_value", "-1.0");
                return;
            }
            double optDouble = jSONObject2.optDouble("score");
            st("bytebench_update_time", String.valueOf(System.currentTimeMillis()));
            st("bytebench_value", String.valueOf(optDouble));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("score", optDouble);
            ax.st().mi(jSONObject3);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("score", -1);
                ax.st().mi(jSONObject4);
            } catch (JSONException e2) {
                com.byazt.hd.ax.st(e2);
            }
        }
    }

    private static int ix(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                String readLine = bufferedReader.readLine();
                bufferedReader.close();
                int l = l(readLine);
                fileInputStream.close();
                return l;
            } finally {
            }
        } catch (IOException unused) {
            return -1;
        }
    }

    public static int k() {
        try {
            int ix2 = ix("/sys/devices/system/cpu/possible");
            if (ix2 == -1) {
                ix2 = ix("/sys/devices/system/cpu/present");
            }
            return ix2 == -1 ? new File("/sys/devices/system/cpu/").listFiles(ix).length : ix2;
        } catch (NullPointerException | SecurityException unused) {
            return -1;
        }
    }

    public static int l() {
        int i = -1;
        for (int i2 = 0; i2 < k(); i2++) {
            try {
                File file = new File("/sys/devices/system/cpu/cpu" + i2 + "/cpufreq/cpuinfo_max_freq");
                if (file.exists() && file.canRead()) {
                    byte[] bArr = new byte[128];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        fileInputStream.read(bArr);
                        int i3 = 0;
                        while (Character.isDigit(bArr[i3]) && i3 < 128) {
                            i3++;
                        }
                        int parseInt = Integer.parseInt(new String(bArr, 0, i3));
                        if (parseInt > i) {
                            i = parseInt;
                        }
                    } catch (NumberFormatException unused) {
                    } catch (Throwable th) {
                        fileInputStream.close();
                        throw th;
                    }
                    fileInputStream.close();
                }
            } catch (IOException unused2) {
                return -1;
            }
        }
        if (i == -1) {
            FileInputStream fileInputStream2 = new FileInputStream("/proc/cpuinfo");
            try {
                int st2 = st("cpu MHz", fileInputStream2) * 1000;
                if (st2 > i) {
                    i = st2;
                }
            } finally {
                fileInputStream2.close();
            }
        }
        return i;
    }

    private int lg() {
        int ix2 = ix(jf.getContext());
        int m = m();
        int i = 2;
        if (ix2 != 0 && ix2 != 1 && m != 0) {
            if (ix2 != 2 || m <= 0) {
                if (ix2 <= 2) {
                    i = -1000;
                } else if (m > 1) {
                    i = 0;
                }
            }
            i = 1;
        }
        st("ram_level", String.valueOf(ix2));
        st("cpu_level", String.valueOf(m));
        st("update_time", String.valueOf(System.currentTimeMillis()));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ram", ix2);
            jSONObject.put("cpu", m);
            jSONObject.put("level", i);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        ax.st().re(jSONObject);
        st(i);
        return i;
    }

    private static int m() {
        int l = l() / 1000;
        if (l <= 1600) {
            return 0;
        }
        if (l <= 2000) {
            return 1;
        }
        return l <= 2500 ? 2 : 3;
    }

    public static st st() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void eb() {
        if (jf.ix().ht() && re()) {
            lg();
        }
        if (jf.ix().ub() && mi()) {
            dm();
        }
    }

    public boolean mi() {
        String st2 = st("bytebench_update_time");
        return st2.isEmpty() || System.currentTimeMillis() - Long.parseLong(st2) >= 15552000000L;
    }

    public boolean re() {
        String st2 = st("update_time");
        return st2.isEmpty() || System.currentTimeMillis() - Long.parseLong(st2) >= 15552000000L;
    }

    @TargetApi(16)
    public static long st(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    private static int ix(Context context) {
        long st2 = st(context) / 1048576;
        if (st2 <= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            return 0;
        }
        if (st2 <= 3000) {
            return 1;
        }
        if (st2 <= 4000) {
            return 2;
        }
        return st2 <= 6000 ? 3 : 4;
    }

    @Override // com.byazt.ad.ix
    public String ix() {
        return "DeviceRate";
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0038, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int st(java.lang.String r6, java.io.FileInputStream r7) {
        /*
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r0 = new byte[r0]
            int r7 = r7.read(r0)     // Catch: java.lang.NumberFormatException -> L31 java.io.IOException -> L33
            r1 = 0
        L9:
            if (r1 >= r7) goto L3e
            r2 = r0[r1]     // Catch: java.lang.NumberFormatException -> L31 java.io.IOException -> L33
            r3 = 10
            if (r2 == r3) goto L13
            if (r1 != 0) goto L38
        L13:
            if (r2 != r3) goto L17
            int r1 = r1 + 1
        L17:
            r2 = r1
        L18:
            if (r2 >= r7) goto L38
            int r3 = r2 - r1
            r4 = r0[r2]     // Catch: java.lang.NumberFormatException -> L31 java.io.IOException -> L33
            char r5 = r6.charAt(r3)     // Catch: java.lang.NumberFormatException -> L31 java.io.IOException -> L33
            if (r4 != r5) goto L38
            int r4 = r6.length()     // Catch: java.lang.NumberFormatException -> L31 java.io.IOException -> L33
            int r4 = r4 + (-1)
            if (r3 != r4) goto L35
            int r6 = st(r0, r2)     // Catch: java.lang.NumberFormatException -> L31 java.io.IOException -> L33
            return r6
        L31:
            r6 = move-exception
            goto L3b
        L33:
            r6 = move-exception
            goto L3b
        L35:
            int r2 = r2 + 1
            goto L18
        L38:
            int r1 = r1 + 1
            goto L9
        L3b:
            com.byazt.hd.ax.st(r6)
        L3e:
            r6 = -1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.jh.st.st(java.lang.String, java.io.FileInputStream):int");
    }

    private static int l(String str) {
        if (str == null || !str.matches("0-[\\d]+$")) {
            return -1;
        }
        return Integer.valueOf(str.substring(2)).intValue() + 1;
    }

    private static int st(byte[] bArr, int i) {
        byte b;
        while (i < bArr.length && (b = bArr[i]) != 10) {
            if (Character.isDigit(b)) {
                int i2 = i + 1;
                while (i2 < bArr.length && Character.isDigit(bArr[i2])) {
                    i2++;
                }
                return Integer.parseInt(new String(bArr, 0, i, i2 - i));
            }
            i++;
        }
        return -1;
    }

    @Override // com.byazt.ad.ix
    public String st(String str) {
        return k.st(ix()).get(str, "");
    }

    @Override // com.byazt.ad.ix
    public void st(String str, String str2) {
        k.st(ix()).put(str, str2);
    }

    private void st(int i) {
        st("device_level", String.valueOf(i));
        com.byazt.eb.k.st().dm(i);
    }
}
