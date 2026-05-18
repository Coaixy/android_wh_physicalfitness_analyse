package com.igexin.assist.control.stp;

import android.content.Intent;
import com.gtups.sdk.GtUpsService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class StpService extends GtUpsService {
    @Override // com.gtups.sdk.GtUpsService
    public native int onServiceStartCommand(Intent intent, int i, int i2);
}
