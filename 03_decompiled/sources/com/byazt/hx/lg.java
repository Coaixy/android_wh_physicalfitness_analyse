package com.byazt.hx;

import android.content.Context;
import com.byazt.hd.ax;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

@com.byazt.od.st(st = {0, 1, 108, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public static int eb(String str) {
        try {
            return com.byazt.juy.l.zw().getResources().getIdentifier(str, "id", com.byazt.juy.l.zw().getPackageName());
        } catch (Exception e) {
            ax.st(e);
            return 0;
        }
    }

    public static int ix(String str) {
        return st(com.byazt.juy.l.zw(), str);
    }

    public static int k(String str) {
        try {
            return com.byazt.juy.l.zw().getResources().getIdentifier(str, "style", com.byazt.juy.l.zw().getPackageName());
        } catch (Exception e) {
            ax.st(e);
            return 0;
        }
    }

    public static int l(String str) {
        try {
            return st(str, com.byazt.juy.l.zw().getPackageName());
        } catch (Exception e) {
            ax.st(e);
            return 0;
        }
    }

    public static int re(String str) {
        try {
            return com.byazt.juy.l.zw().getResources().getIdentifier(str, "color", com.byazt.juy.l.zw().getPackageName());
        } catch (Exception e) {
            ax.st(e);
            return 0;
        }
    }

    public static int st(String str) {
        try {
            return com.byazt.juy.l.zw().getResources().getIdentifier(str, TtmlNode.TAG_LAYOUT, com.byazt.juy.l.zw().getPackageName());
        } catch (Exception e) {
            ax.st(e);
            return 0;
        }
    }

    public static int ix(String str, String str2) {
        try {
            return com.byazt.juy.l.zw().getResources().getIdentifier(str, "attr", str2);
        } catch (Exception e) {
            ax.st(e);
            return 0;
        }
    }

    public static int st(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, "string", context.getPackageName());
        } catch (Exception e) {
            ax.st(e);
            return 0;
        }
    }

    public static int st(String str, String str2) {
        try {
            return com.byazt.juy.l.zw().getResources().getIdentifier(str, "drawable", str2);
        } catch (Exception e) {
            ax.st(e);
            return 0;
        }
    }
}
