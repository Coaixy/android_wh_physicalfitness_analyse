package com.miui.zeus.mimo.sdk.click;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.f2;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.p3;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.q3;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.r6;
import com.miui.zeus.mimo.sdk.v3;
import ijiami_1011.s.s.s;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class CommonActionHandler {

    /* renamed from: a, reason: collision with root package name */
    public long f6662a;
    public c b;
    public b c;
    public final p3 d;

    public class a implements q3 {
        public a() {
        }

        public void a(ClickActionType clickActionType, boolean z) {
            b bVar = CommonActionHandler.this.c;
            if (bVar != null) {
                f2 f2Var = (f2) bVar;
                MimoAdInfo mimoAdInfo = f2Var.f;
                if (mimoAdInfo.C0 <= 0 || (mimoAdInfo.o() && !r6.a(p8.f6839a, f2Var.f))) {
                    f2Var.r = false;
                } else {
                    f2Var.r = true;
                    f2Var.s = SystemClock.elapsedRealtime();
                }
            }
            c cVar = CommonActionHandler.this.b;
            if (cVar != null) {
                cVar.a(z);
            }
        }
    }

    public interface b {
    }

    public interface c {
        void a(boolean z);
    }

    public CommonActionHandler(Context context, Activity activity, r3 r3Var) {
        DeepLinkHandler deepLinkHandler = new DeepLinkHandler(context, r3Var);
        v3 v3Var = new v3(context, activity, r3Var);
        v3Var.a(deepLinkHandler);
        MarketDownloadHandler marketDownloadHandler = new MarketDownloadHandler(context, r3Var);
        this.d = marketDownloadHandler;
        marketDownloadHandler.a(v3Var);
    }

    public void a() {
        try {
            this.d.a();
        } catch (Exception unused) {
            m.b(s.d(new byte[]{37, 91, 90, 15, 9, 12, 32, 6, 70, 89, 88, 8, 46, 85, 89, 6, 10, 7, 19}, "f47bfb"), s.d(new byte[]{7, 86, Ascii.SYN, 71, 65, 92, Ascii.CAN}, "c3e333"));
        }
    }

    public final void b(MimoAdInfo mimoAdInfo, ClickAreaType clickAreaType) {
        if (mimoAdInfo.w()) {
            try {
                if (!r6.a()) {
                    Context context = p8.f6839a;
                    m.b(s.d(new byte[]{32, 10, 88, 15, 92, 88, 32, 6, 70, 89, 88, 8, 43, 4, 91, 6, 95, 83, 19}, "ce5b36"), s.d(new byte[]{84, 87, 67, 8, 1, 93, 65, 11, 93, 68, Ascii.ETB, Ascii.NAK, 69, 66, 69, 14, 16, 76, 65, Ascii.DC4, 71, 89, 84, 13, 16, 85, 84, 12, 7, Ascii.CAN, 8, 11, 65, 68, 86, 10, 92}, "025ab8"));
                    Toast.makeText(context, s.d(new byte[]{-37, -101, -125, -48, -80, -66, -124, -24, -75, -41, -115, -63, -42, -68, -124, -48, -96, -80, -124, -33, -91, Ascii.US, -46, -39, -104, -46, -107, -77, -45, -88, -41, -125, -92, Byte.MIN_VALUE, -48, ByteSourceJsonBootstrapper.UTF8_BOM_1, ByteSourceJsonBootstrapper.UTF8_BOM_2, -46, -88, -103, -38, -118, -19, Byte.MIN_VALUE, -94, -106, -46, -18, -86, -46, -93, -107, -45, -123, -12, -125, ByteSourceJsonBootstrapper.UTF8_BOM_2, -93, -46, -38, -77, -47, -114, -95, -46, -94, -55}, "344556"), 0).show();
                    com.miui.zeus.mimo.sdk.b.a(mimoAdInfo, s.d(new byte[]{43, 120, 55, 57, 96, 55, 49, 53, 125, 98, 99, 57, 49, 126, 45, Utf8.REPLACEMENT_BYTE, 108, 37, 32, 40, 119, 111, 118, 34}, "e7cf3b"), s.d(new byte[]{1, 84, 12, 81, 13}, "b8e2f0"), System.currentTimeMillis(), (String) null, (String) null);
                    return;
                }
            } catch (Throwable unused) {
            }
        }
        this.d.a(mimoAdInfo, clickAreaType, new a(), false);
    }

    public boolean c(MimoAdInfo mimoAdInfo, @Nullable ClickAreaType clickAreaType) {
        String str;
        String d;
        if (mimoAdInfo == null) {
            m.b(s.d(new byte[]{38, 86, 91, 9, 88, 95, 32, 6, 70, 89, 88, 8, 45, 88, 88, 0, 91, 84, 19}, "e96d71"), s.d(new byte[]{84, 93, 42, 15, 94, 91, 65, 12, 65, 16, 89, 19, 89, 85, -116, -35, -76, -48, -39, -24, -41, ByteSourceJsonBootstrapper.UTF8_BOM_3, -104, -127, -73, Byte.MIN_VALUE, -122, -26, -125}, "59ca84"));
            return false;
        }
        if (clickAreaType == null || mimoAdInfo.a(clickAreaType) != ClickEventType.CLICK_DISABLE) {
            return true;
        }
        if (mimoAdInfo.o()) {
            str = s.d(new byte[]{-47, -73, -98, -121, -115, ByteSourceJsonBootstrapper.UTF8_BOM_2, -119, -40, -113, -41, -122, -35, -47, -127, -114, -122, -92, -70, -114, -39, -66}, "481c50") + clickAreaType.getDescribe() + s.d(new byte[]{-124, ByteSourceJsonBootstrapper.UTF8_BOM_1, -114, -43, -83, -5, -123, -35, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -72, -55, -122, -31, -115, -43, -75, -33}, "ac402d");
            d = s.d(new byte[]{115, 13, 95, 95, 9, 8, 32, 6, 70, 89, 88, 8, 120, 3, 92, 86, 10, 3, 19}, "0b22ff");
        } else {
            str = s.d(new byte[]{-40, -5, -82, -36, -36, ByteSourceJsonBootstrapper.UTF8_BOM_3, -119, -40, -113, -41, -122, -35, -44, -33, -113, -35, -11, -66, -114, -39, -66}, "1f08d4") + clickAreaType.getDescribe() + s.d(new byte[]{Byte.MIN_VALUE, -67, -115, -42, -5, -88, -123, -35, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -72, -55, -126, -77, -114, -42, -29, -116}, "e173d7");
            d = s.d(new byte[]{33, 88, 93, 14, 11, 93, 32, 6, 70, 89, 88, 8, 42, 86, 94, 7, 8, 86, 19}, "b70cd3");
        }
        m.a(d, str);
        return false;
    }

    public void a(MimoAdInfo mimoAdInfo, ClickAreaType clickAreaType) {
        String d;
        String d2;
        String str;
        String d3;
        String str2;
        String d4;
        if (mimoAdInfo == null) {
            m.b(s.d(new byte[]{123, 86, 8, 89, 9, 10, 32, 6, 70, 89, 88, 8, 112, 88, 11, 80, 10, 1, 19}, "89e4fd"), s.d(new byte[]{86, 6, 120, 89, 0, 95, 65, 12, 65, 16, 89, 19, 91, 14, -34, -117, -22, -44, -39, -24, -41, ByteSourceJsonBootstrapper.UTF8_BOM_3, -104, -127, -75, -37, -44, -80, -35}, "7b17f0"));
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (uptimeMillis - this.f6662a > 1000) {
            this.f6662a = uptimeMillis;
            if (clickAreaType != null) {
                if (TextUtils.equals(s.d(new byte[]{13, 84, Ascii.DC2, 95, 69, 93}, "c5f638"), mimoAdInfo.W)) {
                    m.a(s.d(new byte[]{38, 10, 12, 92, 89, 94, 32, 6, 70, 89, 88, 8, 45, 4, 15, 85, 90, 85, 19}, "eea160"), s.d(new byte[]{-33, ByteSourceJsonBootstrapper.UTF8_BOM_2, -36, -122, -78, -39, -123, -33, -76, -40, -80, -52, -34, -127, -41, -123, -86, -15, -124, -36, -115, -43, -90, -20, -35, -75, -33, -122, -86, -3, -114, -39, -66, -39, -116, -2, -48, -105, -63, -121, -115, -23, -119, -40, -113, -42, -95, -33, -35, -123, -22}, "89ec5b"));
                    b(mimoAdInfo, clickAreaType);
                    return;
                }
                if (c(mimoAdInfo, clickAreaType)) {
                    if (TextUtils.equals(s.d(new byte[]{16, 1, 94, Ascii.NAK, 85, 83, Ascii.NAK, 0, 109, 89, 84, 9, 10}, "dd3e92"), mimoAdInfo.W)) {
                        mimoAdInfo.a(ClickEventType.CLICK_NO_AUTO_DOWNLOAD);
                        b(mimoAdInfo, clickAreaType);
                        return;
                    }
                    ClickEventType a2 = mimoAdInfo.a(clickAreaType);
                    if (a2 == ClickEventType.CLICK_DISABLE) {
                        if (mimoAdInfo.o()) {
                            str2 = s.d(new byte[]{-127, -68, -106, -122, -37, -67, -119, -40, -113, -41, -122, -35, -127, -118, -122, -121, -14, -68, -114, -39, -66}, "d39bc6") + clickAreaType.getDescribe() + s.d(new byte[]{-36, ByteSourceJsonBootstrapper.UTF8_BOM_1, -116, -125, -5, -7, -123, -35, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -72, -55, -34, -31, -113, -125, -29, -35}, "9c6fdf");
                            d4 = s.d(new byte[]{39, 9, 88, 15, 94, 10, 32, 6, 70, 89, 88, 8, 44, 7, 91, 6, 93, 1, 19}, "df5b1d");
                        } else {
                            str2 = s.d(new byte[]{-38, -2, -88, -48, -39, -72, -119, -40, -113, -41, -122, -35, -42, -38, -119, -47, -16, -71, -114, -39, -66}, "3c64a3") + clickAreaType.getDescribe() + s.d(new byte[]{-121, -72, -115, -35, -89, -6, -123, -35, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -72, -55, -123, -74, -114, -35, ByteSourceJsonBootstrapper.UTF8_BOM_3, -34}, "b4788e");
                            d4 = s.d(new byte[]{38, 9, 90, 92, 11, 92, 32, 6, 70, 89, 88, 8, 45, 7, 89, 85, 8, 87, 19}, "ef71d2");
                        }
                        m.a(d4, str2);
                        return;
                    }
                    int ordinal = a2.ordinal();
                    if (ordinal != 0) {
                        if (ordinal != 2) {
                            if (ordinal == 3) {
                                str = s.d(new byte[]{-122, ByteSourceJsonBootstrapper.UTF8_BOM_2, -50, -122, -34, ByteSourceJsonBootstrapper.UTF8_BOM_3, -119, -40, -113, -41, -122, -35, -122, -115, -34, -121, -9, -66, -114, -39, -66, -41, -75, -33, -122, -77, -38, -122, -36, -78}, "c4abf4") + clickAreaType.getDescribe() + s.d(new byte[]{-45, -75, -37, -41, -90, -5, -114, -39, -66, -39, -86, -8, -34, -66, -53, -41, -77, -52, -123, -35, -71, -40, -118, -37, -48, -81, -40, -41, -123, -21}, "69a29d");
                                d3 = s.d(new byte[]{122, 88, 93, 88, 94, 88, 32, 6, 70, 89, 88, 8, 113, 86, 94, 81, 93, 83, 19}, "970516");
                            }
                            mimoAdInfo.a(a2);
                            b(mimoAdInfo, clickAreaType);
                            return;
                        }
                        str = s.d(new byte[]{-41, -72, -51, -36, -119, -67, -119, -40, -113, -41, -122, -35, -41, -114, -35, -35, -96, -68, -114, -39, -66, -41, -75, -33, -41, -80, -39, -36, -117, -80}, "27b816") + clickAreaType.getDescribe() + s.d(new byte[]{-47, ByteSourceJsonBootstrapper.UTF8_BOM_3, -39, -41, -3, -4, -114, -39, -66, -40, -80, -52, -47, -71, -53, -42, -38, -24, -119, -40, -113, -42, -95, -33, -47, -113, -20}, "43c2bc");
                        d3 = s.d(new byte[]{119, 93, 8, 94, 12, 8, 32, 6, 70, 89, 88, 8, 124, 83, 11, 87, 15, 3, 19}, "42e3cf");
                    } else if (mimoAdInfo.o()) {
                        str = s.d(new byte[]{-35, ByteSourceJsonBootstrapper.UTF8_BOM_2, -98, -48, -115, -71, -119, -40, -113, -41, -122, -35, -35, -115, -114, -47, -92, -72, -114, -39, -66, -41, -75, -33, -35, -77, -118, -48, -113, -76}, "841452") + clickAreaType.getDescribe() + s.d(new byte[]{-35, -71, -120, Byte.MIN_VALUE, -84, -90, -114, -39, -66, -39, -116, -2, -48, -101, -106, -127, -117, -78, -119, -40, -113, -42, -95, -33, -35, -119, -67}, "852e39");
                        d3 = s.d(new byte[]{37, 90, 84, 93, 91, 11, 32, 6, 70, 89, 88, 8, 46, 84, 87, 84, 88, 0, 19}, "f5904e");
                    } else {
                        str = s.d(new byte[]{-117, -83, -8, -122, -119, -18, -119, -40, -113, -41, -122, -35, -121, -119, -39, -121, -96, ByteSourceJsonBootstrapper.UTF8_BOM_1, -114, -39, -66}, "b0fb1e") + clickAreaType.getDescribe() + s.d(new byte[]{-47, -71, -126, -127, -88, -85, -124, -22, -99, -41, -75, -33, -47, -78, -125}, "458d74");
                        d3 = s.d(new byte[]{119, 86, 95, 91, 87, 15, 32, 6, 70, 89, 88, 8, 124, 88, 92, 82, 84, 4, 19}, "49268a");
                    }
                    m.a(d3, str);
                    mimoAdInfo.a(a2);
                    b(mimoAdInfo, clickAreaType);
                    return;
                }
                return;
            }
            d = s.d(new byte[]{38, 9, 11, 93, 92, 89, 32, 6, 70, 89, 88, 8, 45, 7, 8, 84, 95, 82, 19}, "eff037");
            d2 = s.d(new byte[]{83, 93, 92, 83, 94, 34, 19, 0, 83, 100, 78, Ascii.SYN, 85, 17, 92, 67, Ascii.NAK, 13, Ascii.DC4, 9, 94, -33, -117, -22, -44, -119, -72, -43, -70, -52, -122, -25, -117, -43, -80, -35}, "01505c");
        } else {
            d = s.d(new byte[]{119, 12, 12, 89, 89, 93, 32, 6, 70, 89, 88, 8, 124, 2, 15, 80, 90, 86, 19}, "4ca463");
            d2 = s.d(new byte[]{-47, -117, -111, -45, -97, -112, -122, -25, -117, -43, -80, -35, -36, -92, -127, -36, -87, -91, -121, -14, -124, -39, -96, -46, -48, -105, -97, -46, -84, -100}, "535531");
        }
        m.b(d, d2);
    }

    public boolean b() {
        p3 p3Var = this.d;
        if (p3Var instanceof MarketDownloadHandler) {
            return ((MarketDownloadHandler) p3Var).f;
        }
        return false;
    }
}
