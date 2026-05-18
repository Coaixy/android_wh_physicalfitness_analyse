package defpackage;

import com.yfanads.android.adx.core.impl.AbstractNativeAd;
import com.yfanads.android.libs.utils.YFOptional;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class o00OOOOo implements YFOptional.Consumer {
    @Override // com.yfanads.android.libs.utils.YFOptional.Consumer
    public final void accept(Object obj) {
        ((AbstractNativeAd) obj).unRegisterViewAction();
    }
}
