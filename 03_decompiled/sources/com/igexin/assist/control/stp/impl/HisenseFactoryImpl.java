package com.igexin.assist.control.stp.impl;

import com.igexin.assist.control.stp.IUpsFactory;
import com.igexin.assist.control.stp.ManufacturePushManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class HisenseFactoryImpl extends IUpsFactory {
    private static final String TAG = "Assist_Hisense";

    @Override // com.igexin.assist.control.stp.IUpsFactory
    public String getPrefix() {
        return ManufacturePushManager.HX_PREFIX;
    }
}
