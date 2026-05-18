package com.byazt.mu;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.app.NotificationCompat;
import com.amap.api.services.district.DistrictSearchQuery;
import com.byazt.eb.k;
import com.byazt.hd.lg;
import com.byazt.iv.q;
import com.byazt.iv.uh;
import com.byazt.tmb.wg;
import com.byazt.ue.ix;
import com.byazt.ue.l;
import com.opos.acs.st.utils.ErrorContants;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1394, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile st st;
    public static final List<String> t = Arrays.asList("-10001", "-10008", "103111", "105002", "-5", ErrorContants.NET_NO_CALLBACK, "-15", "-10", "-11");
    public String[] dm;
    public final k eb;
    public final Context ix;
    public final wg k;
    public final l l;
    public final AtomicBoolean mi = new AtomicBoolean(false);
    public long lg = 0;
    public long m = 0;
    public long v = 0;
    public long sl = 0;
    public boolean re = true;

    private st(Context context) {
        this.ix = context;
        this.l = l.st(context);
        k st2 = k.st();
        this.eb = st2;
        if (st2 == null) {
            this.k = new wg("", "-1", "", "");
            return;
        }
        String l = st2.l("cr", 3300000L);
        if (TextUtils.isEmpty(l)) {
            this.k = new wg("", "", "", "");
        } else {
            this.k = new wg(st2.l("vd", st(l)), st2.l(NotificationCompat.CATEGORY_ERROR, st(l)), st2.l("tk", st(l)), st2.l("cr", st(l)));
        }
        l();
    }

    private boolean ix() {
        k kVar = this.eb;
        if (kVar != null) {
            String l = kVar.l("cr", 3300000L);
            if (!TextUtils.isEmpty(l) && !TextUtils.isEmpty(this.eb.l("tk", st(l)))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        this.mi.set(false);
        this.l.ix();
    }

    private void l() {
        k kVar = this.eb;
        if (kVar != null) {
            this.m = kVar.ix("uni_fir_ts", 0L);
            if (uh.st(System.currentTimeMillis(), this.m)) {
                this.v = this.eb.ix("uni_times", 0L);
                this.sl = this.eb.ix("uni_ts", 0L);
            } else {
                this.v = 0L;
                this.sl = 0L;
            }
        }
    }

    private long st(String str) {
        String str2;
        switch (str.hashCode()) {
            case 49:
                str2 = "1";
                break;
            case 50:
                return str.equals("2") ? 50000L : 3300000L;
            case 51:
                str2 = "3";
                break;
            default:
                return 3300000L;
        }
        str.equals(str2);
        return 3300000L;
    }

    public static st st(Context context) {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st(context);
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public wg st() {
        if (!ix() && this.re) {
            if (!this.mi.compareAndSet(false, true)) {
                return this.k;
            }
            lg.st().post(new Runnable() { // from class: com.byazt.mu.st.1
                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code restructure failed: missing block: B:43:0x0084, code lost:
                
                    if (r12.equals("2") == false) goto L14;
                 */
                /* JADX WARN: Removed duplicated region for block: B:10:0x00cf  */
                /* JADX WARN: Removed duplicated region for block: B:13:0x00e2  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() {
                    /*
                        Method dump skipped, instructions count: 294
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.byazt.mu.st.AnonymousClass1.run():void");
                }
            });
            return this.k;
        }
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010b A[EDGE_INSN: B:55:0x010b->B:44:0x010b BREAK  A[LOOP:0: B:2:0x0007->B:53:0x0007], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(android.net.Network r16, java.util.List<java.lang.String> r17) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.mu.st.st(android.net.Network, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00f0 A[Catch: Exception -> 0x0112, TryCatch #0 {Exception -> 0x0112, blocks: (B:12:0x0025, B:13:0x002c, B:21:0x00e7, B:23:0x00f0, B:25:0x00f6, B:30:0x0058, B:32:0x005e, B:33:0x0064, B:35:0x006a, B:37:0x0074, B:39:0x008d, B:40:0x0090, B:42:0x0094, B:45:0x009a, B:47:0x00aa, B:50:0x00ca, B:52:0x00de, B:54:0x0030, B:57:0x003a, B:60:0x0044), top: B:11:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(android.net.Network r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.mu.st.st(android.net.Network, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    private Pair<String, String> st(Network network, String str, String str2, String str3) {
        String str4;
        JSONObject st2 = ix.st(network, str, null);
        try {
            if (st2 == null) {
                this.k.st(str3, "6", "", str2);
                return new Pair<>("6", "");
            }
            String string = st2.has("err_code") ? st2.getString("err_code") : "6";
            if (this.dm == null || System.currentTimeMillis() - this.lg > 3600000) {
                this.dm = q.re();
                this.lg = System.currentTimeMillis();
            }
            String[] strArr = this.dm;
            if (strArr.length == 2 && !TextUtils.isEmpty(strArr[1])) {
                this.k.st(this.dm[1]);
            }
            if (st2.has(DistrictSearchQuery.KEYWORDS_PROVINCE)) {
                this.k.ix(st2.getString(DistrictSearchQuery.KEYWORDS_PROVINCE));
            }
            if (!st2.has("code")) {
                str4 = "";
            } else {
                string = "0";
                str4 = st2.getString("code");
            }
            return new Pair<>(string, str4);
        } catch (Throwable unused) {
            return new Pair<>("6", "");
        }
    }
}
