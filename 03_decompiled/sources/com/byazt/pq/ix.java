package com.byazt.pq;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.iv.uh;
import com.byazt.sv.k;
import com.byazt.tmb.iy;
import com.byazt.tmb.zw;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 975, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends eb implements com.byazt.sv.k {
    public k.st gi;

    public ix(Context context, zw zwVar, String str) {
        super(context, zwVar, str);
    }

    @Override // com.byazt.pq.st, com.byazt.sv.l
    public void l() {
        super.l();
        this.gi = null;
    }

    @Override // com.byazt.sv.k
    public void st(k.st stVar) {
        this.gi = stVar;
    }

    @Override // com.byazt.pq.st
    public boolean v() {
        if (this.l.ps() == null) {
            return false;
        }
        String ix = this.l.ps().ix();
        if (!TextUtils.isEmpty(ix)) {
            iy.st((String) null);
            Uri parse = Uri.parse(ix);
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.setData(parse);
            uh.l(intent);
            if (this.ek) {
                com.byazt.zc.k.ix(this.l, this.k, "lp_open_dpl", st(ix));
            }
            try {
                Context context = getContext();
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                if (!st(this.k, "open_url_app", this.l)) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("source", "AndroidRDMLicManager");
                    com.byazt.zc.k.dm(this.l, this.k, "open_url_app", hashMap);
                }
                uh.st(this.ek, this.l, this.k, mi());
                com.byazt.hd.ix.startActivity(context, intent, TextUtils.equals("main", UMModuleRegister.INNER));
                com.byazt.zc.dm.st().st(this.l, this.k, this.ek, mi());
                if (this.ek) {
                    com.byazt.zc.k.l(this.l, this.k, "lp_openurl");
                    com.byazt.zc.k.st(this.l, this.k, "lp_deeplink_success_realtime", (Throwable) null);
                } else {
                    com.byazt.zc.k.st(this.l, this.k, "deeplink_success_realtime", (Throwable) null);
                }
                return true;
            } catch (Throwable th) {
                com.byazt.zc.k.l(this.l, this.k, "open_fallback_download");
                if (this.ek) {
                    com.byazt.zc.k.l(this.l, this.k, "lp_openurl_failed");
                    st(this.l, this.k, "lp_deeplink_fail_realtime", th);
                } else {
                    st(this.l, this.k, "deeplink_fail_realtime", th);
                }
            }
        }
        if (this.eb.get() == 4 || this.eb.get() == 3) {
            return false;
        }
        if (this.mi && !this.re.get()) {
            return false;
        }
        this.mi = true;
        if (st(this.k, "open_fallback_url", this.l)) {
            return false;
        }
        com.byazt.zc.k.dm(this.l, this.k, "open_fallback_url", null);
        return false;
    }
}
