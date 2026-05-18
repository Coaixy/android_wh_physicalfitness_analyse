package com.huawei.hms.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.huawei.openalliance.ad.beans.metadata.Location;
import com.huawei.openalliance.ad.beans.parameter.AdSlotParam;
import com.huawei.openalliance.ad.beans.server.AppConfigRsp;
import com.huawei.openalliance.ad.inter.HiAd;
import com.huawei.openalliance.ad.ipc.CallResult;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import com.huawei.openalliance.ad.utils.d;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class je {
    public static int Code = 0;
    private static final String V = "AdRequester";

    public static class a<T> implements RemoteCallResultCallback<T> {
        private RemoteCallResultCallback<T> Code;
        private Context V;

        public a(Context context, RemoteCallResultCallback<T> remoteCallResultCallback) {
            this.Code = remoteCallResultCallback;
            this.V = context.getApplicationContext();
        }

        @Override // com.huawei.openalliance.ad.ipc.RemoteCallResultCallback
        public void onRemoteCallResult(String str, CallResult<T> callResult) {
            if (callResult.getCode() == 201) {
                try {
                    ej.Code(this.V).I(new JSONObject(callResult.getMsg()).optInt(com.huawei.openalliance.ad.constant.bf.c, 0));
                    return;
                } catch (JSONException unused) {
                    fh.I(je.V, "parse ad config JSONException");
                    return;
                }
            }
            RemoteCallResultCallback<T> remoteCallResultCallback = this.Code;
            if (remoteCallResultCallback != null) {
                remoteCallResultCallback.onRemoteCallResult(str, callResult);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<String> I() {
        try {
            if (h.V() != null) {
                return h.V().Code((Bundle) null);
            }
        } catch (Throwable th) {
            fh.V(V, "get blackTptIdList err: %s", th.getClass().getSimpleName());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long V(Context context) {
        int i;
        ej Code2 = ej.Code(context);
        if (Z(context) && (i = Code) <= 10) {
            Code = i + 1;
            return 0L;
        }
        long k = Code2.k();
        if (I(context)) {
            k = Code2.x();
        }
        return k * 60000;
    }

    private static boolean Z(Context context) {
        return HiAd.Code(context).B();
    }

    private static Boolean Code(Boolean bool, Context context) {
        boolean z = false;
        boolean z2 = com.huawei.openalliance.ad.utils.f.Code(context) && cp.Code(context).B();
        if (bool == null) {
            return Boolean.valueOf(z2);
        }
        if (bool.booleanValue() && z2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    private static boolean I(Context context) {
        return !TextUtils.isEmpty(ej.Code(context).w());
    }

    public static void Code() {
        Code = 0;
    }

    private static void Code(final Context context, final AdSlotParam adSlotParam) {
        com.huawei.openalliance.ad.utils.i.Code(new Runnable() { // from class: com.huawei.hms.ads.je.1
            @Override // java.lang.Runnable
            public void run() {
                List<String> Code2;
                String jSONObject;
                AdSlotParam adSlotParam2 = AdSlotParam.this;
                if (adSlotParam2 == null || (Code2 = adSlotParam2.Code()) == null || Code2.size() <= 0) {
                    return;
                }
                if (System.currentTimeMillis() - ej.Code(context).l() > je.V(context)) {
                    try {
                        if (!com.huawei.openalliance.ad.utils.z.I() && !com.huawei.openalliance.ad.utils.z.D(context)) {
                            jSONObject = Code2.get(0);
                            com.huawei.openalliance.ad.ipc.g.V(context).Code(com.huawei.openalliance.ad.constant.s.Code, jSONObject, new RemoteCallResultCallback<AppConfigRsp>() { // from class: com.huawei.hms.ads.je.1.1
                                @Override // com.huawei.openalliance.ad.ipc.RemoteCallResultCallback
                                public void onRemoteCallResult(String str, CallResult<AppConfigRsp> callResult) {
                                    if (callResult.getData() != null) {
                                        AppConfigRsp data = callResult.getData();
                                        if (data.Code() == 206) {
                                            ej.Code(context).Code(System.currentTimeMillis());
                                        } else {
                                            ej.Code(context).Code(data);
                                        }
                                    }
                                }
                            }, AppConfigRsp.class);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("slotid", Code2.get(0));
                        jSONObject2.put("sdk_type", d.d(context));
                        jSONObject2.put(com.huawei.openalliance.ad.constant.bf.Code, h.Code());
                        jSONObject2.put("sha256", ej.Code(context).an());
                        jSONObject2.put(com.huawei.openalliance.ad.constant.bf.V, com.huawei.openalliance.ad.utils.ad.V(je.I()));
                        jSONObject = jSONObject2.toString();
                        com.huawei.openalliance.ad.ipc.g.V(context).Code(com.huawei.openalliance.ad.constant.s.Code, jSONObject, new RemoteCallResultCallback<AppConfigRsp>() { // from class: com.huawei.hms.ads.je.1.1
                            @Override // com.huawei.openalliance.ad.ipc.RemoteCallResultCallback
                            public void onRemoteCallResult(String str, CallResult<AppConfigRsp> callResult) {
                                if (callResult.getData() != null) {
                                    AppConfigRsp data = callResult.getData();
                                    if (data.Code() == 206) {
                                        ej.Code(context).Code(System.currentTimeMillis());
                                    } else {
                                        ej.Code(context).Code(data);
                                    }
                                }
                            }
                        }, AppConfigRsp.class);
                    } catch (Throwable th) {
                        fh.I(je.V, "requestConfig err: %s", th.getClass().getSimpleName());
                    }
                }
            }
        });
    }

    public static <T> void Code(Context context, String str, AdSlotParam adSlotParam, String str2, RemoteCallResultCallback<T> remoteCallResultCallback, Class<T> cls) {
        Context applicationContext = context.getApplicationContext();
        JSONObject jSONObject = new JSONObject();
        a aVar = new a(applicationContext, remoteCallResultCallback);
        try {
            adSlotParam.Code(ej.Code(applicationContext).t());
            adSlotParam.V(ej.Code(applicationContext).i());
            adSlotParam.D(HiAd.Code(context).Z());
            adSlotParam.a(d.d(context));
            adSlotParam.Z(h.Code());
            RequestOptions B = adSlotParam.B();
            if (B == null) {
                B = new RequestOptions();
                adSlotParam.Code(B);
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context.getApplicationContext());
            if (TextUtils.isEmpty(B.getConsent())) {
                B.V(defaultSharedPreferences.getString(com.huawei.openalliance.ad.constant.x.cq, ""));
            }
            B.I(defaultSharedPreferences.getString(com.huawei.openalliance.ad.constant.x.cr, ""));
            B.Z(defaultSharedPreferences.getString(com.huawei.openalliance.ad.constant.x.cs, ""));
            Location Code2 = com.huawei.openalliance.ad.utils.ai.Code(applicationContext, B, adSlotParam.Z() != null ? adSlotParam.Z().Code() : null);
            adSlotParam.Code(Code2);
            com.huawei.openalliance.ad.beans.inner.b S = Code2.S();
            adSlotParam.C(Integer.valueOf(S.Code()));
            adSlotParam.S(Integer.valueOf(S.V()));
            adSlotParam.F(Integer.valueOf(S.I()));
            fh.Code(V, "request location is %s", Boolean.valueOf(B.isRequestLocation()));
            if (!Code(applicationContext, applicationContext.getPackageName())) {
                adSlotParam.Code((App) null);
            }
            if (cp.Code(context).V()) {
                adSlotParam.I(com.huawei.openalliance.ad.utils.a.Code(context));
            }
            if (ej.Code(context).ag() && !TextUtils.equals(str, com.huawei.openalliance.ad.constant.x.ct)) {
                adSlotParam.B(jf.Code(context).Code());
            }
            B.Code(Code(B.a(), context));
            jSONObject.put(com.huawei.openalliance.ad.constant.bf.I, com.huawei.openalliance.ad.utils.ad.V(adSlotParam));
            jSONObject.put("content", str2);
            jSONObject.put(com.huawei.openalliance.ad.constant.bf.N, System.currentTimeMillis());
            com.huawei.openalliance.ad.ipc.g.V(applicationContext).Code(str, jSONObject.toString(), aVar, cls);
        } catch (JSONException unused) {
            fh.I(V, "requestAd JSONException");
            CallResult<T> callResult = new CallResult<>();
            callResult.setCode(-1);
            callResult.setMsg("requestAd JSONException");
            aVar.onRemoteCallResult(str, callResult);
        }
        Code(applicationContext, adSlotParam);
    }

    private static boolean Code(Context context, String str) {
        return com.huawei.openalliance.ad.constant.dh.Code(str, com.huawei.openalliance.ad.utils.h.Z(context, str));
    }
}
