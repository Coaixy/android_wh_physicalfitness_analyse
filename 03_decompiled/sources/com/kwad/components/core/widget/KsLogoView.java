package com.kwad.components.core.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.assist.FailReason;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class KsLogoView extends LinearLayout {
    private boolean avM;
    TextView avN;
    ImageView avO;
    private a avP;
    private SimpleImageLoadingListener hG;

    public interface a {
        void bE();
    }

    public KsLogoView(Context context) {
        this(context, (AttributeSet) null);
    }

    public static Bitmap a(KsLogoView ksLogoView) {
        TextView textView = ksLogoView.getTextView();
        int ceil = ((ksLogoView.getVisibility() != 0 || textView.getText() == null || textView.getText().length() <= 0) ? 0 : ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) + textView.getPaddingLeft() + textView.getPaddingRight()) + (ksLogoView.getIcon().getVisibility() == 0 ? com.kwad.sdk.c.a.a.a(ksLogoView.getContext(), 18.0f) : 0);
        int a2 = com.kwad.sdk.c.a.a.a(ksLogoView.getContext(), 16.0f);
        ksLogoView.measure(ceil, a2);
        ksLogoView.layout(0, 0, ceil, a2);
        Bitmap createBitmap = Bitmap.createBitmap(ksLogoView.getWidth(), ksLogoView.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(0);
        ksLogoView.draw(canvas);
        return createBitmap;
    }

    private void init() {
        m.inflate(getContext(), R.layout.ksad_logo_layout, this);
        this.avN = (TextView) findViewById(R.id.ksad_logo_text);
        this.avO = (ImageView) findViewById(R.id.ksad_logo_icon);
        boolean z = getBackground() == null;
        this.avM = z;
        if (z) {
            this.avO.setImageDrawable(getResources().getDrawable(R.drawable.ksad_logo_gray));
            this.avN.setTextColor(-6513508);
        } else {
            this.avO.setImageDrawable(getResources().getDrawable(R.drawable.ksad_logo_white));
            this.avN.setTextColor(-1711276033);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zV() {
        this.avO.setImageDrawable(getContext().getResources().getDrawable(this.avM ? R.drawable.ksad_logo_gray : R.drawable.ksad_logo_white));
    }

    public final void bh(AdTemplate adTemplate) {
        View findViewById = findViewById(R.id.ksad_logo_container);
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        String str = this.avM ? eM.adBaseInfo.adGrayMarkIcon : eM.adBaseInfo.adMarkIcon;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(eM.adBaseInfo.adSourceDescription)) {
            this.avN.setVisibility(0);
            this.avN.setText(com.kwad.sdk.core.response.b.a.aH(eM));
            this.avO.setVisibility(0);
            zV();
            a aVar = this.avP;
            if (aVar != null) {
                aVar.bE();
            }
        } else {
            if (TextUtils.isEmpty(eM.adBaseInfo.adSourceDescription)) {
                this.avN.setVisibility(8);
                this.avN.setText("");
            } else {
                this.avN.setText(com.kwad.sdk.core.response.b.a.aH(eM));
                this.avN.setVisibility(0);
            }
            if (TextUtils.isEmpty(str)) {
                this.avO.setVisibility(8);
                this.avO.setImageDrawable(null);
                a aVar2 = this.avP;
                if (aVar2 != null) {
                    aVar2.bE();
                }
            } else {
                KSImageLoader.loadFeeImage(this.avO, str, adTemplate, this.hG);
                this.avO.setVisibility(0);
            }
        }
        findViewById.setVisibility(0);
    }

    public ImageView getIcon() {
        return this.avO;
    }

    public TextView getTextView() {
        return this.avN;
    }

    public void setLogoLoadFinishListener(a aVar) {
        this.avP = aVar;
    }

    public KsLogoView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public KsLogoView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(m.wrapContextIfNeed(context), attributeSet, i);
        this.hG = new SimpleImageLoadingListener() { // from class: com.kwad.components.core.widget.KsLogoView.1
            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final void onLoadingComplete(String str, View view, DecodedResult decodedResult) {
                if (KsLogoView.this.avP != null) {
                    KsLogoView.this.avP.bE();
                }
            }

            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final void onLoadingFailed(String str, View view, FailReason failReason) {
                KsLogoView.this.zV();
                if (KsLogoView.this.avP != null) {
                    KsLogoView.this.avP.bE();
                }
            }
        };
        init();
    }

    public KsLogoView(Context context, boolean z) {
        super(m.wrapContextIfNeed(context));
        this.hG = new SimpleImageLoadingListener() { // from class: com.kwad.components.core.widget.KsLogoView.1
            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final void onLoadingComplete(String str, View view, DecodedResult decodedResult) {
                if (KsLogoView.this.avP != null) {
                    KsLogoView.this.avP.bE();
                }
            }

            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final void onLoadingFailed(String str, View view, FailReason failReason) {
                KsLogoView.this.zV();
                if (KsLogoView.this.avP != null) {
                    KsLogoView.this.avP.bE();
                }
            }
        };
        if (z) {
            setBackground(getResources().getDrawable(R.drawable.ksad_splash_logo_bg));
        }
        init();
    }
}
