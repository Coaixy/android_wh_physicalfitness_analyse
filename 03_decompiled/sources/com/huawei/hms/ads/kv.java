package com.huawei.hms.ads;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.openalliance.ad.ipc.CallResult;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class kv {
    private static final String Code = "DcServiceCmdManager";
    private static final int V = 10001;

    public static void Code(final Context context, final kw kwVar) {
        if (kwVar == null) {
            return;
        }
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.kv.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if ("com.huawei.hwid".equals(kw.this.S())) {
                        fh.V(kv.Code, "package is hms package name");
                        return;
                    }
                    String F = ej.Code(context).F(com.huawei.openalliance.ad.constant.w.ay);
                    String F2 = ej.Code(context).F(com.huawei.openalliance.ad.constant.w.az);
                    fh.Code(kv.Code, "redirectionAppList from configMap : %s; redirectionMediaList from configMap : %s", F, F2);
                    List<String> V2 = com.huawei.openalliance.ad.utils.bc.V(F, ",");
                    List<String> V3 = com.huawei.openalliance.ad.utils.bc.V(F2, ",");
                    String packageName = com.huawei.openalliance.ad.utils.bc.Code(kw.this.I()) ? context.getPackageName() : kw.this.I();
                    if ((!com.huawei.openalliance.ad.utils.ag.Code(V2) && V2.contains(kw.this.S())) || (!com.huawei.openalliance.ad.utils.ag.Code(V3) && V3.contains(packageName))) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("dc_service_cmd", 10001);
                        final JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("contentId", kw.this.B());
                        jSONObject2.put("pkgName", kw.this.S());
                        jSONObject2.put("apiVer", String.valueOf(kw.this.D()));
                        final CountDownLatch countDownLatch = new CountDownLatch(1);
                        final long currentTimeMillis = System.currentTimeMillis();
                        com.huawei.openalliance.ad.utils.i.Code(new Runnable() { // from class: com.huawei.hms.ads.kv.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    com.huawei.openalliance.ad.ipc.h.Code(context, false).Code(com.huawei.openalliance.ad.constant.s.R, jSONObject2.toString(), new RemoteCallResultCallback<String>() { // from class: com.huawei.hms.ads.kv.2.1.1
                                        @Override // com.huawei.openalliance.ad.ipc.RemoteCallResultCallback
                                        public void onRemoteCallResult(String str, CallResult<String> callResult) {
                                            long currentTimeMillis2 = System.currentTimeMillis();
                                            if (callResult.getCode() == 200) {
                                                String data = callResult.getData();
                                                try {
                                                    fh.Code(kv.Code, "do get param from fat is success : %s", Integer.valueOf(callResult.getCode()));
                                                    jSONObject2.put("paramFromServer", data);
                                                    countDownLatch.countDown();
                                                } catch (JSONException e) {
                                                    countDownLatch.countDown();
                                                    fh.Code(kv.Code, "do get param from fat is failed : %s", Integer.valueOf(callResult.getCode()));
                                                    fh.Z(kv.Code, "json exception queryParamFromServer : %s", e.getClass().getSimpleName());
                                                }
                                            }
                                            fh.Code(kv.Code, "do get param from fat durationg is : %s", Long.valueOf(currentTimeMillis2 - currentTimeMillis));
                                        }
                                    }, null);
                                } catch (Exception e) {
                                    fh.Z(kv.Code, "json exception sendRedirectionMatchRecord : %s", e.getClass().getSimpleName());
                                }
                            }
                        });
                        jSONObject2.put("taskId", kw.this.C());
                        jSONObject2.put("slotId", kw.this.Code());
                        jSONObject2.put(com.huawei.openalliance.ad.constant.ba.S, kw.this.V());
                        jSONObject2.put("taskId", kw.this.C());
                        jSONObject2.put("activityName", kw.this.F());
                        jSONObject2.put("triggerTime", System.currentTimeMillis());
                        jSONObject2.put("callerPkgName", packageName);
                        countDownLatch.await(500L, TimeUnit.MILLISECONDS);
                        jSONObject.put(RemoteMessageConst.MessageBody.PARAM, jSONObject2);
                        fh.Code(kv.Code, "send direction match record : %s", jSONObject2.toString());
                        kv.Code(context, jSONObject);
                        return;
                    }
                    fh.V(kv.Code, "package is not in package list, appPkgName: %s, mediaPkgName: %s", kw.this.S(), packageName);
                } catch (Exception e) {
                    fh.Z(kv.Code, "json exception sendRedirectionMatchRecord : %s", e.getClass().getSimpleName());
                }
            }
        });
    }

    public static void Code(Context context, JSONObject jSONObject) {
        com.huawei.openalliance.ad.ipc.h.Code(context, true).Code(com.huawei.openalliance.ad.constant.s.K, jSONObject.toString(), new RemoteCallResultCallback<String>() { // from class: com.huawei.hms.ads.kv.1
            @Override // com.huawei.openalliance.ad.ipc.RemoteCallResultCallback
            public void onRemoteCallResult(String str, CallResult<String> callResult) {
                String str2;
                if (callResult != null) {
                    try {
                        if (callResult.getCode() == 200) {
                            if (fh.Code()) {
                                str2 = "query DC_BRIDGE from hms success!";
                                fh.Code(kv.Code, str2);
                            }
                            return;
                        }
                    } catch (Throwable th) {
                        fh.Z(kv.Code, "get DC_BRIDGE from hms err : %s", th.getClass().getSimpleName());
                        return;
                    }
                }
                if (fh.Code()) {
                    str2 = "failed to query DC_BRIDGE from hms";
                    fh.Code(kv.Code, str2);
                }
            }
        }, String.class);
    }
}
