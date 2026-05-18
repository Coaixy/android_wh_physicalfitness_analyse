package a.a.a.a.b;

import android.content.Context;
import android.view.View;
import com.lufunds.sdk.asset.R;
import com.lufunds.sdk.asset.impl.AuthorizeCallBack;
import com.lufunds.sdk.asset.impl.AuthorizeInnerCallback;
import com.lufunds.sdk.asset.model.AssetInfoModel;
import java.util.HashMap;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public View f1091a;
    public Context b;
    public a.a.a.a.c.a c;
    public AuthorizeCallBack d;
    public AuthorizeInnerCallback e;

    public class a extends a.a.a.a.d.a<AssetInfoModel> {
        public a() {
        }

        @Override // a.a.a.a.d.a
        public void a(Response response, AssetInfoModel assetInfoModel) {
            AssetInfoModel assetInfoModel2 = assetInfoModel;
            d.a("onSuccess", assetInfoModel2.openStatus);
            a.a.a.a.c.a aVar = c.this.c;
            aVar.m.setVisibility(0);
            aVar.b.setText(assetInfoModel2.title);
            aVar.l = assetInfoModel2;
            if (!"true".equals(assetInfoModel2.openStatus)) {
                aVar.c.setVisibility(0);
                aVar.d.setVisibility(8);
                aVar.e.setVisibility(8);
                aVar.f.setVisibility(8);
                aVar.g.setVisibility(4);
                aVar.h.setVisibility(4);
                aVar.i.setVisibility(8);
                aVar.j.setVisibility(8);
                aVar.k.setVisibility(8);
                aVar.m.setOnClickListener(aVar);
                AssetInfoModel.ConfigData configData = aVar.l.configData;
                if (configData == null || d.a((CharSequence) configData.imagePath)) {
                    aVar.c.setBackgroundResource(R.drawable.default_bg);
                    return;
                }
                a.a.a.a.d.e a2 = a.a.a.a.d.e.a();
                String str = configData.imagePath;
                a.a.a.a.c.b bVar = new a.a.a.a.c.b(aVar);
                a2.getClass();
                a.a.a.a.d.e.f1100a.newCall(new Request.Builder().url(str).build()).enqueue(new a.a.a.a.d.c(a2, bVar));
                return;
            }
            aVar.c.setVisibility(8);
            aVar.d.setVisibility(0);
            aVar.e.setVisibility(0);
            aVar.g.setVisibility(0);
            aVar.h.setVisibility(0);
            aVar.i.setVisibility(0);
            aVar.j.setVisibility(0);
            aVar.m.setOnClickListener(null);
            AssetInfoModel.AssetInfo assetInfo = aVar.l.assetInfo;
            if (assetInfo != null) {
                aVar.g.setText(assetInfo.amountTitle);
                aVar.i.setText(assetInfo.yesProfitTitle);
                aVar.k.setText(assetInfo.btnText);
                if (d.a((CharSequence) assetInfo.btnText)) {
                    aVar.k.setVisibility(8);
                } else {
                    aVar.k.setVisibility(0);
                }
            }
            AssetInfoModel.ConfigData configData2 = aVar.l.configData;
            if (configData2 != null) {
                if (d.b((CharSequence) configData2.title)) {
                    aVar.f.setVisibility(0);
                } else {
                    aVar.f.setVisibility(8);
                }
                aVar.e.setText(configData2.title);
            }
            aVar.a(d.b());
        }
    }

    public View a() {
        return this.f1091a;
    }

    public final void a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("encryptData", str);
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, "");
            jSONObject.put("source", "");
            jSONObject.put("mno", "688001");
            HashMap hashMap = new HashMap();
            hashMap.put("params", jSONObject.toString());
            a.a.a.a.d.e.a().a("/api/m-my/service/third/assetInfo", hashMap, new a());
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
