package com.zjwh.android_wh_physicalfitness.mvi.wearable;

import com.cdo.oaps.ad.Launcher;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.wearable.model.VendorStatusItem;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorStatusItem;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class WearableConnectTestActivity$renderStatus$2$1 extends Lambda implements Function1<VendorStatusItem, CharSequence> {
    public static final WearableConnectTestActivity$renderStatus$2$1 INSTANCE = new WearableConnectTestActivity$renderStatus$2$1();

    public WearableConnectTestActivity$renderStatus$2$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final native CharSequence invoke(@NotNull VendorStatusItem vendorStatusItem);
}
