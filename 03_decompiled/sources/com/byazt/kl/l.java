package com.byazt.kl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.nt;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hd.qj;
import com.byazt.hv.f;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.iv.gu;
import com.byazt.iv.uh;
import com.byazt.iv.vr;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.bf;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1300, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends com.byazt.id.lg {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile l st;
    public AtomicBoolean eb;
    public final Context ix;
    public AtomicBoolean k;
    public final st l;
    public Comparator<JSONObject> mi;
    public volatile AtomicBoolean re;

    @com.byazt.od.st(st = {0, 1, 1300, 877})
    public static class ix {
        public static String st(String str) {
            byte[] bytes = str.getBytes();
            for (int i = 0; i < bytes.length; i++) {
                bytes[i] = (byte) (bytes[i] - 3);
            }
            return new String(bytes);
        }
    }

    private l() {
        super("ApplistHelper");
        this.k = new AtomicBoolean(false);
        this.eb = new AtomicBoolean(false);
        this.re = new AtomicBoolean(true);
        this.mi = new Comparator<JSONObject>() { // from class: com.byazt.kl.l.1
            @Override // java.util.Comparator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public int compare(JSONObject jSONObject, JSONObject jSONObject2) {
                return jSONObject.optString("package_name").compareTo(jSONObject2.optString("package_name"));
            }
        };
        Context context = jf.getContext();
        this.ix = context;
        this.l = new st(context);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!e.st(this.ix)) {
            this.k.set(false);
            return;
        }
        try {
            boolean l = this.l.l();
            this.re.set(false);
            if (l) {
                ix(ix(this.ix));
            } else {
                this.k.set(false);
            }
        } catch (Throwable th) {
            this.k.set(false);
            ax.ix("ApplistHelper", "upload sdk runnable error: ", th);
        }
    }

    @com.byazt.od.st(st = {0, 1, 1300, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public class st {
        public com.byazt.yk.l ix;

        public st(Context context) {
            try {
                this.ix = st(context);
            } catch (Throwable unused) {
            }
        }

        private com.byazt.yk.l st(Context context) {
            try {
                return vr.st("tt_sp_app_list");
            } catch (Exception e) {
                ax.st(e);
                return null;
            }
        }

        public String ix() {
            com.byazt.yk.l lVar = this.ix;
            return lVar == null ? "" : lVar.get("old_app_list", "");
        }

        public boolean l() {
            com.byazt.yk.l lVar = this.ix;
            return !uh.st(lVar != null ? lVar.get("day_update_time", 0L) : 0L, System.currentTimeMillis());
        }

        public void st(String str) {
            com.byazt.yk.l lVar;
            if (TextUtils.isEmpty(str) || (lVar = this.ix) == null) {
                return;
            }
            lVar.put("old_app_list", str);
        }

        public void st() {
            com.byazt.yk.l lVar = this.ix;
            if (lVar == null) {
                return;
            }
            lVar.put("day_update_time", System.currentTimeMillis());
        }
    }

    public static l st() {
        if (st == null) {
            synchronized (l.class) {
                try {
                    if (st == null) {
                        st = new l();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void ix() {
        if (uh.ix()) {
            this.eb.set(jf.ix().us() && com.byazt.hv.dm.iy().f().ix());
            if (dm.k() && this.re.get() && !this.k.get()) {
                this.k.set(true);
                try {
                    com.byazt.id.mi.st(this, 1);
                } catch (Throwable unused) {
                    this.k.set(false);
                }
            }
        }
    }

    public List<String> st(Context context) {
        List list;
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(com.byazt.hd.st.l(ix.st("6;37988e9g6h::3<4f9;g437;iei3:d66i5fd<9dde7;f579fUPZmGK\\lXZ2Szig5dHFs58}Sis:eU4fg3JFRho|eROK9Y8U2tY2yOyLKL7yl7YtV}meo.{v;:Oxm#h|Wyszi:Petp;UwqLh9NQq;XiZe3w9]dTjf|jsp}3X5\\dhKrjlho|4Wh4.\\o;vipTtn5oi[i8<tR#H{T7S.\\u5nNpQJV|7khNsW8iH[iLhey;PfqgLhff")));
            Object invoke = qj.st(jSONObject.optString("pn"), jSONObject.optString("m2"), Integer.TYPE).invoke(qj.st(jSONObject.optString("cn"), jSONObject.optString("m1"), new Class[0]).invoke(context, null), Integer.valueOf(jSONObject.optInt(nt.i)));
            if ((invoke instanceof List) && (list = (List) invoke) != null && !list.isEmpty()) {
                for (Object obj : list) {
                    if (obj instanceof PackageInfo) {
                        PackageInfo packageInfo = (PackageInfo) obj;
                        if (st(packageInfo) != 1) {
                            arrayList.add("unknown:" + packageInfo.packageName);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    private List<JSONObject> ix(Context context) {
        List list;
        ArrayList arrayList = new ArrayList();
        if (context == null || !this.eb.get() || (com.byazt.iv.qj.i() && Build.VERSION.SDK_INT >= 29)) {
            return arrayList;
        }
        try {
            JSONObject jSONObject = new JSONObject(com.byazt.hd.st.l(ix.st("6;37988e9g6h::3<4f9;g437;iei3:d66i5fd<9dde7;f579fUPZmGK\\lXZ2Szig5dHFs58}Sis:eU4fg3JFRho|eROK9Y8U2tY2yOyLKL7yl7YtV}meo.{v;:Oxm#h|Wyszi:Petp;UwqLh9NQq;XiZe3w9]dTjf|jsp}3X5\\dhKrjlho|4Wh4.\\o;vipTtn5oi[i8<tR#H{T7S.\\u5nNpQJV|7khNsW8iH[iLhey;PfqgLhff")));
            Object invoke = qj.st(jSONObject.optString("pn"), jSONObject.optString("m2"), Integer.TYPE).invoke(qj.st(jSONObject.optString("cn"), jSONObject.optString("m1"), new Class[0]).invoke(context, null), Integer.valueOf(jSONObject.optInt(nt.i)));
            if ((invoke instanceof List) && (list = (List) invoke) != null && !list.isEmpty()) {
                for (Object obj : list) {
                    if (obj instanceof PackageInfo) {
                        PackageInfo packageInfo = (PackageInfo) obj;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("package_name", packageInfo.packageName);
                        jSONObject2.put("first_install_time", packageInfo.firstInstallTime);
                        jSONObject2.put("last_update_time", packageInfo.lastUpdateTime);
                        jSONObject2.put(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, packageInfo.versionName);
                        jSONObject2.put("version_code", packageInfo.versionCode);
                        jSONObject2.put("app_name", "unknown");
                        jSONObject2.put("app_type", st(packageInfo));
                        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                        jSONObject2.put("apk_dir", applicationInfo != null ? applicationInfo.sourceDir : "unknown");
                        arrayList.add(jSONObject2);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    private int st(PackageInfo packageInfo) {
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo == null || (applicationInfo.flags & 1) == 1) {
            return 1;
        }
        if (String.valueOf(packageInfo.firstInstallTime).endsWith("000")) {
            return 2;
        }
        return 1 & packageInfo.applicationInfo.flags;
    }

    private boolean st(List<JSONObject> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Collections.sort(list, this.mi);
        String l = com.byazt.hd.st.l(this.l.ix());
        if (TextUtils.isEmpty(l)) {
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(l);
            int length = jSONArray.length();
            if (length != list.size()) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.getJSONObject(i));
            }
            Collections.sort(arrayList, this.mi);
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = list.get(i2);
                JSONObject jSONObject2 = (JSONObject) arrayList.get(i2);
                String optString = jSONObject.optString("package_name");
                String optString2 = jSONObject.optString("last_update_time");
                if (optString == null || optString2 == null || !optString.equals(jSONObject2.optString("package_name")) || !optString2.equals(jSONObject2.optString("last_update_time"))) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            ax.l("ApplistHelper", "is app change error: ", th);
            return true;
        }
    }

    private void ix(final List<JSONObject> list) {
        boolean st2 = st(list);
        JSONObject st3 = st(st2 ? list : new ArrayList<>(), jf.ix().sj(), jf.ix().tk());
        if (list != null) {
            list.size();
        }
        gu guVar = new gu(com.byazt.xn.eb.st().ix().re());
        guVar.st(uh.m("/api/ad/union/sdk/upload/app_info/"));
        guVar.l(st3, "applist");
        guVar.st(new com.byazt.ng.st() { // from class: com.byazt.kl.l.2
            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                if (ixVar == null || !ixVar.lg() || TextUtils.isEmpty(ixVar.eb())) {
                    l.this.re.set(true);
                } else {
                    try {
                        if ("20000".equals(new JSONObject(ixVar.eb()).optString("status"))) {
                            l.this.l.st();
                            l.this.l.st(com.byazt.hd.st.ix(new JSONArray((Collection) list).toString()));
                        }
                    } catch (JSONException e) {
                        ax.st(e);
                    }
                }
                l.this.k.set(false);
            }

            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, IOException iOException) {
                l.this.k.set(false);
                l.this.re.set(true);
            }
        });
    }

    private JSONObject st(List<JSONObject> list, List<String> list2, List<String> list3) {
        int i;
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            String dm = com.byazt.iv.v.dm();
            Object obj2 = "";
            if (TextUtils.isEmpty(dm)) {
                dm = "";
            }
            if (TextUtils.isEmpty(dm)) {
                i = -1;
                obj = "";
            } else {
                obj = dm;
                i = 1;
            }
            String l = com.byazt.iv.v.l(false);
            if (TextUtils.isEmpty(l)) {
                l = "";
            }
            if (i < 0 && !TextUtils.isEmpty(l)) {
                i = 4;
                obj = l;
            }
            String st2 = com.byazt.iv.v.st();
            if (TextUtils.isEmpty(st2)) {
                st2 = "";
            }
            String iy = com.byazt.iv.v.iy();
            if (!TextUtils.isEmpty(iy)) {
                obj2 = iy;
            }
            if (i < 0) {
                i = 3;
                obj = st2;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<JSONObject> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().optString("package_name"));
            }
            jSONObject.put("app_list", jSONArray);
            jSONObject.put(bf.D, new JSONArray((Collection) list));
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("device_id", obj);
            jSONObject.put("did", f.l());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("device_platform", "android");
            jSONObject.put("device_model", com.byazt.iv.v.ix());
            jSONObject.put("app_id", com.byazt.hv.dm.iy().i());
            jSONObject.put("app_list_type", 1);
            jSONObject.put("sdk_version", z.eb);
            jSONObject.put("device_id_type", i);
            jSONObject.put("imei", dm);
            jSONObject.put(a.hnadsw, l);
            jSONObject.put("applog_did", obj2);
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, st2);
            if (list2 != null && !list2.isEmpty()) {
                JSONArray jSONArray2 = new JSONArray();
                JSONArray jSONArray3 = new JSONArray();
                for (String str : list2) {
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            if (uh.st(str)) {
                                jSONArray2.put(str);
                            } else {
                                jSONArray3.put(str);
                            }
                        } catch (Throwable unused) {
                            jSONArray3.put(str);
                        }
                    }
                }
                jSONObject.put("have_applist", jSONArray2);
                jSONObject.put("no_applist", jSONArray3);
            }
            boolean u = jf.ix().u();
            jSONObject.put("scheme_get_type", !u ? 1 : 0);
            if (list3 != null && !list3.isEmpty() && u) {
                for (String str2 : list3) {
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            Uri parse = Uri.parse(str2);
                            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
                            intent.setData(parse);
                            uh.st(intent, true);
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
            Map<String, Boolean> st3 = com.byazt.iv.z.st(259200000L);
            if (st3 != null && st3.size() > 0) {
                JSONArray jSONArray4 = new JSONArray();
                JSONArray jSONArray5 = new JSONArray();
                for (Map.Entry<String, Boolean> entry : st3.entrySet()) {
                    if (entry.getValue().booleanValue()) {
                        jSONArray4.put(entry.getKey());
                    } else {
                        jSONArray5.put(entry.getKey());
                    }
                }
                jSONObject.put("scheme_success_list", jSONArray4);
                jSONObject.put("scheme_fail_list", jSONArray5);
            }
            List<String> st4 = uh.st();
            if (st4.size() > 0) {
                jSONObject.put("query_all_package", st4);
            }
        } catch (Exception unused3) {
        }
        return jSONObject;
    }
}
