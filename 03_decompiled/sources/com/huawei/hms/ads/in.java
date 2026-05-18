package com.huawei.hms.ads;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.openalliance.ad.ipc.CallResult;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class in extends ic<ma> implements ja<ma> {
    public in(Context context, ma maVar) {
        Code((in) maVar);
        this.V = context != null ? context.getApplicationContext() : context;
    }

    @Override // com.huawei.hms.ads.ja
    public void Code(com.huawei.openalliance.ad.inter.data.n nVar) {
        this.Code = nVar != null ? nVar.q() : null;
    }

    @Override // com.huawei.hms.ads.ic
    public String S() {
        return "PlacementVideoViewPresenter_" + hashCode();
    }

    @Override // com.huawei.hms.ads.ja
    public void Code(final com.huawei.openalliance.ad.inter.data.p pVar) {
        if (pVar == null) {
            return;
        }
        fh.V(S(), "checkVideoHash");
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.in.1
            @Override // java.lang.Runnable
            public void run() {
                Runnable runnable;
                final boolean I = pVar.I();
                String Z = pVar.Z();
                if (TextUtils.isEmpty(Z) || !Z.startsWith(com.huawei.openalliance.ad.constant.cf.CONTENT.toString())) {
                    try {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(com.huawei.openalliance.ad.constant.bf.E, pVar.Z());
                            com.huawei.openalliance.ad.ipc.g.V(in.this.V).Code(com.huawei.openalliance.ad.constant.s.i, jSONObject.toString(), new RemoteCallResultCallback<String>() { // from class: com.huawei.hms.ads.in.1.2
                                @Override // com.huawei.openalliance.ad.ipc.RemoteCallResultCallback
                                public void onRemoteCallResult(String str, CallResult<String> callResult) {
                                    String data = callResult.getData();
                                    if (TextUtils.isEmpty(data) || !data.startsWith(com.huawei.openalliance.ad.constant.cf.CONTENT.toString())) {
                                        return;
                                    }
                                    fh.V(in.this.S(), "got video cached url");
                                    pVar.V(data);
                                }
                            }, String.class);
                            runnable = new Runnable() { // from class: com.huawei.hms.ads.in.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    fh.Code(in.this.S(), "video path: %s", pVar.e());
                                    ((ma) in.this.I()).Code(pVar, I);
                                }
                            };
                        } catch (JSONException unused) {
                            fh.Code(in.this.S(), "check video cache jsonEx");
                            runnable = new Runnable() { // from class: com.huawei.hms.ads.in.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    fh.Code(in.this.S(), "video path: %s", pVar.e());
                                    ((ma) in.this.I()).Code(pVar, I);
                                }
                            };
                        }
                    } catch (Throwable th) {
                        com.huawei.openalliance.ad.utils.bj.Code(new Runnable() { // from class: com.huawei.hms.ads.in.1.3
                            @Override // java.lang.Runnable
                            public void run() {
                                fh.Code(in.this.S(), "video path: %s", pVar.e());
                                ((ma) in.this.I()).Code(pVar, I);
                            }
                        });
                        throw th;
                    }
                } else {
                    runnable = new Runnable() { // from class: com.huawei.hms.ads.in.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            fh.V(in.this.S(), "video is cached.");
                            ((ma) in.this.I()).Code(pVar, I);
                        }
                    };
                }
                com.huawei.openalliance.ad.utils.bj.Code(runnable);
                if (2 == pVar.c() || pVar.I()) {
                    com.huawei.openalliance.ad.utils.bj.Code(new Runnable() { // from class: com.huawei.hms.ads.in.1.4
                        @Override // java.lang.Runnable
                        public void run() {
                            ((ma) in.this.I()).Code(pVar, true);
                        }
                    });
                }
            }
        });
    }
}
