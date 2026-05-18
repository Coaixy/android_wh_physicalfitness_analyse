package defpackage;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.yfanads.android.adx.core.model.AdxNativeAd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class oo0oOO0 implements AdxNativeAd.AdEndBitmap {
    public final /* synthetic */ ImageView OooO00o;

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdEndBitmap
    public final void onGetData(Bitmap bitmap) {
        this.OooO00o.setImageBitmap(bitmap);
    }
}
