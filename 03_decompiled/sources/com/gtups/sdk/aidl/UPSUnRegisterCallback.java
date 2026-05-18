package com.gtups.sdk.aidl;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.gtups.sdk.bean.result.TokenResult;
import com.gtups.sdk.core.ErrorCode;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class UPSUnRegisterCallback implements ICallbackResult {
    @Override // com.gtups.sdk.aidl.ICallbackResult
    public final void onResult(Context context, Intent intent) {
        int intExtra = intent.getIntExtra(ErrorCode.RESULT_CODE, 0);
        onResult(new TokenResult(intExtra, intent.getStringExtra("reason")));
        if (intExtra == 0) {
            try {
                SharedPreferences.Editor edit = context.getSharedPreferences("push", 0).edit();
                edit.putString("token", "");
                edit.apply();
            } catch (Throwable unused) {
            }
        }
    }

    public abstract void onResult(TokenResult tokenResult);
}
