package com.amap.api.col.p0003nsl;

import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public enum cy {
    STYLE_ELEMENT_LABELFILL_OLD("labels.text.fill", 0),
    STYLE_ELEMENT_LABELSTROKE_OLD("labels.text.stroke", 1),
    STYLE_ELEMENT_GEOMETRYSTROKE_OLD("geometry.stroke", 2),
    STYLE_ELEMENT_GEOMETRYFILL_OLD("geometry.fill", 3),
    STYLE_ELEMENT_LABELFILL("textFillColor", 0),
    STYLE_ELEMENT_LABELSTROKE("textStrokeColor", 1),
    STYLE_ELEMENT_GEOMETRYSTROKE("strokeColor", 2),
    STYLE_ELEMENT_GEOMETRYFILL("fillColor", 3),
    STYLE_ELEMENT_GEOMETRYFILL1("color", 3),
    STYLE_ELEMENT_GEOMETRYFILL2("textureName", 3),
    STYLE_ELEMENT_BACKGROUNDFILL(TtmlNode.ATTR_TTS_BACKGROUND_COLOR, 4),
    STYLE_ELEMENT_VISIBLE("visible", 5);

    private String m;
    private int n;

    cy(String str, int i) {
        this.m = str;
        this.n = i;
    }

    private String a() {
        return this.m;
    }

    public static int a(String str) {
        for (cy cyVar : values()) {
            if (cyVar.a().equals(str)) {
                return cyVar.n;
            }
        }
        return -1;
    }
}
