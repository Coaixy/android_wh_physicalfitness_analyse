package com.byazt.zd;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1479, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements Function<SparseArray<Object>, Object> {
    private final IMediationViewBinder st;

    public eb(IMediationViewBinder iMediationViewBinder) {
        this.st = iMediationViewBinder;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.st == null) {
            return null;
        }
        switch (com.byazt.n.l.st(sparseArray).ix().intValue(-99999987)) {
            case 271021:
                return Integer.class.cast(Integer.valueOf(this.st.getLayoutId()));
            case 271022:
                return Integer.class.cast(Integer.valueOf(this.st.getTitleId()));
            case 271023:
                return Integer.class.cast(Integer.valueOf(this.st.getDecriptionTextId()));
            case 271024:
                return Integer.class.cast(Integer.valueOf(this.st.getCallToActionId()));
            case 271025:
                return Integer.class.cast(Integer.valueOf(this.st.getIconImageId()));
            case 271026:
                return Integer.class.cast(Integer.valueOf(this.st.getMainImageId()));
            case 271027:
                return Integer.class.cast(Integer.valueOf(this.st.getMediaViewId()));
            case 271028:
                return Integer.class.cast(Integer.valueOf(this.st.getSourceId()));
            case 271029:
                return Integer.class.cast(Integer.valueOf(this.st.getGroupImage1Id()));
            case 271030:
                return Integer.class.cast(Integer.valueOf(this.st.getGroupImage2Id()));
            case 271031:
                return Integer.class.cast(Integer.valueOf(this.st.getGroupImage3Id()));
            case 271032:
                return Integer.class.cast(Integer.valueOf(this.st.getLogoLayoutId()));
            case 271033:
                return Integer.class.cast(Integer.valueOf(this.st.getShakeViewContainerId()));
            case 271034:
                return this.st.getExtras();
            default:
                return com.byazt.n.l.l.apply(sparseArray);
        }
    }
}
