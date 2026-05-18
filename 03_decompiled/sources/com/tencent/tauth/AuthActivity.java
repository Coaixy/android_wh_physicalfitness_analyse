package com.tencent.tauth;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.connect.common.AssistActivity;
import com.tencent.connect.common.Constants;
import com.tencent.connect.common.UIListenerManager;
import com.tencent.open.log.SLog;
import com.tencent.open.utils.n;
import com.tencent.open.utils.p;
import com.tencent.tauth.a.a;
import com.tencent.tauth.a.c;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AuthActivity extends Activity {
    public static final String ACTION_SHARE_PRIZE = "sharePrize";

    /* renamed from: a, reason: collision with root package name */
    private static int f10309a;
    private final Map<String, a> b = new HashMap();

    private void a() {
        Uri uri;
        Intent intent = getIntent();
        if (intent == null) {
            SLog.w("openSDK_LOG.AuthActivity", "-->onCreate, getIntent() return null");
            finish();
            return;
        }
        try {
            uri = intent.getData();
        } catch (Exception e) {
            SLog.e("openSDK_LOG.AuthActivity", "onCreate exception: ", e);
            uri = null;
        }
        SLog.v("openSDK_LOG.AuthActivity", "-->onCreate, uri: " + uri);
        try {
            a(intent, uri);
        } catch (Exception e2) {
            SLog.e("openSDK_LOG.AuthActivity", "onCreate exception: ", e2);
            finish();
        }
    }

    private void b() {
        this.b.put("action_common_channel", new a() { // from class: com.tencent.tauth.AuthActivity.1
            @Override // com.tencent.tauth.a.a
            public void handleAction(Intent intent, Bundle bundle) {
                SLog.i("openSDK_LOG.AuthActivity", "-->handleActionUri--common channel. ");
                Intent intent2 = new Intent(AuthActivity.this, (Class<?>) AssistActivity.class);
                intent2.putExtras(bundle);
                intent2.putExtra(Constants.KEY_REQUEST_CODE, Constants.REQUEST_COMMON_CHANNEL);
                intent2.setFlags(603979776);
                AuthActivity.this.startActivity(intent2);
            }
        });
        this.b.put("action_auth", new c());
    }

    @Override // android.app.Activity
    public void finish() {
        try {
            super.finish();
        } catch (Exception e) {
            SLog.e("openSDK_LOG.AuthActivity", "activity finish exception: ", e);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SLog.i("openSDK_LOG.AuthActivity", "->onCreate");
        b();
        a();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        SLog.i("openSDK_LOG.AuthActivity", "->onNewIntent");
        a();
    }

    private void a(Intent intent, Uri uri) {
        SLog.i("openSDK_LOG.AuthActivity", "-->handleActionUri--start");
        if (uri != null && uri.toString() != null) {
            String str = "";
            if (!uri.toString().equals("")) {
                String uri2 = uri.toString();
                Bundle a2 = p.a(uri2.substring(uri2.indexOf("#") + 1));
                if (a2 == null) {
                    SLog.w("openSDK_LOG.AuthActivity", "-->handleActionUri, bundle is null");
                    finish();
                    return;
                }
                String string = a2.getString("action");
                SLog.i("openSDK_LOG.AuthActivity", "-->handleActionUri, action: " + string);
                if (string == null) {
                    finish();
                    return;
                }
                if (!string.equals("shareToQQ") && !string.equals("shareToQzone") && !string.equals("sendToMyComputer") && !string.equals("shareToTroopBar")) {
                    if (string.equals("addToQQFavorites")) {
                        Intent intent2 = getIntent();
                        intent2.putExtras(a2);
                        intent2.putExtra(Constants.KEY_ACTION, "action_share");
                        IUiListener listnerWithAction = UIListenerManager.getInstance().getListnerWithAction(string);
                        if (listnerWithAction != null) {
                            UIListenerManager.getInstance().handleDataToListener(intent2, listnerWithAction);
                        }
                        finish();
                        return;
                    }
                    if (string.equals(ACTION_SHARE_PRIZE)) {
                        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
                        try {
                            str = p.d(a2.getString("response")).getString("activityid");
                        } catch (Exception e) {
                            SLog.e("openSDK_LOG.AuthActivity", "sharePrize parseJson has exception.", e);
                        }
                        if (!TextUtils.isEmpty(str)) {
                            launchIntentForPackage.putExtra(ACTION_SHARE_PRIZE, true);
                            Bundle bundle = new Bundle();
                            bundle.putString("activityid", str);
                            launchIntentForPackage.putExtras(bundle);
                        }
                        startActivity(launchIntentForPackage);
                        finish();
                        return;
                    }
                    if (string.equals("sdkSetAvatar")) {
                        boolean booleanExtra = getIntent().getBooleanExtra(Constants.KEY_STAY, false);
                        Intent intent3 = new Intent(this, (Class<?>) AssistActivity.class);
                        intent3.putExtra(Constants.KEY_REQUEST_CODE, Constants.REQUEST_EDIT_AVATAR);
                        intent3.putExtra(Constants.KEY_STAY, booleanExtra);
                        intent3.putExtras(a2);
                        intent3.setFlags(603979776);
                        startActivity(intent3);
                        finish();
                        return;
                    }
                    if ("sdkSetDynamicAvatar".equals(string)) {
                        boolean booleanExtra2 = getIntent().getBooleanExtra(Constants.KEY_STAY, false);
                        Intent intent4 = new Intent(this, (Class<?>) AssistActivity.class);
                        intent4.putExtra(Constants.KEY_REQUEST_CODE, Constants.REQUEST_EDIT_DYNAMIC_AVATAR);
                        intent4.putExtra(Constants.KEY_STAY, booleanExtra2);
                        intent4.putExtras(a2);
                        intent4.setFlags(603979776);
                        startActivity(intent4);
                        finish();
                        return;
                    }
                    if (string.equals("sdkSetEmotion")) {
                        boolean booleanExtra3 = getIntent().getBooleanExtra(Constants.KEY_STAY, false);
                        Intent intent5 = new Intent(this, (Class<?>) AssistActivity.class);
                        intent5.putExtra(Constants.KEY_REQUEST_CODE, Constants.REQUEST_EDIT_EMOTION);
                        intent5.putExtra(Constants.KEY_STAY, booleanExtra3);
                        intent5.putExtras(a2);
                        intent5.setFlags(603979776);
                        startActivity(intent5);
                        finish();
                        return;
                    }
                    if (string.equals("bindGroup")) {
                        SLog.i("openSDK_LOG.AuthActivity", "-->handleActionUri--bind group callback.");
                        boolean booleanExtra4 = getIntent().getBooleanExtra(Constants.KEY_STAY, false);
                        Intent intent6 = new Intent(this, (Class<?>) AssistActivity.class);
                        intent6.putExtra(Constants.KEY_REQUEST_CODE, Constants.REQUEST_BIND_GROUP);
                        intent6.putExtra(Constants.KEY_STAY, booleanExtra4);
                        intent6.putExtras(a2);
                        intent6.setFlags(603979776);
                        startActivity(intent6);
                        finish();
                        return;
                    }
                    if (string.equals("joinGroup")) {
                        SLog.i("openSDK_LOG.AuthActivity", "-->handleActionUri--join group callback. ");
                        boolean booleanExtra5 = getIntent().getBooleanExtra(Constants.KEY_STAY, false);
                        Intent intent7 = new Intent(this, (Class<?>) AssistActivity.class);
                        intent7.putExtra(Constants.KEY_REQUEST_CODE, Constants.REQUEST_JOIN_GROUP);
                        intent7.putExtra(Constants.KEY_STAY, booleanExtra5);
                        intent7.putExtras(a2);
                        intent7.setFlags(603979776);
                        startActivity(intent7);
                        finish();
                        return;
                    }
                    if ("guildOpen".equals(string)) {
                        Intent intent8 = new Intent(this, (Class<?>) AssistActivity.class);
                        intent8.putExtras(a2);
                        intent8.putExtra(Constants.KEY_REQUEST_CODE, Constants.REQUEST_GUILD);
                        intent8.setFlags(603979776);
                        startActivity(intent8);
                        finish();
                        return;
                    }
                    a aVar = this.b.get(string);
                    SLog.v("openSDK_LOG.AuthActivity", "actionHandler: " + aVar);
                    if (aVar != null) {
                        aVar.handleAction(intent, a2);
                    }
                    finish();
                    return;
                }
                if (string.equals("shareToQzone") && n.a((Context) this, "com.tencent.mobileqq") != null && n.c(this, "5.2.0") < 0) {
                    int i = f10309a + 1;
                    f10309a = i;
                    if (i == 2) {
                        f10309a = 0;
                        finish();
                        return;
                    }
                }
                SLog.i("openSDK_LOG.AuthActivity", "-->handleActionUri, most share action, start assistactivity");
                Intent intent9 = new Intent(this, (Class<?>) AssistActivity.class);
                intent9.putExtras(a2);
                intent9.setFlags(603979776);
                startActivity(intent9);
                finish();
                return;
            }
        }
        SLog.w("openSDK_LOG.AuthActivity", "-->handleActionUri, uri invalid");
        finish();
    }
}
