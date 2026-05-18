package com.kwad.components.ad.reward.widget.tailframe;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.g;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.KSFrameLayout;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class TailFrameView extends KSFrameLayout {
    private com.kwad.components.ad.reward.widget.tailframe.a FH;
    private g tM;

    public static class a extends com.kwad.components.ad.reward.widget.tailframe.a implements com.kwad.sdk.widget.d {
        public a() {
            super(R.layout.ksad_video_tf_view_landscape_horizontal);
        }

        @Override // com.kwad.components.ad.reward.widget.tailframe.a
        public final void a(@NonNull AdTemplate adTemplate, JSONObject jSONObject, com.kwad.components.ad.reward.widget.tailframe.b bVar) {
            super.a(adTemplate, jSONObject, bVar);
            KSImageLoader.loadImage(this.Fy, com.kwad.sdk.core.response.b.a.aa(this.mAdInfo), this.mAdTemplate);
        }
    }

    public static class b extends com.kwad.components.ad.reward.widget.tailframe.a implements com.kwad.sdk.widget.d {
        private ImageView FI;
        private ImageView FJ;
        private ImageView FK;

        public b() {
            super(R.layout.ksad_video_tf_view_landscape_vertical);
        }

        private void lN() {
            KSImageLoader.loadImage(this.FI, com.kwad.sdk.core.response.b.a.aa(this.mAdInfo), this.mAdTemplate);
            KSImageLoader.loadImage(this.FJ, com.kwad.sdk.core.response.b.a.aa(this.mAdInfo), this.mAdTemplate);
            KSImageLoader.loadImage(this.FK, com.kwad.sdk.core.response.b.a.aa(this.mAdInfo), this.mAdTemplate);
        }

        @Override // com.kwad.components.ad.reward.widget.tailframe.a
        public final void B(Context context) {
            super.B(context);
            this.FI = (ImageView) this.Fx.findViewById(R.id.ksad_video_thumb_left);
            this.FJ = (ImageView) this.Fx.findViewById(R.id.ksad_video_thumb_mid);
            this.FK = (ImageView) this.Fx.findViewById(R.id.ksad_video_thumb_right);
        }

        @Override // com.kwad.components.ad.reward.widget.tailframe.a
        public final void a(@NonNull AdTemplate adTemplate, JSONObject jSONObject, com.kwad.components.ad.reward.widget.tailframe.b bVar) {
            super.a(adTemplate, jSONObject, bVar);
            lN();
        }
    }

    public static class c extends com.kwad.components.ad.reward.widget.tailframe.a implements com.kwad.sdk.widget.d {
        private View FL;

        public c() {
            super(R.layout.ksad_video_tf_view_portrait_horizontal);
        }

        private void lN() {
            AdInfo.AdMaterialInfo.MaterialFeature bb = com.kwad.sdk.core.response.b.a.bb(this.mAdInfo);
            int i = bb.width;
            int i2 = bb.height;
            int screenWidth = com.kwad.sdk.c.a.a.getScreenWidth(this.Fx.getContext());
            int i3 = (int) (screenWidth * (i2 / i));
            ViewGroup.LayoutParams layoutParams = this.Fy.getLayoutParams();
            layoutParams.width = screenWidth;
            layoutParams.height = i3;
            KSImageLoader.loadImage(this.Fy, bb.coverUrl, this.mAdTemplate);
        }

        @Override // com.kwad.components.ad.reward.widget.tailframe.a
        public final void B(Context context) {
            super.B(context);
            this.FL = this.Fx.findViewById(R.id.video_cover);
        }

        @Override // com.kwad.components.ad.reward.widget.tailframe.a
        public final void a(@NonNull AdTemplate adTemplate, JSONObject jSONObject, com.kwad.components.ad.reward.widget.tailframe.b bVar) {
            super.a(adTemplate, jSONObject, bVar);
            if (e.O(this.mAdTemplate)) {
                this.FL.setVisibility(8);
                this.mLogoView.setVisibility(8);
                this.Fx.setBackground(null);
            }
            lN();
        }
    }

    public static class d extends com.kwad.components.ad.reward.widget.tailframe.a {
        public d() {
            super(R.layout.ksad_video_tf_view_portrait_vertical);
        }

        @Override // com.kwad.components.ad.reward.widget.tailframe.a
        public final void a(@NonNull AdTemplate adTemplate, JSONObject jSONObject, com.kwad.components.ad.reward.widget.tailframe.b bVar) {
            super.a(adTemplate, jSONObject, bVar);
            if (e.O(this.mAdTemplate)) {
                this.Fx.setBackground(null);
                this.Fy.setVisibility(8);
                this.mLogoView.setVisibility(8);
            }
            KSImageLoader.loadImage(this.Fy, com.kwad.sdk.core.response.b.a.aa(this.mAdInfo), this.mAdTemplate);
        }
    }

    public TailFrameView(@NonNull Context context) {
        super(context);
    }

    private void g(boolean z, boolean z2) {
        if (this.FH != null) {
            return;
        }
        if (z) {
            if (z2) {
                this.FH = new d();
                return;
            } else {
                this.FH = new c();
                return;
            }
        }
        if (z2) {
            this.FH = new b();
        } else {
            this.FH = new a();
        }
    }

    public final void a(com.kwad.components.ad.reward.widget.tailframe.b bVar) {
        this.FH.setCallerContext(this.tM);
        com.kwad.components.ad.reward.widget.tailframe.a aVar = this.FH;
        g gVar = this.tM;
        aVar.a(gVar.mAdTemplate, gVar.mReportExtData, bVar);
    }

    public final void destroy() {
        com.kwad.components.ad.reward.widget.tailframe.a aVar = this.FH;
        if (aVar != null) {
            aVar.destroy();
        }
    }

    public final void lr() {
        this.FH.lr();
    }

    public void setCallerContext(g gVar) {
        this.tM = gVar;
    }

    public TailFrameView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TailFrameView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public final void a(Context context, boolean z, boolean z2) {
        g(z, z2);
        this.FH.B(context);
        this.FH.g(z, z2);
        addView(this.FH.lJ(), -1, -1);
    }

    public TailFrameView(@NonNull Context context, View view) {
        super(context, view);
    }
}
