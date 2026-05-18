package com.byazt.eb;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.iv.sl;
import com.byazt.iv.v;
import com.byazt.iv.z;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class l {
    public static volatile l ix;
    public volatile boolean dm;
    public SharedPreferences m;
    public AtomicBoolean st = new AtomicBoolean(false);
    public AtomicBoolean l = new AtomicBoolean(false);
    public AtomicInteger k = new AtomicInteger(Integer.MAX_VALUE);
    public AtomicInteger eb = new AtomicInteger(Integer.MAX_VALUE);
    public volatile String re = null;
    public AtomicInteger mi = new AtomicInteger(Integer.MAX_VALUE);
    public AtomicInteger lg = new AtomicInteger(Integer.MAX_VALUE);
    public AtomicInteger v = new AtomicInteger(Integer.MAX_VALUE);
    public AtomicInteger sl = new AtomicInteger(Integer.MAX_VALUE);

    private l() {
    }

    private void ax() {
        com.byazt.ixa.st stVar = new com.byazt.ixa.st();
        v.ix(stVar);
        v.st();
        v.k(stVar);
        v.st(stVar);
        v.eb(stVar);
        v.l(stVar);
        v.k();
    }

    private SharedPreferences sl() {
        return com.byazt.nt.ix.ix(jf.getContext(), "sp_bidding_opt_libra", 0);
    }

    private boolean st(int i, int i2) {
        if (i2 == 0) {
            return false;
        }
        if (i2 == 1) {
            return true;
        }
        return i2 == 3 && i != 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        boolean l = l();
        if (l) {
            com.byazt.yd.k.k();
            k.st();
            ix.st();
        }
        try {
            if (!com.byazt.kb.st.l()) {
                String st = st("/api/ad/union/ping");
                if (!TextUtils.isEmpty(st)) {
                    com.byazt.rf.l l2 = com.byazt.xn.eb.st().ix().l();
                    l2.st(st);
                    l2.st(new com.byazt.ng.st() { // from class: com.byazt.eb.l.2
                        @Override // com.byazt.ng.st
                        public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                        }

                        @Override // com.byazt.ng.st
                        public void st(com.byazt.rf.k kVar, IOException iOException) {
                        }
                    });
                }
            }
        } catch (Throwable unused) {
        }
        if (l) {
            sl.st(3, false);
            st.st(jf.getContext(), 3);
            int i = com.byazt.zc.k.st;
            com.byazt.br.ix ixVar = com.byazt.br.ix.st;
            ax();
            z.st(259200000L);
        }
    }

    public boolean dm() {
        try {
            if (this.v.get() == Integer.MAX_VALUE) {
                if (this.st.get()) {
                    this.v.set(com.byazt.xz.ix.st("sp_bidding_opt_libra", "_use_pl_", 0));
                } else {
                    if (this.m == null) {
                        this.m = sl();
                    }
                    this.v.set(this.m.getInt("_use_pl_", 0));
                }
            }
        } catch (Throwable unused) {
        }
        return this.v.get() == 1;
    }

    public int eb() {
        try {
            if (this.eb.get() == Integer.MAX_VALUE) {
                if (this.st.get()) {
                    this.eb.set(com.byazt.xz.ix.st("sp_bidding_opt_libra", "key_net_queue_limit", 7));
                } else {
                    if (this.m == null) {
                        this.m = sl();
                    }
                    this.eb.set(this.m.getInt("key_net_queue_limit", 7));
                }
            }
            return this.eb.get();
        } catch (Throwable unused) {
            return 7;
        }
    }

    public String k() {
        try {
            if (TextUtils.isEmpty(this.re)) {
                if (this.st.get()) {
                    this.re = com.byazt.xz.ix.ix("sp_bidding_opt_libra", "key_url_ads", "api-access.pangolin-sdk-toutiao.com");
                } else {
                    if (this.m == null) {
                        this.m = sl();
                    }
                    this.re = this.m.getString("key_url_ads", "api-access.pangolin-sdk-toutiao.com");
                }
            }
        } catch (Throwable unused) {
        }
        this.re = TextUtils.isEmpty(this.re) ? "api-access.pangolin-sdk-toutiao.com" : this.re;
        return this.re;
    }

    public boolean l() {
        try {
            if (this.k.get() == Integer.MAX_VALUE) {
                if (this.st.get()) {
                    this.k.set(com.byazt.xz.ix.st("sp_bidding_opt_libra", "key_req_body_opt", 1));
                } else {
                    if (this.m == null) {
                        this.m = sl();
                    }
                    this.k.set(this.m.getInt("key_req_body_opt", 1));
                }
            }
        } catch (Throwable unused) {
        }
        return this.k.get() == 1;
    }

    public boolean lg() {
        try {
            if (this.sl.get() == Integer.MAX_VALUE) {
                if (this.st.get()) {
                    this.sl.set(com.byazt.xz.ix.st("sp_bidding_opt_libra", "boost_save_config", 0));
                } else {
                    if (this.m == null) {
                        this.m = sl();
                    }
                    this.sl.set(this.m.getInt("boost_save_config", 0));
                }
            }
            return this.sl.get() == 1;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void m() {
        try {
            com.byazt.xz.ix.st("sp_bidding_opt_libra");
            SharedPreferences.Editor edit = sl().edit();
            edit.clear();
            edit.apply();
            this.k.set(0);
            this.eb.set(7);
            this.lg.set(0);
        } catch (Throwable unused) {
        }
    }

    public int mi() {
        try {
            if (this.lg.get() == Integer.MAX_VALUE) {
                if (this.st.get()) {
                    this.lg.set(com.byazt.xz.ix.st("sp_bidding_opt_libra", "key_req_build_opt", 1));
                } else {
                    if (this.m == null) {
                        this.m = sl();
                    }
                    this.lg.set(this.m.getInt("key_req_build_opt", 1));
                }
            }
            return this.lg.get();
        } catch (Exception unused) {
            return 0;
        }
    }

    public int re() {
        try {
            if (this.mi.get() == Integer.MAX_VALUE) {
                if (this.st.get()) {
                    this.mi.set(com.byazt.xz.ix.st("sp_bidding_opt_libra", "key_network_module", 1));
                } else {
                    if (this.m == null) {
                        this.m = sl();
                    }
                    this.mi.set(this.m.getInt("key_network_module", 1));
                }
            }
            return this.mi.get();
        } catch (Throwable unused) {
            return 1;
        }
    }

    public void v() {
        mi.st(new lg("advance_init_rb") { // from class: com.byazt.eb.l.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (l.this.l.get()) {
                        return;
                    }
                    l.this.l.set(true);
                    l.this.t();
                } catch (Throwable unused) {
                }
            }
        }, 10);
    }

    public boolean ix() {
        if (!this.dm) {
            this.st.set(com.byazt.xz.ix.st("sp_bidding_opt_libra", "key_support_multiprocess", 2) == 1);
            this.dm = true;
        }
        return this.st.get();
    }

    public static l st() {
        if (ix == null) {
            synchronized (l.class) {
                try {
                    if (ix == null) {
                        ix = new l();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public void st(boolean z) {
        this.st.set(z);
        if (z) {
            st("key_support_multiprocess", 1);
        }
    }

    private void st(String str, int i) {
        try {
            if (this.st.get()) {
                com.byazt.xz.ix.st("sp_bidding_opt_libra", str, Integer.valueOf(i));
                return;
            }
            if (this.m == null) {
                this.m = sl();
            }
            SharedPreferences.Editor edit = this.m.edit();
            edit.putInt(str, i);
            edit.apply();
        } catch (Throwable unused) {
        }
    }

    private void st(String str, String str2) {
        try {
            if (this.st.get()) {
                com.byazt.xz.ix.st("sp_bidding_opt_libra", str, str2);
                return;
            }
            if (this.m == null) {
                this.m = sl();
            }
            SharedPreferences.Editor edit = this.m.edit();
            edit.putString(str, str2);
            edit.apply();
        } catch (Throwable unused) {
        }
    }

    public static String st(String str) {
        String k = st().k();
        if (TextUtils.isEmpty(k)) {
            return null;
        }
        return String.format("https://%s%s", k, str);
    }

    public void st(JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("ads_url", "api-access.pangolin-sdk-toutiao.com");
            this.re = optString;
            JSONObject optJSONObject = jSONObject.optJSONObject("app_common_config");
            if (optJSONObject == null) {
                if (com.byazt.kb.st.re()) {
                    return;
                }
                st("key_url_ads", optString);
                return;
            }
            int optInt = optJSONObject.optInt("network_module", 1);
            int optInt2 = optJSONObject.optInt("if_req_body_opt", 1);
            this.k.set(optInt2);
            int optInt3 = optJSONObject.optInt("net_queue_limit", 7);
            this.eb.set(optInt3);
            int optInt4 = optJSONObject.optInt("req_build_opt", 0);
            this.lg.set(optInt4);
            boolean optBoolean = optJSONObject.optBoolean("_use_pl_", false);
            int optInt5 = optJSONObject.optInt("boost_save_config", 0);
            this.sl.set(optInt5);
            if (com.byazt.kb.st.re()) {
                return;
            }
            if (this.st.get()) {
                try {
                    com.byazt.xz.ix.st("sp_bidding_opt_libra", "key_network_module", Integer.valueOf(optInt));
                    com.byazt.xz.ix.st("sp_bidding_opt_libra", "key_req_body_opt", Integer.valueOf(optInt2));
                    com.byazt.xz.ix.st("sp_bidding_opt_libra", "key_net_queue_limit", Integer.valueOf(optInt3));
                    com.byazt.xz.ix.st("sp_bidding_opt_libra", "key_req_build_opt", Integer.valueOf(optInt4));
                    com.byazt.xz.ix.st("sp_bidding_opt_libra", "_use_pl_", Integer.valueOf(optBoolean ? 1 : 0));
                    com.byazt.xz.ix.st("sp_bidding_opt_libra", "key_url_ads", optString);
                    com.byazt.xz.ix.st("sp_bidding_opt_libra", "boost_save_config", Integer.valueOf(optInt5));
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            if (this.m == null) {
                this.m = sl();
            }
            SharedPreferences.Editor edit = this.m.edit();
            edit.putInt("key_network_module", optInt);
            edit.putInt("key_req_body_opt", optInt2);
            edit.putInt("key_net_queue_limit", optInt3);
            edit.putInt("key_req_build_opt", optInt4);
            edit.putInt("_use_pl_", optBoolean ? 1 : 0);
            edit.putString("key_url_ads", optString);
            edit.putInt("boost_save_config", optInt5);
            edit.commit();
        } catch (Throwable unused2) {
        }
    }

    public boolean st(int i) {
        if (i <= 0) {
            return false;
        }
        return st(i, mi());
    }
}
