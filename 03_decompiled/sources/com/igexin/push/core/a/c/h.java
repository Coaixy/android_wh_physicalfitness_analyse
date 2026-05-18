package com.igexin.push.core.a.c;

import android.R;
import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.igexin.assist.sdk.AssistPushConsts;
import com.igexin.push.extension.mod.BaseActionBean;
import com.igexin.push.extension.mod.PushMessageInterface;
import com.igexin.push.extension.mod.PushTaskBean;
import com.igexin.push.g.o;
import com.igexin.sdk.GetuiActivity;
import com.igexin.sdk.main.FeedbackImpl;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class h implements PushMessageInterface {

    /* renamed from: a, reason: collision with root package name */
    private static final String f6081a = com.igexin.push.core.b.f + h.class.getName();
    private static final int b = 131;
    private static final String c = "push_small";

    /* renamed from: com.igexin.push.core.a.c.h$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ NotificationManager f6083a;
        final /* synthetic */ int b;
        final /* synthetic */ PushTaskBean c;

        public AnonymousClass2(NotificationManager notificationManager, int i, PushTaskBean pushTaskBean) {
            this.f6083a = notificationManager;
            this.b = i;
            this.c = pushTaskBean;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                StatusBarNotification[] activeNotifications = this.f6083a.getActiveNotifications();
                if (activeNotifications != null && activeNotifications.length > 0) {
                    for (StatusBarNotification statusBarNotification : activeNotifications) {
                        if (statusBarNotification.getId() == this.b) {
                            return;
                        }
                    }
                }
                String unused = h.f6081a;
                FeedbackImpl.getInstance().feedbackMessageAction(this.c, "10160", "show notification failed");
            } catch (Throwable th) {
                com.igexin.c.a.c.a.a(th);
            }
        }
    }

    public enum a {
        UNSET(0),
        BIG_IMAGE(1),
        LONG_TEXT(2),
        PURE_IMAGE(3);

        int e;

        a(int i) {
            this.e = i;
        }

        private int a() {
            return this.e;
        }
    }

    private static int a(com.igexin.push.core.b.l lVar, boolean z) {
        int i = 0;
        if (!z) {
            if (!TextUtils.isEmpty(com.igexin.push.core.e.aL) && (i = com.igexin.push.core.e.l.getResources().getIdentifier(com.igexin.push.core.e.aL, "drawable", com.igexin.push.core.e.g)) == 0) {
                i = com.igexin.push.core.e.l.getResources().getIdentifier(com.igexin.push.core.e.aL, "mipmap", com.igexin.push.core.e.g);
            }
            int identifier = com.igexin.push.core.e.l.getResources().getIdentifier("push", "drawable", com.igexin.push.core.e.g);
            if (identifier == 0) {
                identifier = com.igexin.push.core.e.l.getResources().getIdentifier("push", "mipmap", com.igexin.push.core.e.g);
            }
            if (TextUtils.isEmpty(lVar.f) || com.igexin.push.core.b.m.equals(lVar.f)) {
                return i > 0 ? i : identifier;
            }
            if (lVar.f.startsWith("@")) {
                String str = lVar.f;
                return str.substring(1, str.length()).endsWith("email") ? R.drawable.sym_action_email : R.drawable.sym_def_app_icon;
            }
            int identifier2 = com.igexin.push.core.e.l.getResources().getIdentifier(lVar.f, "drawable", com.igexin.push.core.e.g);
            if (identifier2 == 0) {
                identifier2 = com.igexin.push.core.e.l.getResources().getIdentifier(lVar.f, "mipmap", com.igexin.push.core.e.g);
            }
            return identifier2 > 0 ? identifier2 : i > 0 ? i : identifier;
        }
        if (!TextUtils.isEmpty(com.igexin.push.core.e.aK)) {
            int identifier3 = com.igexin.push.core.e.l.getResources().getIdentifier(com.igexin.push.core.e.aK, "drawable", com.igexin.push.core.e.g);
            if (identifier3 == 0) {
                identifier3 = com.igexin.push.core.e.l.getResources().getIdentifier(com.igexin.push.core.e.aK, "mipmap", com.igexin.push.core.e.g);
            }
            if (identifier3 > 0) {
                return identifier3;
            }
        }
        int identifier4 = com.igexin.push.core.e.l.getResources().getIdentifier(c, "drawable", com.igexin.push.core.e.g);
        if (identifier4 == 0) {
            identifier4 = com.igexin.push.core.e.l.getResources().getIdentifier(c, "mipmap", com.igexin.push.core.e.g);
        }
        if (identifier4 != 0) {
            com.igexin.c.a.c.a.a(f6081a + "|push_small.png is set, use default push_small", new Object[0]);
            return identifier4;
        }
        String str2 = f6081a;
        com.igexin.c.a.c.a.a(str2, "|push_small.png is missing");
        com.igexin.c.a.c.a.a(str2 + "|push_small.png is missing", new Object[0]);
        return com.igexin.push.core.e.l.getApplicationInfo().icon;
    }

    @TargetApi(26)
    private static Notification.Builder b(com.igexin.push.core.b.l lVar) {
        Notification.Builder builder = new Notification.Builder(com.igexin.push.core.e.l);
        NotificationManager notificationManager = (NotificationManager) com.igexin.push.core.e.l.getSystemService("notification");
        try {
            Class<?> cls = Class.forName("android.app.NotificationChannel");
            Constructor<?> constructor = cls.getConstructor(String.class, CharSequence.class, Integer.TYPE);
            Class<?> cls2 = notificationManager.getClass();
            if (((Parcelable) cls2.getMethod("getNotificationChannel", String.class).invoke(notificationManager, lVar.j)) == null) {
                Parcelable parcelable = (Parcelable) constructor.newInstance(lVar.j, lVar.k, Integer.valueOf(lVar.l));
                Method method = cls2.getMethod("createNotificationChannel", Class.forName("android.app.NotificationChannel"));
                Method method2 = cls.getMethod("enableVibration", Boolean.TYPE);
                Method method3 = cls.getMethod("setSound", Uri.class, AudioAttributes.class);
                method2.invoke(parcelable, Boolean.valueOf(lVar.c));
                if (!lVar.d) {
                    method3.invoke(parcelable, null, null);
                } else if (!TextUtils.isEmpty(lVar.p)) {
                    method3.invoke(parcelable, c(lVar.p), null);
                }
                method.invoke(notificationManager, parcelable);
            }
            builder.getClass().getMethod("setChannelId", String.class).invoke(builder, lVar.j);
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
        return builder;
    }

    private static Uri c(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return Uri.parse("android.resource://" + com.igexin.push.core.e.l.getPackageName() + "/raw/" + str.toLowerCase());
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x027a  */
    @Override // com.igexin.push.extension.mod.PushMessageInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean executeAction(com.igexin.push.extension.mod.PushTaskBean r25, com.igexin.push.extension.mod.BaseActionBean r26) {
        /*
            Method dump skipped, instructions count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.core.a.c.h.executeAction(com.igexin.push.extension.mod.PushTaskBean, com.igexin.push.extension.mod.BaseActionBean):boolean");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(65:2|3|4|(10:139|140|7|(1:9)|10|(1:12)|13|(1:15)|16|(48:24|25|(3:133|134|(0))|27|28|29|(1:33)|34|35|(7:39|40|(4:42|(1:44)|45|46)|47|(1:49)|(2:51|(2:53|45))|46)|54|55|(2:57|(1:61)(1:60))|62|(2:122|(1:(2:130|131))(1:128))(1:68)|69|(1:71)|72|(1:74)|75|(1:77)|78|(1:80)|81|(1:83)|84|(1:86)|87|(1:89)|90|(1:92)|93|(1:95)|96|(1:98)|99|(1:121)|102|(1:104)|105|(2:117|118)|107|(1:109)|110|(1:112)|113|(1:115)|116)(2:21|22))|6|7|(0)|10|(0)|13|(0)|16|(1:18)|24|25|(0)|27|28|29|(2:31|33)|34|35|(8:37|39|40|(0)|47|(0)|(0)|46)|54|55|(0)|62|(1:64)|122|(1:124)|(0)|69|(0)|72|(0)|75|(0)|78|(0)|81|(0)|84|(0)|87|(0)|90|(0)|93|(0)|96|(0)|99|(0)|121|102|(0)|105|(0)|107|(0)|110|(0)|113|(0)|116) */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0132, code lost:
    
        r15.x = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x00b5, code lost:
    
        if (r0 > 0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0239 A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x028b A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x029b A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02ab A[Catch: Exception -> 0x004d, TRY_LEAVE, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0249 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0062 A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016a A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006e A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f1 A[Catch: Exception -> 0x004d, TRY_ENTER, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0100 A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0106 A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0123 A[Catch: Exception -> 0x0132, TryCatch #3 {Exception -> 0x0132, blocks: (B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:54:0x011d, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018a A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019b A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ac A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01bd A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ce A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01de A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ee A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01fe A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x020e A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x021e A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0056 A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:3:0x001c, B:7:0x0050, B:9:0x0056, B:10:0x005c, B:12:0x0062, B:13:0x0068, B:15:0x006e, B:16:0x0074, B:18:0x007d, B:21:0x0087, B:24:0x00a6, B:28:0x00b8, B:31:0x00c2, B:33:0x00cc, B:34:0x00d2, B:37:0x00da, B:39:0x00e4, B:42:0x00f1, B:46:0x011b, B:47:0x00fa, B:49:0x0100, B:51:0x0106, B:64:0x0137, B:66:0x013d, B:68:0x0147, B:69:0x0184, B:71:0x018a, B:72:0x0193, B:74:0x019b, B:75:0x01a4, B:77:0x01ac, B:78:0x01b5, B:80:0x01bd, B:81:0x01c6, B:83:0x01ce, B:84:0x01d6, B:86:0x01de, B:87:0x01e6, B:89:0x01ee, B:90:0x01f6, B:92:0x01fe, B:93:0x0206, B:95:0x020e, B:96:0x0216, B:98:0x021e, B:99:0x0227, B:102:0x0231, B:104:0x0239, B:105:0x0241, B:118:0x0249, B:107:0x0283, B:109:0x028b, B:110:0x0293, B:112:0x029b, B:113:0x02a3, B:115:0x02ab, B:120:0x0256, B:121:0x022e, B:124:0x0151, B:126:0x0157, B:128:0x0161, B:130:0x016a, B:132:0x0132, B:144:0x0048, B:140:0x0041, B:55:0x011d, B:57:0x0123, B:60:0x012c, B:61:0x012f), top: B:2:0x001c, inners: #0, #2, #3 }] */
    @Override // com.igexin.push.extension.mod.PushMessageInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.igexin.push.extension.mod.BaseActionBean parseAction(org.json.JSONObject r18) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.core.a.c.h.parseAction(org.json.JSONObject):com.igexin.push.extension.mod.BaseActionBean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    @Override // com.igexin.push.extension.mod.PushMessageInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.igexin.push.extension.mod.PushMessageInterface.ActionPrepareState prepareExecuteAction(com.igexin.push.extension.mod.PushTaskBean r11, com.igexin.push.extension.mod.BaseActionBean r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.igexin.push.core.b.l
            if (r0 == 0) goto L5e
            r0 = r12
            com.igexin.push.core.b.l r0 = (com.igexin.push.core.b.l) r0
            java.lang.String r2 = r0.g
            java.lang.String r7 = r0.A
            java.lang.String r8 = r11.getTaskId()
            java.lang.String r11 = r11.getMessageId()
            r1 = 1
            java.lang.String r3 = ""
            r4 = 0
            if (r7 == 0) goto L29
            java.lang.String r5 = com.igexin.push.g.k.a(r7)
            boolean r6 = r5.equals(r3)
            if (r6 == 0) goto L27
            r0.G = r4
            r9 = r1
            goto L2a
        L27:
            r0.E = r5
        L29:
            r9 = r4
        L2a:
            if (r2 == 0) goto L3b
            java.lang.String r5 = com.igexin.push.g.k.a(r2)
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L39
            r0.F = r4
            goto L3c
        L39:
            r0.D = r5
        L3b:
            r1 = r4
        L3c:
            if (r1 != 0) goto L44
            if (r9 == 0) goto L41
            goto L44
        L41:
            com.igexin.push.extension.mod.PushMessageInterface$ActionPrepareState r11 = com.igexin.push.extension.mod.PushMessageInterface.ActionPrepareState.success
            return r11
        L44:
            if (r1 == 0) goto L4e
            r6 = 2
            r1 = r10
            r3 = r8
            r4 = r11
            r5 = r12
            r1.a(r2, r3, r4, r5, r6)
        L4e:
            if (r9 == 0) goto L5b
            r0 = 8
            r3 = r10
            r4 = r7
            r5 = r8
            r6 = r11
            r7 = r12
            r8 = r0
            r3.a(r4, r5, r6, r7, r8)
        L5b:
            com.igexin.push.extension.mod.PushMessageInterface$ActionPrepareState r11 = com.igexin.push.extension.mod.PushMessageInterface.ActionPrepareState.wait
            return r11
        L5e:
            com.igexin.push.extension.mod.PushMessageInterface$ActionPrepareState r11 = com.igexin.push.extension.mod.PushMessageInterface.ActionPrepareState.stop
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.core.a.c.h.prepareExecuteAction(com.igexin.push.extension.mod.PushTaskBean, com.igexin.push.extension.mod.BaseActionBean):com.igexin.push.extension.mod.PushMessageInterface$ActionPrepareState");
    }

    private static int a(String str) {
        int i = 0;
        for (int i2 = 0; i2 != str.length(); i2++) {
            i = (i * 131) + str.charAt(i2);
        }
        if (i == Integer.MIN_VALUE) {
            i = 1;
        }
        return Math.abs(i);
    }

    private static PendingIntent b(String str) {
        try {
            Context context = com.igexin.push.core.e.l;
            com.igexin.push.core.a.b.d();
            Intent intent = new Intent(context, (Class<?>) com.igexin.push.core.a.b.a(com.igexin.push.core.e.l));
            intent.putExtra("isSummary", true);
            intent.putExtra("action", "com.igexin.action.notification.delete");
            intent.putExtra("groupId", str);
            return PendingIntent.getService(com.igexin.push.core.e.l, new Random().nextInt(1000), intent, (o.a(com.igexin.push.core.e.l) < 31 || Build.VERSION.SDK_INT < 30) ? 134217728 : 201326592);
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return null;
        }
    }

    private static Notification a(String str, int i, com.igexin.push.core.b.l lVar) {
        if (TextUtils.isEmpty(str) || com.igexin.push.core.e.aj.containsKey(str)) {
            return null;
        }
        com.igexin.push.core.e.aj.put(str, new HashSet<>());
        PendingIntent b2 = b(str);
        Notification.Builder builder = new Notification.Builder(com.igexin.push.core.e.l);
        NotificationManager notificationManager = (NotificationManager) com.igexin.push.core.e.l.getSystemService("notification");
        try {
            Constructor<?> constructor = Class.forName("android.app.NotificationChannel").getConstructor(String.class, CharSequence.class, Integer.TYPE);
            Class<?> cls = notificationManager.getClass();
            if (((Parcelable) cls.getMethod("getNotificationChannel", String.class).invoke(notificationManager, lVar.j)) == null) {
                cls.getMethod("createNotificationChannel", Class.forName("android.app.NotificationChannel")).invoke(notificationManager, (Parcelable) constructor.newInstance(lVar.j, lVar.k, Integer.valueOf(lVar.l)));
            }
            builder.getClass().getMethod("setChannelId", String.class).invoke(builder, lVar.j);
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
        Notification build = builder.setContentTitle("summary").setContentText("summary").setDeleteIntent(b2).setAutoCancel(false).setGroup(str).setSmallIcon(i).setGroupSummary(true).build();
        if (TextUtils.isEmpty(lVar.w)) {
            return build;
        }
        builder.setCategory(lVar.w);
        return build;
    }

    private static PendingIntent a(String str, int i, String str2, String str3, int i2, com.igexin.push.core.b.l lVar) {
        Intent intent = new Intent();
        intent.putExtra("taskid", str2);
        intent.putExtra("messageid", str3);
        intent.putExtra("appid", com.igexin.push.core.e.f6143a);
        intent.putExtra("actionid", lVar.getDoActionId());
        intent.putExtra("accesstoken", com.igexin.push.core.e.aC);
        intent.putExtra("notifID", i2);
        StringBuilder sb = new StringBuilder();
        sb.append(lVar.h);
        intent.putExtra("notifyStyle", sb.toString());
        intent.putExtra("id", lVar.y);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(lVar.C);
        intent.putExtra("bigStyle", sb2.toString());
        intent.putExtra("isFloat", false);
        intent.putExtra("checkpackage", com.igexin.push.core.e.l.getPackageName());
        intent.putExtra("feedbackid", lVar.getActionId().substring(lVar.getActionId().length() - 1));
        String str4 = lVar.f6103a;
        if (str4 == null) {
            str4 = "";
        }
        intent.putExtra("title", str4);
        String str5 = lVar.b;
        if (str5 == null) {
            str5 = "";
        }
        intent.putExtra("content", str5);
        intent.putExtra("redisplayFreq", i);
        intent.putExtra("groupId", str);
        String str6 = lVar.t;
        if (str6 == null) {
            str6 = "";
        }
        intent.putExtra("url", str6);
        String str7 = lVar.u;
        if (str7 == null) {
            str7 = "";
        }
        intent.putExtra(RemoteMessageConst.Notification.INTENT_URI, str7);
        String str8 = lVar.v;
        intent.putExtra(AssistPushConsts.MSG_TYPE_PAYLOAD, str8 != null ? str8 : "");
        try {
            Intent intent2 = new Intent(com.igexin.push.core.e.l, (Class<?>) GetuiActivity.class);
            intent2.setFlags(268435456);
            intent2.putExtra("action", "com.igexin.action.notification.click");
            intent2.putExtra("broadcast_intent", intent);
            return PendingIntent.getActivity(com.igexin.push.core.e.l, new Random().nextInt(1000), intent2, 201326592);
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            Intent intent3 = new Intent("com.igexin.action.notification.click");
            intent3.setAction("com.igexin.action.notification.click");
            intent3.putExtra("action", "com.igexin.action.notification.click");
            intent3.putExtra("broadcast_intent", intent);
            return PendingIntent.getBroadcast(com.igexin.push.core.e.l, new Random().nextInt(1000), intent3, 201326592);
        }
    }

    private static PendingIntent a(String str, int i, String str2, String str3, String str4, com.igexin.push.core.b.l lVar) {
        try {
            Context context = com.igexin.push.core.e.l;
            com.igexin.push.core.a.b.d();
            Intent intent = new Intent(context, (Class<?>) com.igexin.push.core.a.b.a(com.igexin.push.core.e.l));
            intent.putExtra("taskid", str3);
            intent.putExtra("messageid", str4);
            intent.putExtra("appid", com.igexin.push.core.e.f6143a);
            intent.putExtra("appkey", str2);
            intent.putExtra("actionid", lVar.getDoActionId());
            StringBuilder sb = new StringBuilder();
            sb.append(lVar.h);
            intent.putExtra("notifyStyle", sb.toString());
            intent.putExtra("id", lVar.y);
            intent.putExtra("feedbackid", lVar.getActionId().substring(lVar.getActionId().length() + (-1)));
            intent.putExtra("action", "com.igexin.action.notification.delete");
            intent.putExtra("redisplayFreq", i);
            intent.putExtra("groupId", str);
            return PendingIntent.getService(com.igexin.push.core.e.l, new Random().nextInt(1000), intent, (o.a(com.igexin.push.core.e.l) < 31 || Build.VERSION.SDK_INT < 30) ? 134217728 : 201326592);
        } catch (Exception e) {
            com.igexin.c.a.c.a.a(e);
            com.igexin.c.a.c.a.a(f6081a + "|getDelPendingIntent err：" + e.toString(), new Object[0]);
            return null;
        }
    }

    private static Bitmap a(com.igexin.push.core.b.l lVar) {
        Bitmap bitmap;
        String str = lVar.D;
        if (TextUtils.isEmpty(str)) {
            bitmap = null;
        } else {
            bitmap = com.igexin.push.g.m.a(str);
            String str2 = f6081a;
            StringBuilder sb = new StringBuilder("|use net logo bitmap is null = ");
            sb.append(bitmap == null);
            com.igexin.c.a.c.a.a(str2, sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append("|use net logo bitmap is null = ");
            sb2.append(bitmap == null);
            com.igexin.c.a.c.a.a(sb2.toString(), new Object[0]);
        }
        if (bitmap == null) {
            return BitmapFactory.decodeResource(com.igexin.push.core.e.l.getResources(), a(lVar, false));
        }
        return bitmap;
    }

    private static void a(Notification notification) {
        com.igexin.push.g.a.b();
    }

    private static void a(Notification notification, com.igexin.push.core.b.l lVar) {
        notification.defaults = 4;
        notification.ledARGB = -16711936;
        notification.ledOnMS = 1000;
        notification.ledOffMS = 3000;
        notification.flags = 1;
        notification.flags = lVar.e ? 1 | 16 : 1 | 32;
        if (lVar.c) {
            notification.defaults = 4 | 2;
        }
        if (lVar.d) {
            if (TextUtils.isEmpty(lVar.p)) {
                notification.defaults |= 1;
            } else {
                notification.sound = c(lVar.p);
            }
        }
        int i = lVar.o;
        if (i > 0) {
            com.igexin.push.g.d.a(i, false);
            com.igexin.push.g.d.c(lVar.o, false);
            com.igexin.push.g.d.b(lVar.o, false);
        }
        notification.icon = a(lVar, true);
    }

    private static void a(com.igexin.push.core.b.l lVar, String str, String str2, String str3, String str4) {
        com.igexin.push.core.l.a().a(str, str2, str3, str4, lVar.t, lVar.u, lVar.v);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a1  */
    @android.annotation.SuppressLint({"WrongConstant"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.igexin.push.extension.mod.PushTaskBean r22, com.igexin.push.core.b.l r23, int r24) {
        /*
            Method dump skipped, instructions count: 806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.core.a.c.h.a(com.igexin.push.extension.mod.PushTaskBean, com.igexin.push.core.b.l, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final String str2, final String str3, final BaseActionBean baseActionBean, final int i) {
        String str4;
        String str5;
        String str6 = "width=" + com.igexin.push.core.e.k + "&height=" + com.igexin.push.core.e.j;
        if (str.contains(str6)) {
            str4 = str;
        } else {
            if (str.indexOf("?") > 0) {
                str5 = str + "&" + str6;
            } else {
                str5 = str + "?" + str6;
            }
            str4 = str5;
        }
        com.igexin.push.core.h.b bVar = new com.igexin.push.core.h.b(str4, str, str2, baseActionBean, i, new com.igexin.push.core.h.d() { // from class: com.igexin.push.core.a.c.h.1
            @Override // com.igexin.push.core.h.d
            public final void a() {
                BaseActionBean baseActionBean2 = baseActionBean;
                if (((com.igexin.push.core.b.l) baseActionBean2).H >= 3) {
                    ((com.igexin.push.core.b.l) baseActionBean2).F = true;
                }
                if (((com.igexin.push.core.b.l) baseActionBean2).I >= 3) {
                    ((com.igexin.push.core.b.l) baseActionBean2).G = true;
                }
                if (!((com.igexin.push.core.b.l) baseActionBean2).F || !((com.igexin.push.core.b.l) baseActionBean2).G) {
                    h.this.a(str, str2, str3, baseActionBean2, i);
                    return;
                }
                if (com.igexin.push.core.e.a(str2) == 0) {
                    com.igexin.push.core.e.c.a();
                    com.igexin.push.core.e.c.a(com.igexin.push.core.b.ag, str2);
                    Map<String, PushTaskBean> map = com.igexin.push.core.e.ah;
                    com.igexin.push.core.a.b.d();
                    PushTaskBean pushTaskBean = map.get(com.igexin.push.core.a.b.a(str2, str3));
                    if (pushTaskBean != null) {
                        pushTaskBean.setStatus(com.igexin.push.core.b.ag);
                    }
                    com.igexin.push.core.a.b.d();
                    com.igexin.push.core.a.b.a(str2, str3, "1");
                }
            }

            @Override // com.igexin.push.core.h.d
            public final void a(BaseActionBean baseActionBean2) {
                int i2 = i;
                if (i2 == 2) {
                    ((com.igexin.push.core.b.l) baseActionBean).F = true;
                } else if (i2 == 8) {
                    ((com.igexin.push.core.b.l) baseActionBean).G = true;
                }
                com.igexin.push.core.b.l lVar = (com.igexin.push.core.b.l) baseActionBean2;
                if (lVar.F && lVar.G && com.igexin.push.core.e.a(str2) == 0) {
                    com.igexin.push.core.e.c.a();
                    com.igexin.push.core.e.c.a(com.igexin.push.core.b.ag, str2);
                    Map<String, PushTaskBean> map = com.igexin.push.core.e.ah;
                    com.igexin.push.core.a.b.d();
                    PushTaskBean pushTaskBean = map.get(com.igexin.push.core.a.b.a(str2, str3));
                    if (pushTaskBean != null) {
                        pushTaskBean.setStatus(com.igexin.push.core.b.ag);
                    }
                    com.igexin.push.core.a.b.d();
                    com.igexin.push.core.a.b.a(str2, str3, "1");
                }
            }
        });
        if (i == 2) {
            ((com.igexin.push.core.b.l) baseActionBean).H++;
        } else if (i == 8) {
            ((com.igexin.push.core.b.l) baseActionBean).I++;
        }
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.f.a.e(bVar), false, true);
    }
}
