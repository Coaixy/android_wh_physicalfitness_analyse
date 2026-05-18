package com.opos.cmn.an.e.a;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static AssetManager f7213a;

    public static AssetManager a(Context context) {
        if (f7213a == null && context != null) {
            f7213a = context.getApplicationContext().getAssets();
        }
        return f7213a;
    }

    public static Bitmap b(Context context, String str) {
        if (context == null || com.opos.cmn.an.d.a.a(str)) {
            return null;
        }
        try {
            InputStream a2 = a(context, str);
            if (a2 != null) {
                return BitmapFactory.decodeStream(a2);
            }
            return null;
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("AssetsTool", "getBitmap", e);
            return null;
        }
    }

    public static Drawable c(Context context, String str) {
        Drawable drawable = null;
        if (context != null && !com.opos.cmn.an.d.a.a(str)) {
            try {
                Bitmap b = b(context, str);
                if (b != null) {
                    byte[] ninePatchChunk = b.getNinePatchChunk();
                    drawable = (ninePatchChunk == null || ninePatchChunk.length <= 0) ? new BitmapDrawable(b) : new NinePatchDrawable(b, ninePatchChunk, new Rect(), null);
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("AssetsTool", "getDrawable", e);
            }
        }
        return drawable;
    }

    public static InputStream a(Context context, String str) {
        String str2;
        if (context != null && !com.opos.cmn.an.d.a.a(str)) {
            try {
                return a(context).open(str);
            } catch (IOException e) {
                e = e;
                str2 = "open";
                com.opos.cmn.an.f.a.c("AssetsTool", str2, e);
                return null;
            } catch (Exception e2) {
                e = e2;
                str2 = "copyFile2Sdcard";
                com.opos.cmn.an.f.a.c("AssetsTool", str2, e);
                return null;
            }
        }
        return null;
    }
}
