package com.byazt.ha;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.CountDownTimer;
import android.text.TextUtils;
import com.byazt.tmb.g;
import com.byazt.tmb.zw;
import com.byazt.wmm.AdBaseConstants;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 736, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class mi implements com.byazt.vma.st {
    public Context ix;
    public String k;
    public zw l;
    public com.byazt.tmb.eb st;

    public mi(com.byazt.tmb.eb ebVar, Context context) {
        this.st = ebVar;
        this.ix = context;
    }

    private void ix() {
        new CountDownTimer(3000L, 3000L) { // from class: com.byazt.ha.mi.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (com.byazt.hv.dm.iy() == null || com.byazt.hv.dm.iy().st()) {
                    mi.this.st(true);
                } else {
                    mi.this.st(false);
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }
        }.start();
    }

    public void st(zw zwVar) {
        this.l = zwVar;
    }

    public boolean ix(String str) {
        if (this.ix == null) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.setData(parse);
            intent.addFlags(268435456);
            intent.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, str);
            com.byazt.hd.ix.startActivity(this.ix, intent, TextUtils.equals("main", UMModuleRegister.INNER));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void st(String str) {
        this.k = str;
    }

    @Override // com.byazt.vma.st
    public boolean st(Map<String, Object> map) {
        return st();
    }

    private boolean st() {
        com.byazt.tmb.eb ebVar = this.st;
        if (ebVar == null) {
            return false;
        }
        String st = ebVar.st();
        if (g.mi(this.l) != 3 || TextUtils.isEmpty(st)) {
            return false;
        }
        boolean ix = ix(st);
        if (ix) {
            ix();
        } else {
            st(false);
        }
        return ix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(boolean z) {
        if (z) {
            com.byazt.zc.k.ix(this.l, this.k, "quickapp_success");
        } else {
            com.byazt.zc.k.ix(this.l, this.k, "quickapp_fail");
        }
    }
}
