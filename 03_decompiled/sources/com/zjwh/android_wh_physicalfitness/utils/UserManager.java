package com.zjwh.android_wh_physicalfitness.utils;

import androidx.collection.ArrayMap;
import com.huawei.hms.push.AttributionReporter;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
import org.xutils.ex.DbException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class UserManager {
    private static final String SP_KEY_USER = "sp_key_user";
    private static UserManager userManager;
    private UserInfo mUserInfo;

    public static UserManager getInstance() {
        synchronized (UserManager.class) {
            try {
                if (userManager == null) {
                    userManager = new UserManager();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return userManager;
    }

    private ArrayMap<String, Comparable> getLocalData() {
        UserInfo userInfo = getUserInfo();
        int intValue = ((Integer) SPUtils.getParam(MyKey.HTTP_UID, -1)).intValue();
        if (userInfo != null) {
            if (intValue == -1) {
                intValue = userInfo.getUid();
            }
            SPUtils.setParam(MyKey.HTTP_UID, Integer.valueOf(intValue));
        }
        ArrayMap<String, Comparable> arrayMap = new ArrayMap<>();
        arrayMap.put("uid", Integer.valueOf(intValue));
        String str = "未设置昵称";
        if (userInfo != null && userInfo.getNickname() != null && !userInfo.getNickname().isEmpty()) {
            str = userInfo.getNickname();
        }
        arrayMap.put("name", str);
        arrayMap.put(AttributionReporter.APP_VERSION, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_VERSION_NAME));
        return arrayMap;
    }

    public int getUId() {
        UserInfo userInfo = getUserInfo();
        if (userInfo != null) {
            return userInfo.getUid();
        }
        return -1;
    }

    public int getUnId() {
        UserInfo userInfo = getUserInfo();
        if (userInfo != null) {
            return userInfo.getUnid();
        }
        return -1;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0037 -> B:8:0x0078). Please report as a decompilation issue!!! */
    public UserInfo getUserInfo() {
        if (this.mUserInfo == null) {
            try {
                try {
                    try {
                        UserInfo userInfo = (UserInfo) GsonUtil.getInstance().fromJson((String) SPUtils.getParam(SP_KEY_USER, ""), UserInfo.class);
                        this.mUserInfo = userInfo;
                        if (userInfo == null) {
                            this.mUserInfo = (UserInfo) Utils.getDb().selector(UserInfo.class).orderBy("timestamp", true).findFirst();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (this.mUserInfo == null) {
                            this.mUserInfo = (UserInfo) Utils.getDb().selector(UserInfo.class).orderBy("timestamp", true).findFirst();
                        }
                    }
                } catch (DbException e2) {
                    e2.printStackTrace();
                }
            } catch (Throwable th) {
                if (this.mUserInfo == null) {
                    try {
                        this.mUserInfo = (UserInfo) Utils.getDb().selector(UserInfo.class).orderBy("timestamp", true).findFirst();
                    } catch (DbException e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        }
        return this.mUserInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.collection.ArrayMap<java.lang.String, java.lang.Object> getWebLocalData() {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.UserManager.getWebLocalData():androidx.collection.ArrayMap");
    }

    public boolean isDialogShow() {
        return getUserInfo().isDialogShowEnable();
    }

    public boolean isSpecialSchool() {
        int unId = getUnId();
        return (unId >= 9400 && unId <= 9499) || (unId >= 8000 && unId <= 8099);
    }

    public boolean isTourist() {
        int unId = getUnId();
        return unId >= 123400 && unId <= 123499;
    }

    public void logoutUser() {
        try {
            UserInfo userInfo = getUserInfo();
            if (userInfo != null) {
                userInfo.setLogout(true);
                setUserInfo(userInfo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeUserById(int uid) {
        try {
            Utils.getDb().deleteById(UserInfo.class, Integer.valueOf(uid));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setUserInfo(UserInfo user) {
        if (user == null) {
            return;
        }
        try {
            user.setTimestamp(System.currentTimeMillis());
            this.mUserInfo = (UserInfo) new WeakReference(user).get();
            SPUtils.setParam(SP_KEY_USER, GsonUtil.getInstance().toJson(user));
            Utils.getDb().saveOrUpdate(user);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String shoppingUserInfo(String[] keys) {
        ArrayMap<String, Comparable> localData = getLocalData();
        ArrayMap arrayMap = new ArrayMap();
        if (keys != null) {
            for (String str : keys) {
                arrayMap.put(str, localData.get(str));
            }
        }
        return new JSONObject(arrayMap).toString();
    }
}
