package com.byazt.uk;

import android.content.Context;
import com.byazt.hd.ax;
import com.byazt.hd.q;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.iv.v;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile boolean st = false;

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix() {
        mi.ix(new lg("fetch_lg_command") { // from class: com.byazt.uk.st.2
            @Override // java.lang.Runnable
            public void run() {
                l.ix();
            }
        });
    }

    public static void k(String str, String str2) {
        if (st) {
            l.k(str, str2);
        }
    }

    public static void l(String str, String str2) {
        if (st) {
            l.l(str, str2);
        }
    }

    public static void ix(String str, String str2) {
        if (st) {
            l.ix(str, str2);
        }
    }

    private static void st(Context context, ix ixVar) {
        if (ixVar != null && com.byazt.br.ix.st == null && q.st(jf.getContext()) && ixVar.k()) {
            String path = com.byazt.nt.ix.ix(context).getPath();
            String file = com.byazt.nt.ix.st(context).toString();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("buffer_dir_path", path + "/aa");
                jSONObject.putOpt("log_dir_path", file + "/aa");
                Boolean bool = Boolean.TRUE;
                jSONObject.putOpt("compress", bool);
                jSONObject.putOpt("encrypt", bool);
                jSONObject.putOpt("level", Integer.valueOf(ixVar.st()));
                jSONObject.putOpt("log_file_exp_days", Integer.valueOf(ixVar.ix()));
                jSONObject.putOpt("max_dir_size", Integer.valueOf(ixVar.l() * 1048576));
                jSONObject.putOpt("per_size", 2097152);
                jSONObject.putOpt("offload_main_write", bool);
                if (!l.st(context, jSONObject)) {
                    ax.k("ACL", "init failed");
                    return;
                }
                ax.st(new eb());
                l.st(context, "3892", v.iy());
                l.st("mon.zijieapi.com");
                st = true;
                l.l();
            } catch (JSONException e) {
                ax.k("ACL", "init failed:" + e.getMessage());
            }
        }
    }

    public static void ix(String str, String str2, Throwable th) {
        if (st) {
            l.ix(str, str2, th);
        }
    }

    public static void st(ix ixVar) {
        if (!st) {
            st(jf.getContext(), ixVar);
        } else if (ixVar != null && ixVar.k()) {
            l.st(ixVar.st());
            com.byazt.hd.lg.st().postDelayed(new Runnable() { // from class: com.byazt.uk.st.1
                @Override // java.lang.Runnable
                public void run() {
                    st.ix();
                }
            }, 5000L);
        } else {
            l.st();
        }
    }

    public static void st(String str, String str2) {
        if (st) {
            l.st(str, str2);
        }
    }

    public static void st(String str, String str2, Throwable th) {
        if (st) {
            l.st(str, str2, th);
        }
    }

    public static void st(String str, Throwable th) {
        if (st) {
            l.st(str, th);
        }
    }
}
