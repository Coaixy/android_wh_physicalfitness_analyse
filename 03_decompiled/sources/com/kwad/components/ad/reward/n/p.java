package com.kwad.components.ad.reward.n;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.reward.model.AdLiveEndResultData;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class p extends s implements View.OnClickListener {
    private ImageView Ed;
    private TextView Ee;
    private TextView Ef;
    private TextView Eg;
    private TextView Eh;
    private TextView Ei;
    private TextView Ej;
    private TextView Ek;
    private com.kwad.components.ad.reward.g tM;

    public p(com.kwad.components.ad.reward.g gVar) {
        this.tM = gVar;
    }

    private void initView() {
        if (this.wu == null) {
            return;
        }
        if (this.tM.mContext.getResources().getConfiguration().orientation == 2) {
            this.Ed = (ImageView) this.wu.findViewById(R.id.ksad_live_end_page_author_icon_landscape);
            this.Ee = (TextView) this.wu.findViewById(R.id.ksad_author_name_txt_landscape);
            this.Ef = (TextView) this.wu.findViewById(R.id.ksad_live_end_detail_watch_person_count_landscape);
            this.Eg = (TextView) this.wu.findViewById(R.id.ksad_live_end_detail_like_person_count_landscape);
            this.Eh = (TextView) this.wu.findViewById(R.id.ksad_live_end_detail_watch_time_landscape);
            this.Ei = (TextView) this.wu.findViewById(R.id.ksad_live_end_bottom_title_landscape);
            this.Ej = (TextView) this.wu.findViewById(R.id.ksad_live_end_bottom_action_btn_landscape);
            this.Ek = (TextView) this.wu.findViewById(R.id.ksad_live_end_bottom_des_btn_landscape);
        } else {
            this.Ed = (ImageView) this.wu.findViewById(R.id.ksad_live_end_page_author_icon);
            this.Ee = (TextView) this.wu.findViewById(R.id.ksad_author_name_txt);
            this.Ef = (TextView) this.wu.findViewById(R.id.ksad_live_end_detail_watch_person_count);
            this.Eg = (TextView) this.wu.findViewById(R.id.ksad_live_end_detail_like_person_count);
            this.Eh = (TextView) this.wu.findViewById(R.id.ksad_live_end_detail_watch_time);
            this.Ei = (TextView) this.wu.findViewById(R.id.ksad_live_end_bottom_title);
            this.Ej = (TextView) this.wu.findViewById(R.id.ksad_live_end_bottom_action_btn);
            this.Ek = (TextView) this.wu.findViewById(R.id.ksad_live_end_bottom_des_btn);
        }
        this.Ej.setOnClickListener(this);
        this.Ek.setOnClickListener(this);
    }

    private static String r(long j) {
        long j2 = (j / 3600000) % 24;
        long j3 = (j / 60000) % 60;
        long j4 = (j / 1000) % 60;
        return j2 > 0 ? String.format("%02d:%02d:%02d", Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4)) : String.format("%02d:%02d", Long.valueOf(j3), Long.valueOf(j4));
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final void a(r rVar) {
        super.a(rVar);
        j(rVar.getAdTemplate());
    }

    public final void aj(int i) {
        TextView textView = this.Ei;
        if (textView != null) {
            if (i <= 0) {
                textView.setText("已获得奖励");
                return;
            }
            if (!this.tM.sr) {
                textView.setText("已获得奖励");
                return;
            }
            String format = String.format("再停留%s秒，即可获得奖励", Integer.valueOf(i));
            SpannableString spannableString = new SpannableString(format);
            int color = hW().getResources().getColor(R.color.ksad_reward_main_color);
            spannableString.setSpan(new ForegroundColorSpan(color), 3, 6, 18);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(color);
            int length = format.length();
            spannableString.setSpan(foregroundColorSpan, length - 2, length, 18);
            this.Ei.setText(spannableString);
        }
    }

    public final void j(ViewGroup viewGroup) {
        if (this.tM.mContext.getResources().getConfiguration().orientation == 2) {
            super.a(viewGroup, R.id.ksad_reward_origin_live_end_page_stub_landscape, R.id.ksad_live_end_page_layout_root_landscape);
        } else {
            super.a(viewGroup, R.id.ksad_reward_origin_live_end_page_stub, R.id.ksad_live_end_page_layout_root);
        }
        initView();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
        bVar.eb(24);
        if (view.equals(this.Ej)) {
            this.tM.a(2, view.getContext(), 38, 1, 0L, false, bVar);
        } else if (view.equals(this.Ek)) {
            this.tM.a(2, view.getContext(), 37, 1, 0L, false, bVar);
        }
    }

    public final void a(com.kwad.components.ad.reward.g gVar, AdLiveEndResultData.AdLivePushEndInfo adLivePushEndInfo, long j) {
        this.Eg.setText(adLivePushEndInfo.mDisplayLikeUserCount);
        this.Eh.setText(r(adLivePushEndInfo.mLiveDuration));
        this.Ef.setText(adLivePushEndInfo.mDisplayWatchingUserCount);
        if (gVar.sr) {
            String format = String.format("再停留%s秒，即可获得奖励", Integer.valueOf((int) (Math.max(com.kwad.sdk.core.response.b.a.ak(com.kwad.sdk.core.response.b.e.eM(gVar.mAdTemplate)) - j, 0L) / 1000)));
            SpannableString spannableString = new SpannableString(format);
            int color = hW().getResources().getColor(R.color.ksad_reward_main_color);
            spannableString.setSpan(new ForegroundColorSpan(color), 3, 6, 18);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(color);
            int length = format.length();
            spannableString.setSpan(foregroundColorSpan, length - 2, length, 18);
            this.Ei.setText(spannableString);
            return;
        }
        this.Ei.setText("内容很精彩，不要错过哦");
    }

    private void j(AdTemplate adTemplate) {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        KSImageLoader.loadCircleIcon(this.Ed, com.kwad.sdk.core.response.b.a.ct(eM), this.Ed.getResources().getDrawable(R.drawable.ksad_ic_default_user_avatar));
        this.Ee.setText(com.kwad.sdk.core.response.b.a.cq(eM));
    }
}
