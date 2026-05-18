package a.a.a.a.b;

import com.lufunds.sdk.asset.impl.AuthorizeEncryptDataCallBack;
import com.lufunds.sdk.asset.impl.AuthorizeEncryptDataInnerCallback;
import com.lufunds.sdk.asset.impl.AuthorizeInnerCallback;
import com.lufunds.sdk.asset.model.AssetInfoModel;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class b implements AuthorizeInnerCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f1089a;

    public class a implements AuthorizeEncryptDataInnerCallback {
        public a() {
        }

        @Override // com.lufunds.sdk.asset.impl.AuthorizeEncryptDataInnerCallback
        public void onInner(String str) {
            b.this.f1089a.a(str);
        }
    }

    public b(c cVar) {
        this.f1089a = cVar;
    }

    @Override // com.lufunds.sdk.asset.impl.AuthorizeInnerCallback
    public void onAuthorize(boolean z) {
        a.a.a.a.c.a aVar;
        String str;
        if (!z || (aVar = this.f1089a.c) == null) {
            return;
        }
        AssetInfoModel.ConfigData configData = aVar.l.configData;
        if (configData == null || (str = configData.link) == null) {
            str = "https://tp.lufunds.com/g/qqfHh";
        }
        aVar.a(str);
    }

    @Override // com.lufunds.sdk.asset.impl.AuthorizeInnerCallback
    public void refresh() {
        d.a("LuAsset", com.alipay.sdk.widget.d.n);
        AuthorizeEncryptDataCallBack authorizeEncryptDataCallBack = a.a.a.a.a.a().f;
        if (authorizeEncryptDataCallBack != null) {
            authorizeEncryptDataCallBack.authorizeEncryptDataCallBack(new a());
        }
    }
}
