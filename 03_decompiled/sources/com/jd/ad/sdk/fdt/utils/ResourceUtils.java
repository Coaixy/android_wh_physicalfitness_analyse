package com.jd.ad.sdk.fdt.utils;

import android.content.Context;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ResourceUtils {
    public static int getAnimId(Context context, String str) {
        return getResourceId(context, str, "anim");
    }

    public static int getAnimatorId(Context context, String str) {
        return getResourceId(context, str, "animator");
    }

    public static int getAttrId(Context context, String str) {
        return getResourceId(context, str, "attr");
    }

    public static int getBoolId(Context context, String str) {
        return getResourceId(context, str, "bool");
    }

    public static int getColorId(Context context, String str) {
        return getResourceId(context, str, "color");
    }

    public static int getComponentId(Context context, String str) {
        return getResourceId(context, str, "id");
    }

    public static int getDimenId(Context context, String str) {
        return getResourceId(context, str, "dimen");
    }

    public static int getDrawableId(Context context, String str) {
        return getResourceId(context, str, "drawable");
    }

    public static int getIntegerId(Context context, String str) {
        return getResourceId(context, str, "integer");
    }

    public static int getInterpolatorId(Context context, String str) {
        return getResourceId(context, str, "interpolator");
    }

    public static int getLayoutId(Context context, String str) {
        return getResourceId(context, str, TtmlNode.TAG_LAYOUT);
    }

    public static int getMipmapId(Context context, String str) {
        return getResourceId(context, str, "mipmap");
    }

    public static int getPluralsId(Context context, String str) {
        return getResourceId(context, str, "plurals");
    }

    public static int getResourceId(Context context, String str, String str2) {
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, str2, context.getPackageName());
    }

    public static int getStringId(Context context, String str) {
        return getResourceId(context, str, "string");
    }

    public static int getStyleId(Context context, String str) {
        return getResourceId(context, str, "style");
    }

    public static int getStyleableId(Context context, String str) {
        return getResourceId(context, str, "styleable");
    }

    public static int getXmlId(Context context, String str) {
        return getResourceId(context, str, "xml");
    }
}
