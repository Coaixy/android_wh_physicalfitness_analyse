package com.huawei.openalliance.ad.inter.data;

import com.huawei.openalliance.ad.utils.ax;
import java.io.Serializable;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface g extends d, Serializable {

    public static class a {
        public static g Code(String str) {
            Serializable V = ax.V(str);
            if (V instanceof AdContentData) {
                return new l((AdContentData) V);
            }
            return null;
        }

        public static String Code(g gVar) {
            if (gVar instanceof l) {
                return ax.Code(((l) gVar).I);
            }
            return null;
        }
    }

    List<ImageInfo> B();

    VideoInfo C();

    List<String> L();

    ImageInfo Z();

    List<String> a();

    boolean b_();

    String h_();

    List<FeedbackInfo> t();
}
