package com.opos.mobad.cmn.func.b;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class h {

    /* renamed from: com.opos.mobad.cmn.func.b.h$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8172a;

        static {
            int[] iArr = new int[a.values().length];
            f8172a = iArr;
            try {
                iArr[a.NON_CLICK_BT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8172a[a.OUT_COUPONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8172a[a.FLOAT_LAYER_INTERSTITIAL_RETAIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8172a[a.SHAKE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8172a[a.FORWARD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8172a[a.TILT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8172a[a.LIGHT_INTERACTIVE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8172a[a.CLICK_BT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8172a[a.VIDEO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8172a[a.FLOAT_LAYER_CLICK_BT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8172a[a.FLOAT_LAYER_SHAKE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8172a[a.FLOAT_LAYER_NON_CLICK_BT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public static int a() {
        return View.generateViewId();
    }

    public static Bitmap a(int i, Bitmap bitmap) {
        if (bitmap == null || i <= 0) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth() * i, bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        for (int i2 = 0; i2 < i; i2++) {
            canvas.drawBitmap(bitmap, bitmap.getWidth() * i2, 0.0f, (Paint) null);
        }
        return createBitmap;
    }

    public static BitmapDrawable a(Context context, Bitmap bitmap) {
        if (bitmap != null) {
            return context == null ? new BitmapDrawable(bitmap) : new BitmapDrawable(context.getResources(), bitmap);
        }
        return null;
    }

    public static String a(Context context, AdItemData adItemData, boolean z) {
        String str;
        MaterialData materialData;
        if (adItemData != null && (materialData = adItemData.i().get(0)) != null) {
            str = "立刻打开";
            if (!z) {
                if (TextUtils.isEmpty(materialData.V())) {
                    switch (materialData.d()) {
                        case 1:
                            str = "点击查看";
                            break;
                        case 2:
                            if (com.opos.cmn.an.d.a.a(materialData.i()) || !com.opos.cmn.an.h.d.a.d(context, materialData.i())) {
                                str = "点击安装";
                                break;
                            }
                            break;
                        case 3:
                            if (com.opos.cmn.an.d.a.a(materialData.i()) || !com.opos.cmn.an.h.d.a.d(context, materialData.i())) {
                                str = "立即下载";
                                break;
                            }
                            break;
                        case 5:
                            str = "查看详情";
                            break;
                        case 6:
                            str = "秒开";
                            break;
                        case 7:
                            str = "打开";
                            break;
                    }
                } else {
                    str = materialData.V();
                }
            }
            com.opos.cmn.an.f.a.b("ViewUtils", "getClickBnText=" + str);
            return str;
        }
        str = "";
        com.opos.cmn.an.f.a.b("ViewUtils", "getClickBnText=" + str);
        return str;
    }

    public static void a(Activity activity) {
        if (activity != null) {
            activity.requestWindowFeature(1);
        }
    }

    public static void a(Activity activity, String str) {
        if (activity != null) {
            try {
                Window window = activity.getWindow();
                window.getDecorView().setSystemUiVisibility(1280);
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(Color.parseColor(str));
                a(activity, true);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("ViewUtils", "setWhiteStatusBar", (Throwable) e);
            }
        }
    }

    private static void a(Activity activity, boolean z) {
        if (activity != null) {
            try {
                Window window = activity.getWindow();
                window.addFlags(Integer.MIN_VALUE);
                int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
                window.getDecorView().setSystemUiVisibility(z ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("ViewUtils", "", (Throwable) e);
            }
        }
    }

    public static void a(View view, Drawable drawable) {
        if (view == null || drawable == null) {
            return;
        }
        view.setBackground(drawable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        if (r2.S() != 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        if (r2.H() != 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        if (r2.d() != 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        if (r2.G() != 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        if (r2.T() != 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        r0 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(com.opos.mobad.model.data.AdItemData r2, com.opos.mobad.cmn.func.b.a r3) {
        /*
            r0 = 0
            if (r2 == 0) goto L40
            java.util.List r2 = r2.i()
            java.lang.Object r2 = r2.get(r0)
            com.opos.mobad.model.data.MaterialData r2 = (com.opos.mobad.model.data.MaterialData) r2
            if (r2 == 0) goto L40
            int[] r1 = com.opos.mobad.cmn.func.b.h.AnonymousClass1.f8172a
            int r3 = r3.ordinal()
            r3 = r1[r3]
            r1 = 1
            switch(r3) {
                case 1: goto L39;
                case 2: goto L32;
                case 3: goto L32;
                case 4: goto L32;
                case 5: goto L32;
                case 6: goto L32;
                case 7: goto L32;
                case 8: goto L32;
                case 9: goto L2b;
                case 10: goto L24;
                case 11: goto L24;
                case 12: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L40
        L1c:
            int r2 = r2.T()
            if (r2 == 0) goto L40
        L22:
            r0 = r1
            goto L40
        L24:
            int r2 = r2.S()
            if (r2 == 0) goto L40
            goto L22
        L2b:
            int r2 = r2.H()
            if (r2 == 0) goto L40
            goto L22
        L32:
            int r2 = r2.d()
            if (r2 == 0) goto L40
            goto L22
        L39:
            int r2 = r2.G()
            if (r2 == 0) goto L40
            goto L22
        L40:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "isValidClickWithInteraction result ="
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "ViewUtils"
            com.opos.cmn.an.f.a.b(r3, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.cmn.func.b.h.a(com.opos.mobad.model.data.AdItemData, com.opos.mobad.cmn.func.b.a):boolean");
    }
}
