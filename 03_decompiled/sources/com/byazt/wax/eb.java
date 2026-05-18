package com.byazt.wax;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.byazt.nax.re;
import com.byazt.wax.c;
import com.byazt.wax.iy;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 201, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class eb extends l<com.byazt.nax.re> {
    public eb() {
        super("com.mdid.msa");
    }

    @Override // com.byazt.wax.l, com.byazt.wax.iy
    public iy.st l(Context context) {
        st(context, context.getPackageName());
        return super.l(context);
    }

    @Override // com.byazt.wax.l
    public c.ix<com.byazt.nax.re, String> st() {
        return new c.ix<com.byazt.nax.re, String>() { // from class: com.byazt.wax.eb.1
            @Override // com.byazt.wax.c.ix
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public com.byazt.nax.re ix(IBinder iBinder) {
                return re.st.st(iBinder);
            }

            @Override // com.byazt.wax.c.ix
            public String st(com.byazt.nax.re reVar) throws Exception {
                if (reVar == null) {
                    return null;
                }
                return reVar.st();
            }
        };
    }

    @Override // com.byazt.wax.l
    public Intent st(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.setAction("com.bun.msa.action.bindto.service");
        intent.putExtra("com.bun.msa.param.pkgname", context.getPackageName());
        return intent;
    }

    private void st(Context context, String str) {
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
        intent.setAction("com.bun.msa.action.start.service");
        intent.putExtra("com.bun.msa.param.pkgname", str);
        try {
            intent.putExtra("com.bun.msa.param.runinset", true);
            context.startService(intent);
        } catch (Exception e) {
            com.byazt.oeb.m.st(e);
        }
    }
}
