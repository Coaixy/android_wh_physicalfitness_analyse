package com.tianmu.biz.utils.k1;

import android.content.Context;
import android.text.TextUtils;
import com.zjwh.android_wh_physicalfitness.secruity.SecretInfoFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final c f10390a = new c();
    }

    private c() {
    }

    private com.tianmu.biz.utils.k1.a a() {
        String a2 = a("gsm.version.baseband");
        if (a2 == null) {
            return new com.tianmu.biz.utils.k1.a(0, null);
        }
        return new com.tianmu.biz.utils.k1.a(a2.contains("1.0.0.0") ? 1 : 2, a2);
    }

    private com.tianmu.biz.utils.k1.a b() {
        String a2 = a("ro.product.board");
        if (a2 == null) {
            return new com.tianmu.biz.utils.k1.a(0, null);
        }
        String lowerCase = a2.toLowerCase();
        return new com.tianmu.biz.utils.k1.a((lowerCase.contains("android") || lowerCase.contains("goldfish")) ? 1 : 2, a2);
    }

    private com.tianmu.biz.utils.k1.a c() {
        String a2 = a("ro.build.flavor");
        if (a2 == null) {
            return new com.tianmu.biz.utils.k1.a(0, null);
        }
        String lowerCase = a2.toLowerCase();
        return new com.tianmu.biz.utils.k1.a((lowerCase.contains("vbox") || lowerCase.contains("sdk_gphone")) ? 1 : 2, a2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006e, code lost:
    
        if (r4.equals("cancro") == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.tianmu.biz.utils.k1.a d() {
        /*
            r7 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            java.lang.String r3 = "ro.hardware"
            java.lang.String r3 = r7.a(r3)
            if (r3 != 0) goto L13
            com.tianmu.biz.utils.k1.a r0 = new com.tianmu.biz.utils.k1.a
            r1 = 0
            r0.<init>(r2, r1)
            goto L7c
        L13:
            java.lang.String r4 = r3.toLowerCase()
            r4.hashCode()
            r5 = -1
            int r6 = r4.hashCode()
            switch(r6) {
                case -1367724016: goto L68;
                case -822798509: goto L5c;
                case 109271: goto L51;
                case 3570999: goto L46;
                case 3613077: goto L3a;
                case 100361430: goto L2f;
                case 937844646: goto L24;
                default: goto L22;
            }
        L22:
            r2 = r5
            goto L71
        L24:
            java.lang.String r2 = "android_x86"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L2d
            goto L22
        L2d:
            r2 = 6
            goto L71
        L2f:
            java.lang.String r2 = "intel"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L38
            goto L22
        L38:
            r2 = 5
            goto L71
        L3a:
            java.lang.String r2 = "vbox"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L44
            goto L22
        L44:
            r2 = 4
            goto L71
        L46:
            java.lang.String r2 = "ttvm"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L4f
            goto L22
        L4f:
            r2 = 3
            goto L71
        L51:
            java.lang.String r2 = "nox"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L5a
            goto L22
        L5a:
            r2 = r0
            goto L71
        L5c:
            java.lang.String r2 = "vbox86"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L66
            goto L22
        L66:
            r2 = r1
            goto L71
        L68:
            java.lang.String r6 = "cancro"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L71
            goto L22
        L71:
            switch(r2) {
                case 0: goto L75;
                case 1: goto L75;
                case 2: goto L75;
                case 3: goto L75;
                case 4: goto L75;
                case 5: goto L75;
                case 6: goto L75;
                default: goto L74;
            }
        L74:
            goto L76
        L75:
            r0 = r1
        L76:
            com.tianmu.biz.utils.k1.a r1 = new com.tianmu.biz.utils.k1.a
            r1.<init>(r0, r3)
            r0 = r1
        L7c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.biz.utils.k1.c.d():com.tianmu.biz.utils.k1.a");
    }

    private com.tianmu.biz.utils.k1.a e() {
        String a2 = a("ro.product.manufacturer");
        if (a2 == null) {
            return new com.tianmu.biz.utils.k1.a(0, null);
        }
        String lowerCase = a2.toLowerCase();
        return new com.tianmu.biz.utils.k1.a((lowerCase.contains("genymotion") || lowerCase.contains(SecretInfoFactory.SECRET_TYPE_NETEASE)) ? 1 : 2, a2);
    }

    private com.tianmu.biz.utils.k1.a f() {
        String a2 = a("ro.product.model");
        if (a2 == null) {
            return new com.tianmu.biz.utils.k1.a(0, null);
        }
        String lowerCase = a2.toLowerCase();
        return new com.tianmu.biz.utils.k1.a((lowerCase.contains("google_sdk") || lowerCase.contains("emulator") || lowerCase.contains("android sdk built for x86")) ? 1 : 2, a2);
    }

    private com.tianmu.biz.utils.k1.a g() {
        String a2 = a("ro.board.platform");
        if (a2 == null) {
            return new com.tianmu.biz.utils.k1.a(0, null);
        }
        return new com.tianmu.biz.utils.k1.a(a2.toLowerCase().contains("android") ? 1 : 2, a2);
    }

    public static final c h() {
        return b.f10390a;
    }

    private String a(String str) {
        String a2 = com.tianmu.biz.utils.k1.b.a().a(str);
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        return a2;
    }

    private boolean b(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.bluetooth");
    }

    private boolean c(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    public boolean a(Context context) {
        int i;
        if (context == null) {
            return true;
        }
        try {
            int i2 = d().f10388a;
            if (i2 != 0) {
                if (i2 == 1) {
                    return true;
                }
                i = 0;
            } else {
                i = 1;
            }
            int i3 = c().f10388a;
            if (i3 == 0) {
                i++;
            } else if (i3 == 1) {
                return true;
            }
            int i4 = f().f10388a;
            if (i4 == 0) {
                i++;
            } else if (i4 == 1) {
                return true;
            }
            int i5 = e().f10388a;
            if (i5 == 0) {
                i++;
            } else if (i5 == 1) {
                return true;
            }
            int i6 = b().f10388a;
            if (i6 == 0) {
                i++;
            } else if (i6 == 1) {
                return true;
            }
            int i7 = g().f10388a;
            if (i7 == 0) {
                i++;
            } else if (i7 == 1) {
                return true;
            }
            int i8 = a().f10388a;
            if (i8 == 0) {
                i += 2;
            } else if (i8 == 1) {
                return true;
            }
            if (!c(context)) {
                i++;
            }
            if (!b(context)) {
                i++;
            }
            return i > 3;
        } catch (Throwable unused) {
            return true;
        }
    }
}
