package com.byazt.tiw;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.byazt.fn.eb;
import com.byazt.ya.k;
import com.byazt.ya.lg;
import com.fasterxml.jackson.core.JsonPointer;
import java.io.IOException;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1555, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static final Object st = new Object();
    public final Map<String, lg> eb;
    public final Context ix;
    public k k;
    public final String l;

    public ix(Drawable.Callback callback, String str, k kVar, Map<String, lg> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.l = str;
        } else {
            this.l = str + JsonPointer.SEPARATOR;
        }
        this.eb = map;
        st(kVar);
        if (callback instanceof View) {
            this.ix = ((View) callback).getContext().getApplicationContext();
        } else {
            this.ix = null;
        }
    }

    private Bitmap ix(String str, Bitmap bitmap) {
        synchronized (st) {
        }
        return bitmap;
    }

    public void st(k kVar) {
        this.k = kVar;
    }

    public Bitmap st(String str, Bitmap bitmap) {
        if (bitmap != null) {
            return this.eb.get(str).ek();
        }
        lg lgVar = this.eb.get(str);
        Bitmap ek = lgVar.ek();
        lgVar.st(null);
        return ek;
    }

    public Bitmap st(String str) {
        lg lgVar = this.eb.get(str);
        if (lgVar == null) {
            return null;
        }
        Bitmap ek = lgVar.ek();
        if (ek != null) {
            return ek;
        }
        k kVar = this.k;
        if (kVar != null) {
            return kVar.st(lgVar);
        }
        Context context = this.ix;
        if (context == null) {
            return null;
        }
        String t = lgVar.t();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (t.startsWith("data:") && t.indexOf("base64,") > 0) {
            try {
                byte[] decode = Base64.decode(t.substring(t.indexOf(44) + 1), 0);
                return ix(str, BitmapFactory.decodeByteArray(decode, 0, decode.length, options));
            } catch (IllegalArgumentException e) {
                eb.st("data URL did not have correct base64 format.", e);
                return null;
            }
        }
        try {
            if (!TextUtils.isEmpty(this.l)) {
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.l + t), null, options);
                    if (decodeStream == null) {
                        eb.ix("Decoded image `" + str + "` is null.");
                        return null;
                    }
                    return ix(str, com.byazt.fn.lg.st(decodeStream, lgVar.st(), lgVar.ix()));
                } catch (IllegalArgumentException e2) {
                    eb.st("Unable to decode image `" + str + "`.", e2);
                    return null;
                }
            }
            throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
        } catch (IOException e3) {
            eb.st("Unable to open asset.", e3);
            return null;
        }
    }

    public boolean st(Context context) {
        return (context == null && this.ix == null) || this.ix.equals(context);
    }
}
