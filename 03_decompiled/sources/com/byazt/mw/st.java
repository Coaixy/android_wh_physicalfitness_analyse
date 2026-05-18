package com.byazt.mw;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hmk.k;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.iv.c;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.volcengine.mobsecBiz.metasec.listener.PglITokenObserver;
import com.volcengine.mobsecBiz.metasec.ml.PglMSConfig;
import com.volcengine.mobsecBiz.metasec.ml.PglMSManager;
import com.volcengine.mobsecBiz.metasec.ml.PglMSManagerUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LATENCYTIME, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile k lg = null;
    public static volatile String re = "";
    public static volatile st st;
    public volatile int dm;
    public volatile String eb;
    public PglMSManager ix;
    public final String k;
    public volatile boolean l;
    public final AtomicBoolean mi = new AtomicBoolean(false);

    private st(String str) {
        this.dm = 99999;
        String i = dm.iy().i();
        com.byazt.cy.k f = dm.iy().f();
        if (f != null) {
            if (!f.l() || !f.k() || !f.eb()) {
                this.dm = 290;
            }
            if (z.k >= 4600 && !f.re()) {
                this.dm = 290;
            }
        }
        this.eb = null;
        this.k = i;
        this.l = eb(str);
    }

    private boolean eb(String str) {
        try {
            Context context = jf.getContext();
            PglMSConfig.Builder builder = new PglMSConfig.Builder("1371", this.k, "THYFfhd167Y/Etj/JFI+OYhGnAsIhCvIXKQbbKuslfRMO6XQmCuZImqOyljyF6dQ900Hy8ecQzUcHu72ks7Xvvncqt7BZjf4VSth/OzZbJlDJqtayy2lcb5mqCQUzE5fIvFXAZkyxl+SRzGnzUojBcyqITZ3bGRvteMi+qu/15oKM3BWY0IDJ9Ry5FUGfzt+FyCqvZI8PFQNAzvZXcWHlJoRXydZUjUbtEy/AFUvusIO1HDx", this.dm);
            builder.addDataObserver(new PglITokenObserver() { // from class: com.byazt.mw.st.1
                @Override // com.volcengine.mobsecBiz.metasec.listener.PglITokenObserver
                public void onTokenLoaded(String str2) {
                    String unused = st.re = str2;
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    com.byazt.eb.k.st().ek(str2);
                }
            });
            if (!dm.iy().dm()) {
                builder.addAdvanceInfo("kOA1", "1");
            } else if (!dm.iy().v()) {
                builder.setOaid(str);
            }
            if (!dm.iy().eb()) {
                builder.addAdvanceInfo("kS1", "1");
            }
            if (!dm.iy().sl()) {
                builder.addAdvanceInfo("kDisableBlueToothCollection", "1");
            }
            if (!dm.iy().ax()) {
                builder.addAdvanceInfo("kDisableIpCollection", "1");
            }
            com.byazt.cy.k f = dm.iy().f();
            if (f != null && !f.ix()) {
                builder.addAdvanceInfo("kDisableAppListCollection", "1");
                builder.addAdvanceInfo("kDisableImeListCollection", "1");
            }
            PglMSManagerUtils.init(context, builder.setDeviceID(this.eb).setClientType(1).build());
            PglMSManagerUtils.initToken("1371");
            l();
            return true;
        } catch (Throwable th) {
            ax.ix("MSSdkImpl", "appid 为空，初始化失败！", th);
            return false;
        }
    }

    private static st k(String str) {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st(str);
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public static st st() {
        return st;
    }

    public void ix(String str) {
        if (this.l) {
            l();
            PglMSManager pglMSManager = this.ix;
            if (pglMSManager != null) {
                pglMSManager.report(str);
            }
        }
    }

    private void l() {
        if (this.ix == null) {
            this.ix = PglMSManagerUtils.get("1371");
        }
    }

    public void st(String str) {
        if (this.l) {
            l();
            if (TextUtils.isEmpty(str) || str.equals(this.eb) || this.ix == null) {
                return;
            }
            this.eb = str;
            this.ix.setDeviceID(str);
        }
    }

    public static String ix() {
        if (TextUtils.isEmpty(re)) {
            re = com.byazt.eb.k.st().jf();
        }
        return re;
    }

    public Map<String, String> st(String str, byte[] bArr) {
        if (!this.l) {
            return new HashMap();
        }
        l();
        PglMSManager pglMSManager = this.ix;
        if (pglMSManager != null) {
            return pglMSManager.getFeatureHash(str, bArr);
        }
        return new HashMap();
    }

    public static void st(k kVar) {
        lg = kVar;
        st(true);
    }

    public static st st(boolean z) {
        if (dm.iy().m()) {
            if (lg != null) {
                if (st == null) {
                    return k(c.l(lg));
                }
                return st;
            }
            if (z) {
                return k("error");
            }
            return null;
        }
        return k(null);
    }
}
