package com.byazt.pt;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.q;
import com.byazt.tmb.zw;
import com.byazt.zc.dm;
import com.byazt.zc.k;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 2134, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public String st = "";

    public st st(String str) {
        this.st = str;
        return this;
    }

    public void st(final Context context, final zw zwVar) {
        if (zwVar == null || zwVar.ps() == null || TextUtils.isEmpty(zwVar.ps().ix())) {
            return;
        }
        q.re().postDelayed(new Runnable() { // from class: com.byazt.pt.st.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
                    intent.setData(Uri.parse(zwVar.ps().ix()));
                    intent.addFlags(268435456);
                    if (com.byazt.hd.ix.st(context, intent, null, TextUtils.equals("main", UMModuleRegister.INNER))) {
                        k.st(zwVar, st.this.st, "deeplink_success_realtime", (Throwable) null);
                    } else {
                        k.st(zwVar, st.this.st, "deeplink_fail_realtime", (Throwable) null);
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put("source", "LiveDoubleOpenProcessor");
                    k.dm(zwVar, st.this.st, "open_url_app", hashMap);
                    dm.st().st(zwVar, st.this.st, false, false);
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        }, 50L);
    }
}
