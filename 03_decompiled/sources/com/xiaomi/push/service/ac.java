package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.xiaomi.push.gt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ac {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f12338a = Log.isLoggable("NCHelper", 3);

    private static int a(NotificationChannel notificationChannel) {
        int i = 0;
        try {
            i = ((Integer) com.xiaomi.push.ax.b((Object) notificationChannel, "getUserLockedFields", new Object[0])).intValue();
            if (f12338a) {
                a("isUserLockedChannel:" + i + PPSLabelView.Code + notificationChannel);
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m132a("NCHelper", "is user locked error".concat(String.valueOf(e)));
        }
        return i;
    }

    private static void b(Context context, String str) {
        if (f12338a) {
            a("recordCopiedChannel:".concat(String.valueOf(str)));
        }
        a(context).edit().putBoolean(str, true).apply();
    }

    private static void c(Context context, String str) {
        try {
            af a2 = af.a(context, str);
            Set<String> keySet = a(context).getAll().keySet();
            ArrayList arrayList = new ArrayList();
            for (String str2 : keySet) {
                if (a2.m770a(str2)) {
                    arrayList.add(str2);
                    if (f12338a) {
                        a("delete channel copy record:".concat(String.valueOf(str2)));
                    }
                }
            }
            a(context, arrayList);
        } catch (Exception unused) {
        }
    }

    @TargetApi(26)
    private static NotificationChannel a(String str, NotificationChannel notificationChannel) {
        NotificationChannel notificationChannel2 = new NotificationChannel(str, notificationChannel.getName(), notificationChannel.getImportance());
        notificationChannel2.setDescription(notificationChannel.getDescription());
        notificationChannel2.enableVibration(notificationChannel.shouldVibrate());
        notificationChannel2.enableLights(notificationChannel.shouldShowLights());
        notificationChannel2.setSound(notificationChannel.getSound(), notificationChannel.getAudioAttributes());
        notificationChannel2.setLockscreenVisibility(notificationChannel.getLockscreenVisibility());
        return notificationChannel2;
    }

    private static SharedPreferences a(Context context) {
        return context.getSharedPreferences("mipush_channel_copy_sp", 0);
    }

    @TargetApi(26)
    public static String a(af afVar, String str, CharSequence charSequence, String str2, int i, int i2, String str3, String str4) {
        String m768a = afVar.m768a(str);
        boolean z = f12338a;
        if (z) {
            a("createChannel: appChannelId:" + m768a + " serverChannelId:" + str + " serverChannelName:" + ((Object) charSequence) + " serverChannelDesc:" + str2 + " serverChannelNotifyType:" + i + " serverChannelName:" + ((Object) charSequence) + " serverChannelImportance:" + i2 + " channelSoundStr:" + str3 + " channelPermissions:" + str4);
        }
        NotificationChannel notificationChannel = new NotificationChannel(m768a, charSequence, i2);
        notificationChannel.setDescription(str2);
        notificationChannel.enableVibration((i & 2) != 0);
        notificationChannel.enableLights((i & 4) != 0);
        if ((i & 1) == 0) {
            notificationChannel.setSound(null, null);
        } else if (!TextUtils.isEmpty(str3)) {
            if (str3.startsWith("android.resource://" + afVar.m767a())) {
                notificationChannel.setSound(Uri.parse(str3), Notification.AUDIO_ATTRIBUTES_DEFAULT);
            }
        }
        if (z) {
            a("create channel:".concat(String.valueOf(notificationChannel)));
        }
        a(afVar, notificationChannel, str4);
        return m768a;
    }

    @SuppressLint({"WrongConstant"})
    @TargetApi(26)
    public static void a(Context context, af afVar, NotificationChannel notificationChannel, int i, String str) {
        if (i <= 0) {
            afVar.a(notificationChannel);
            return;
        }
        int a2 = com.xiaomi.push.r.m719a(context) ? f.a(context.getPackageName(), str) : 0;
        NotificationChannel a3 = a(notificationChannel.getId(), notificationChannel);
        if ((i & 32) != 0) {
            if (notificationChannel.getSound() != null) {
                a3.setSound(null, null);
            } else {
                a3.setSound(Settings.System.DEFAULT_NOTIFICATION_URI, Notification.AUDIO_ATTRIBUTES_DEFAULT);
            }
        }
        if ((i & 16) != 0) {
            if (notificationChannel.shouldVibrate()) {
                a3.enableVibration(false);
            } else {
                a3.enableVibration(true);
            }
        }
        if ((i & 8) != 0) {
            if (notificationChannel.shouldShowLights()) {
                a3.enableLights(false);
            } else {
                a3.enableLights(true);
            }
        }
        if ((i & 4) != 0) {
            int importance = notificationChannel.getImportance() - 1;
            if (importance <= 0) {
                importance = 2;
            }
            a3.setImportance(importance);
        }
        if ((i & 2) != 0) {
            a3.setLockscreenVisibility(notificationChannel.getLockscreenVisibility() - 1);
        }
        afVar.a(a3);
        afVar.a(notificationChannel, true);
        f.a(afVar.m767a(), notificationChannel.getId(), a2, 0);
    }

    public static void a(Context context, String str) {
        if (!com.xiaomi.push.j.m708a(context) || TextUtils.isEmpty(str)) {
            return;
        }
        c(context, str);
        f.a(context, str);
    }

    private static void a(Context context, List<String> list) {
        if (f12338a) {
            a("deleteCopiedChannelRecord:".concat(String.valueOf(list)));
        }
        if (list.isEmpty()) {
            return;
        }
        SharedPreferences.Editor edit = a(context).edit();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            edit.remove(it.next());
        }
        edit.apply();
    }

    public static void a(gt gtVar) {
        Map<String, String> map;
        if (gtVar == null || (map = gtVar.f604a) == null || !map.containsKey("REMOVE_CHANNEL_MARK")) {
            return;
        }
        gtVar.f600a = 0;
        gtVar.f604a.remove("channel_id");
        gtVar.f604a.remove("channel_importance");
        gtVar.f604a.remove("channel_name");
        gtVar.f604a.remove("channel_description");
        gtVar.f604a.remove("channel_perm");
        com.xiaomi.channel.commonutils.logger.b.m131a("delete channel info by:" + gtVar.f604a.get("REMOVE_CHANNEL_MARK"));
        gtVar.f604a.remove("REMOVE_CHANNEL_MARK");
    }

    @TargetApi(26)
    private static void a(af afVar, NotificationChannel notificationChannel, String str) {
        int i;
        char c;
        int a2;
        Context m766a = afVar.m766a();
        String id = notificationChannel.getId();
        String a3 = af.a(id, afVar.m767a());
        boolean z = f12338a;
        if (z) {
            a("appChannelId:" + id + " oldChannelId:" + a3);
        }
        if (!com.xiaomi.push.j.m708a(m766a) || TextUtils.equals(id, a3)) {
            NotificationChannel m765a = afVar.m765a(id);
            if (z) {
                a("elseLogic getNotificationChannel:".concat(String.valueOf(m765a)));
            }
            if (m765a == null) {
                afVar.a(notificationChannel);
            }
            i = 0;
            c = 0;
        } else {
            NotificationManager notificationManager = (NotificationManager) m766a.getSystemService("notification");
            NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(a3);
            NotificationChannel m765a2 = afVar.m765a(id);
            if (z) {
                a("xmsfChannel:".concat(String.valueOf(notificationChannel2)));
                a("appChannel:".concat(String.valueOf(m765a2)));
            }
            if (notificationChannel2 != null) {
                NotificationChannel a4 = a(id, notificationChannel2);
                if (z) {
                    a("copyXmsf copyXmsfChannel:".concat(String.valueOf(a4)));
                }
                if (m765a2 != null) {
                    a2 = a(m765a2);
                    afVar.a(a4, a2 == 0);
                    c = 3;
                } else {
                    a2 = a(notificationChannel2);
                    a(m766a, afVar, a4, a2, notificationChannel2.getId());
                    c = 4;
                }
                b(m766a, id);
                notificationManager.deleteNotificationChannel(a3);
                i = a2;
            } else {
                if (m765a2 == null) {
                    if (z) {
                        a("appHack createNotificationChannel:".concat(String.valueOf(notificationChannel)));
                    }
                    afVar.a(notificationChannel);
                    c = 1;
                } else if (m755a(m766a, id) || !a(notificationChannel, m765a2)) {
                    c = 0;
                } else {
                    if (z) {
                        a("appHack updateNotificationChannel:".concat(String.valueOf(notificationChannel)));
                    }
                    i = a(m765a2);
                    afVar.a(notificationChannel, i == 0);
                    c = 2;
                }
                i = 0;
            }
        }
        f.a(afVar.m766a(), afVar.m767a(), id, notificationChannel.getImportance(), str, c == 1 || c == 4 || c == 3, i);
    }

    private static void a(String str) {
        com.xiaomi.channel.commonutils.logger.b.m132a("NCHelper", str);
    }

    @TargetApi(26)
    private static boolean a(NotificationChannel notificationChannel, NotificationChannel notificationChannel2) {
        boolean z;
        if (notificationChannel == null || notificationChannel2 == null) {
            return false;
        }
        boolean z2 = true;
        if (TextUtils.equals(notificationChannel.getName(), notificationChannel2.getName())) {
            z = false;
        } else {
            if (f12338a) {
                a("appHack channelConfigLowerCompare:getName");
            }
            z = true;
        }
        if (!TextUtils.equals(notificationChannel.getDescription(), notificationChannel2.getDescription())) {
            if (f12338a) {
                a("appHack channelConfigLowerCompare:getDescription");
            }
            z = true;
        }
        if (notificationChannel.getImportance() != notificationChannel2.getImportance()) {
            notificationChannel.setImportance(Math.min(notificationChannel.getImportance(), notificationChannel2.getImportance()));
            if (f12338a) {
                a("appHack channelConfigLowerCompare:getImportance  " + notificationChannel.getImportance() + PPSLabelView.Code + notificationChannel2.getImportance());
            }
            z = true;
        }
        if (notificationChannel.shouldVibrate() != notificationChannel2.shouldVibrate()) {
            notificationChannel.enableVibration(false);
            if (f12338a) {
                a("appHack channelConfigLowerCompare:enableVibration");
            }
            z = true;
        }
        if (notificationChannel.shouldShowLights() != notificationChannel2.shouldShowLights()) {
            notificationChannel.enableLights(false);
            if (f12338a) {
                a("appHack channelConfigLowerCompare:enableLights");
            }
            z = true;
        }
        if ((notificationChannel.getSound() != null) != (notificationChannel2.getSound() != null)) {
            notificationChannel.setSound(null, null);
            if (f12338a) {
                a("appHack channelConfigLowerCompare:setSound");
            }
        } else {
            z2 = z;
        }
        if (f12338a) {
            a("appHack channelConfigLowerCompare:isDifferent:".concat(String.valueOf(z2)));
        }
        return z2;
    }

    /* renamed from: a, reason: collision with other method in class */
    private static boolean m755a(Context context, String str) {
        if (f12338a) {
            a("checkCopeidChannel:newFullChannelId:" + str + "  " + a(context).getBoolean(str, false));
        }
        return a(context).getBoolean(str, false);
    }
}
