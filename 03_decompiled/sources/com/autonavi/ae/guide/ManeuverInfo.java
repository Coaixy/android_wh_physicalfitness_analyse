package com.autonavi.ae.guide;

import com.amap.api.navi.view.NextTurnTipView;
import com.autonavi.base.amap.mapcore.jbinding.JBindingExclude;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ManeuverInfo {

    @JBindingExclude
    public static final int MAX_ICON_INDEX = NextTurnTipView.defaultIconTypes.length;
    public int bufLen;
    public byte[] dataBuf;
    public int maneuverID;
    public long pathID;
    public int segmentIndex;
    public int type;
}
