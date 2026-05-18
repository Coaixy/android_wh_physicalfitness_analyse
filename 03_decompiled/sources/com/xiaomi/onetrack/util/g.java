package com.xiaomi.onetrack.util;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11983a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ d d;

    public g(d dVar, String str, String str2, String str3) {
        this.d = dVar;
        this.f11983a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        StringBuilder sb;
        String d;
        Context context;
        Context context2;
        String b;
        Handler handler;
        try {
            if (TextUtils.isEmpty(this.f11983a)) {
                return;
            }
            if (!this.f11983a.contains(ijiami_1011.s.s.s.d(new byte[]{93, 77, 69, 17, 2, Ascii.CAN, 78}, "591a87")) && !this.f11983a.contains(ijiami_1011.s.s.s.d(new byte[]{13, 17, 77, 69, 66, 10, 78, 74}, "ee9510"))) {
                sb = new StringBuilder();
                sb.append(ijiami_1011.s.s.s.d(new byte[]{94, Ascii.DC2, 76, 73, 75, 13, 78, 74}, "6f8987"));
                sb.append(this.f11983a);
                d = ijiami_1011.s.s.s.d(new byte[]{76, 3, Ascii.DC4, 94, Ascii.CAN, 9, 17, 0, 92, Ascii.US, 83, 3, Ascii.NAK, 11, 7, 82, Ascii.CAN, 17, 19, 12, 70, 85, 117, 7, 0, 9}, "cbd77f");
                sb.append(d);
                String sb2 = sb.toString();
                HashMap hashMap = new HashMap();
                hashMap.put(ijiami_1011.s.s.s.d(new byte[]{80, 8, 71, 76, 88, 90, 2, 0, 123, 84}, "9f4894"), o.a().b());
                String d2 = ijiami_1011.s.s.s.d(new byte[]{11, 84, 85, 12}, "b90ef2");
                context = this.d.j;
                hashMap.put(d2, DeviceUtil.b(context));
                String d3 = ijiami_1011.s.s.s.d(new byte[]{94, 85, 8, 86}, "14a2a8");
                com.xiaomi.onetrack.util.oaid.a a2 = com.xiaomi.onetrack.util.oaid.a.a();
                context2 = this.d.j;
                hashMap.put(d3, a2.a(context2));
                hashMap.put(ijiami_1011.s.s.s.d(new byte[]{66, 16, 92, 88, 1, 91, Ascii.NAK, 44, 86}, "2b32d8"), this.b);
                hashMap.put(ijiami_1011.s.s.s.d(new byte[]{77, 66, 7, Ascii.SYN}, "81bd8f"), this.c);
                b = com.xiaomi.onetrack.g.b.b(sb2, hashMap, false);
                if (!TextUtils.isEmpty(b) && !"".equals(b)) {
                    this.d.b(b);
                    return;
                }
                Message obtain = Message.obtain();
                obtain.what = 100;
                Bundle bundle = new Bundle();
                bundle.putString(ijiami_1011.s.s.s.d(new byte[]{10, 10, 89, 70}, "bc72d8"), ijiami_1011.s.s.s.d(new byte[]{-41, Byte.MIN_VALUE, -111, -127, -66, -22, -123, -38, -109, -42, -74, -55, -44, -105, -120, -116, -116, -61, -114, -39, -66, -40, -104, -47, -41, -112, -71, -126, -89, -61, -121, -3, -99, -41, -118, -9, -42, -120, -91, -125, -74, -55, -124, -57, -79, -42, -81, -55, -44, -93, -97, -127, -92, -50, -124, -29, -73, -41, -118, -9}, "139d8f"));
                obtain.setData(bundle);
                handler = this.d.k;
                handler.sendMessage(obtain);
            }
            sb = new StringBuilder();
            sb.append(this.f11983a);
            d = ijiami_1011.s.s.s.d(new byte[]{Ascii.FS, 5, Ascii.NAK, 88, Ascii.FS, 86, 17, 0, 92, Ascii.US, 83, 3, 69, 13, 6, 84, Ascii.FS, 78, 19, 12, 70, 85, 117, 7, 80, 15}, "3de139");
            sb.append(d);
            String sb22 = sb.toString();
            HashMap hashMap2 = new HashMap();
            hashMap2.put(ijiami_1011.s.s.s.d(new byte[]{80, 8, 71, 76, 88, 90, 2, 0, 123, 84}, "9f4894"), o.a().b());
            String d22 = ijiami_1011.s.s.s.d(new byte[]{11, 84, 85, 12}, "b90ef2");
            context = this.d.j;
            hashMap2.put(d22, DeviceUtil.b(context));
            String d32 = ijiami_1011.s.s.s.d(new byte[]{94, 85, 8, 86}, "14a2a8");
            com.xiaomi.onetrack.util.oaid.a a22 = com.xiaomi.onetrack.util.oaid.a.a();
            context2 = this.d.j;
            hashMap2.put(d32, a22.a(context2));
            hashMap2.put(ijiami_1011.s.s.s.d(new byte[]{66, 16, 92, 88, 1, 91, Ascii.NAK, 44, 86}, "2b32d8"), this.b);
            hashMap2.put(ijiami_1011.s.s.s.d(new byte[]{77, 66, 7, Ascii.SYN}, "81bd8f"), this.c);
            b = com.xiaomi.onetrack.g.b.b(sb22, hashMap2, false);
            if (!TextUtils.isEmpty(b)) {
                this.d.b(b);
                return;
            }
            Message obtain2 = Message.obtain();
            obtain2.what = 100;
            Bundle bundle2 = new Bundle();
            bundle2.putString(ijiami_1011.s.s.s.d(new byte[]{10, 10, 89, 70}, "bc72d8"), ijiami_1011.s.s.s.d(new byte[]{-41, Byte.MIN_VALUE, -111, -127, -66, -22, -123, -38, -109, -42, -74, -55, -44, -105, -120, -116, -116, -61, -114, -39, -66, -40, -104, -47, -41, -112, -71, -126, -89, -61, -121, -3, -99, -41, -118, -9, -42, -120, -91, -125, -74, -55, -124, -57, -79, -42, -81, -55, -44, -93, -97, -127, -92, -50, -124, -29, -73, -41, -118, -9}, "139d8f"));
            obtain2.setData(bundle2);
            handler = this.d.k;
            handler.sendMessage(obtain2);
        } catch (Exception e) {
            str = d.f11980a;
            p.b(str, e.getMessage());
        }
    }
}
