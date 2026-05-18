package com.miui.zeus.mimo.sdk.base;

import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.b;
import com.miui.zeus.mimo.sdk.base.BaseAdImpl;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.f6;
import com.miui.zeus.mimo.sdk.i6;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import ijiami_1011.s.s.s;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class BaseAd<T extends BaseAdImpl> {
    private static final String TAG = s.d(new byte[]{118, 3, Ascii.SYN, 92, 116, 81}, "4be955");
    public T mAdImpl;

    public static class IBidding {
        public static final String EXPECT_COST_PRICE = s.d(new byte[]{32, 60, 96, 117, 113, 54, 62, 38, 125, 99, 99, 57, 53, 54, 121, 115, 119}, "ed002b");
        public static final String HIGHEST_LOSS_PRICE = s.d(new byte[]{124, 123, 114, Byte.MAX_VALUE, 113, 55, 53, 58, 126, Byte.MAX_VALUE, 100, 53, 107, 98, 103, 126, 119, 33}, "42574d");
        public static final String WIN_PRICE = s.d(new byte[]{103, 120, 42, 103, 51, 49, 40, 38, 119}, "01d8cc");
        public static final String LOSS_REASON = s.d(new byte[]{122, 126, 97, 96, 103, 107, 36, 36, 97, Byte.MAX_VALUE, 121}, "612389");
        public static final String ADN_ID = s.d(new byte[]{39, 116, Byte.MAX_VALUE, 57, 113, 117}, "f01f81");
    }

    public enum LossReason {
        TYPE_TIME_OUT(1, s.d(new byte[]{-116, -126, -75, -47, -14, -123, -114, -39, -66, -41, -102, ByteSourceJsonBootstrapper.UTF8_BOM_1, -127, -118, -75, -47, -14, -123, -120, -14, -122, -40, -120, -31, -115, -95, -113, -34, -15, -86, -119, -38, -75, -43, -72, -28, -125, -97, -82, -47, -7, -119, -123, -39, -88}, "d407e3")),
        TYPE_CACHE_EXPIRE(2, s.d(new byte[]{-43, -115, -93, -44, -53, -85, -124, -36, -115, -43, -90, -20, -38, -114, -73, -41, -6, -84}, "2101f3")),
        TYPE_LOWER_LIMIT_PRICE(3, s.d(new byte[]{Byte.MIN_VALUE, -120, -124, -123, -60, -34, -123, -40, -68, -44, -115, -24, -127, -118, -116, -122, -11, -24, -123, -40, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -115, -13, Byte.MIN_VALUE, -120, -124}, "d33cdb")),
        TYPE_LOWER_OTHER_BIDDER_PRICE(4, s.d(new byte[]{-46, -39, -45, -126, -58, -38, -123, -40, -68, -44, -115, -24, -45, -25, -46, Byte.MIN_VALUE, -35, -16, 3, 12, 86, 84, 82, Ascii.DC4}, "6bddff")),
        TYPE_HIT_BLACKLIST(5, s.d(new byte[]{-36, -114, -122, -45, -88, -67, -122, -20, -101, -42, -95, -1, -34, -102, -80, -45, -88, -118, -123, -35, -97, -39, -116, -9, -36, -89, -76, -45, -76, -94, -120, -27, -119, -40, -119, -9}, "979697")),
        TYPE_NO_PARTICIPATE(6, s.d(new byte[]{-125, -7, -97, -46, -18, -78, -123, -35, -68, -41, -100, -8, -127, -34, -126}, "ee57a0")),
        TYPE_OTHER(100, s.d(new byte[]{-121, -26, -113, Byte.MIN_VALUE, -97, ByteSourceJsonBootstrapper.UTF8_BOM_2, -124, -21, -83, -43, -84, -58, 78, 67}, "bc9e18"));

        private String message;
        private int value;

        LossReason(int i, String str) {
            this.value = i;
            this.message = str;
        }

        public String getMessage() {
            return this.message;
        }

        public int getValue() {
            return this.value;
        }
    }

    public long getId() {
        MimoAdInfo mimoAdInfo = this.mAdImpl.f6645a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.d;
        }
        return 0L;
    }

    public Map<String, Object> getMediaExtraInfo() {
        MimoAdInfo mimoAdInfo = this.mAdImpl.f6645a;
        return mimoAdInfo != null ? mimoAdInfo.j0 : new HashMap();
    }

    @Deprecated
    public void loss(LossReason lossReason) {
        if (lossReason != null) {
            this.mAdImpl.a(Collections.singletonMap(s.d(new byte[]{116, 118, 107, 99, 104, 51, 36, 36, 97, Byte.MAX_VALUE, 121}, "89807a"), lossReason));
        }
    }

    public void setMute(boolean z) {
        this.mAdImpl.a(z);
    }

    public void setPrice(long j) {
        this.mAdImpl.a(j);
    }

    @Deprecated
    public void win(long j) {
        T t = this.mAdImpl;
        Map<String, Long> singletonMap = Collections.singletonMap(s.d(new byte[]{113, 44, 126, 120, 119, 50, 53, 58, 126, Byte.MAX_VALUE, 100, 53, 102, 53, 107, 121, 113, 36}, "9e902a"), Long.valueOf(j));
        t.getClass();
        AdEvent adEvent = AdEvent.WIN;
        MimoAdInfo mimoAdInfo = t.f6645a;
        f6 f6Var = new f6();
        f6Var.d = singletonMap;
        b.a(adEvent, mimoAdInfo, (i6) null, f6Var);
    }

    @Deprecated
    public void loss(String str) {
        this.mAdImpl.a(Collections.singletonMap(s.d(new byte[]{124, 41, 49, 54, 105, 97, 36, 36, 97, Byte.MAX_VALUE, 121}, "0fbe63"), str));
    }

    public void loss(Map<String, Object> map) {
        this.mAdImpl.a(map);
    }

    public void win(Map<String, Long> map) {
        T t = this.mAdImpl;
        t.getClass();
        AdEvent adEvent = AdEvent.WIN;
        MimoAdInfo mimoAdInfo = t.f6645a;
        f6 f6Var = new f6();
        f6Var.d = map;
        b.a(adEvent, mimoAdInfo, (i6) null, f6Var);
    }
}
