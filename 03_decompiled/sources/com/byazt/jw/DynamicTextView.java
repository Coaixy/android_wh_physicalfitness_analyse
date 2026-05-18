package com.byazt.jw;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byazt.ft.dm;
import com.byazt.hd.ax;
import com.byazt.hd.i;
import com.byazt.pl.v;
import com.byazt.zp.AnimationText;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import java.text.DecimalFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

@com.byazt.od.st(st = {0, 1, 54, 1209})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicTextView extends DynamicBaseWidgetImp {
    public DynamicTextView(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        this.dm += 6;
        if (this.sl.j()) {
            AnimationText animationText = new AnimationText(context, this.sl.mi(), this.sl.eb(), 1, this.sl.dm());
            this.ek = animationText;
            animationText.setMaxLines(1);
        } else {
            TextView textView = new TextView(context);
            this.ek = textView;
            textView.setIncludeFontPadding(false);
        }
        this.ek.setTag(Integer.valueOf(getClickArea()));
        addView(this.ek, getWidgetLayoutParams());
    }

    private boolean lg() {
        DynamicRootView dynamicRootView = this.ax;
        return (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || this.ax.getRenderRequest().t() == 4) ? false : true;
    }

    private void m() {
        int st;
        if (TextUtils.equals(this.t.m().getType(), "source") || TextUtils.equals(this.t.m().getType(), "title") || TextUtils.equals(this.t.m().getType(), "text_star")) {
            int[] ix = v.ix(this.sl.re(), this.sl.eb(), true);
            int st2 = (int) com.byazt.qh.dm.st(getContext(), this.sl.ix());
            int st3 = (int) com.byazt.qh.dm.st(getContext(), this.sl.l());
            int st4 = (int) com.byazt.qh.dm.st(getContext(), this.sl.k());
            int st5 = (int) com.byazt.qh.dm.st(getContext(), this.sl.st());
            int min = Math.min(st2, st5);
            if (TextUtils.equals(this.t.m().getType(), "source") && (st = ((this.dm - ((int) com.byazt.qh.dm.st(getContext(), this.sl.eb()))) - st2) - st5) > 1 && st <= min * 2) {
                int i = st / 2;
                this.ek.setPadding(st3, st2 - i, st4, st5 - (st - i));
                return;
            }
            int i2 = (((ix[1] + st2) + st5) - this.dm) - 2;
            if (i2 <= 1) {
                return;
            }
            if (i2 <= min * 2) {
                int i3 = i2 / 2;
                this.ek.setPadding(st3, st2 - i3, st4, st5 - (i2 - i3));
            } else if (i2 > st2 + st5) {
                final int i4 = (i2 - st2) - st5;
                this.ek.setPadding(st3, 0, st4, 0);
                if (i4 <= ((int) com.byazt.qh.dm.st(getContext(), 1.0f)) + 1) {
                    ((TextView) this.ek).setTextSize(this.sl.eb() - 1.0f);
                } else if (i4 <= (((int) com.byazt.qh.dm.st(getContext(), 1.0f)) + 1) * 2) {
                    ((TextView) this.ek).setTextSize(this.sl.eb() - 2.0f);
                } else {
                    post(new Runnable() { // from class: com.byazt.jw.DynamicTextView.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ViewGroup.LayoutParams layoutParams = DynamicTextView.this.ek.getLayoutParams();
                                DynamicTextView dynamicTextView = DynamicTextView.this;
                                layoutParams.height = dynamicTextView.dm + i4;
                                dynamicTextView.ek.setLayoutParams(layoutParams);
                                DynamicTextView.this.ek.setTranslationY(-i4);
                                ((ViewGroup) DynamicTextView.this.ek.getParent()).setClipChildren(false);
                                ((ViewGroup) DynamicTextView.this.ek.getParent().getParent()).setClipChildren(false);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } else if (st2 > st5) {
                this.ek.setPadding(st3, st2 - (i2 - min), st4, st5 - min);
            } else {
                this.ek.setPadding(st3, st2 - min, st4, st5 - (i2 - min));
            }
        }
        if (TextUtils.equals(this.t.m().getType(), "fillButton")) {
            this.ek.setTextAlignment(2);
            ((TextView) this.ek).setGravity(17);
        }
    }

    private void v() {
        if (this.ek instanceof AnimationText) {
            String text = getText();
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(text);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.optString(i));
                }
            } catch (JSONException e) {
                ax.st(e);
                arrayList.add(text);
            }
            ((AnimationText) this.ek).setMaxLines(1);
            ((AnimationText) this.ek).setTextColor(this.sl.mi());
            ((AnimationText) this.ek).setTextSize(this.sl.eb());
            ((AnimationText) this.ek).setAnimationText(arrayList);
            ((AnimationText) this.ek).setAnimationType(this.sl.uh());
            ((AnimationText) this.ek).setAnimationDuration(this.sl.yq() * 1000);
            ((AnimationText) this.ek).st();
        }
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        int i;
        double d;
        super.dm();
        if (TextUtils.isEmpty(getText())) {
            this.ek.setVisibility(4);
            return true;
        }
        if (this.sl.j()) {
            v();
            return true;
        }
        ((TextView) this.ek).setText(this.sl.re());
        ((TextView) this.ek).setTextDirection(5);
        this.ek.setTextAlignment(this.sl.dm());
        ((TextView) this.ek).setTextColor(this.sl.mi());
        ((TextView) this.ek).setTextSize(this.sl.eb());
        if (this.sl.i()) {
            int p = this.sl.p();
            if (p > 0) {
                ((TextView) this.ek).setLines(p);
                ((TextView) this.ek).setEllipsize(TextUtils.TruncateAt.END);
            }
        } else {
            ((TextView) this.ek).setMaxLines(1);
            ((TextView) this.ek).setGravity(17);
            ((TextView) this.ek).setEllipsize(TextUtils.TruncateAt.END);
        }
        dm dmVar = this.t;
        if (dmVar != null && dmVar.m() != null) {
            if (com.byazt.xf.k.st() && lg() && (TextUtils.equals(this.t.m().getType(), "text_star") || TextUtils.equals(this.t.m().getType(), "score-count") || TextUtils.equals(this.t.m().getType(), "score-count-type-1") || TextUtils.equals(this.t.m().getType(), "score-count-type-2"))) {
                setVisibility(8);
                return true;
            }
            if (TextUtils.equals(this.t.m().getType(), "score-count") || TextUtils.equals(this.t.m().getType(), "score-count-type-2")) {
                try {
                    try {
                        i = Integer.parseInt(getText());
                    } catch (NumberFormatException unused) {
                        i = -1;
                    }
                    if (i < 0) {
                        if (com.byazt.xf.k.st()) {
                            setVisibility(8);
                            return true;
                        }
                        this.ek.setVisibility(0);
                    }
                    if (TextUtils.equals(this.t.m().getType(), "score-count-type-2")) {
                        ((TextView) this.ek).setText(String.format(new DecimalFormat("(###,###,###)").format(i), Integer.valueOf(i)));
                        ((TextView) this.ek).setGravity(17);
                        return true;
                    }
                    st((TextView) this.ek, i, getContext(), "tt_comment_num");
                } catch (Exception unused2) {
                }
            } else if (TextUtils.equals(this.t.m().getType(), "text_star")) {
                try {
                    d = Double.parseDouble(getText());
                } catch (Exception e) {
                    ax.k("DynamicStarView applyNativeStyle", e.toString());
                    d = -1.0d;
                }
                if (d < 0.0d || d > 5.0d) {
                    if (com.byazt.xf.k.st()) {
                        setVisibility(8);
                        return true;
                    }
                    this.ek.setVisibility(0);
                }
                ((TextView) this.ek).setIncludeFontPadding(false);
                ((TextView) this.ek).setText(String.format("%.1f", Double.valueOf(d)));
            } else if (TextUtils.equals("privacy-detail", this.t.m().getType())) {
                ((TextView) this.ek).setText("功能 | 权限 | 隐私");
            } else if (TextUtils.equals(this.t.m().getType(), "development-name")) {
                ((TextView) this.ek).setText(i.st(com.byazt.xf.k.getContext(), "tt_text_privacy_development") + getText());
            } else if (TextUtils.equals(this.t.m().getType(), "app-version")) {
                ((TextView) this.ek).setText(i.st(com.byazt.xf.k.getContext(), "tt_text_privacy_app_version") + getText());
            } else {
                ((TextView) this.ek).setText(getText());
            }
            this.ek.setTextAlignment(this.sl.dm());
            ((TextView) this.ek).setGravity(this.sl.lg());
            if (com.byazt.xf.k.st()) {
                m();
            }
        }
        return true;
    }

    public String getText() {
        String re = this.sl.re();
        if (TextUtils.isEmpty(re)) {
            if (!com.byazt.xf.k.st() && TextUtils.equals(this.t.m().getType(), "text_star")) {
                re = "5";
            }
            if (!com.byazt.xf.k.st() && TextUtils.equals(this.t.m().getType(), "score-count")) {
                re = "6870";
            }
        }
        return (TextUtils.equals(this.t.m().getType(), "title") || TextUtils.equals(this.t.m().getType(), MediaFormat.KEY_SUBTITLE)) ? re.replace("\n", "") : re;
    }

    public void st(TextView textView, int i, Context context, String str) {
        textView.setText("(" + String.format(i.st(context, str), Integer.valueOf(i)) + ")");
        if (i == -1) {
            textView.setVisibility(8);
        }
    }
}
