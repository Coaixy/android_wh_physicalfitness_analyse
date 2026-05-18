package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import android.util.Log;
import com.bun.miitmdid.core.InfoCode;
import com.bun.miitmdid.core.MdidSdkHelper;
import com.bun.miitmdid.interfaces.IIdentifierListener;
import com.bun.miitmdid.interfaces.IdSupplier;
import com.bun.miitmdid.pojo.IdSupplierImpl;
import com.zjwh.android_wh_physicalfitness.manager.ObsClient;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002J6\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0004H\u0002J\u0012\u0010\u0015\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/OAidHelper;", "Lcom/bun/miitmdid/interfaces/IIdentifierListener;", "()V", "customDeviceId", "", "hasDownloaded", "", "getCertInfo", "appCertPem", "getDeviceIds", "", "cxt", "Landroid/content/Context;", "isGetOAID", "isGetVAID", "isGetAAID", "file", "init", "loadPemFromAssetFile", "context", "assetFileName", "onSupport", "supplier", "Lcom/bun/miitmdid/interfaces/IdSupplier;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOAidHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OAidHelper.kt\ncom/zjwh/android_wh_physicalfitness/utils/OAidHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,245:1\n1#2:246\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class OAidHelper implements IIdentifierListener {

    @NotNull
    public static final String ASSET_FILE_NAME_CERT = "com.zjwh.android_wh_physicalfitness.cert.pem";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String DEVICE_KEY_DEVICE_ID = "deviceOAID";
    public static final int HELPER_VERSION_CODE = 20230202;

    @NotNull
    private static final String TAG = "OAidHelper";
    private static boolean isCertInit;
    private static boolean isSDKLogOn;
    private static boolean isUpdate;

    @NotNull
    private String customDeviceId = "";
    private boolean hasDownloaded;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/OAidHelper$Companion;", "", "()V", "ASSET_FILE_NAME_CERT", "", "DEVICE_KEY_DEVICE_ID", "HELPER_VERSION_CODE", "", "TAG", "isCertInit", "", "isSDKLogOn", "()Z", "setSDKLogOn", "(Z)V", "isUpdate", "setUpdate", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isSDKLogOn() {
            return OAidHelper.isSDKLogOn;
        }

        public final boolean isUpdate() {
            return OAidHelper.isUpdate;
        }

        public final void setSDKLogOn(boolean z) {
            OAidHelper.isSDKLogOn = z;
        }

        public final void setUpdate(boolean z) {
            OAidHelper.isUpdate = z;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getCertInfo(String appCertPem) {
        byte[] bytes = appCertPem.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            Intrinsics.checkNotNullExpressionValue(certificateFactory, "getInstance(...)");
            Certificate generateCertificate = certificateFactory.generateCertificate(byteArrayInputStream);
            Intrinsics.checkNotNull(generateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) generateCertificate;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String trimIndent = StringsKt.trimIndent("\n                 Cert: \n                 SubjectName: " + x509Certificate.getSubjectX500Principal().getName() + "\n                 Not Before: " + simpleDateFormat.format(x509Certificate.getNotBefore()) + "\n                 Not After: " + simpleDateFormat.format(x509Certificate.getNotAfter()) + "\n                 ");
            try {
                x509Certificate.checkValidity();
                String format = simpleDateFormat.format(x509Certificate.getNotAfter());
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                return format;
            } catch (CertificateExpiredException unused) {
                return trimIndent + "\n[Expired]";
            } catch (CertificateNotYetValidException unused2) {
                return trimIndent + "\n[NotYetValid]";
            }
        } catch (CertificateException unused3) {
            return "[Cert Format Error]";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getDeviceIds(Context cxt, boolean isGetOAID, boolean isGetVAID, boolean isGetAAID, String file) {
        int i;
        if (!isCertInit) {
            try {
                isCertInit = MdidSdkHelper.InitCert(cxt, file);
            } catch (Error e) {
                e.printStackTrace();
            }
        }
        try {
            MdidSdkHelper.setGlobalTimeout(5000L);
        } catch (Error e2) {
            e2.printStackTrace();
        }
        try {
            i = MdidSdkHelper.InitSdk(cxt, isSDKLogOn, isGetOAID, isGetVAID, isGetAAID, this);
        } catch (Error e3) {
            e3.printStackTrace();
            i = 0;
        }
        IdSupplierImpl idSupplierImpl = new IdSupplierImpl();
        switch (i) {
            case 1008610:
            case 1008614:
                break;
            case 1008611:
                onSupport(idSupplierImpl);
                break;
            case 1008612:
                onSupport(idSupplierImpl);
                break;
            case 1008613:
                onSupport(idSupplierImpl);
                break;
            case 1008615:
                onSupport(idSupplierImpl);
                break;
            case InfoCode.INIT_ERROR_CERT_ERROR /* 1008616 */:
                onSupport(idSupplierImpl);
                break;
            default:
                StringBuilder sb = new StringBuilder();
                sb.append("getDeviceIds: unknown code: ");
                sb.append(i);
                break;
        }
    }

    private final String loadPemFromAssetFile(Context context, String assetFileName) {
        try {
            InputStream open = context.getAssets().open(assetFileName);
            Intrinsics.checkNotNullExpressionValue(open, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    return sb.toString();
                }
                sb.append(readLine);
                sb.append('\n');
            }
        } catch (IOException unused) {
            Log.e(TAG, "loadPemFromAssetFile failed");
            return "";
        }
    }

    public final void init(@NotNull final Context cxt) {
        Intrinsics.checkNotNullParameter(cxt, "cxt");
        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
        String str = (String) dataStoreUtils.getSyncData(DEVICE_KEY_DEVICE_ID, "");
        this.customDeviceId = str;
        if (!this.hasDownloaded && str.length() == 0) {
            ObsClient.INSTANCE.downloadOAid(new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.utils.OAidHelper$init$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                    invoke2(str2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String it) {
                    String certInfo;
                    Intrinsics.checkNotNullParameter(it, "it");
                    DateUtil dateUtil = DateUtil.INSTANCE;
                    certInfo = OAidHelper.this.getCertInfo(it);
                    OAidHelper.INSTANCE.setUpdate(ServerDate.INSTANCE.getServerDate() > dateUtil.dateTimeToTimeStamp(certInfo));
                    OAidHelper.this.getDeviceIds(cxt, true, true, true, it);
                }
            });
            long currentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = new StringBuilder();
            sb.append(currentTimeMillis);
            String sb2 = sb.toString();
            CharSequence charSequence = (CharSequence) dataStoreUtils.getSyncData(DEVICE_KEY_DEVICE_ID, "");
            if (charSequence.length() == 0) {
                charSequence = Utils.md5Old(cxt, sb2);
                Intrinsics.checkNotNullExpressionValue(charSequence, "md5Old(...)");
            }
            this.customDeviceId = (String) charSequence;
            this.hasDownloaded = true;
        }
        DeviceInfo.init(cxt);
    }

    @Override // com.bun.miitmdid.interfaces.IIdentifierListener
    public void onSupport(@Nullable IdSupplier supplier) {
        if (supplier == null) {
            DataStoreUtils.INSTANCE.putSyncData(DEVICE_KEY_DEVICE_ID, this.customDeviceId);
            return;
        }
        boolean isSupported = supplier.isSupported();
        boolean isLimited = supplier.isLimited();
        String oaid = supplier.getOAID();
        Intrinsics.checkNotNullExpressionValue(oaid, "getOAID(...)");
        String vaid = supplier.getVAID();
        Intrinsics.checkNotNullExpressionValue(vaid, "getVAID(...)");
        String aaid = supplier.getAAID();
        Intrinsics.checkNotNullExpressionValue(aaid, "getAAID(...)");
        String trimIndent = StringsKt.trimIndent("\n            support: " + (isSupported ? "true" : "false") + "\n            limit: " + (isLimited ? "true" : "false") + "\n            OAID: " + oaid + "\n            VAID: " + vaid + "\n            AAID: " + aaid + "\n            ");
        StringBuilder sb = new StringBuilder();
        sb.append("onSupport: ids: \n");
        sb.append(trimIndent);
        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
        if (((String) dataStoreUtils.getSyncData(DEVICE_KEY_DEVICE_ID, "")).length() == 0) {
            if (oaid.length() == 0) {
                dataStoreUtils.putSyncData(DEVICE_KEY_DEVICE_ID, this.customDeviceId);
                return;
            } else {
                dataStoreUtils.putSyncData(DEVICE_KEY_DEVICE_ID, oaid);
                return;
            }
        }
        if (isUpdate) {
            if (oaid.length() == 0) {
                dataStoreUtils.putSyncData(DEVICE_KEY_DEVICE_ID, this.customDeviceId);
            } else {
                dataStoreUtils.putSyncData(DEVICE_KEY_DEVICE_ID, oaid);
            }
        }
    }
}
