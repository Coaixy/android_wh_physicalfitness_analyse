package com.byazt.khm;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.iv.dw;
import com.byazt.iv.q;
import com.byazt.tmb.wg;
import com.kuaishou.weapon.p0.t;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1710, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static final st st = new st();
    public boolean dm;
    public int[] lg;
    public wg mi;
    public String ix = "";
    public String l = "";
    public String k = "";
    public String eb = "";
    public JSONArray re = new JSONArray();

    private st() {
    }

    private String ix() {
        String ix = q.ix();
        this.ix = ix;
        return ix;
    }

    private Long k() {
        long currentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        this.eb = String.valueOf(currentTimeMillis);
        return Long.valueOf(currentTimeMillis);
    }

    private Long l() {
        Long valueOf = Long.valueOf(new StatFs(Environment.getExternalStorageDirectory().getPath()).getTotalBytes());
        this.l = valueOf.toString();
        return valueOf;
    }

    public static st st() {
        return st;
    }

    private ActivityManager.MemoryInfo ix(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        this.k = String.valueOf(memoryInfo.totalMem);
        return memoryInfo;
    }

    public void st(Context context) {
        if (!jf.ix().f()) {
            this.dm = false;
            return;
        }
        if (this.dm) {
            return;
        }
        try {
            ix();
            k();
            l();
            ix(context);
            l(context);
            this.mi = dw.v();
            this.dm = true;
        } catch (Exception e) {
            ax.st(e);
        }
    }

    private JSONArray l(Context context) {
        JSONArray jSONArray = new JSONArray();
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("com.ss.android.ugc.aweme", "a");
            hashMap.put("com.ss.android.ugc.aweme.lite", "al");
            hashMap.put("com.dragon.read", t.k);
            hashMap.put("com.ss.android.article.news", "n");
            hashMap.put("com.ss.android.article.lite", "nl");
            PackageManager packageManager = context.getPackageManager();
            for (Map.Entry entry : hashMap.entrySet()) {
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo((String) entry.getKey(), 0);
                    long j = packageInfo.firstInstallTime;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("n", entry.getValue());
                    jSONObject.put("i", j);
                    if (TextUtils.equals((CharSequence) entry.getValue(), "a") || TextUtils.equals((CharSequence) entry.getValue(), "n")) {
                        jSONObject.put("u", packageInfo.lastUpdateTime);
                    }
                    jSONArray.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
            this.re = jSONArray;
        } catch (Throwable unused2) {
        }
        return jSONArray;
    }

    public void st(wg wgVar) {
        this.mi = wgVar;
    }

    public void st(int[] iArr) {
        this.lg = iArr;
    }

    public void st(JSONObject jSONObject) {
        if (jf.ix().f()) {
            try {
                wg wgVar = this.mi;
                if (wgVar != null) {
                    JSONObject l = wgVar.l();
                    l.put("sl", 0);
                    jSONObject.put("u_t", l);
                }
                jSONObject.put("boot_time_sec", this.eb);
                jSONObject.put("memory", this.k);
                jSONObject.put("disk", this.l);
                jSONObject.put("client_tun", this.ix);
                jSONObject.put("pkg_info", this.re);
                int[] iArr = this.lg;
                if (iArr != null) {
                    jSONObject.put("inode", Arrays.toString(iArr));
                }
            } catch (Exception e) {
                ax.st(e);
            }
        }
    }
}
