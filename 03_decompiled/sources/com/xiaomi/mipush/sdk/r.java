package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.az;
import com.xiaomi.push.gg;
import com.xiaomi.push.gv;
import com.xiaomi.push.gw;
import com.xiaomi.push.gx;
import com.xiaomi.push.hb;
import com.xiaomi.push.hc;
import com.xiaomi.push.hf;
import com.xiaomi.push.hh;
import com.xiaomi.push.hi;
import com.xiaomi.push.hj;
import com.xiaomi.push.hl;
import com.xiaomi.push.hn;
import com.xiaomi.push.hp;
import com.xiaomi.push.hq;
import com.xiaomi.push.hr;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class r {

    /* renamed from: com.xiaomi.mipush.sdk.r$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11830a;

        static {
            int[] iArr = new int[gg.values().length];
            f11830a = iArr;
            try {
                iArr[gg.Registration.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11830a[gg.UnRegistration.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11830a[gg.Subscription.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11830a[gg.UnSubscription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11830a[gg.SendMessage.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11830a[gg.AckMessage.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11830a[gg.SetConfig.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11830a[gg.ReportFeedback.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11830a[gg.Notification.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11830a[gg.Command.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static <T extends hr<T, ?>> hc a(Context context, T t, gg ggVar) {
        return a(context, t, ggVar, !ggVar.equals(gg.Registration), context.getPackageName(), b.m158a(context).m159a());
    }

    public static <T extends hr<T, ?>> hc b(Context context, T t, gg ggVar, boolean z, String str, String str2) {
        return a(context, t, ggVar, z, str, str2, false);
    }

    public static <T extends hr<T, ?>> hc a(Context context, T t, gg ggVar, boolean z, String str, String str2) {
        return a(context, t, ggVar, z, str, str2, true);
    }

    public static <T extends hr<T, ?>> hc a(Context context, T t, gg ggVar, boolean z, String str, String str2, boolean z2) {
        String str3;
        byte[] a2 = hq.a(t);
        if (a2 != null) {
            hc hcVar = new hc();
            if (z) {
                String d = b.m158a(context).d();
                if (TextUtils.isEmpty(d)) {
                    str3 = "regSecret is empty, return null";
                } else {
                    try {
                        a2 = com.xiaomi.push.h.b(az.m244a(d), a2);
                    } catch (Exception unused) {
                        com.xiaomi.channel.commonutils.logger.b.d("encryption error. ");
                    }
                }
            }
            gv gvVar = new gv();
            gvVar.f617a = 5L;
            gvVar.f618a = "fakeid";
            hcVar.a(gvVar);
            hcVar.a(ByteBuffer.wrap(a2));
            hcVar.a(ggVar);
            hcVar.b(z2);
            hcVar.b(str);
            hcVar.a(z);
            hcVar.a(str2);
            return hcVar;
        }
        str3 = "invoke convertThriftObjectToBytes method, return null.";
        com.xiaomi.channel.commonutils.logger.b.m131a(str3);
        return null;
    }

    public static hr a(Context context, hc hcVar) {
        byte[] m617a;
        if (hcVar.m619b()) {
            byte[] a2 = f.a(context, hcVar, d.ASSEMBLE_PUSH_FCM);
            if (a2 == null) {
                a2 = az.m244a(b.m158a(context).d());
            }
            try {
                m617a = com.xiaomi.push.h.a(a2, hcVar.m617a());
            } catch (Exception e) {
                throw new l("the aes decrypt failed.", e);
            }
        } else {
            m617a = hcVar.m617a();
        }
        hr a3 = a(hcVar.a(), hcVar.f697b);
        if (a3 != null) {
            hq.a(a3, m617a);
        }
        return a3;
    }

    private static hr a(gg ggVar, boolean z) {
        switch (AnonymousClass1.f11830a[ggVar.ordinal()]) {
            case 1:
                return new hh();
            case 2:
                return new hn();
            case 3:
                return new hl();
            case 4:
                return new hp();
            case 5:
                return new hj();
            case 6:
                return new gw();
            case 7:
                return new hb();
            case 8:
                return new hi();
            case 9:
                if (z) {
                    return new hf();
                }
                gx gxVar = new gx();
                gxVar.a(true);
                return gxVar;
            case 10:
                return new hb();
            default:
                return null;
        }
    }
}
