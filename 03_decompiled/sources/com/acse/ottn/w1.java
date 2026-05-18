package com.acse.ottn;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import androidx.core.content.FileProvider;
import com.acse.ottn.model.PlunInstallModel;
import com.acse.ottn.util.HelpShopAppUtil;
import com.byazt.wmm.AdBaseConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class w1 {

    /* renamed from: a, reason: collision with root package name */
    public static w1 f2251a = null;
    public static String b = "InstallUtils";

    public static w1 a() {
        if (f2251a == null) {
            synchronized (w1.class) {
                try {
                    if (f2251a == null) {
                        f2251a = new w1();
                    }
                } finally {
                }
            }
        }
        return f2251a;
    }

    public final Object b() throws ObjectStreamException {
        return f2251a;
    }

    public void b(Activity activity) {
        try {
            InputStream open = activity.getResources().getAssets().open("detn.mp3");
            if (open == null) {
                return;
            }
            File absoluteFile = activity.getExternalFilesDir("apk").getAbsoluteFile();
            if (!absoluteFile.exists()) {
                absoluteFile.mkdir();
            }
            File file = new File(activity.getExternalFilesDir("apk").getAbsoluteFile().getPath() + "/text.apk");
            file.createNewFile();
            a(open, file);
            a(file, activity);
        } catch (IOException e) {
            StringBuilder sb = new StringBuilder();
            sb.append("e = ");
            sb.append(e.getMessage());
            e.printStackTrace();
        }
    }

    public final void a(InputStream inputStream, File file) {
        FileOutputStream fileOutputStream;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                fileOutputStream = null;
            }
            try {
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, read);
                        }
                    }
                    fileOutputStream.flush();
                    fileOutputStream.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            try {
                inputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            throw th2;
        }
    }

    public boolean a(Activity activity) {
        InputStream inputStream;
        try {
            inputStream = activity.getResources().getAssets().open("detn.mp3");
        } catch (IOException e) {
            e.printStackTrace();
            inputStream = null;
        }
        return inputStream != null;
    }

    @RequiresApi(api = 17)
    public void a(File file, Activity activity) {
        if (file.exists()) {
            Intent intent = new Intent("android.intent.action.INSTALL_PACKAGE");
            try {
                intent.addCategory("android.intent.category.DEFAULT");
                intent.addFlags(1);
                intent.addFlags(2);
                intent.setDataAndType(FileProvider.getUriForFile(activity, activity.getPackageName() + ".provider", file), AdBaseConstants.MIME_APK);
                if (activity.getPackageManager().queryIntentActivities(intent, 0).size() > 0) {
                    activity.startActivityForResult(intent, 10010);
                }
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder();
                sb.append("e=");
                sb.append(e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public PlunInstallModel a(String str) {
        PlunInstallModel plunInstallModel = new PlunInstallModel();
        try {
        } catch (Exception e) {
            plunInstallModel.setVersion("0");
            StringBuilder sb = new StringBuilder();
            sb.append("e=");
            sb.append(e.getMessage());
            e.printStackTrace();
        }
        if (HelpShopAppUtil.getContext() == null) {
            return plunInstallModel;
        }
        PackageManager packageManager = HelpShopAppUtil.getContext().getPackageManager();
        PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
        if (!TextUtils.isEmpty(packageManager.getApplicationLabel(packageInfo.applicationInfo).toString())) {
            plunInstallModel.setVersion(packageInfo.versionCode + "");
        }
        return plunInstallModel;
    }

    public PlunInstallModel a(Context context) {
        PlunInstallModel plunInstallModel = new PlunInstallModel();
        if (context == null) {
            return plunInstallModel;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            if (!TextUtils.isEmpty(packageManager.getApplicationLabel(packageInfo.applicationInfo).toString())) {
                plunInstallModel.setVersion(packageInfo.versionCode + "");
            }
        } catch (Exception e) {
            plunInstallModel.setVersion("0");
            StringBuilder sb = new StringBuilder();
            sb.append("e=");
            sb.append(e.getMessage());
            e.printStackTrace();
        }
        return plunInstallModel;
    }
}
