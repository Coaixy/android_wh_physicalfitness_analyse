package com.kwad.components.ad.reward;

import android.app.Activity;
import android.app.DialogFragment;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.ad.reward.widget.RewardTaskStepView;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ac;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h extends com.kwad.components.core.proxy.j {
    private static String tm = "进阶奖励还差 %s 步到手，\n确认放弃吗？";
    private static String tn = "再观看%ss可获得基础奖励，\n确认放弃吗？";
    private AdTemplate mAdTemplate;
    private a tl;

    public interface a extends com.kwad.components.core.webview.tachikoma.f.c {
        void h(int i, int i2);

        void ho();
    }

    public static class b implements a {
        @Override // com.kwad.components.core.webview.tachikoma.f.c
        public void H(boolean z) {
        }

        @Override // com.kwad.components.ad.reward.h.a
        public void h(int i, int i2) {
        }

        @Override // com.kwad.components.core.webview.tachikoma.f.c
        public void hh() {
        }

        @Override // com.kwad.components.ad.reward.h.a
        public void ho() {
        }

        @Override // com.kwad.components.core.webview.tachikoma.f.c
        public void hp() {
        }

        @Override // com.kwad.components.core.webview.tachikoma.f.c
        public void hq() {
        }
    }

    public static c a(g gVar, @Nullable String str) {
        int i;
        AdTemplate adTemplate = gVar.mAdTemplate;
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        com.kwad.components.ad.reward.l.b.a aVar = gVar.sL;
        com.kwad.components.ad.reward.l.a.a aVar2 = gVar.sM;
        int i2 = gVar.sN;
        boolean m = com.kwad.sdk.core.response.b.e.m(adTemplate, com.kwad.components.ad.reward.a.b.l(com.kwad.sdk.core.response.b.e.eM(adTemplate)));
        int i3 = 0;
        if (m || com.kwad.sdk.core.response.b.e.O(adTemplate)) {
            int ag = (int) com.kwad.sdk.core.response.b.a.ag(eM);
            int N = com.kwad.sdk.core.response.b.a.N(eM);
            if (ag > N) {
                ag = N;
            }
            long playDuration = gVar.sc.getPlayDuration();
            if (playDuration < (ag * 1000) - 800 && (i = (int) (ag - ((playDuration / 1000.0f) + 0.5f))) >= 0) {
                i3 = i;
            }
        }
        return (!m || aVar == null) ? (!com.kwad.sdk.core.response.b.e.O(adTemplate) || aVar2 == null) ? com.kwad.components.ad.reward.a.b.j(eM) ? c.i(eM) : (com.kwad.sdk.core.response.b.a.co(eM) == 1 && com.kwad.components.ad.reward.a.b.hQ() == 1) ? c.a(eM, i2) : adTemplate.isNativeRewardPreview ? c.h(str, i2) : com.kwad.sdk.core.response.b.a.cW(eM) ? c.c(adTemplate, i2) : com.kwad.sdk.core.response.b.a.cI(adTemplate) ? c.d(adTemplate, i2) : com.kwad.components.ad.reward.a.b.hK() == 1 ? c.n(i2) : c.D(str) : c.a(aVar2, adTemplate, String.valueOf(i3)) : c.a(aVar, adTemplate, String.valueOf(i3));
    }

    private static View b(DialogFragment dialogFragment, LayoutInflater layoutInflater, ViewGroup viewGroup, c cVar, AdTemplate adTemplate, a aVar) {
        return a(cVar.hu(), dialogFragment, layoutInflater, viewGroup, cVar, adTemplate, aVar);
    }

    private static View c(final DialogFragment dialogFragment, LayoutInflater layoutInflater, ViewGroup viewGroup, c cVar, AdTemplate adTemplate, final a aVar) {
        View inflate = layoutInflater.inflate(R.layout.ksad_reward_order_dialog, viewGroup, false);
        KSImageLoader.loadImage((KSCornerImageView) inflate.findViewById(R.id.ksad_reward_order_dialog_icon), cVar.tw, adTemplate);
        ((TextView) inflate.findViewById(R.id.ksad_reward_order_dialog_desc)).setText(cVar.getTitle());
        inflate.findViewById(R.id.ksad_reward_order_dialog_btn_close).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogFragment.dismiss();
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.hq();
                }
            }
        });
        inflate.findViewById(R.id.ksad_reward_order_dialog_btn_view_detail).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a aVar2 = a.this;
                if (aVar2 != null) {
                    aVar2.ho();
                }
            }
        });
        inflate.findViewById(R.id.ksad_reward_order_dialog_btn_deny).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogFragment.dismiss();
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.H(false);
                }
            }
        });
        return inflate;
    }

    private static SpannableString f(Context context, String str) {
        SpannableString spannableString = new SpannableString("再看" + str + "秒，即可获得奖励");
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(com.kwad.sdk.c.a.a.getColor(context, R.color.ksad_reward_main_color));
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(com.kwad.sdk.c.a.a.getColor(context, R.color.ksad_reward_main_color));
        StyleSpan styleSpan = new StyleSpan(1);
        int length = spannableString.length();
        spannableString.setSpan(foregroundColorSpan, 2, length - 7, 34);
        spannableString.setSpan(foregroundColorSpan2, length - 2, length, 34);
        spannableString.setSpan(styleSpan, 0, length, 34);
        return spannableString;
    }

    public static c g(String str, int i) {
        return c.h(str, i);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        Window window = getDialog().getWindow();
        if (window == null) {
            return;
        }
        getDialog().setCanceledOnTouchOutside(false);
        window.setLayout(-1, -1);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        a aVar = this.tl;
        if (aVar != null) {
            aVar.hh();
        }
    }

    @KsJson
    public static class c extends com.kwad.sdk.core.response.a.a {
        public com.kwad.components.ad.reward.l.b.a sL;
        public com.kwad.components.ad.reward.l.a.a sM;
        public int style;
        public String title;
        public String ts;
        public String tt;
        public String tu;

        /* renamed from: tv, reason: collision with root package name */
        public String f6462tv;
        public String tw;
        public String tx;
        public String ty;
        public String tz;

        private c() {
        }

        public static c D(String str) {
            c cVar = new c();
            cVar.style = 0;
            cVar.title = str;
            cVar.ts = "关闭广告";
            cVar.tt = "继续观看";
            return cVar;
        }

        public static c E(String str) {
            c cVar = new c();
            try {
                cVar.parseJson(new JSONObject(str));
            } catch (JSONException unused) {
            }
            return cVar;
        }

        private void F(String str) {
            this.tz = str;
        }

        public static c a(com.kwad.components.ad.reward.l.b.a aVar, AdTemplate adTemplate, String str) {
            c cVar = new c();
            cVar.style = 1;
            cVar.sL = aVar;
            cVar.f6462tv = str;
            cVar.tw = com.kwad.sdk.core.response.b.a.ct(com.kwad.sdk.core.response.b.e.eM(adTemplate));
            return cVar;
        }

        public static c c(AdTemplate adTemplate, long j) {
            AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
            c cVar = new c();
            cVar.style = 8;
            cVar.tw = com.kwad.sdk.core.response.b.a.ct(eM);
            cVar.title = String.format("再看%s秒，可获得奖励", Long.valueOf(j));
            cVar.tx = com.kwad.sdk.core.response.b.a.cq(eM);
            cVar.ty = com.kwad.sdk.core.response.b.a.ay(eM);
            cVar.ts = "放弃奖励";
            cVar.tt = "继续观看";
            cVar.tu = com.kwad.sdk.core.response.b.a.aI(com.kwad.sdk.core.response.b.e.eM(adTemplate));
            return cVar;
        }

        public static c d(AdTemplate adTemplate, long j) {
            AdMatrixInfo.MerchantLiveReservationInfo dP = com.kwad.sdk.core.response.b.b.dP(adTemplate);
            c cVar = new c();
            cVar.style = 8;
            cVar.tw = dP.userHeadUrl;
            cVar.title = String.format("再看%s秒，可获得奖励", Long.valueOf(j));
            cVar.tx = dP.title;
            cVar.ts = "放弃奖励";
            cVar.tt = "继续观看";
            cVar.tu = com.kwad.sdk.core.response.b.a.aI(com.kwad.sdk.core.response.b.e.eM(adTemplate));
            return cVar;
        }

        public static c h(String str, int i) {
            c cVar = new c();
            cVar.style = 6;
            cVar.title = str;
            cVar.ts = "残忍离开";
            cVar.tt = "留下看看";
            if (i > 0) {
                cVar.tz = String.valueOf(i);
            }
            return cVar;
        }

        public static c i(AdInfo adInfo) {
            c cVar = new c();
            cVar.style = 4;
            AdProductInfo da = com.kwad.sdk.core.response.b.a.da(adInfo);
            cVar.title = com.kwad.sdk.core.response.b.a.ay(adInfo);
            cVar.tw = da.getIcon();
            return cVar;
        }

        public static c n(long j) {
            c cVar = new c();
            cVar.style = 6;
            cVar.ts = "残忍离开";
            cVar.tt = "留下看看";
            if (j > 0) {
                cVar.F(String.valueOf(j));
            } else {
                cVar.F(null);
            }
            return cVar;
        }

        @Override // com.kwad.sdk.core.response.a.a
        public void afterParseJson(@Nullable JSONObject jSONObject) {
            super.afterParseJson(jSONObject);
            JSONObject optJSONObject = jSONObject.optJSONObject("mLaunchAppTask");
            if (optJSONObject != null) {
                if (this.sL == null) {
                    this.sL = new com.kwad.components.ad.reward.l.b.a();
                }
                this.sL.parseJson(optJSONObject);
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("mLandPageOpenTask");
            if (optJSONObject2 != null) {
                if (this.sM == null) {
                    this.sM = new com.kwad.components.ad.reward.l.a.a();
                }
                this.sM.parseJson(optJSONObject2);
            }
        }

        @Override // com.kwad.sdk.core.response.a.a
        public void afterToJson(JSONObject jSONObject) {
            super.afterToJson(jSONObject);
            com.kwad.components.ad.reward.l.b.a aVar = this.sL;
            if (aVar != null) {
                ac.a(jSONObject, "mLaunchAppTask", aVar);
            }
            com.kwad.components.ad.reward.l.a.a aVar2 = this.sM;
            if (aVar2 != null) {
                ac.a(jSONObject, "mLandPageOpenTask", aVar2);
            }
        }

        public final int getStyle() {
            return this.style;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String hr() {
            return TextUtils.isEmpty(this.ts) ? "关闭广告" : this.ts;
        }

        public final String hs() {
            return TextUtils.isEmpty(this.tt) ? "继续观看" : this.tt;
        }

        public final com.kwad.components.ad.reward.l.b.a ht() {
            return this.sL;
        }

        public final com.kwad.components.ad.reward.l.a.a hu() {
            return this.sM;
        }

        public final String hv() {
            return this.tw;
        }

        public final String hw() {
            return this.tx;
        }

        public final String hx() {
            return this.ty;
        }

        public final String hy() {
            return TextUtils.isEmpty(this.tz) ? "" : String.format("再看%s秒，可获得优惠", this.tz);
        }

        public static c a(com.kwad.components.ad.reward.l.a.a aVar, AdTemplate adTemplate, String str) {
            c cVar = new c();
            cVar.style = 2;
            cVar.sM = aVar;
            cVar.f6462tv = str;
            cVar.tw = com.kwad.sdk.core.response.b.a.ct(com.kwad.sdk.core.response.b.e.eM(adTemplate));
            return cVar;
        }

        public static c a(AdInfo adInfo, long j) {
            c cVar = new c();
            cVar.style = 5;
            AdProductInfo da = com.kwad.sdk.core.response.b.a.da(adInfo);
            cVar.tx = com.kwad.sdk.core.response.b.a.ay(adInfo);
            String name = da.getName();
            cVar.title = name;
            if (TextUtils.isEmpty(name)) {
                cVar.title = com.kwad.sdk.core.response.b.a.aB(adInfo);
            }
            cVar.tw = da.getIcon();
            if (j > 0) {
                cVar.F(String.valueOf(j));
            } else {
                cVar.F(null);
            }
            return cVar;
        }
    }

    public static h a(Activity activity, AdTemplate adTemplate, c cVar, a aVar) {
        h hVar = new h();
        Bundle bundle = new Bundle();
        bundle.putString("key_params_json", cVar.toJson().toString());
        bundle.putString("key_template_json", adTemplate.toJson().toString());
        hVar.setArguments(bundle);
        hVar.a(aVar);
        hVar.show(activity.getFragmentManager(), "videoCloseDialog");
        return hVar;
    }

    private void a(a aVar) {
        this.tl = aVar;
    }

    @Override // com.kwad.components.core.proxy.j
    @Nullable
    public final View a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        View a2;
        Bundle arguments = getArguments();
        String string = arguments.getString("key_params_json");
        try {
            String string2 = arguments.getString("key_template_json");
            AdTemplate adTemplate = new AdTemplate();
            this.mAdTemplate = adTemplate;
            adTemplate.parseJson(new JSONObject(string2));
        } catch (Throwable unused) {
        }
        c E = c.E(string);
        int style = E.getStyle();
        if (style == 1) {
            a2 = a(this, layoutInflater, viewGroup, E, this.mAdTemplate, this.tl);
        } else if (style == 2) {
            a2 = b(this, layoutInflater, viewGroup, E, this.mAdTemplate, this.tl);
        } else if (style == 4) {
            a2 = c(this, layoutInflater, viewGroup, E, this.mAdTemplate, this.tl);
            com.kwad.components.core.t.m.a(new com.kwad.components.core.widget.e(), (ViewGroup) a2);
        } else if (style == 5) {
            com.kwad.components.ad.reward.n.j jVar = new com.kwad.components.ad.reward.n.j(this, this.mAdTemplate, layoutInflater, viewGroup, this.tl);
            jVar.a(E);
            a2 = jVar.hW();
        } else if (style == 6) {
            a2 = a(this, layoutInflater, viewGroup, E, this.tl);
        } else if (style != 8) {
            a2 = a((DialogFragment) this, layoutInflater, viewGroup, E, this.tl);
        } else {
            com.kwad.components.ad.reward.n.m mVar = new com.kwad.components.ad.reward.n.m(this, this.mAdTemplate, layoutInflater, viewGroup, this.tl);
            mVar.a(E);
            a2 = mVar.hW();
        }
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.kwad.components.ad.reward.h.1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return i == 4 && keyEvent.getAction() == 0;
            }
        });
        return a2;
    }

    private static View a(final DialogFragment dialogFragment, LayoutInflater layoutInflater, ViewGroup viewGroup, c cVar, final a aVar) {
        View inflate = layoutInflater.inflate(R.layout.ksad_video_close_dialog, viewGroup, false);
        ((TextView) inflate.findViewById(R.id.ksad_title)).setText(cVar.getTitle());
        TextView textView = (TextView) inflate.findViewById(R.id.ksad_close_btn);
        TextView textView2 = (TextView) inflate.findViewById(R.id.ksad_continue_btn);
        textView.setText(cVar.hr());
        textView2.setText(cVar.hs());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogFragment.dismiss();
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.H(false);
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogFragment.dismiss();
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.hq();
                }
            }
        });
        return inflate;
    }

    private View a(final h hVar, LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, c cVar, final a aVar) {
        View inflate = layoutInflater.inflate(R.layout.ksad_video_close_extend_dialog, viewGroup, false);
        ((TextView) inflate.findViewById(R.id.ksad_reward_close_extend_dialog_play_time_tips)).setText(f(inflate.getContext(), cVar.tz));
        TextView textView = (TextView) inflate.findViewById(R.id.ksad_reward_close_extend_dialog_btn_deny);
        TextView textView2 = (TextView) inflate.findViewById(R.id.ksad_reward_close_extend_dialog_btn_continue);
        textView.setText(cVar.hr());
        textView2.setText(cVar.hs());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                hVar.dismiss();
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.H(false);
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                hVar.dismiss();
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.hq();
                }
            }
        });
        return inflate;
    }

    private static View a(com.kwad.components.ad.reward.l.a aVar, final DialogFragment dialogFragment, LayoutInflater layoutInflater, ViewGroup viewGroup, c cVar, AdTemplate adTemplate, final a aVar2) {
        String format;
        int i;
        View inflate = layoutInflater.inflate(R.layout.ksad_reward_task_launch_app_dialog, viewGroup, false);
        if (aVar instanceof com.kwad.components.ad.reward.l.b.a) {
            com.kwad.components.ad.reward.l.b.a.a((com.kwad.components.ad.reward.l.b.a) aVar, inflate.getContext(), adTemplate);
        }
        ((RewardTaskStepView) inflate.findViewById(R.id.ksad_reward_task_dialog_steps)).a(aVar.kR(), cVar.f6462tv);
        KSImageLoader.loadAppIcon((ImageView) inflate.findViewById(R.id.ksad_reward_task_dialog_icon), cVar.hv(), adTemplate, 12);
        TextView textView = (TextView) inflate.findViewById(R.id.ksad_reward_task_dialog_abandon);
        TextView textView2 = (TextView) inflate.findViewById(R.id.ksad_reward_task_dialog_continue);
        TextView textView3 = (TextView) inflate.findViewById(R.id.ksad_reward_task_dialog_title);
        StringBuilder sb = new StringBuilder();
        sb.append(aVar.kS());
        String sb2 = sb.toString();
        String str = cVar.f6462tv;
        boolean equals = "0".equals(str);
        if (equals) {
            format = String.format(tm, sb2);
        } else {
            format = String.format(tn, str);
        }
        int indexOf = equals ? format.indexOf(sb2) : format.indexOf(str);
        if (indexOf < 0) {
            textView3.setText(format);
        } else {
            if (equals) {
                i = indexOf + 1;
            } else {
                i = str.length() > 1 ? indexOf + 3 : indexOf + 2;
            }
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(inflate.getContext().getResources().getColor(R.color.ksad_reward_main_color));
            SpannableString spannableString = new SpannableString(format);
            spannableString.setSpan(foregroundColorSpan, indexOf, i, 17);
            textView3.setText(spannableString);
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogFragment.dismiss();
                a aVar3 = aVar2;
                if (aVar3 != null) {
                    aVar3.H(false);
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.h.8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogFragment.dismiss();
                a aVar3 = aVar2;
                if (aVar3 != null) {
                    aVar3.hq();
                }
            }
        });
        return inflate;
    }

    private static View a(DialogFragment dialogFragment, LayoutInflater layoutInflater, ViewGroup viewGroup, c cVar, AdTemplate adTemplate, a aVar) {
        return a(cVar.ht(), dialogFragment, layoutInflater, viewGroup, cVar, adTemplate, aVar);
    }
}
