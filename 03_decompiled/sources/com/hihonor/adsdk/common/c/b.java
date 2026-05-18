package com.hihonor.adsdk.common.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.common.base.Ascii;
import com.google.gson.Gson;
import com.hihonor.adsdk.common.BuildConfig;
import com.hihonor.adsdk.common.c.b;
import com.hihonor.adsdk.common.f.a0;
import com.hihonor.adsdk.common.f.e0.c;
import com.hihonor.adsdk.common.f.f;
import com.hihonor.adsdk.common.f.t;
import com.hihonor.hm.remoteconfig.RemoteConfigManager;
import com.hihonor.hm.remoteconfig.entity.ConfigItem;
import com.hihonor.hm.remoteconfig.entity.FailureInfo;
import java.util.Collection;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.io.encoding.Base64;
import kotlin.jvm.functions.Function1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {
    public static final String hnadsa = "SettingConfigHelper";
    private static RemoteConfigManager hnadsd = null;
    private static final String hnadse = "20240813";
    private static final String hnadsf = "com.hihonor.adsdk";
    private static volatile com.hihonor.adsdk.common.safe.a<String, ConfigItem> hnadsj;
    public static Gson hnadso;
    private static final AtomicBoolean hnadsb = new AtomicBoolean(false);
    private static Long hnadsc = 0L;
    private static String hnadsg = "";
    private static String hnadsh = "";
    private static String hnadsi = "";
    private static boolean hnadsk = false;
    private static final byte[] hnadsl = {6, Ascii.FS, 13, Ascii.US, 42, 99, 39, 62, Ascii.EM, Byte.MAX_VALUE, 44, 103, 33, 112, 123, 12, 17, Ascii.CAN, 11, 43, 39, 123, 33, Ascii.EM, 0, 121, 6, 1, 5, 49, Ascii.GS, Ascii.DC2, 62, 12, 10, 57, 33, 125, 36, 6, 99, 99, 112, 117};
    private static final byte[] hnadsm = {43, 12, 36, 6, Ascii.US, 6, 46, 39, 9, 44, Ascii.ESC, 5, 34, 59, 4, Ascii.EM, 13, Ascii.DC2, Ascii.CAN};
    private static final byte[] hnadsn = {99, Ascii.ESC, 15, 99, Base64.padSymbol, 15, 3, 39, Base64.padSymbol, 120, 123, 47, Ascii.DC2, 122, 12, 10, Ascii.ESC, Ascii.ESC, 16, 12, 12, 126, Ascii.ESC, 59, 117};

    public static void hnadsa(Context context, String str, String str2, boolean z) {
        hnadsh = str;
        hnadsi = str2;
        hnadsk = z;
        hnadsa(context, new Random().nextInt(Math.max(a.hnadsi.hnadsb().intValue(), 0)));
    }

    private static void hnadsb(@NonNull RemoteConfigManager remoteConfigManager) {
        remoteConfigManager.addCustomAttribute("pkg_name", hnadsg);
        remoteConfigManager.addCustomAttribute("sdk_version", BuildConfig.SDK_VERSION);
        remoteConfigManager.addCustomAttribute("app_id", hnadsh);
        remoteConfigManager.addCustomAttribute(com.hihonor.adsdk.base.g.j.e.a.hnadsw, hnadsi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void hnadsc() {
        hnadsa(hnadsd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void hnadsd() {
        hnadsa(hnadsd);
    }

    public static void hnadse() {
        a0.hnadsf(new Runnable() { // from class: eh1
            @Override // java.lang.Runnable
            public final void run() {
                b.hnadsd();
            }
        });
    }

    private static synchronized void hnadsb(List<ConfigItem> list) {
        synchronized (b.class) {
            try {
                com.hihonor.adsdk.common.safe.a<String, ConfigItem> aVar = new com.hihonor.adsdk.common.safe.a<>();
                for (ConfigItem configItem : list) {
                    aVar.put(configItem.getKey(), configItem);
                }
                hnadsj = aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void hnadsa(Context context, int i) {
        hnadsg = context.getPackageName();
        if (hnadsk) {
            hnadsd = RemoteConfigManager.setEnvType(RemoteConfigManager.EnvType.UAT).getInstance(context, hnadse, BuildConfig.SDK_VERSION_CODE, c.hnadsa(hnadsl), hnadsf);
        } else {
            hnadsd = RemoteConfigManager.getInstance(context, hnadse, BuildConfig.SDK_VERSION_CODE, c.hnadsa(hnadsm) + c.hnadsa(hnadsn), hnadsf);
        }
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "is test remote env:" + hnadsk + ",fetch delay:" + i, new Object[0]);
        a0.hnadsb(new Runnable() { // from class: og1
            @Override // java.lang.Runnable
            public final void run() {
                b.hnadsc();
            }
        }, (long) i);
        hnadsa((List<ConfigItem>) hnadsd.getAll(), false);
    }

    public static synchronized Gson hnadsb() {
        Gson gson;
        synchronized (b.class) {
            try {
                if (hnadso == null) {
                    hnadso = new Gson();
                }
                gson = hnadso;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gson;
    }

    private static boolean hnadsa() {
        hnadsc = Long.valueOf(hnadsc.longValue() > 0 ? hnadsc.longValue() : t.hnadse().hnadsa("LAST_REQUEST_TS", 0L));
        long currentTimeMillis = System.currentTimeMillis() - hnadsc.longValue();
        Integer hnadsb2 = a.hnadsj.hnadsb();
        int intValue = hnadsb2 == null ? 0 : hnadsb2.intValue();
        if (!hnadsk) {
            intValue = Math.max(intValue, 10);
        }
        long j = intValue;
        StringBuilder sb = new StringBuilder();
        sb.append("duration:");
        sb.append(currentTimeMillis);
        sb.append(",cache valid:");
        long j2 = j * 1000;
        sb.append(j2);
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, sb.toString(), new Object[0]);
        return currentTimeMillis > j2;
    }

    public static void hnadsa(RemoteConfigManager remoteConfigManager) {
        if (hnadsa()) {
            if (remoteConfigManager == null) {
                com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "config is null", new Object[0]);
                return;
            }
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "start fetch", new Object[0]);
            hnadsb(remoteConfigManager);
            hnadsc = Long.valueOf(System.currentTimeMillis());
            remoteConfigManager.fetch().addOnSuccessListener(new Function1() { // from class: nh1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit hnadsa2;
                    hnadsa2 = b.hnadsa((List) obj);
                    return hnadsa2;
                }
            }).addOnFailureListener(new Function1() { // from class: wh1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit hnadsa2;
                    hnadsa2 = b.hnadsa((FailureInfo) obj);
                    return hnadsa2;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit hnadsa(List list) {
        hnadsb.set(true);
        hnadsa((List<ConfigItem>) list, true);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit hnadsa(FailureInfo failureInfo) {
        com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "fetch fail: " + (failureInfo == null ? "" : failureInfo.getMessage()), new Object[0]);
        return null;
    }

    private static synchronized void hnadsa(List<ConfigItem> list, boolean z) {
        a aVar;
        synchronized (b.class) {
            if (f.hnadsa((Collection<?>) list)) {
                return;
            }
            if (z || !hnadsb.get()) {
                com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "onConfigItemProcess: " + list.size() + " isFromServer:" + z, new Object[0]);
                SharedPreferences.Editor hnadsb2 = t.hnadse().hnadsb();
                hnadsb(list);
                for (ConfigItem configItem : list) {
                    String key = configItem.getKey();
                    String value = configItem.getValue();
                    if (!TextUtils.isEmpty(key) && (aVar = a.hnadsh.get(key)) != null) {
                        hnadsa(aVar, configItem);
                        if (aVar.hnadsd() && z && hnadsb2 != null) {
                            hnadsb2.putString(key, value);
                        }
                    }
                }
                if (hnadsb2 != null && z) {
                    hnadsb2.putLong("LAST_REQUEST_TS", System.currentTimeMillis());
                    hnadsb2.apply();
                }
            }
        }
    }

    public static void hnadsa(@NonNull a aVar, @NonNull ConfigItem configItem) {
        aVar.hnadsd = configItem.getGroupName();
        if (aVar.hnadsc()) {
            aVar.hnadsa(hnadsb(), configItem.getValue());
        } else {
            aVar.hnadsa(configItem.getValue());
        }
    }

    public static void hnadsa(@NonNull a aVar) {
        ConfigItem configItem;
        com.hihonor.adsdk.common.safe.a<String, ConfigItem> aVar2 = hnadsj;
        if (aVar2 == null || aVar2.isEmpty()) {
            return;
        }
        String str = aVar.hnadsa;
        if (TextUtils.isEmpty(str) || (configItem = aVar2.get(str)) == null) {
            return;
        }
        hnadsa(aVar, configItem);
    }
}
