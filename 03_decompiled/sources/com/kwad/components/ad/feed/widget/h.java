package com.kwad.components.ad.feed.widget;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.utils.bi;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h extends b {
    public h(@NonNull Context context) {
        super(context);
        setRadiusDp(12);
    }

    @Override // com.kwad.components.ad.feed.widget.b, com.kwad.components.core.widget.b
    public final void bw() {
        super.bw();
        View findViewById = findViewById(R.id.ksad_feed_novel_image);
        if (findViewById != null) {
            findViewById.setClipToOutline(true);
        }
    }

    @Override // com.kwad.components.ad.feed.widget.b
    public final void cl() {
        this.hJ.post(new bi() { // from class: com.kwad.components.ad.feed.widget.h.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                ViewGroup.LayoutParams layoutParams = h.this.hL.getLayoutParams();
                layoutParams.width = h.this.getWidth();
                h.this.hL.setRatio(1.7857142686843872d);
                h.this.hL.setLayoutParams(layoutParams);
                List<String> be = com.kwad.sdk.core.response.b.a.be(h.this.mAdInfo);
                if (be.size() <= 0) {
                    com.kwad.sdk.core.d.c.e("FeedNovelImageView", "getImageUrlList size less than one");
                    return;
                }
                h.this.hB = SystemClock.elapsedRealtime();
                KSImageLoader.loadFeeImage(h.this.hJ, be.get(0), h.this.mAdTemplate, h.this.hG);
            }
        });
    }

    @Override // com.kwad.components.core.widget.b
    public final int getLayoutId() {
        return R.layout.ksad_feed_novel_regular_image;
    }

    @Override // com.kwad.components.core.widget.b
    public final void setMargin(int i) {
        if (com.kwad.sdk.core.config.e.Ky()) {
            return;
        }
        setBackgroundColor(-1);
    }
}
