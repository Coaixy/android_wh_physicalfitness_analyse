package com.huawei.hms.ads;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.huawei.openalliance.ad.beans.inner.SourceParam;
import com.huawei.openalliance.ad.ipc.CallResult;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import com.huawei.openalliance.ad.utils.ac;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class im extends ga<lw> implements iz<lw> {
    private Context I;

    public im(Context context, lw lwVar) {
        Code((im) lwVar);
        this.I = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(final com.huawei.openalliance.ad.inter.data.p pVar) {
        if (pVar == null) {
            return;
        }
        SourceParam sourceParam = new SourceParam();
        sourceParam.I(pVar.e());
        sourceParam.Code(com.hihonor.adsdk.common.video.g.a.hnadsb);
        sourceParam.V(pVar.C());
        sourceParam.V(pVar.I());
        sourceParam.I(true);
        ac.Code(this.I, sourceParam, new com.huawei.openalliance.ad.utils.aq() { // from class: com.huawei.hms.ads.im.3
            @Override // com.huawei.openalliance.ad.utils.aq
            public void Code() {
                fh.I("PlacementImageViewPresenter", "placement image load failed");
                com.huawei.openalliance.ad.utils.bj.Code(new Runnable() { // from class: com.huawei.hms.ads.im.3.2
                    @Override // java.lang.Runnable
                    public void run() {
                        im.this.I().Code(null, null);
                    }
                });
            }

            @Override // com.huawei.openalliance.ad.utils.aq
            public void Code(String str, final Drawable drawable) {
                com.huawei.openalliance.ad.inter.data.p pVar2 = pVar;
                if (pVar2 == null || !TextUtils.equals(str, pVar2.e())) {
                    return;
                }
                com.huawei.openalliance.ad.utils.bj.Code(new Runnable() { // from class: com.huawei.hms.ads.im.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        im.this.I().Code(pVar, drawable);
                    }
                });
            }
        });
    }

    @Override // com.huawei.hms.ads.iz
    public void Code(final com.huawei.openalliance.ad.inter.data.n nVar) {
        final com.huawei.openalliance.ad.inter.data.p S;
        if (nVar == null || (S = nVar.S()) == null) {
            return;
        }
        String Z = S.Z();
        if (Z == null) {
            Code((com.huawei.openalliance.ad.inter.data.p) null);
        } else if (Z.startsWith(com.huawei.openalliance.ad.constant.cf.CONTENT.toString())) {
            Code(Z, S);
        } else {
            com.huawei.openalliance.ad.utils.i.V(new Runnable() { // from class: com.huawei.hms.ads.im.2
                @Override // java.lang.Runnable
                public void run() {
                    SourceParam sourceParam = new SourceParam();
                    sourceParam.I(S.Z());
                    sourceParam.V(S.C());
                    sourceParam.Code(com.huawei.openalliance.ad.constant.x.l);
                    sourceParam.V(S.L() == 0);
                    sourceParam.I(true);
                    Integer c = com.huawei.openalliance.ad.utils.at.Code(im.this.I).c();
                    if (c != null) {
                        sourceParam.V(c.intValue());
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("content_id", nVar.d());
                        jSONObject.put("slotid", nVar.r());
                        jSONObject.put("content", com.huawei.openalliance.ad.utils.ad.V(sourceParam));
                        com.huawei.openalliance.ad.ipc.g.V(im.this.I).Code(com.huawei.openalliance.ad.constant.s.L, jSONObject.toString(), new RemoteCallResultCallback<String>() { // from class: com.huawei.hms.ads.im.2.1
                            @Override // com.huawei.openalliance.ad.ipc.RemoteCallResultCallback
                            public void onRemoteCallResult(String str, CallResult<String> callResult) {
                                String data = callResult.getData();
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                im.this.Code(data, S);
                            }
                        }, String.class);
                    } catch (JSONException unused) {
                        fh.I("PlacementImageViewPresenter", "loadImageInfo jsonex");
                    }
                }
            });
        }
    }

    public void Code(final com.huawei.openalliance.ad.inter.data.p pVar) {
        if (pVar == null) {
            I().Code(null, null);
        } else {
            com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.im.1
                @Override // java.lang.Runnable
                public void run() {
                    if (pVar.I()) {
                        im.this.V(pVar);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Code(String str, com.huawei.openalliance.ad.inter.data.p pVar) {
        if (str == null) {
            Code((com.huawei.openalliance.ad.inter.data.p) null);
        } else {
            pVar.V(str);
            Code(pVar);
        }
    }
}
