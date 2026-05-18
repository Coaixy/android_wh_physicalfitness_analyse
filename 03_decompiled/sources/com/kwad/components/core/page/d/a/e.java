package com.kwad.components.core.page.d.a;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.webview.KsAdWebView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e extends a {
    private LinearLayout acB;
    private TextView acC;
    private ImageView acD;

    private void ur() {
        this.acB = (LinearLayout) findViewById(R.id.ksad_web_tip_bar);
        if (!TextUtils.isEmpty(this.adv.mPageTitle)) {
            this.acB.setVisibility(8);
            return;
        }
        this.acC = (TextView) findViewById(R.id.ksad_web_tip_bar_textview);
        ImageView imageView = (ImageView) findViewById(R.id.ksad_web_tip_close_btn);
        this.acD = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.d.a.e.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.this.acB.setVisibility(8);
            }
        });
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.adv.mAdTemplate);
        boolean bD = com.kwad.sdk.core.response.b.a.bD(eM);
        String bz = com.kwad.sdk.core.response.b.a.bz(eM);
        if (bD) {
            this.acB.setVisibility(0);
            this.acC.setText(bz);
            this.acC.setSelected(true);
        } else {
            this.acB.setVisibility(8);
        }
        this.adv.a(us());
    }

    @NonNull
    private KsAdWebView.c us() {
        return new KsAdWebView.c() { // from class: com.kwad.components.core.page.d.a.e.2
            @Override // com.kwad.sdk.core.webview.KsAdWebView.c
            public final void ut() {
                if (e.this.adv.tU() && e.this.acB.getVisibility() == 0) {
                    e.this.acB.setVisibility(8);
                }
            }
        };
    }

    @Override // com.kwad.components.core.page.d.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        ur();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }
}
