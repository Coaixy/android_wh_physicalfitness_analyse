package com.amap.api.maps.model.amap3dmodeltile;

import com.autonavi.base.amap.mapcore.jbinding.JBindingInclude;

@JBindingInclude
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMap3DTileBuildingColor {
    public int color;
    public String type;

    public AMap3DTileBuildingColor(String str, int i) {
        this.type = str;
        this.color = i;
    }
}
