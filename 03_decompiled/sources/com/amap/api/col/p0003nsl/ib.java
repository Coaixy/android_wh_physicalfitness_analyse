package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import com.acse.ottn.p3;
import com.alibaba.idst.nui.FileUtil;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ib {
    private static String b = "autonavi_Resource";
    private static String c = "1_1_0";
    private static String e = ".jar";
    private static String f = b + c + e;
    private static String d = ".png";
    private static String g = b + c + d;
    private static String h = "";
    private static String i = h + f;
    private static Resources j = null;
    private static Resources.Theme k = null;
    private static hz l = null;

    /* renamed from: a, reason: collision with root package name */
    public static int f2750a = -1;
    private static boolean m = false;

    public static boolean a(Context context) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!il.f2771a || m) {
            return true;
        }
        File a2 = hx.a(context);
        if (a2 != null) {
            h = a2.getAbsolutePath();
            i = h + "/" + f;
        }
        if (!c(context)) {
            return false;
        }
        j = a(context, i);
        m = true;
        return true;
    }

    public static Resources b(Context context) {
        Resources resources = j;
        return resources != null ? resources : context.getResources();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[Catch: IOException -> 0x0061, TRY_LEAVE, TryCatch #3 {IOException -> 0x0061, blocks: (B:23:0x005d, B:13:0x0065), top: B:22:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean c(android.content.Context r9) {
        /*
            java.lang.String r0 = "copyResourceJarToAppFilesDir(Context ctx)"
            java.lang.String r1 = "ResourcesUtil"
            r2 = 0
            r3 = 0
            android.content.res.Resources r9 = r9.getResources()     // Catch: java.lang.Throwable -> L71
            android.content.res.AssetManager r9 = r9.getAssets()     // Catch: java.lang.Throwable -> L71
            java.lang.String r4 = com.amap.api.col.p0003nsl.ib.g     // Catch: java.lang.Throwable -> L71
            java.io.InputStream r9 = r9.open(r4)     // Catch: java.lang.Throwable -> L71
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L2f
            java.lang.String r5 = com.amap.api.col.p0003nsl.ib.i     // Catch: java.lang.Throwable -> L2f
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L2f
            boolean r5 = r4.exists()     // Catch: java.lang.Throwable -> L2f
            if (r5 == 0) goto L33
            long r5 = r4.length()     // Catch: java.lang.Throwable -> L2f
            int r7 = r9.available()     // Catch: java.lang.Throwable -> L2f
            long r7 = (long) r7     // Catch: java.lang.Throwable -> L2f
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L5b
            goto L33
        L2f:
            r4 = move-exception
            r5 = r3
        L31:
            r3 = r9
            goto L73
        L33:
            boolean r5 = r4.exists()     // Catch: java.lang.Throwable -> L2f
            if (r5 == 0) goto L3c
            r4.delete()     // Catch: java.lang.Throwable -> L2f
        L3c:
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L2f
            java.lang.String r5 = com.amap.api.col.p0003nsl.ib.h     // Catch: java.lang.Throwable -> L2f
            java.lang.String r6 = com.amap.api.col.p0003nsl.ib.f     // Catch: java.lang.Throwable -> L2f
            r4.<init>(r5, r6)     // Catch: java.lang.Throwable -> L2f
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L2f
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L2f
            r3 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L58
        L4e:
            int r4 = r9.read(r3)     // Catch: java.lang.Throwable -> L58
            if (r4 <= 0) goto L5a
            r5.write(r3, r2, r4)     // Catch: java.lang.Throwable -> L58
            goto L4e
        L58:
            r4 = move-exception
            goto L31
        L5a:
            r3 = r5
        L5b:
            if (r9 == 0) goto L63
            r9.close()     // Catch: java.io.IOException -> L61
            goto L63
        L61:
            r9 = move-exception
            goto L69
        L63:
            if (r3 == 0) goto L6f
            r3.close()     // Catch: java.io.IOException -> L61
            goto L6f
        L69:
            r9.printStackTrace()
            com.amap.api.col.p0003nsl.nv.c(r9, r1, r0)
        L6f:
            r9 = 1
            return r9
        L71:
            r4 = move-exception
            r5 = r3
        L73:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L8e
            com.amap.api.col.p0003nsl.nv.c(r4, r1, r0)     // Catch: java.lang.Throwable -> L8e
            if (r3 == 0) goto L81
            r3.close()     // Catch: java.io.IOException -> L7f
            goto L81
        L7f:
            r9 = move-exception
            goto L87
        L81:
            if (r5 == 0) goto L8d
            r5.close()     // Catch: java.io.IOException -> L7f
            goto L8d
        L87:
            r9.printStackTrace()
            com.amap.api.col.p0003nsl.nv.c(r9, r1, r0)
        L8d:
            return r2
        L8e:
            r9 = move-exception
            if (r3 == 0) goto L97
            r3.close()     // Catch: java.io.IOException -> L95
            goto L97
        L95:
            r2 = move-exception
            goto L9d
        L97:
            if (r5 == 0) goto La3
            r5.close()     // Catch: java.io.IOException -> L95
            goto La3
        L9d:
            r2.printStackTrace()
            com.amap.api.col.p0003nsl.nv.c(r2, r1, r0)
        La3:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ib.c(android.content.Context):boolean");
    }

    public static Resources.Theme b() {
        try {
            if (k == null) {
                k = j.newTheme();
                k.applyStyle(a("com.android.internal.R.style.Theme"), true);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "ResourcesUtil", "getTheme()");
        }
        return k;
    }

    private static Resources a(Context context, String str) {
        AssetManager assetManager;
        AssetManager assetManager2 = null;
        try {
            Class<?> cls = Class.forName("android.content.res.AssetManager");
            assetManager = (AssetManager) cls.newInstance();
            try {
                cls.getDeclaredMethod("addAssetPath", String.class).invoke(assetManager, str);
            } catch (Throwable th) {
                th = th;
                assetManager2 = assetManager;
                th.printStackTrace();
                nv.c(th, "ResourcesUtil", "getAssetManager(String apkPath)");
                assetManager = assetManager2;
                return new Resources(assetManager, context.getResources().getDisplayMetrics(), context.getResources().getConfiguration());
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return new Resources(assetManager, context.getResources().getDisplayMetrics(), context.getResources().getConfiguration());
    }

    public static void b(Context context, int i2) {
        if (il.f2771a) {
            f2750a = i2;
        } else {
            context.setTheme(i2);
            f2750a = -1;
        }
        hz hzVar = l;
        if (hzVar != null) {
            int i3 = f2750a;
            if (i3 == -1) {
                i3 = 0;
            }
            hzVar.a(i3);
        }
    }

    public static void a() {
        l = null;
        m = false;
    }

    public static View a(Context context, int i2, ViewGroup viewGroup) {
        XmlResourceParser xmlResourceParser;
        try {
            a(context);
            xmlResourceParser = b(context).getXml(i2);
            try {
                if (il.f2771a) {
                    if (l == null) {
                        int i3 = f2750a;
                        if (i3 == -1) {
                            i3 = 0;
                        }
                        l = new hz(context, i3, ib.class.getClassLoader());
                    }
                    context = l;
                }
                return LayoutInflater.from(context).inflate(xmlResourceParser, viewGroup);
            } catch (Throwable th) {
                th = th;
                try {
                    nv.c(th, "ResourcesUtil", "selfInflate(Activity context, int resource, ViewGroup root)");
                    if (xmlResourceParser != null) {
                        xmlResourceParser.close();
                    }
                    return null;
                } finally {
                    if (xmlResourceParser != null) {
                        xmlResourceParser.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            xmlResourceParser = null;
        }
    }

    public static Bitmap c() {
        return Bitmap.createBitmap(new int[1], 1, 1, Bitmap.Config.ARGB_8888);
    }

    private static int a(String str) {
        try {
            String substring = str.substring(0, str.indexOf(".R.") + 2);
            int lastIndexOf = str.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR);
            String substring2 = str.substring(lastIndexOf + 1, str.length());
            String substring3 = str.substring(0, lastIndexOf);
            return Class.forName(substring + "$" + substring3.substring(substring3.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR) + 1, substring3.length())).getDeclaredField(substring2).getInt(null);
        } catch (Throwable th) {
            nv.c(th, "ResourcesUtil", "getInnerRIdValue(String rStrnig)");
            return -1;
        }
    }

    public static Animation a(Context context, int i2) throws Resources.NotFoundException {
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                xmlResourceParser = b(context).getAnimation(i2);
                return a(context, xmlResourceParser);
            } catch (IOException e2) {
                nv.c(e2, "ResourcesUtil", "loadAnimation(Context context, int id)");
                throw new Resources.NotFoundException();
            } catch (XmlPullParserException e3) {
                nv.c(e3, "ResourcesUtil", "loadAnimation(Context context, int id)");
                throw new Resources.NotFoundException();
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }

    private static Animation a(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return a(context, xmlPullParser, null, Xml.asAttributeSet(xmlPullParser));
    }

    private static Animation a(Context context, XmlPullParser xmlPullParser, AnimationSet animationSet, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int next;
        Animation animation;
        int depth = xmlPullParser.getDepth();
        do {
            next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                break;
            }
        } while (next != 2);
        String name = xmlPullParser.getName();
        if (p3.h.equals(name)) {
            AnimationSet animationSet2 = new AnimationSet(context, attributeSet);
            a(context, xmlPullParser, animationSet2, attributeSet);
            animation = animationSet2;
        } else if ("alpha".equals(name)) {
            animation = new AlphaAnimation(context, attributeSet);
        } else if ("scale".equals(name)) {
            animation = new ScaleAnimation(context, attributeSet);
        } else if ("rotate".equals(name)) {
            animation = new RotateAnimation(context, attributeSet);
        } else if ("translate".equals(name)) {
            animation = new TranslateAnimation(context, attributeSet);
        } else {
            throw new RuntimeException("Unknown animation name: " + xmlPullParser.getName());
        }
        if (animationSet != null) {
            animationSet.addAnimation(animation);
        }
        return animation;
    }
}
