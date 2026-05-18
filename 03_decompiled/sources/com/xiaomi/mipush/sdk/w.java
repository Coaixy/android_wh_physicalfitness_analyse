package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.igexin.sdk.PushConsts;
import com.xiaomi.push.aa;
import com.xiaomi.push.af;
import com.xiaomi.push.ao;
import com.xiaomi.push.bc;
import com.xiaomi.push.gg;
import com.xiaomi.push.gl;
import com.xiaomi.push.gq;
import com.xiaomi.push.gt;
import com.xiaomi.push.hf;
import com.xiaomi.push.service.ah;
import com.xiaomi.push.service.aj;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class w {
    /* JADX INFO: Access modifiers changed from: private */
    public static String c(List<String> list) {
        String a2 = bc.a(d(list));
        return (TextUtils.isEmpty(a2) || a2.length() <= 4) ? "" : a2.substring(0, 4).toLowerCase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(List<String> list) {
        String str = "";
        if (aa.a(list)) {
            return "";
        }
        ArrayList<String> arrayList = new ArrayList(list);
        Collections.sort(arrayList, Collator.getInstance(Locale.CHINA));
        for (String str2 : arrayList) {
            if (!TextUtils.isEmpty(str)) {
                str = str + ",";
            }
            str = str + str2;
        }
        return str;
    }

    public static void a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        long j = sharedPreferences.getLong("last_sync_info", -1L);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        long a2 = ah.a(context).a(gl.SyncInfoFrequency.a(), AVMDLDataLoaderConfigure.DEFAULT_MAX_CACHE_AGE);
        if (j == -1) {
            sharedPreferences.edit().putLong("last_sync_info", currentTimeMillis).commit();
        } else if (Math.abs(currentTimeMillis - j) > a2) {
            a(context, true);
            sharedPreferences.edit().putLong("last_sync_info", currentTimeMillis).commit();
        }
    }

    public static void a(Context context, hf hfVar) {
        com.xiaomi.channel.commonutils.logger.b.m131a("need to update local info with: " + hfVar.m627a());
        String str = hfVar.m627a().get(Constants.EXTRA_KEY_ACCEPT_TIME);
        if (str != null) {
            MiPushClient.removeAcceptTime(context);
            String[] split = str.split("-");
            if (split.length == 2) {
                MiPushClient.addAcceptTime(context, split[0], split[1]);
                if ("00:00".equals(split[0]) && "00:00".equals(split[1])) {
                    b.m158a(context).a(true);
                } else {
                    b.m158a(context).a(false);
                }
            }
        }
        String str2 = hfVar.m627a().get(Constants.EXTRA_KEY_ALIASES);
        if (str2 != null) {
            MiPushClient.removeAllAliases(context);
            if (!"".equals(str2)) {
                for (String str3 : str2.split(",")) {
                    MiPushClient.addAlias(context, str3);
                }
            }
        }
        String str4 = hfVar.m627a().get(Constants.EXTRA_KEY_TOPICS);
        if (str4 != null) {
            MiPushClient.removeAllTopics(context);
            if (!"".equals(str4)) {
                for (String str5 : str4.split(",")) {
                    MiPushClient.addTopic(context, str5);
                }
            }
        }
        String str6 = hfVar.m627a().get(Constants.EXTRA_KEY_ACCOUNTS);
        if (str6 != null) {
            MiPushClient.removeAllAccounts(context);
            if ("".equals(str6)) {
                return;
            }
            for (String str7 : str6.split(",")) {
                MiPushClient.addAccount(context, str7);
            }
        }
    }

    public static void a(final Context context, final boolean z) {
        af.a(context).a(new Runnable() { // from class: com.xiaomi.mipush.sdk.w.1
            @Override // java.lang.Runnable
            public final void run() {
                Map<String, String> map;
                String d;
                String str;
                com.xiaomi.channel.commonutils.logger.b.m131a("do sync info");
                hf hfVar = new hf(aj.a(), false);
                b m158a = b.m158a(context);
                hfVar.c(gq.SyncInfo.f569a);
                hfVar.b(m158a.m159a());
                hfVar.d(context.getPackageName());
                HashMap hashMap = new HashMap();
                hfVar.f708a = hashMap;
                Context context2 = context;
                com.xiaomi.push.l.a(hashMap, "app_version", com.xiaomi.push.g.m529a(context2, context2.getPackageName()));
                Map<String, String> map2 = hfVar.f708a;
                Context context3 = context;
                com.xiaomi.push.l.a(map2, Constants.EXTRA_KEY_APP_VERSION_CODE, Integer.toString(com.xiaomi.push.g.a(context3, context3.getPackageName())));
                com.xiaomi.push.l.a(hfVar.f708a, "push_sdk_vn", "6_0_1-C");
                com.xiaomi.push.l.a(hfVar.f708a, "push_sdk_vc", Integer.toString(PushConsts.MIN_OPEN_FEEDBACK_ACTION));
                com.xiaomi.push.l.a(hfVar.f708a, "token", m158a.b());
                if (!com.xiaomi.push.j.m714d()) {
                    String a2 = bc.a(com.xiaomi.push.i.b(context));
                    String d2 = com.xiaomi.push.i.d(context);
                    if (!TextUtils.isEmpty(d2)) {
                        a2 = a2 + "," + d2;
                    }
                    if (!TextUtils.isEmpty(a2)) {
                        com.xiaomi.push.l.a(hfVar.f708a, Constants.EXTRA_KEY_IMEI_MD5, a2);
                    }
                }
                ao.a(context).a(hfVar.f708a);
                com.xiaomi.push.l.a(hfVar.f708a, Constants.EXTRA_KEY_REG_ID, m158a.m166c());
                com.xiaomi.push.l.a(hfVar.f708a, Constants.EXTRA_KEY_REG_SECRET, m158a.d());
                com.xiaomi.push.l.a(hfVar.f708a, Constants.EXTRA_KEY_ACCEPT_TIME, MiPushClient.getAcceptTime(context).replace(",", "-"));
                if (z) {
                    com.xiaomi.push.l.a(hfVar.f708a, Constants.EXTRA_KEY_ALIASES_MD5, w.c(MiPushClient.getAllAlias(context)));
                    com.xiaomi.push.l.a(hfVar.f708a, Constants.EXTRA_KEY_TOPICS_MD5, w.c(MiPushClient.getAllTopic(context)));
                    map = hfVar.f708a;
                    d = w.c(MiPushClient.getAllUserAccount(context));
                    str = Constants.EXTRA_KEY_ACCOUNTS_MD5;
                } else {
                    com.xiaomi.push.l.a(hfVar.f708a, Constants.EXTRA_KEY_ALIASES, w.d(MiPushClient.getAllAlias(context)));
                    com.xiaomi.push.l.a(hfVar.f708a, Constants.EXTRA_KEY_TOPICS, w.d(MiPushClient.getAllTopic(context)));
                    map = hfVar.f708a;
                    d = w.d(MiPushClient.getAllUserAccount(context));
                    str = Constants.EXTRA_KEY_ACCOUNTS;
                }
                com.xiaomi.push.l.a(map, str, d);
                u.a(context).a((u) hfVar, gg.Notification, false, (gt) null);
            }
        });
    }
}
