package com.hihonor.dlinstall.ability;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.hihonor.dlinstall.ability.base.AbstractAbility;
import com.hihonor.dlinstall.ability.base.ResponseData;
import com.hihonor.dlinstall.data.UpdateListResult;
import com.hihonor.dlinstall.ipc.m;
import com.hihonor.dlinstall.ipc.p;
import com.tencent.connect.common.Constants;
import java.io.Serializable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class GetUpdateListAbility extends AbstractAbility<Integer, UpdateListResult> {
    public GetUpdateListAbility(Context context, Integer num) {
        super(context, num, 10000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hihonor.dlinstall.ability.base.AbstractAbility
    public Bundle buildRequestBundle() {
        Bundle bundle = new Bundle();
        bundle.putLong("key_sdk_version", 14L);
        bundle.putInt("key_request_count", ((Integer) this.params).intValue());
        bundle.putBinder("key_listener", new p.a() { // from class: com.hihonor.dlinstall.ability.GetUpdateListAbility.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.hihonor.dlinstall.ipc.p
            public void onQueryResult(Bundle bundle2) throws RemoteException {
                m.c cVar;
                R r;
                int i = bundle2.getInt(Constants.KEY_ERROR_CODE);
                String string = bundle2.getString("key_error_message");
                int i2 = bundle2.getInt("key_market_mode", 0);
                Serializable serializable = bundle2.getSerializable("key_response_data");
                if (serializable instanceof UpdateListResult) {
                    cVar = GetUpdateListAbility.this.mResult;
                    r = new ResponseData((UpdateListResult) serializable, i2, i, string);
                } else {
                    cVar = GetUpdateListAbility.this.mResult;
                    r = new ResponseData(null, i2, i, string);
                }
                cVar.f5046a = r;
                cVar.b.run();
            }
        });
        return bundle;
    }

    @Override // com.hihonor.dlinstall.ability.base.AbstractAbility
    public int commandFlag() {
        return 12;
    }

    @Override // com.hihonor.dlinstall.ability.base.AbstractAbility
    public String commandStr() {
        return "UpdateList";
    }
}
