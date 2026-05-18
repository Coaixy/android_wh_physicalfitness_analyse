package com.huawei.openalliance.ad.inter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.huawei.hms.ads.dd;
import com.huawei.hms.ads.ej;
import com.huawei.hms.ads.fh;
import com.huawei.hms.ads.jl;
import com.huawei.openalliance.ad.constant.bf;
import com.huawei.openalliance.ad.constant.w;
import com.huawei.openalliance.ad.constant.x;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.inter.data.k;
import com.huawei.openalliance.ad.ipc.CallResult;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import com.huawei.openalliance.ad.utils.SafeIntent;
import com.huawei.openalliance.ad.utils.ad;
import com.huawei.openalliance.ad.utils.bl;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c extends BroadcastReceiver {
    private ej F;
    private Context S;

    public c(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.S = applicationContext;
        this.F = ej.Code(applicationContext);
    }

    private AdContentData Code(JSONObject jSONObject) {
        String optString;
        AdContentData adContentData;
        AdContentData adContentData2 = null;
        try {
            optString = jSONObject.optString("contentRecord");
            adContentData = (AdContentData) ad.V(optString, AdContentData.class, new Class[0]);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (fh.Code()) {
                fh.Code("ExLinkedSplashReceiver", " adContent content=%s", bl.Code(optString));
            }
            if (adContentData == null) {
                return adContentData;
            }
            V(jSONObject);
            return adContentData;
        } catch (Throwable th2) {
            th = th2;
            adContentData2 = adContentData;
            fh.I("ExLinkedSplashReceiver", "handleResponse exception: %s", th.getClass().getSimpleName());
            return adContentData2;
        }
    }

    private void V(CallResult<String> callResult) {
        try {
            AdContentData Code = Code(new JSONObject(callResult.getData()));
            if (Code != null) {
                Code.C(true);
                k Code2 = jl.Code(Code);
                Code2.Code(true);
                Code(Code2, Code);
            } else {
                fh.I("ExLinkedSplashReceiver", "content is null");
                Code();
            }
        } catch (JSONException unused) {
            fh.I("ExLinkedSplashReceiver", "reqLinkedVideo onRemoteCallResult JSONException ");
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            SafeIntent safeIntent = new SafeIntent(intent);
            if (x.bx.equals(safeIntent.getAction())) {
                Code(context, safeIntent);
            }
        } catch (JSONException unused) {
            fh.I("ExLinkedSplashReceiver", "reqExLinkedVideo JSONException");
            Code();
        } catch (Throwable th) {
            fh.I("ExLinkedSplashReceiver", "reqLinkedVideo exception: %s", th.getClass().getSimpleName());
        }
    }

    private void Code() {
        com.huawei.openalliance.ad.ipc.d.Code(this.S).Code("showSplash", null, null, null);
    }

    private void V(JSONObject jSONObject) {
        int optInt = jSONObject.optInt("splash_skip_area");
        String optString = jSONObject.optString(bf.J);
        if (fh.Code()) {
            fh.Code("ExLinkedSplashReceiver", "splashSkipArea=%s", Integer.valueOf(optInt));
            fh.Code("ExLinkedSplashReceiver", "globalSwitch=%s", bl.Code(optString));
        }
        ej ejVar = this.F;
        if (ejVar != null) {
            ejVar.C(optInt);
            this.F.I(optString);
        }
    }

    private void Code(Context context, SafeIntent safeIntent) {
        fh.V("ExLinkedSplashReceiver", "receiver exlinkedsplash action");
        long longExtra = safeIntent.getLongExtra(w.ab, 0L);
        Long valueOf = Long.valueOf(longExtra);
        int intExtra = safeIntent.getIntExtra(w.ac, 0);
        String stringExtra = safeIntent.getStringExtra(w.ad);
        String stringExtra2 = safeIntent.getStringExtra("linked_content_slotId");
        String stringExtra3 = safeIntent.getStringExtra("unique_id");
        int intExtra2 = safeIntent.getIntExtra(w.ae, 0);
        fh.Code("ExLinkedSplashReceiver", "ExLinkedSplashReceiver, startTime: %s, showTime: %s, contentId: %s", valueOf, Integer.valueOf(intExtra), stringExtra);
        context.removeStickyBroadcast(safeIntent);
        ej ejVar = this.F;
        if (ejVar != null) {
            ejVar.V(longExtra);
            this.F.Z(intExtra);
            this.F.V(stringExtra);
            this.F.B(intExtra2);
        }
        Code(context, stringExtra, stringExtra2, stringExtra3);
    }

    private void Code(Context context, String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content_id", str);
        jSONObject.put("package_name", this.S.getPackageName());
        jSONObject.put(bf.H, false);
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put("slotid", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            jSONObject.put("unique_id", str3);
        }
        com.huawei.openalliance.ad.ipc.d.Code(context).Code("reqLinkedVideo", jSONObject.toString(), new RemoteCallResultCallback<String>() { // from class: com.huawei.openalliance.ad.inter.c.1
            @Override // com.huawei.openalliance.ad.ipc.RemoteCallResultCallback
            public void onRemoteCallResult(String str4, CallResult<String> callResult) {
                c.this.Code(callResult);
            }
        }, String.class);
    }

    private void Code(final k kVar, final AdContentData adContentData) {
        final com.huawei.openalliance.ad.inter.listeners.f C = g.Code(this.S).C();
        if (C != null) {
            com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.openalliance.ad.inter.c.2
                @Override // java.lang.Runnable
                public void run() {
                    boolean Code = C.Code(kVar);
                    fh.V("ExLinkedSplashReceiver", "onReceive, isCanDisplay: %s", Boolean.valueOf(Code));
                    c.this.Code(Code, kVar, adContentData);
                }
            });
        } else {
            fh.I("ExLinkedSplashReceiver", "exSplashCallback is null");
            Code();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Code(CallResult<String> callResult) {
        if (callResult.getCode() == 200) {
            fh.V("ExLinkedSplashReceiver", "reqExLinkedVideo success");
            V(callResult);
        } else {
            fh.I("ExLinkedSplashReceiver", "call reqExLinked failed");
            Code();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Code(boolean z, k kVar, AdContentData adContentData) {
        String str;
        String str2;
        if (z) {
            return;
        }
        fh.I("ExLinkedSplashReceiver", "isCanDisplay false, start show normal splash. ");
        Code();
        if (kVar != null) {
            str2 = kVar.d();
            str = kVar.r();
        } else {
            str = null;
            str2 = null;
        }
        dd.Code(this.S, str, str2, 0L, adContentData, "82");
    }
}
