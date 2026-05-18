package com.xiaomi.onetrack;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.OneTrack;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class Configuration {

    /* renamed from: a, reason: collision with root package name */
    private String f11843a;
    private String b;
    private String c;
    private boolean d;
    private String e;
    private OneTrack.Mode f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private String m;
    private boolean n;
    private String o;
    private OneTrack.IEventHook p;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private String f11844a;
        private String b;
        private String c;
        private boolean d;
        private String e;
        private String m;
        private String o;
        private OneTrack.Mode f = OneTrack.Mode.APP;
        private boolean g = true;
        private boolean h = true;
        private boolean i = true;
        private boolean j = false;
        private boolean k = true;
        private boolean l = false;
        private boolean n = false;

        public Configuration build() {
            return new Configuration(this);
        }

        public Builder setAdEventAppId(String str) {
            this.o = str;
            return this;
        }

        public Builder setAppId(String str) {
            this.f11844a = str;
            return this;
        }

        public Builder setAutoTrackActivityAction(boolean z) {
            this.k = z;
            return this;
        }

        public Builder setChannel(String str) {
            this.c = str;
            return this;
        }

        public Builder setExceptionCatcherEnable(boolean z) {
            this.j = z;
            return this;
        }

        @Deprecated
        public Builder setGAIDEnable(boolean z) {
            this.g = z;
            return this;
        }

        public Builder setImeiEnable(boolean z) {
            this.i = z;
            return this;
        }

        public Builder setImsiEnable(boolean z) {
            this.h = z;
            return this;
        }

        public Builder setInstanceId(String str) {
            this.m = str;
            return this;
        }

        public Builder setInternational(boolean z) {
            this.d = z;
            return this;
        }

        public Builder setMode(OneTrack.Mode mode) {
            this.f = mode;
            return this;
        }

        public Builder setOverrideMiuiRegionSetting(boolean z) {
            this.l = z;
            return this;
        }

        public Builder setPluginId(String str) {
            this.b = str;
            return this;
        }

        public Builder setRegion(String str) {
            this.e = str;
            return this;
        }

        public Builder setUseCustomPrivacyPolicy(boolean z) {
            this.n = z;
            return this;
        }
    }

    private Configuration(Builder builder) {
        this.f = OneTrack.Mode.APP;
        this.g = true;
        this.h = true;
        this.i = true;
        this.k = true;
        this.l = false;
        this.n = false;
        this.f11843a = builder.f11844a;
        this.b = builder.b;
        this.c = builder.c;
        this.d = builder.d;
        this.e = builder.e;
        this.f = builder.f;
        this.g = builder.g;
        this.i = builder.i;
        this.h = builder.h;
        this.j = builder.j;
        this.k = builder.k;
        this.l = builder.l;
        this.m = builder.m;
        this.n = builder.n;
        this.o = builder.o;
    }

    private String a(String str) {
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(str) || str.length() <= 4) {
            sb.append(str);
        } else {
            for (int i = 0; i < str.length(); i++) {
                if (i == 0 || i == 1 || i == str.length() - 2 || i == str.length() - 1) {
                    sb.append(str.charAt(i));
                } else {
                    sb.append(s.d(new byte[]{Ascii.GS}, "75e922"));
                }
            }
        }
        return sb.toString();
    }

    public String getAdEventAppId() {
        return this.o;
    }

    public String getAppId() {
        return this.f11843a;
    }

    public String getChannel() {
        return this.c;
    }

    public String getInstanceId() {
        return this.m;
    }

    public OneTrack.Mode getMode() {
        return this.f;
    }

    public String getPluginId() {
        return this.b;
    }

    public String getRegion() {
        return this.e;
    }

    public boolean isAutoTrackActivityAction() {
        return this.k;
    }

    public boolean isExceptionCatcherEnable() {
        return this.j;
    }

    @Deprecated
    public boolean isGAIDEnable() {
        return this.g;
    }

    public boolean isIMEIEnable() {
        return this.i;
    }

    public boolean isIMSIEnable() {
        return this.h;
    }

    public boolean isInternational() {
        return this.d;
    }

    public boolean isOverrideMiuiRegionSetting() {
        return this.l;
    }

    public boolean isUseCustomPrivacyPolicy() {
        return this.n;
    }

    public String toString() {
        try {
            return s.d(new byte[]{119, 10, 15, 85, 12, 5, Ascii.DC4, Ascii.ETB, 83, 68, 94, 9, 90, Ascii.RS, 0, 67, Ascii.NAK, 43, 5, 88, Ascii.NAK}, "4ea3eb") + a(this.f11843a) + '\'' + s.d(new byte[]{74, 66, SignedBytes.MAX_POWER_OF_TWO, 89, Ascii.SYN, 95, 8, 11, 123, 84, 10, 65}, "fb05c8") + a(this.b) + '\'' + s.d(new byte[]{77, Ascii.SYN, 1, 80, 83, 89, 15, 0, 94, 13, 16}, "a6b827") + this.c + '\'' + s.d(new byte[]{26, 66, 13, 92, SignedBytes.MAX_POWER_OF_TWO, 84, 19, 11, 83, 68, 94, 9, 88, 3, 8, 15}, "6bd241") + this.d + s.d(new byte[]{Ascii.DC4, 67, 65, 3, 5, 94, 14, 11, 15, Ascii.ETB}, "8c3fb7") + this.e + '\'' + s.d(new byte[]{Ascii.CAN, 66, 91, Ascii.DC2, 80, 69, 19, 12, 86, 85, 122, 15, 65, 11, 102, 1, 82, 94, 14, 11, 97, 85, 67, Ascii.DC2, 93, 12, 83, 89}, "4b4d57") + this.l + s.d(new byte[]{26, 70, 88, 11, 92, 87, 92}, "6f5d82") + this.f + s.d(new byte[]{Ascii.GS, 70, 117, 121, 126, 119, 36, 11, 83, 82, 91, 3, 12}, "1f2873") + this.g + s.d(new byte[]{Ascii.NAK, Ascii.DC4, Byte.MAX_VALUE, 125, 99, 47, 36, 11, 83, 82, 91, 3, 4}, "94600f") + this.h + s.d(new byte[]{77, Ascii.DC2, 44, 120, 35, Byte.MAX_VALUE, 36, 11, 83, 82, 91, 3, 92}, "a2e5f6") + this.i + s.d(new byte[]{79, 67, 36, 65, 1, 82, 17, 17, 91, 95, 89, 37, 2, Ascii.ETB, 2, 81, 7, 69, 36, 11, 83, 82, 91, 3, 94}, "cca9b7") + this.j + s.d(new byte[]{Ascii.CAN, 67, 93, 89, 75, 69, 0, 11, 81, 85, 126, 2, 9}, "4c4781") + a(this.m) + '}';
        } catch (Exception unused) {
            return "";
        }
    }
}
