package com.kwad.components.core.f;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.components.offline.api.IOfflineCompo;
import com.kwad.sdk.components.e;
import com.kwad.sdk.components.h;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.utils.ai;
import com.kwad.sdk.utils.br;
import com.kwad.sdk.utils.bt;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends e implements h {
    private String Rg;
    private long Rh;
    private String Ri;
    private Context mContext;

    private void ao(Context context) {
        c.i("EncryptComponentsImpl", "initGId");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("64", 0);
            if (com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aPd)) {
                jSONObject.put("64_level", 1);
            }
            com.kwad.sdk.core.f.c.handlePolicy(jSONObject);
        } catch (Throwable th) {
            c.printStackTrace(th);
        }
        com.kwad.sdk.core.f.c.a(context, new com.kwad.sdk.core.f.a() { // from class: com.kwad.components.core.f.a.1
            @Override // com.kwad.sdk.core.f.a
            public final void au(String str) {
                c.d("initGId onSuccess", "deviceInfo：" + str);
                a.this.qB();
                a.this.as(str);
            }

            @Override // com.kwad.sdk.core.f.a
            public final void onFailed(int i, String str) {
                c.e("EncryptComponentsImpl", "initGId onFailed errorCode:" + i + "errorMessage :" + str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void as(String str) {
        if (this.mContext == null || br.isNullString(str) || br.isEquals(qG(), str)) {
            return;
        }
        this.Ri = str;
        ai.ao(this.mContext, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qB() {
        String dq = ai.dq(this.mContext);
        String WB = bt.WB();
        if (TextUtils.isEmpty(dq)) {
            ai.ah(this.mContext, WB);
            return;
        }
        if (TextUtils.equals(dq, WB)) {
            return;
        }
        this.Rg = "";
        this.Rh = 0L;
        this.Ri = "";
        ai.ae(this.mContext, "");
        ai.d(this.mContext, this.Rh);
        ai.ao(this.mContext, this.Ri);
        ai.ah(this.mContext, WB);
    }

    private String qE() {
        if (TextUtils.isEmpty(this.Rg)) {
            this.Rg = ai.dl(this.mContext);
        }
        return this.Rg;
    }

    private long qF() {
        if (this.Rh == 0) {
            this.Rh = ai.m107do(this.mContext);
        }
        return this.Rh;
    }

    private String qG() {
        if (TextUtils.isEmpty(this.Ri)) {
            this.Ri = ai.dt(this.mContext);
        }
        return this.Ri;
    }

    @Override // com.kwad.sdk.components.h
    public final void C(long j) {
        if (this.mContext == null || j <= 0 || j == qF()) {
            return;
        }
        this.Rh = j;
        ai.d(this.mContext, j);
    }

    @Override // com.kwad.sdk.components.h
    public final void at(String str) {
        if (this.mContext == null || br.isNullString(str) || br.isEquals(qE(), str)) {
            return;
        }
        try {
            this.Rg = str;
            ai.ae(this.mContext, str);
            com.kwad.sdk.core.f.c.setEgid(this.mContext, str);
        } catch (Throwable th) {
            c.e("EncryptComponentsImpl", "setEGid error : " + th);
        }
    }

    @Override // com.kwad.sdk.components.b
    public final Class getComponentsType() {
        return h.class;
    }

    @Override // com.kwad.sdk.components.b
    public final void init(Context context) {
        try {
            this.mContext = context;
            ao(context);
        } catch (Throwable th) {
            c.e("EncryptComponentsImpl", "initGId error : " + th);
        }
    }

    @Override // com.kwad.sdk.components.e, com.kwad.sdk.components.b
    public final int priority() {
        return IOfflineCompo.Priority.HIGHEST;
    }

    @Override // com.kwad.sdk.components.h
    public final String qC() {
        return (com.kwad.sdk.core.config.e.JJ() || System.currentTimeMillis() >= qF() || TextUtils.isEmpty(qE())) ? qG() : "";
    }

    @Override // com.kwad.sdk.components.h
    public final com.kwad.sdk.core.a.h qD() {
        return new com.kwad.sdk.core.a.a();
    }
}
