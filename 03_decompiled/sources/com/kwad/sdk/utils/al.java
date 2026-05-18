package com.kwad.sdk.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class al {
    @WorkerThread
    public static String a(String str, a aVar) {
        return (TextUtils.isEmpty(str) || aVar == null) ? str : str.replace(com.hihonor.adsdk.base.g.j.e.c.hnadsb, fN(aVar.getWidth())).replace(com.hihonor.adsdk.base.g.j.e.c.hnadsa, fN(aVar.getHeight())).replace(com.hihonor.adsdk.base.g.j.e.c.hnadsc, fN(aVar.Vv())).replace(com.hihonor.adsdk.base.g.j.e.c.hnadsd, fN(aVar.Vw())).replace(com.hihonor.adsdk.base.g.j.e.c.hnadse, fN(aVar.Vx())).replace(com.hihonor.adsdk.base.g.j.e.c.hnadsf, fN(aVar.Vy()));
    }

    public static String av(Context context, String str) {
        return TextUtils.isEmpty(str) ? str : str.replace("__SCREEN_WIDTH__", String.valueOf(n.getScreenWidth(context))).replace("__SCREEN_HEIGHT__", String.valueOf(n.getScreenHeight(context))).replace("__DEVICE_WIDTH__", String.valueOf(n.dc(context))).replace("__DEVICE_HEIGHT__", String.valueOf(n.dd(context)));
    }

    public static String d(@Nullable Context context, String str, boolean z) {
        return str.replace("__TS__", String.valueOf(bv.C(context, z)));
    }

    private static String fN(int i) {
        return i >= 0 ? String.valueOf(i) : "-999";
    }

    public static class a {
        private int boA;
        private int box;
        private int boy;
        private int boz;
        private int mHeight;
        private int mWidth;

        public a() {
            this.mWidth = -1;
            this.mHeight = -1;
            this.box = -1;
            this.boy = -1;
            this.boz = -1;
            this.boA = -1;
        }

        public final void H(int i, int i2) {
            this.mWidth = i;
            this.mHeight = i2;
        }

        public final int Vv() {
            return this.box;
        }

        public final int Vw() {
            return this.boy;
        }

        public final int Vx() {
            return this.boz;
        }

        public final int Vy() {
            return this.boA;
        }

        public final int getHeight() {
            return this.mHeight;
        }

        public final int getWidth() {
            return this.mWidth;
        }

        public final void j(float f, float f2) {
            this.box = (int) f;
            this.boy = (int) f2;
        }

        public final void k(float f, float f2) {
            this.boz = (int) f;
            this.boA = (int) f2;
        }

        public final String toString() {
            return "TouchCoords{mWidth=" + this.mWidth + ", mHeight=" + this.mHeight + ", mDownX=" + this.box + ", mDownY=" + this.boy + ", mUpX=" + this.boz + ", mUpY=" + this.boA + '}';
        }

        public a(int i, int i2) {
            this.box = -1;
            this.boy = -1;
            this.boz = -1;
            this.boA = -1;
            this.mWidth = i;
            this.mHeight = i2;
        }
    }
}
