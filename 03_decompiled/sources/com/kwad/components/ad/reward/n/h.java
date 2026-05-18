package com.kwad.components.ad.reward.n;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import com.kwad.components.ad.widget.KsAppTagsView;
import com.kwad.components.core.widget.KsConvertButton;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class h extends s implements View.OnClickListener {

    @Nullable
    protected KsAppTagsView CA;
    protected KsConvertButton CR;
    protected TextView CS;

    @Nullable
    protected TextView CU;

    @Nullable
    protected TextView CV;
    protected a CW;

    @LayoutRes
    protected int CX = R.layout.ksad_reward_apk_info_card_tag_item;
    protected boolean CY = true;
    protected ImageView Cw;

    @Nullable
    protected KsLogoView mLogoView;

    public interface a {
        void jr();

        void js();

        void jt();

        void ju();

        void jv();

        void jw();
    }

    private void ai(int i) {
        KsConvertButton ksConvertButton = this.CR;
        if (ksConvertButton == null) {
            return;
        }
        if (i == 1) {
            ksConvertButton.getCornerConf().setAllCorner(true);
        } else if (i == 2) {
            ksConvertButton.getCornerConf().cG(false).cJ(false).cI(true).cH(true);
        }
        this.CR.postInvalidate();
    }

    private void i(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        this.mLogoView = (KsLogoView) viewGroup.findViewById(R.id.ksad_common_app_logo);
        this.Cw = (ImageView) viewGroup.findViewById(R.id.ksad_common_app_icon);
        this.CS = (TextView) viewGroup.findViewById(R.id.ksad_common_app_name);
        this.CA = (KsAppTagsView) viewGroup.findViewById(R.id.ksad_common_app_tags);
        this.CU = (TextView) viewGroup.findViewById(R.id.ksad_common_app_desc);
        this.CV = (TextView) viewGroup.findViewById(R.id.ksad_common_app_desc2);
        this.CR = (KsConvertButton) viewGroup.findViewById(R.id.ksad_common_app_action);
    }

    private static int lv() {
        return R.id.ksad_common_app_card_root;
    }

    public final void a(a aVar) {
        this.CW = aVar;
    }

    public final void h(ViewGroup viewGroup) {
        super.a(viewGroup, jq(), lv());
        i(this.wu);
        ViewGroup viewGroup2 = this.wu;
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(this);
            this.CR.setOnClickListener(this);
            this.Cw.setOnClickListener(this);
            this.CS.setOnClickListener(this);
            TextView textView = this.CU;
            if (textView != null) {
                textView.setOnClickListener(this);
            }
            TextView textView2 = this.CV;
            if (textView2 != null) {
                textView2.setOnClickListener(this);
            }
            KsAppTagsView ksAppTagsView = this.CA;
            if (ksAppTagsView != null) {
                ksAppTagsView.setOnClickListener(this);
            }
        }
    }

    public int jq() {
        return R.id.ksad_common_app_card_stub;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        if (view.equals(this.CR)) {
            a aVar2 = this.CW;
            if (aVar2 != null) {
                aVar2.jr();
                return;
            }
            return;
        }
        if (view.equals(this.Cw)) {
            a aVar3 = this.CW;
            if (aVar3 != null) {
                aVar3.js();
                return;
            }
            return;
        }
        if (view.equals(this.CS)) {
            a aVar4 = this.CW;
            if (aVar4 != null) {
                aVar4.jt();
                return;
            }
            return;
        }
        if (view.equals(this.CU) || view.equals(this.CV)) {
            a aVar5 = this.CW;
            if (aVar5 != null) {
                aVar5.ju();
                return;
            }
            return;
        }
        if (view.equals(this.CA)) {
            a aVar6 = this.CW;
            if (aVar6 != null) {
                aVar6.jv();
                return;
            }
            return;
        }
        if (!view.equals(this.wu) || (aVar = this.CW) == null) {
            return;
        }
        aVar.jw();
    }

    public final void show() {
        ViewGroup viewGroup = this.wu;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final void a(r rVar) {
        super.a(rVar);
        a(com.kwad.components.ad.reward.model.a.a(rVar, this.CY));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.kwad.components.ad.reward.model.a r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            int r0 = r6.it()
            r5.ai(r0)
            com.kwad.components.core.widget.KsLogoView r0 = r5.mLogoView
            if (r0 == 0) goto L15
            com.kwad.sdk.core.response.model.AdTemplate r1 = r6.ip()
            r0.bh(r1)
        L15:
            android.widget.TextView r0 = r5.CS
            java.lang.String r1 = r6.getTitle()
            r0.setText(r1)
            android.widget.TextView r0 = r5.CU
            if (r0 == 0) goto L29
            java.lang.String r1 = r6.hw()
            r0.setText(r1)
        L29:
            android.widget.TextView r0 = r5.CV
            r1 = 0
            r2 = 8
            if (r0 == 0) goto L59
            java.lang.String r3 = r6.hw()
            r0.setText(r3)
            java.lang.String r0 = r6.hw()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L44
            r0 = r2
            r3 = r0
            goto L4f
        L44:
            boolean r0 = r6.is()
            if (r0 == 0) goto L4d
            r3 = r1
            r0 = r2
            goto L4f
        L4d:
            r0 = r1
            r3 = r2
        L4f:
            android.widget.TextView r4 = r5.CU
            if (r4 == 0) goto L56
            r4.setVisibility(r0)
        L56:
            android.widget.TextView r0 = r5.CV
            goto L6a
        L59:
            android.widget.TextView r0 = r5.CU
            if (r0 == 0) goto L6d
            java.lang.String r3 = r6.hw()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L69
            r3 = r2
            goto L6a
        L69:
            r3 = r1
        L6a:
            r0.setVisibility(r3)
        L6d:
            com.kwad.components.ad.widget.KsAppTagsView r0 = r5.CA
            if (r0 == 0) goto L86
            java.util.List r3 = r6.ir()
            int r4 = r5.CX
            r0.a(r3, r4)
            com.kwad.components.ad.widget.KsAppTagsView r0 = r5.CA
            boolean r3 = r6.is()
            if (r3 == 0) goto L83
            r1 = r2
        L83:
            r0.setVisibility(r1)
        L86:
            com.kwad.components.core.widget.KsConvertButton r0 = r5.CR
            if (r0 == 0) goto L95
            com.kwad.components.core.e.d.d r1 = r6.iq()
            com.kwad.sdk.core.response.model.AdTemplate r2 = r6.ip()
            r0.a(r1, r2)
        L95:
            android.widget.ImageView r0 = r5.Cw
            java.lang.String r1 = r6.hv()
            com.kwad.sdk.core.response.model.AdTemplate r6 = r6.ip()
            r2 = 12
            com.kwad.sdk.core.imageloader.KSImageLoader.loadAppIcon(r0, r1, r6, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.ad.reward.n.h.a(com.kwad.components.ad.reward.model.a):void");
    }
}
