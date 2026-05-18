package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.gg;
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

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bc {

    /* renamed from: com.xiaomi.push.service.bc$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12382a;

        static {
            int[] iArr = new int[gg.values().length];
            f12382a = iArr;
            try {
                iArr[gg.Registration.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12382a[gg.UnRegistration.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12382a[gg.Subscription.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12382a[gg.UnSubscription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12382a[gg.SendMessage.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12382a[gg.AckMessage.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12382a[gg.SetConfig.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12382a[gg.ReportFeedback.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12382a[gg.Notification.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12382a[gg.Command.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static hr a(Context context, hc hcVar) {
        if (hcVar.m619b()) {
            return null;
        }
        byte[] m617a = hcVar.m617a();
        hr a2 = a(hcVar.a(), hcVar.f697b);
        if (a2 != null) {
            hq.a(a2, m617a);
        }
        return a2;
    }

    private static hr a(gg ggVar, boolean z) {
        switch (AnonymousClass1.f12382a[ggVar.ordinal()]) {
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
