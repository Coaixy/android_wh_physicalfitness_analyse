package com.byazt.aq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.byazt.be.eb;
import com.byazt.hd.ax;
import com.byazt.hd.mi;
import com.byazt.hv.jf;
import com.byazt.iv.x;
import com.byazt.nf.l;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.openalliance.ad.constant.ba;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;
import java.io.FileFilter;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 150, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile st st;
    public final Context ix;
    public long k;
    public final ix l;

    private st(Context context) {
        this.ix = context == null ? jf.getContext() : context.getApplicationContext();
        this.l = new ix();
    }

    public static st st() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st(jf.getContext());
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void ix() {
        File[] listFiles;
        eb.st(7).st();
        eb.st(8).st();
        File l = (("mounted".equals(l.st()) || !Environment.isExternalStorageRemovable()) && com.byazt.nt.ix.l(this.ix) != null) ? com.byazt.nt.ix.l(this.ix) : com.byazt.nt.ix.ix(this.ix);
        if (l == null || !l.exists() || !l.isDirectory() || (listFiles = l.listFiles(new FileFilter() { // from class: com.byazt.aq.st.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                if (file != null) {
                    return file.getName().contains("reward_video_cache");
                }
                return false;
            }
        })) == null || listFiles.length <= 0) {
            return;
        }
        for (File file : listFiles) {
            try {
                mi.l(file);
            } catch (Throwable unused) {
            }
        }
    }

    public String st(boolean z, String str) {
        long l = jf.ix().l(str);
        if (l > 0 && System.currentTimeMillis() - this.k < l) {
            return "1";
        }
        int i = z ? 7 : 8;
        zw ix = ix(z, str);
        if (ix == null) {
            return "0";
        }
        if (ix.uh() + ix.gi() < System.currentTimeMillis()) {
            eb.st(i).st(str);
            return "1";
        }
        JSONObject st2 = st(ix);
        if (st2 != null) {
            this.k = System.currentTimeMillis();
            return st2.toString();
        }
        return "0";
    }

    public void ix(com.byazt.cy.ix ixVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        st(ixVar, str);
    }

    public synchronized zw ix(boolean z, String str) {
        zw st2;
        try {
            if (z) {
                st2 = com.byazt.qo.mi.st().st(str, 0);
            } else {
                st2 = com.byazt.qo.ix.st().st(str, 0);
            }
            if (st2 == null) {
                return null;
            }
            if (x.l(st2)) {
                if (TextUtils.isEmpty(str) || !str.endsWith("again")) {
                    return st2;
                }
                return null;
            }
            if (com.byazt.sqp.st.st(st2)) {
                return st2;
            }
            if (ez.ek(st2) == null) {
                return null;
            }
            return st2;
        } catch (Throwable th) {
            throw th;
        }
    }

    private JSONObject st(zw zwVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("req_id", zwVar.y());
            jSONObject.put("aid", Long.valueOf(zwVar.bq()));
            jSONObject.put(ba.D, Long.valueOf(zwVar.yj()));
            jSONObject.put(OapsKey.KEY_PRICE, zwVar.yq());
            jSONObject.put("material_key", zwVar.by());
            jSONObject.put("s_send_ts", zwVar.uh());
            jSONObject.put("cache_time", zwVar.gi());
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, zwVar.qj());
            return jSONObject;
        } catch (JSONException e) {
            ax.st(e);
            return null;
        }
    }

    public void st(com.byazt.cy.ix ixVar, String str) {
        this.l.st(str, ixVar);
    }

    public com.byazt.cy.ix st(String str) {
        return this.l.st(str);
    }
}
