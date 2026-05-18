package com.kwad.sdk.utils;

import android.os.Build;
import android.text.TextUtils;
import com.byazt.pw.BaseConstants;
import com.igexin.assist.control.xiaomi.XmSystemUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bd {
    private static String bpa;
    private static String bpb;

    public static boolean Ur() {
        return hY(BaseConstants.ROM_OPPO_UPPER_CONSTANT);
    }

    public static boolean Us() {
        return hY("VIVO");
    }

    public static boolean VR() {
        return hY("EMUI");
    }

    public static boolean VS() {
        return hY("MIUI");
    }

    public static boolean VT() {
        return hY("FLYME");
    }

    public static boolean VU() {
        return hY("SMARTISAN");
    }

    public static String getName() {
        if (bpa == null) {
            hY("");
        }
        return bpa;
    }

    public static String getVersion() {
        if (bpb == null) {
            hY("");
        }
        return bpb;
    }

    private static boolean hY(String str) {
        String str2 = bpa;
        if (str2 != null) {
            return str2.contains(str);
        }
        String str3 = bs.get("ro.build.version.opporom");
        bpb = str3;
        if (TextUtils.isEmpty(str3)) {
            String str4 = bs.get("ro.vivo.os.version");
            bpb = str4;
            if (TextUtils.isEmpty(str4)) {
                String str5 = bs.get("ro.build.version.emui");
                bpb = str5;
                if (TextUtils.isEmpty(str5)) {
                    String str6 = bs.get(XmSystemUtils.KEY_VERSION_MIUI);
                    bpb = str6;
                    if (TextUtils.isEmpty(str6)) {
                        String str7 = bs.get("ro.product.system.manufacturer");
                        bpb = str7;
                        if (TextUtils.isEmpty(str7)) {
                            String str8 = bs.get("ro.smartisan.version");
                            bpb = str8;
                            if (!TextUtils.isEmpty(str8)) {
                                bpa = "SMARTISAN";
                            } else if (bs.get("ro.product.manufacturer").toUpperCase().contains("SAMSUNG")) {
                                bpa = "SAMSUNG";
                            } else {
                                String str9 = Build.DISPLAY;
                                bpb = str9;
                                if (str9.toUpperCase().contains("FLYME")) {
                                    bpa = "FLYME";
                                } else {
                                    bpb = "unknown";
                                    bpa = Build.MANUFACTURER.toUpperCase();
                                }
                            }
                        } else {
                            bpa = "OnePlus";
                        }
                    } else {
                        bpa = "MIUI";
                    }
                } else {
                    bpa = "EMUI";
                }
            } else {
                bpa = "VIVO";
            }
        } else {
            bpa = BaseConstants.ROM_OPPO_UPPER_CONSTANT;
        }
        return bpa.contains(str);
    }
}
