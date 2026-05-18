package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import androidx.lifecycle.LifecycleOwnerKt;
import com.lufunds.sdk.asset.LuAssetServer;
import com.lufunds.sdk.asset.LuConfigInfo;
import com.lufunds.sdk.asset.impl.AuthorizeEncryptDataCallBack;
import com.lufunds.sdk.asset.impl.AuthorizeEncryptDataInnerCallback;
import com.lufunds.sdk.asset.impl.AuthorizeInnerCallback;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.entity.LuEncryptDataEntity;
import com.zjwh.android_wh_physicalfitness.entity.homepage.EntryCloseBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.net.SystemApiManager;
import com.zjwh.android_wh_physicalfitness.utils.EntryOnePay;
import com.zjwh.android_wh_physicalfitness.view.dialog.LuAuthorizeDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0016J\u0018\u0010\u000b\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/EntryOnePay;", "", "()V", "authorizeInnerCallback", "Lcom/lufunds/sdk/asset/impl/AuthorizeInnerCallback;", "getAuthorizeInnerCallback", "()Lcom/lufunds/sdk/asset/impl/AuthorizeInnerCallback;", "setAuthorizeInnerCallback", "(Lcom/lufunds/sdk/asset/impl/AuthorizeInnerCallback;)V", "luEncryptData", "", "getLuEncryptData", "()Ljava/lang/String;", "setLuEncryptData", "(Ljava/lang/String;)V", "luIsAuth", "", "closeEntry", "", "baseActivity", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "onFinishedEntry", "Lkotlin/Function0;", "callBack", "Lcom/lufunds/sdk/asset/impl/AuthorizeEncryptDataInnerCallback;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "luInit", "showPrivateDialog", "context", "Landroid/content/Context;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class EntryOnePay {

    @NotNull
    public static final EntryOnePay INSTANCE = new EntryOnePay();

    @Nullable
    private static AuthorizeInnerCallback authorizeInnerCallback;

    @Nullable
    private static String luEncryptData;

    @JvmField
    public static boolean luIsAuth;

    private EntryOnePay() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void luInit$lambda$0(CoroutineScope scope, AuthorizeEncryptDataInnerCallback authorizeEncryptDataInnerCallback) {
        Intrinsics.checkNotNullParameter(scope, "$scope");
        INSTANCE.getLuEncryptData(authorizeEncryptDataInnerCallback, scope);
    }

    public final void closeEntry(@NotNull BaseActivity<?> baseActivity, @NotNull final Function0<Unit> onFinishedEntry) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(onFinishedEntry, "onFinishedEntry");
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getCloseEntry(new HttpCallback<EntryCloseBean>() { // from class: com.zjwh.android_wh_physicalfitness.utils.EntryOnePay$closeEntry$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                onFinishedEntry.invoke();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable EntryCloseBean result) {
                if (result != null) {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    Boolean lufund_shield_config_version = result.getLUFUND_SHIELD_CONFIG_VERSION();
                    dataStoreUtils.putSyncData("LUFUND_SHIELD_CONFIG_VERSION", Boolean.valueOf(lufund_shield_config_version != null ? lufund_shield_config_version.booleanValue() : false));
                    Boolean lufund_shield_config_rootunid = result.getLUFUND_SHIELD_CONFIG_ROOTUNID();
                    dataStoreUtils.putSyncData("LUFUND_SHIELD_CONFIG_ROOTUNID", Boolean.valueOf(lufund_shield_config_rootunid != null ? lufund_shield_config_rootunid.booleanValue() : false));
                    Boolean privilege_buy_config_key = result.getPRIVILEGE_BUY_CONFIG_KEY();
                    dataStoreUtils.putSyncData("PRIVILEGE_BUY_CONFIG_KEY", Boolean.valueOf(privilege_buy_config_key != null ? privilege_buy_config_key.booleanValue() : true));
                    Boolean open_background_sensor = result.getOPEN_BACKGROUND_SENSOR();
                    dataStoreUtils.putSyncData("OPEN_BACKGROUND_SENSOR", Boolean.valueOf(open_background_sensor != null ? open_background_sensor.booleanValue() : false));
                    Integer ad_type_config_key = result.getAD_TYPE_CONFIG_KEY();
                    dataStoreUtils.putSyncData("AD_TYPE_CONFIG_KEY", Integer.valueOf(ad_type_config_key != null ? ad_type_config_key.intValue() : 0));
                    Boolean debug_user_key = result.getDEBUG_USER_KEY();
                    dataStoreUtils.putSyncData(SpKey.SP_KEY_IS_DEBUG_USER, Boolean.valueOf(debug_user_key != null ? debug_user_key.booleanValue() : false));
                }
            }
        }), LifecycleOwnerKt.getLifecycleScope(baseActivity));
    }

    @Nullable
    public final AuthorizeInnerCallback getAuthorizeInnerCallback() {
        return authorizeInnerCallback;
    }

    @Nullable
    public final String getLuEncryptData() {
        return luEncryptData;
    }

    public final void luInit(@NotNull final CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        LuConfigInfo luConfigInfo = new LuConfigInfo();
        luConfigInfo.enableLog = false;
        luConfigInfo.mno = "688001";
        luConfigInfo.environment = LuAssetServer.ASSET_SERVER_ENV_PRD;
        LuAssetServer.getInstance().initAsset(MyApplication.INSTANCE.getMInstance().getApplicationContext(), luConfigInfo, new AuthorizeEncryptDataCallBack() { // from class: ik
            @Override // com.lufunds.sdk.asset.impl.AuthorizeEncryptDataCallBack
            public final void authorizeEncryptDataCallBack(AuthorizeEncryptDataInnerCallback authorizeEncryptDataInnerCallback) {
                EntryOnePay.luInit$lambda$0(CoroutineScope.this, authorizeEncryptDataInnerCallback);
            }
        });
    }

    public final void setAuthorizeInnerCallback(@Nullable AuthorizeInnerCallback authorizeInnerCallback2) {
        authorizeInnerCallback = authorizeInnerCallback2;
    }

    public final void setLuEncryptData(@Nullable String str) {
        luEncryptData = str;
    }

    public final void showPrivateDialog(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LuAuthorizeDialog.Builder builder = new LuAuthorizeDialog.Builder(context);
        String string = context.getString(R.string.lujijin_app_key);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        builder.setBarrageData(string).show();
    }

    public final void getLuEncryptData(@Nullable final AuthorizeEncryptDataInnerCallback callBack, @NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        FlowKt.launchIn(SystemApiManager.INSTANCE.getLuEncryptData(new HttpCallback<LuEncryptDataEntity>() { // from class: com.zjwh.android_wh_physicalfitness.utils.EntryOnePay$getLuEncryptData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
                AuthorizeEncryptDataInnerCallback authorizeEncryptDataInnerCallback = AuthorizeEncryptDataInnerCallback.this;
                if (authorizeEncryptDataInnerCallback != null) {
                    authorizeEncryptDataInnerCallback.onInner(EntryOnePay.INSTANCE.getLuEncryptData());
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable LuEncryptDataEntity result) {
                if (result != null) {
                    EntryOnePay.INSTANCE.setLuEncryptData(result.getEncryptData());
                    EntryOnePay.luIsAuth = result.getLjjAuthorized();
                }
            }
        }), scope);
    }
}
