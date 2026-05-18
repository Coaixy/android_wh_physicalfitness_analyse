package com.byazt.mp;

import android.content.Context;
import com.byazt.nlq.UGTextView;
import com.hihonor.adsdk.base.g.j.e.a;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 77, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends com.byazt.nlq.ix {
    public String dv;
    public String hu;
    public String nb;
    public String od;
    public String qk;

    public l(Context context) {
        super(context);
    }

    @Override // com.byazt.nlq.ix, com.byazt.lr.l
    public void ix() {
        super.ix();
        sl(((com.byazt.nlq.ix) this).st);
        ((UGTextView) this.eb).setGravity(17);
    }

    public void sl(String str) {
        ((UGTextView) this.eb).setText(str);
        try {
            float measureText = ((UGTextView) this.eb).getPaint().measureText(str);
            if (measureText >= 0.0f) {
                k((int) measureText);
            }
        } catch (Throwable unused) {
        }
    }

    public void st(int i, int i2, int i3, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("remain", i);
            jSONObject.put("index", i2);
            jSONObject.put(a.Q0, i3);
            Matcher matcher = Pattern.compile("\\$\\{([^}]+)\\}").matcher(z ? i2 == 1 ? this.dv : this.od : z2 ? this.nb : this.hu);
            StringBuffer stringBuffer = new StringBuffer();
            while (matcher.find()) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(jSONObject.optString(matcher.group(1), "")));
            }
            matcher.appendTail(stringBuffer);
            String stringBuffer2 = stringBuffer.toString();
            this.qk = stringBuffer2;
            sl(stringBuffer2);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.byazt.nlq.ix, com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "text1":
                this.hu = str2;
                break;
            case "text2":
                this.nb = str2;
                break;
            case "text3":
                this.dv = str2;
                break;
            case "text4":
                this.od = str2;
                break;
        }
    }
}
