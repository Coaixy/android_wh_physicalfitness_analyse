package com.byazt.tiw;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.byazt.fn.eb;
import com.byazt.ni.mi;
import com.byazt.ya.l;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1555, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public l eb;
    public final AssetManager k;
    public final mi<String> st = new mi<>();
    public final Map<mi<String>, Typeface> ix = new HashMap();
    public final Map<String, Typeface> l = new HashMap();
    public String re = ".ttf";

    public st(Drawable.Callback callback, l lVar) {
        this.eb = lVar;
        if (callback instanceof View) {
            this.k = ((View) callback).getContext().getAssets();
        } else {
            eb.ix("LottieDrawable must be inside of a view for images to work.");
            this.k = null;
        }
    }

    private Typeface ix(com.byazt.ni.l lVar) {
        Typeface typeface;
        String st = lVar.st();
        Typeface typeface2 = this.l.get(st);
        if (typeface2 != null) {
            return typeface2;
        }
        String l = lVar.l();
        String ix = lVar.ix();
        l lVar2 = this.eb;
        if (lVar2 != null) {
            typeface = lVar2.st(st, l, ix);
            if (typeface == null) {
                typeface = this.eb.st(st);
            }
        } else {
            typeface = null;
        }
        l lVar3 = this.eb;
        if (lVar3 != null && typeface == null) {
            String ix2 = lVar3.ix(st, l, ix);
            if (ix2 == null) {
                ix2 = this.eb.ix(st);
            }
            if (ix2 != null) {
                try {
                    typeface = Typeface.createFromAsset(this.k, ix2);
                } catch (Throwable unused) {
                    typeface = Typeface.DEFAULT;
                }
            }
        }
        if (lVar.k() != null) {
            return lVar.k();
        }
        if (typeface == null) {
            try {
                typeface = Typeface.createFromAsset(this.k, "fonts/" + st + this.re);
            } catch (Throwable unused2) {
                typeface = Typeface.DEFAULT;
            }
        }
        this.l.put(st, typeface);
        return typeface;
    }

    public void st(l lVar) {
        this.eb = lVar;
    }

    public void st(String str) {
        this.re = str;
    }

    public Typeface st(com.byazt.ni.l lVar) {
        this.st.st(lVar.st(), lVar.l());
        Typeface typeface = this.ix.get(this.st);
        if (typeface != null) {
            return typeface;
        }
        Typeface st = st(ix(lVar), lVar.l());
        this.ix.put(this.st, st);
        return st;
    }

    private Typeface st(Typeface typeface, String str) {
        boolean contains = str.contains("Italic");
        boolean contains2 = str.contains("Bold");
        int i = (contains && contains2) ? 3 : contains ? 2 : contains2 ? 1 : 0;
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
