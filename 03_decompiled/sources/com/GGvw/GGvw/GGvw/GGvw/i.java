package com.GGvw.GGvw.GGvw.GGvw;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.mobads.sdk.internal.cn;
import com.bytedance.msdk.adapter.gdt.GdtAdapterConfiguration;
import com.bytedance.msdk.adapter.gdt.base.config.MediationInitConfig;
import com.bytedance.msdk.adapter.gdt.base.utils.MediationApiLog;
import com.qq.e.ads.dfa.GDTAppDialogClickListener;
import com.qq.e.comm.managers.GDTAdSdk;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.qq.e.comm.managers.status.SDKStatus;
import com.umeng.analytics.pro.q;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private boolean f1746a;
    private MediationInitConfig b;

    /* JADX INFO: Access modifiers changed from: private */
    public int d() {
        try {
            return GDTAdSdk.getGDTAdManger().showOpenOrInstallAppDialog(new GDTAppDialogClickListener() { // from class: com.GGvw.GGvw.GGvw.GGvw.i.4
                @Override // com.qq.e.ads.dfa.GDTAppDialogClickListener
                public void onButtonClick(int i) {
                    if (i.this.b == null || i.this.b.getInitCallback() == null) {
                        return;
                    }
                    SparseArray<Object> sparseArray = new SparseArray<>();
                    sparseArray.put(-99999987, Integer.valueOf(q.a.D));
                    sparseArray.put(-99999985, Void.class);
                    sparseArray.put(8095, Integer.valueOf(i));
                    i.this.b.getInitCallback().apply(sparseArray);
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    private int e() {
        try {
            Integer num = (Integer) n.a(new Callable<Integer>() { // from class: com.GGvw.GGvw.GGvw.GGvw.i.5
                @Override // java.util.concurrent.Callable
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Integer call() {
                    return Integer.valueOf(i.this.d());
                }
            }).get(500L, TimeUnit.MILLISECONDS);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String f() {
        return SDKStatus.getIntegrationSDKVersion();
    }

    public int a() {
        return (this.f1746a || this.b == null) ? e() : d();
    }

    public String c() {
        try {
            String str = (String) n.a(new Callable<String>() { // from class: com.GGvw.GGvw.GGvw.GGvw.i.6
                @Override // java.util.concurrent.Callable
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public String call() {
                    return i.this.f();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
            return str != null ? str : cn.d;
        } catch (Exception e) {
            e.printStackTrace();
            return cn.d;
        }
    }

    public String b() {
        return (this.f1746a || this.b == null) ? c() : f();
    }

    private Map<String, Object> b(final Map map) {
        try {
            Map<String, Object> map2 = (Map) n.a(new Callable<Map<String, Object>>() { // from class: com.GGvw.GGvw.GGvw.GGvw.i.7
                @Override // java.util.concurrent.Callable
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map<String, Object> call() {
                    return i.this.c(map);
                }
            }).get(1000L, TimeUnit.MILLISECONDS);
            if (map2 != null) {
                return map2;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> c(Map map) {
        if (map != null) {
            try {
                HashMap hashMap = new HashMap();
                String str = (String) map.get("slot_id");
                String buyerId = GDTAdSdk.getGDTAdManger().getBuyerId(null);
                String sDKInfo = GDTAdSdk.getGDTAdManger().getSDKInfo(str);
                hashMap.put("buyerId", buyerId);
                hashMap.put(com.alipay.sdk.widget.d.u, sDKInfo);
                return hashMap;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context, GdtAdapterConfiguration gdtAdapterConfiguration, MediationInitConfig mediationInitConfig) {
        if (mediationInitConfig == null) {
            gdtAdapterConfiguration.notifyFail("gdt init fail");
        }
        if (!c(context, gdtAdapterConfiguration, mediationInitConfig)) {
            gdtAdapterConfiguration.notifyFail("gdt init fail");
        } else {
            gdtAdapterConfiguration.setInitSuccess(true);
            gdtAdapterConfiguration.notifySuccess();
        }
    }

    private boolean c(Context context, final GdtAdapterConfiguration gdtAdapterConfiguration, MediationInitConfig mediationInitConfig) {
        if (context != null && mediationInitConfig != null) {
            try {
                if (!TextUtils.isEmpty(mediationInitConfig.getAppId())) {
                    final long currentTimeMillis = System.currentTimeMillis();
                    GDTAdSdk.initWithoutStart(context, mediationInitConfig.getAppId());
                    GDTAdSdk.start(new GDTAdSdk.OnStartListener() { // from class: com.GGvw.GGvw.GGvw.GGvw.i.2
                        @Override // com.qq.e.comm.managers.GDTAdSdk.OnStartListener
                        public void onStartFailed(Exception exc) {
                            gdtAdapterConfiguration.notifyInitTime(0, currentTimeMillis, System.currentTimeMillis());
                        }

                        @Override // com.qq.e.comm.managers.GDTAdSdk.OnStartListener
                        public void onStartSuccess() {
                            gdtAdapterConfiguration.notifyInitTime(1, currentTimeMillis, System.currentTimeMillis());
                        }
                    });
                    b(mediationInitConfig);
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public Map<String, Object> a(Map map) {
        return (this.f1746a || this.b == null) ? b(map) : c(map);
    }

    public void a(final Context context, final GdtAdapterConfiguration gdtAdapterConfiguration, final MediationInitConfig mediationInitConfig) {
        this.b = mediationInitConfig;
        boolean b = a.b(mediationInitConfig);
        this.f1746a = b;
        if (b) {
            n.a(new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.i.1
                @Override // java.lang.Runnable
                public void run() {
                    i.this.b(context, gdtAdapterConfiguration, mediationInitConfig);
                }
            });
        } else {
            b(context, gdtAdapterConfiguration, mediationInitConfig);
        }
    }

    public void b(MediationInitConfig mediationInitConfig) {
        if (mediationInitConfig == null) {
            return;
        }
        a.a(mediationInitConfig);
        boolean isLimitPersonalAds = mediationInitConfig.isLimitPersonalAds();
        boolean isCanUseMacAddress = mediationInitConfig.isCanUseMacAddress();
        boolean isCanUsePhoneState = mediationInitConfig.isCanUsePhoneState();
        boolean isCanUseAndroidId = mediationInitConfig.isCanUseAndroidId();
        boolean isCanUseLocation = mediationInitConfig.isCanUseLocation();
        boolean a2 = a.a(mediationInitConfig, "netop", true);
        boolean a3 = a.a(mediationInitConfig, "mipaddr", true);
        boolean a4 = a.a(mediationInitConfig, "wipaddr", true);
        HashMap hashMap = new HashMap();
        hashMap.put("mac_address", Boolean.valueOf(isCanUseMacAddress));
        hashMap.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, Boolean.valueOf(isCanUseAndroidId));
        hashMap.put("device_id", Boolean.valueOf(isCanUsePhoneState));
        hashMap.put("cell_id", Boolean.valueOf(isCanUseLocation));
        hashMap.put("netop", Boolean.valueOf(a2));
        hashMap.put("mipaddr", Boolean.valueOf(a3));
        hashMap.put("wipaddr", Boolean.valueOf(a4));
        hashMap.put("ssid", Boolean.valueOf(mediationInitConfig.isCanUseWifiState()));
        hashMap.put("bssid", Boolean.valueOf(mediationInitConfig.isCanUseWifiState()));
        hashMap.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, Boolean.valueOf(mediationInitConfig.isCanUseOaid()));
        hashMap.put("taid", Boolean.valueOf(a.a(mediationInitConfig, "taid", true)));
        MediationApiLog.i("gdt setAgreeReadPrivacyInfo=" + hashMap);
        GlobalSetting.setAgreeReadPrivacyInfo(hashMap);
        GlobalSetting.setEnableCollectAppInstallStatus(mediationInitConfig.appList());
        GlobalSetting.setPersonalizedState(isLimitPersonalAds ? 1 : 0);
        boolean a5 = a.a(mediationInitConfig, "motion_info", true);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("sensor_ts", a5 ? "1" : "0");
        GlobalSetting.setExtraUserData(hashMap2);
        boolean a6 = a.a(mediationInitConfig, "installUninstallListen", true);
        boolean a7 = a.a(mediationInitConfig, "soate", true);
        HashMap hashMap3 = new HashMap();
        hashMap3.put("hieib", Boolean.valueOf(a6));
        hashMap3.put("soate", Boolean.valueOf(a7));
        GlobalSetting.setConvOptimizeInfo(hashMap3);
        StringBuilder sb = new StringBuilder();
        sb.append("gdt c:");
        sb.append(isCanUseLocation);
        sb.append(" n:");
        sb.append(a2);
        sb.append(" m:");
        sb.append(a3);
        sb.append(" w:");
        sb.append(a4);
        sb.append(" s&b:");
        sb.append(mediationInitConfig.isCanUseWifiState());
        sb.append(" h:");
        sb.append(a6);
        sb.append(" a:");
        sb.append(mediationInitConfig.appList());
        sb.append("  s:");
        sb.append(a5);
        sb.append(" ic:");
        sb.append(this.f1746a);
        sb.append(" soate:");
        sb.append(a7);
    }

    public void a(final MediationInitConfig mediationInitConfig) {
        if (this.f1746a) {
            n.a(new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.i.3
                @Override // java.lang.Runnable
                public void run() {
                    i.this.b(mediationInitConfig);
                }
            });
        } else {
            b(mediationInitConfig);
        }
    }
}
