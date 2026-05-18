package com.byazt.hd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 1, 874, 171})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public final class i {
    public static boolean eb = false;
    public static String ix = null;
    public static String k = null;
    public static Resources l = null;
    public static boolean re = false;

    @SuppressLint({"StaticFieldLeak"})
    public static Context st;

    public static int dm(Context context, String str) {
        return st(context, str, "dimen");
    }

    public static int eb(Context context, String str) {
        try {
            return st(context, str, "drawable");
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int ix(Context context, String str) {
        return st(context, str, "string");
    }

    public static Bitmap k(Context context, String str) {
        return BitmapFactory.decodeResource(st(context), eb(context, str));
    }

    private static String l(Context context) {
        if (k == null) {
            k = context.getPackageName();
        }
        return k;
    }

    public static int lg(Context context, String str) {
        return st(context).getColor(m(context, str));
    }

    public static int m(Context context, String str) {
        return st(context, str, "color");
    }

    public static int mi(Context context, String str) {
        return st(context, str, "style");
    }

    public static int re(Context context, String str) {
        return st(context, str, "id");
    }

    private static int st(Context context, String str, String str2) {
        int identifier = st(context).getIdentifier(str, str2, l(context));
        if (identifier != 0) {
            return identifier;
        }
        if (eb) {
            return context.getResources().getIdentifier(str, str2, l(context));
        }
        ix(context);
        return st(context).getIdentifier(str, str2, l(context));
    }

    public static int v(Context context, String str) {
        return st(context, str, "anim");
    }

    public static synchronized void ix(Context context) {
        synchronized (i.class) {
            try {
                if (TextUtils.isEmpty(ix)) {
                    return;
                }
                Resources resources = context.getResources();
                l = new Resources(ix(resources.getAssets(), ix + "/apk/base-1.apk"), resources.getDisplayMetrics(), resources.getConfiguration());
                k = context.getPackageName();
                eb = true;
            } catch (Throwable th) {
                ax.l("ResourceHelp", "makePluginResources failed", th);
            }
        }
    }

    public static Drawable l(Context context, String str) {
        try {
            return st(context).getDrawable(eb(context, str));
        } catch (Exception e) {
            ax.st(e);
            return null;
        }
    }

    public static String st(Context context, String str) {
        return st(context).getString(ix(context, str));
    }

    public static void st(Context context, String str, ImageView imageView) {
        Drawable drawable = st(context).getDrawable(eb(context, str));
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public static void st(Context context, String str, View view) {
        Drawable drawable = st(context).getDrawable(eb(context, str));
        if (view != null) {
            view.setBackground(drawable);
        }
    }

    private static AssetManager ix(AssetManager assetManager, String str) {
        AssetManager assetManager2;
        try {
            if (assetManager.getClass().getName().equals("android.content.res.BaiduAssetManager")) {
                assetManager2 = (AssetManager) Class.forName("android.content.res.BaiduAssetManager").getConstructor(null).newInstance(null);
            } else {
                assetManager2 = (AssetManager) AssetManager.class.newInstance();
            }
            st(assetManager2, str);
            assetManager = assetManager2;
        } catch (Exception unused) {
            st(assetManager, str);
        }
        try {
            wy.st(assetManager, "ensureStringBlocks", new Object[0]);
        } catch (Exception unused2) {
        }
        return assetManager;
    }

    public static Resources st(Context context) {
        Resources resources = l;
        if (resources == null) {
            resources = null;
        }
        Context context2 = st;
        if (context2 != null) {
            resources = context2.getResources();
        }
        return resources == null ? context.getResources() : resources;
    }

    public static boolean st(AssetManager assetManager, String str) {
        Method st2 = wy.st((Class<?>) AssetManager.class, "addAssetPath", (Class<?>[]) new Class[]{String.class});
        if (st2 == null) {
            st2 = wy.st((Class<?>) AssetManager.class, "addAssetPath", (Class<?>[]) new Class[]{String.class});
        }
        if (st2 == null) {
            return false;
        }
        int i = 3;
        while (true) {
            int i2 = i - 1;
            if (i < 0) {
                return false;
            }
            if (((Integer) st2.invoke(assetManager, str)).intValue() != 0) {
                return true;
            }
            i = i2;
        }
    }
}
