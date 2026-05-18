package com.hihonor.adsdk.base.dp.b;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.cdo.oaps.ad.OapsKey;
import com.hihonor.adsdk.base.bean.BaseAdInfo;
import com.hihonor.updater.installsdk.api.TraceUrlData;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.openalliance.ad.constant.bf;
import com.opos.mobad.activity.VideoActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class d implements c {
    private final RoomDatabase hnadsa;
    private final EntityInsertionAdapter<BaseAdInfo> hnadsb;
    private final SharedSQLiteStatement hnadsc;

    public class a extends EntityInsertionAdapter<BaseAdInfo> {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "INSERT OR ABORT INTO `BaseAdInfo` (`id`,`adRequestId`,`adUnitId`,`adId`,`appPackage`,`dpPackageName`,`appVersion`,`permissionsUrl`,`privacyAgreementUrl`,`developerName`,`interactType`,`adType`,`trackUrl`,`landingPageUrl`,`packageUrl`,`logo`,`sequence`,`storeChannel`,`imgWidth`,`imgHeight`,`imgUrls`,`videoUrl`,`title`,`subTitle`,`brand`,`appName`,`homePage`,`appIntro`,`introUrl`,`appIconUrl`,`pkgSizeBytes`,`installPkgType`,`subType`,`promotionPurpose`,`adFlag`,`closeFlag`,`deeplinkUrl`,`style`,`miniProgramType`,`miniProgramId`,`miniProgramPath`,`pkgSign`,`adSpecTemplateType`,`expirationTime`,`responseTimeMillis`,`actionType`,`actionTips`,`targetTips`,`impDuration`,`brandFontSize`,`adFlagFontSize`,`skipFontSize`,`shakeAngle`,`shakeAcc`,`shakeDuration`,`video`,`pkgType`,`landingPageType`,`newLandingPageType`,`price`,`forwardInterval`,`orientation`,`creativeTemplateId`,`incentiveFlag`,`incentivePoints`,`isCarousel`,`detailPageOpenMode`,`channelInfo`,`extraJson`,`subChannel`,`detailType`,`downloadType`,`partner`,`ts`,`sifSign`,`adPositionSets`,`dataType`,`buttonText`,`uninstalleFilter`,`detailPageCtrl`,`wechatExtInfo`,`templateId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: hnadsa, reason: merged with bridge method [inline-methods] */
        public void bind(SupportSQLiteStatement supportSQLiteStatement, BaseAdInfo baseAdInfo) {
            supportSQLiteStatement.bindLong(1, baseAdInfo.getId());
            if (baseAdInfo.getAdRequestId() == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, baseAdInfo.getAdRequestId());
            }
            if (baseAdInfo.getAdUnitId() == null) {
                supportSQLiteStatement.bindNull(3);
            } else {
                supportSQLiteStatement.bindString(3, baseAdInfo.getAdUnitId());
            }
            if (baseAdInfo.getAdId() == null) {
                supportSQLiteStatement.bindNull(4);
            } else {
                supportSQLiteStatement.bindString(4, baseAdInfo.getAdId());
            }
            if (baseAdInfo.getAppPackage() == null) {
                supportSQLiteStatement.bindNull(5);
            } else {
                supportSQLiteStatement.bindString(5, baseAdInfo.getAppPackage());
            }
            if (baseAdInfo.getDpPackageName() == null) {
                supportSQLiteStatement.bindNull(6);
            } else {
                supportSQLiteStatement.bindString(6, baseAdInfo.getDpPackageName());
            }
            if (baseAdInfo.getAppVersion() == null) {
                supportSQLiteStatement.bindNull(7);
            } else {
                supportSQLiteStatement.bindString(7, baseAdInfo.getAppVersion());
            }
            if (baseAdInfo.getPermissionsUrl() == null) {
                supportSQLiteStatement.bindNull(8);
            } else {
                supportSQLiteStatement.bindString(8, baseAdInfo.getPermissionsUrl());
            }
            if (baseAdInfo.getPrivacyAgreementUrl() == null) {
                supportSQLiteStatement.bindNull(9);
            } else {
                supportSQLiteStatement.bindString(9, baseAdInfo.getPrivacyAgreementUrl());
            }
            if (baseAdInfo.getDeveloperName() == null) {
                supportSQLiteStatement.bindNull(10);
            } else {
                supportSQLiteStatement.bindString(10, baseAdInfo.getDeveloperName());
            }
            supportSQLiteStatement.bindLong(11, baseAdInfo.getInteractType());
            supportSQLiteStatement.bindLong(12, baseAdInfo.getAdType());
            String hnadsa = com.hihonor.adsdk.base.dp.a.hnadsa(baseAdInfo.getTrackUrl());
            if (hnadsa == null) {
                supportSQLiteStatement.bindNull(13);
            } else {
                supportSQLiteStatement.bindString(13, hnadsa);
            }
            if (baseAdInfo.getLandingPageUrl() == null) {
                supportSQLiteStatement.bindNull(14);
            } else {
                supportSQLiteStatement.bindString(14, baseAdInfo.getLandingPageUrl());
            }
            if (baseAdInfo.getPackageUrl() == null) {
                supportSQLiteStatement.bindNull(15);
            } else {
                supportSQLiteStatement.bindString(15, baseAdInfo.getPackageUrl());
            }
            if (baseAdInfo.getLogo() == null) {
                supportSQLiteStatement.bindNull(16);
            } else {
                supportSQLiteStatement.bindString(16, baseAdInfo.getLogo());
            }
            supportSQLiteStatement.bindLong(17, baseAdInfo.getSequence());
            if (baseAdInfo.getStoreChannel() == null) {
                supportSQLiteStatement.bindNull(18);
            } else {
                supportSQLiteStatement.bindString(18, baseAdInfo.getStoreChannel());
            }
            supportSQLiteStatement.bindLong(19, baseAdInfo.getImgWidth());
            supportSQLiteStatement.bindLong(20, baseAdInfo.getImgHeight());
            String hnadsb = com.hihonor.adsdk.base.dp.a.hnadsb(baseAdInfo.getImgUrls());
            if (hnadsb == null) {
                supportSQLiteStatement.bindNull(21);
            } else {
                supportSQLiteStatement.bindString(21, hnadsb);
            }
            if (baseAdInfo.getVideoUrl() == null) {
                supportSQLiteStatement.bindNull(22);
            } else {
                supportSQLiteStatement.bindString(22, baseAdInfo.getVideoUrl());
            }
            if (baseAdInfo.getTitle() == null) {
                supportSQLiteStatement.bindNull(23);
            } else {
                supportSQLiteStatement.bindString(23, baseAdInfo.getTitle());
            }
            if (baseAdInfo.getSubTitle() == null) {
                supportSQLiteStatement.bindNull(24);
            } else {
                supportSQLiteStatement.bindString(24, baseAdInfo.getSubTitle());
            }
            if (baseAdInfo.getBrand() == null) {
                supportSQLiteStatement.bindNull(25);
            } else {
                supportSQLiteStatement.bindString(25, baseAdInfo.getBrand());
            }
            if (baseAdInfo.getAppName() == null) {
                supportSQLiteStatement.bindNull(26);
            } else {
                supportSQLiteStatement.bindString(26, baseAdInfo.getAppName());
            }
            if (baseAdInfo.getHomePage() == null) {
                supportSQLiteStatement.bindNull(27);
            } else {
                supportSQLiteStatement.bindString(27, baseAdInfo.getHomePage());
            }
            if (baseAdInfo.getAppIntro() == null) {
                supportSQLiteStatement.bindNull(28);
            } else {
                supportSQLiteStatement.bindString(28, baseAdInfo.getAppIntro());
            }
            if (baseAdInfo.getIntroUrl() == null) {
                supportSQLiteStatement.bindNull(29);
            } else {
                supportSQLiteStatement.bindString(29, baseAdInfo.getIntroUrl());
            }
            if (baseAdInfo.getAppIconUrl() == null) {
                supportSQLiteStatement.bindNull(30);
            } else {
                supportSQLiteStatement.bindString(30, baseAdInfo.getAppIconUrl());
            }
            supportSQLiteStatement.bindLong(31, baseAdInfo.getPkgSizeBytes());
            supportSQLiteStatement.bindLong(32, baseAdInfo.getInstallPkgType());
            supportSQLiteStatement.bindLong(33, baseAdInfo.getSubType());
            supportSQLiteStatement.bindLong(34, baseAdInfo.getPromotionPurpose());
            supportSQLiteStatement.bindLong(35, baseAdInfo.getAdFlag());
            supportSQLiteStatement.bindLong(36, baseAdInfo.getCloseFlag());
            if (baseAdInfo.getDeeplinkUrl() == null) {
                supportSQLiteStatement.bindNull(37);
            } else {
                supportSQLiteStatement.bindString(37, baseAdInfo.getDeeplinkUrl());
            }
            String hnadsa2 = com.hihonor.adsdk.base.dp.a.hnadsa(baseAdInfo.getStyle());
            if (hnadsa2 == null) {
                supportSQLiteStatement.bindNull(38);
            } else {
                supportSQLiteStatement.bindString(38, hnadsa2);
            }
            supportSQLiteStatement.bindLong(39, baseAdInfo.getMiniProgramType());
            if (baseAdInfo.getMiniProgramId() == null) {
                supportSQLiteStatement.bindNull(40);
            } else {
                supportSQLiteStatement.bindString(40, baseAdInfo.getMiniProgramId());
            }
            if (baseAdInfo.getMiniProgramPath() == null) {
                supportSQLiteStatement.bindNull(41);
            } else {
                supportSQLiteStatement.bindString(41, baseAdInfo.getMiniProgramPath());
            }
            if (baseAdInfo.getPkgSign() == null) {
                supportSQLiteStatement.bindNull(42);
            } else {
                supportSQLiteStatement.bindString(42, baseAdInfo.getPkgSign());
            }
            supportSQLiteStatement.bindLong(43, baseAdInfo.getAdSpecTemplateType());
            supportSQLiteStatement.bindLong(44, baseAdInfo.getExpirationTime());
            supportSQLiteStatement.bindLong(45, baseAdInfo.getResponseTimeMillis());
            if (baseAdInfo.getActionType() == null) {
                supportSQLiteStatement.bindNull(46);
            } else {
                supportSQLiteStatement.bindString(46, baseAdInfo.getActionType());
            }
            if (baseAdInfo.getActionTips() == null) {
                supportSQLiteStatement.bindNull(47);
            } else {
                supportSQLiteStatement.bindString(47, baseAdInfo.getActionTips());
            }
            if (baseAdInfo.getTargetTips() == null) {
                supportSQLiteStatement.bindNull(48);
            } else {
                supportSQLiteStatement.bindString(48, baseAdInfo.getTargetTips());
            }
            supportSQLiteStatement.bindLong(49, baseAdInfo.getImpDuration());
            supportSQLiteStatement.bindLong(50, baseAdInfo.getBrandFontSize());
            supportSQLiteStatement.bindLong(51, baseAdInfo.getAdFlagFontSize());
            supportSQLiteStatement.bindLong(52, baseAdInfo.getSkipFontSize());
            supportSQLiteStatement.bindDouble(53, baseAdInfo.getShakeAngle());
            supportSQLiteStatement.bindDouble(54, baseAdInfo.getShakeAcc());
            supportSQLiteStatement.bindDouble(55, baseAdInfo.getShakeDuration());
            String hnadsa3 = com.hihonor.adsdk.base.dp.a.hnadsa(baseAdInfo.getVideo());
            if (hnadsa3 == null) {
                supportSQLiteStatement.bindNull(56);
            } else {
                supportSQLiteStatement.bindString(56, hnadsa3);
            }
            supportSQLiteStatement.bindLong(57, baseAdInfo.getPkgType());
            supportSQLiteStatement.bindLong(58, baseAdInfo.getLandingPageType());
            supportSQLiteStatement.bindLong(59, baseAdInfo.getNewLandingPageType());
            supportSQLiteStatement.bindLong(60, baseAdInfo.getPrice());
            supportSQLiteStatement.bindLong(61, baseAdInfo.getForwardInterval());
            supportSQLiteStatement.bindLong(62, baseAdInfo.getOrientation());
            supportSQLiteStatement.bindLong(63, baseAdInfo.getCreativeTemplateId());
            supportSQLiteStatement.bindLong(64, baseAdInfo.getIncentiveFlag());
            String hnadsa4 = com.hihonor.adsdk.base.dp.a.hnadsa(baseAdInfo.getIncentivePoints());
            if (hnadsa4 == null) {
                supportSQLiteStatement.bindNull(65);
            } else {
                supportSQLiteStatement.bindString(65, hnadsa4);
            }
            supportSQLiteStatement.bindLong(66, baseAdInfo.getIsCarousel());
            supportSQLiteStatement.bindLong(67, baseAdInfo.getDetailPageOpenMode());
            if (baseAdInfo.getChannelInfo() == null) {
                supportSQLiteStatement.bindNull(68);
            } else {
                supportSQLiteStatement.bindString(68, baseAdInfo.getChannelInfo());
            }
            if (baseAdInfo.getExtraJson() == null) {
                supportSQLiteStatement.bindNull(69);
            } else {
                supportSQLiteStatement.bindString(69, baseAdInfo.getExtraJson());
            }
            if (baseAdInfo.getSubChannel() == null) {
                supportSQLiteStatement.bindNull(70);
            } else {
                supportSQLiteStatement.bindString(70, baseAdInfo.getSubChannel());
            }
            supportSQLiteStatement.bindLong(71, baseAdInfo.getDetailType());
            supportSQLiteStatement.bindLong(72, baseAdInfo.getDownloadType());
            if (baseAdInfo.getPartner() == null) {
                supportSQLiteStatement.bindNull(73);
            } else {
                supportSQLiteStatement.bindString(73, baseAdInfo.getPartner());
            }
            supportSQLiteStatement.bindLong(74, baseAdInfo.getTs());
            if (baseAdInfo.getSifSign() == null) {
                supportSQLiteStatement.bindNull(75);
            } else {
                supportSQLiteStatement.bindString(75, baseAdInfo.getSifSign());
            }
            String hnadsa5 = com.hihonor.adsdk.base.dp.a.hnadsa(baseAdInfo.getAdPositionSets());
            if (hnadsa5 == null) {
                supportSQLiteStatement.bindNull(76);
            } else {
                supportSQLiteStatement.bindString(76, hnadsa5);
            }
            supportSQLiteStatement.bindLong(77, baseAdInfo.getDataType());
            if (baseAdInfo.getButtonText() == null) {
                supportSQLiteStatement.bindNull(78);
            } else {
                supportSQLiteStatement.bindString(78, baseAdInfo.getButtonText());
            }
            supportSQLiteStatement.bindLong(79, baseAdInfo.getUninstalleFilter());
            String hnadsa6 = com.hihonor.adsdk.base.dp.a.hnadsa(baseAdInfo.getDetailPageCtrl());
            if (hnadsa6 == null) {
                supportSQLiteStatement.bindNull(80);
            } else {
                supportSQLiteStatement.bindString(80, hnadsa6);
            }
            String str = baseAdInfo.wechatExtInfo;
            if (str == null) {
                supportSQLiteStatement.bindNull(81);
            } else {
                supportSQLiteStatement.bindString(81, str);
            }
            if (baseAdInfo.getTemplateId() == null) {
                supportSQLiteStatement.bindNull(82);
            } else {
                supportSQLiteStatement.bindString(82, baseAdInfo.getTemplateId());
            }
        }
    }

    public class b extends SharedSQLiteStatement {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "delete from BaseAdInfo where adUnitId = ? and adRequestId = ?";
        }
    }

    public d(RoomDatabase roomDatabase) {
        this.hnadsa = roomDatabase;
        this.hnadsb = new a(roomDatabase);
        this.hnadsc = new b(roomDatabase);
    }

    @Override // com.hihonor.adsdk.base.dp.b.c
    public List<Long> hnadsa(List<BaseAdInfo> list) {
        this.hnadsa.assertNotSuspendingTransaction();
        this.hnadsa.beginTransaction();
        try {
            List<Long> insertAndReturnIdsList = this.hnadsb.insertAndReturnIdsList(list);
            this.hnadsa.setTransactionSuccessful();
            return insertAndReturnIdsList;
        } finally {
            this.hnadsa.endTransaction();
        }
    }

    @Override // com.hihonor.adsdk.base.dp.b.c
    public int hnadsb(String str, String str2) {
        this.hnadsa.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.hnadsc.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        this.hnadsa.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            this.hnadsa.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            this.hnadsa.endTransaction();
            this.hnadsc.release(acquire);
        }
    }

    @Override // com.hihonor.adsdk.base.dp.b.c
    public int hnadsc(List<String> list) {
        this.hnadsa.assertNotSuspendingTransaction();
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("delete from BaseAdInfo where adRequestId IN (");
        StringUtil.appendPlaceholders(newStringBuilder, list.size());
        newStringBuilder.append(")");
        SupportSQLiteStatement compileStatement = this.hnadsa.compileStatement(newStringBuilder.toString());
        int i = 1;
        for (String str : list) {
            if (str == null) {
                compileStatement.bindNull(i);
            } else {
                compileStatement.bindString(i, str);
            }
            i++;
        }
        this.hnadsa.beginTransaction();
        try {
            int executeUpdateDelete = compileStatement.executeUpdateDelete();
            this.hnadsa.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            this.hnadsa.endTransaction();
        }
    }

    @Override // com.hihonor.adsdk.base.dp.b.c
    public int hnadsa(String str, long j) {
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select count(*) from BaseAdInfo where adUnitId = ? and expirationTime * 1000 >= ?", 2);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        acquire.bindLong(2, j);
        this.hnadsa.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.hnadsa, acquire, false, null);
        try {
            return query.moveToFirst() ? query.getInt(0) : 0;
        } finally {
            query.close();
            acquire.release();
        }
    }

    @Override // com.hihonor.adsdk.base.dp.b.c
    public List<BaseAdInfo> hnadsb(String str, long j) {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        int i;
        String string;
        String string2;
        String string3;
        int i2;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        int i3;
        String string15;
        String string16;
        int i4;
        String string17;
        String string18;
        String string19;
        int i5;
        String string20;
        String string21;
        String string22;
        String string23;
        String string24;
        String string25;
        String string26;
        String string27;
        int i6;
        int i7;
        String string28;
        String string29;
        int i8;
        int i9;
        int i10;
        String string30;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select * from BaseAdInfo where adUnitId = ? and adRequestId = (select BaseAdInfo.adRequestId from BaseAdInfo where adUnitId = ? and expirationTime * 1000 >= ? order by expirationTime asc limit 1)", 3);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str);
        }
        acquire.bindLong(3, j);
        this.hnadsa.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.hnadsa, acquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "adRequestId");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "adUnitId");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "adId");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, com.heytap.mcssdk.constant.b.e);
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "dpPackageName");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, AttributionReporter.APP_VERSION);
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "permissionsUrl");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "privacyAgreementUrl");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "developerName");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "interactType");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "adType");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, TraceUrlData.JsonKeyOld.KEY_TRACK_URL);
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "landingPageUrl");
            roomSQLiteQuery = acquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = acquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "packageUrl");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "logo");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "sequence");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "storeChannel");
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, "imgWidth");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, "imgHeight");
            int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(query, "imgUrls");
            int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(query, "videoUrl");
            int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(query, "title");
            int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(query, "subTitle");
            int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(query, "brand");
            int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(query, "appName");
            int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(query, "homePage");
            int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(query, "appIntro");
            int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(query, "introUrl");
            int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(query, "appIconUrl");
            int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(query, "pkgSizeBytes");
            int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(query, "installPkgType");
            int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(query, "subType");
            int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(query, "promotionPurpose");
            int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(query, "adFlag");
            int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(query, "closeFlag");
            int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(query, "deeplinkUrl");
            int columnIndexOrThrow38 = CursorUtil.getColumnIndexOrThrow(query, "style");
            int columnIndexOrThrow39 = CursorUtil.getColumnIndexOrThrow(query, "miniProgramType");
            int columnIndexOrThrow40 = CursorUtil.getColumnIndexOrThrow(query, "miniProgramId");
            int columnIndexOrThrow41 = CursorUtil.getColumnIndexOrThrow(query, "miniProgramPath");
            int columnIndexOrThrow42 = CursorUtil.getColumnIndexOrThrow(query, "pkgSign");
            int columnIndexOrThrow43 = CursorUtil.getColumnIndexOrThrow(query, "adSpecTemplateType");
            int columnIndexOrThrow44 = CursorUtil.getColumnIndexOrThrow(query, "expirationTime");
            int columnIndexOrThrow45 = CursorUtil.getColumnIndexOrThrow(query, "responseTimeMillis");
            int columnIndexOrThrow46 = CursorUtil.getColumnIndexOrThrow(query, VideoActivity.EXTRA_KEY_ACTION_TYPE);
            int columnIndexOrThrow47 = CursorUtil.getColumnIndexOrThrow(query, "actionTips");
            int columnIndexOrThrow48 = CursorUtil.getColumnIndexOrThrow(query, "targetTips");
            int columnIndexOrThrow49 = CursorUtil.getColumnIndexOrThrow(query, "impDuration");
            int columnIndexOrThrow50 = CursorUtil.getColumnIndexOrThrow(query, "brandFontSize");
            int columnIndexOrThrow51 = CursorUtil.getColumnIndexOrThrow(query, "adFlagFontSize");
            int columnIndexOrThrow52 = CursorUtil.getColumnIndexOrThrow(query, "skipFontSize");
            int columnIndexOrThrow53 = CursorUtil.getColumnIndexOrThrow(query, bf.aT);
            int columnIndexOrThrow54 = CursorUtil.getColumnIndexOrThrow(query, "shakeAcc");
            int columnIndexOrThrow55 = CursorUtil.getColumnIndexOrThrow(query, "shakeDuration");
            int columnIndexOrThrow56 = CursorUtil.getColumnIndexOrThrow(query, "video");
            int columnIndexOrThrow57 = CursorUtil.getColumnIndexOrThrow(query, "pkgType");
            int columnIndexOrThrow58 = CursorUtil.getColumnIndexOrThrow(query, "landingPageType");
            int columnIndexOrThrow59 = CursorUtil.getColumnIndexOrThrow(query, "newLandingPageType");
            int columnIndexOrThrow60 = CursorUtil.getColumnIndexOrThrow(query, OapsKey.KEY_PRICE);
            int columnIndexOrThrow61 = CursorUtil.getColumnIndexOrThrow(query, "forwardInterval");
            int columnIndexOrThrow62 = CursorUtil.getColumnIndexOrThrow(query, "orientation");
            int columnIndexOrThrow63 = CursorUtil.getColumnIndexOrThrow(query, "creativeTemplateId");
            int columnIndexOrThrow64 = CursorUtil.getColumnIndexOrThrow(query, "incentiveFlag");
            int columnIndexOrThrow65 = CursorUtil.getColumnIndexOrThrow(query, "incentivePoints");
            int columnIndexOrThrow66 = CursorUtil.getColumnIndexOrThrow(query, "isCarousel");
            int columnIndexOrThrow67 = CursorUtil.getColumnIndexOrThrow(query, "detailPageOpenMode");
            int columnIndexOrThrow68 = CursorUtil.getColumnIndexOrThrow(query, "channelInfo");
            int columnIndexOrThrow69 = CursorUtil.getColumnIndexOrThrow(query, "extraJson");
            int columnIndexOrThrow70 = CursorUtil.getColumnIndexOrThrow(query, "subChannel");
            int columnIndexOrThrow71 = CursorUtil.getColumnIndexOrThrow(query, "detailType");
            int columnIndexOrThrow72 = CursorUtil.getColumnIndexOrThrow(query, "downloadType");
            int columnIndexOrThrow73 = CursorUtil.getColumnIndexOrThrow(query, com.alipay.sdk.app.statistic.b.ap);
            int columnIndexOrThrow74 = CursorUtil.getColumnIndexOrThrow(query, "ts");
            int columnIndexOrThrow75 = CursorUtil.getColumnIndexOrThrow(query, "sifSign");
            int columnIndexOrThrow76 = CursorUtil.getColumnIndexOrThrow(query, "adPositionSets");
            int columnIndexOrThrow77 = CursorUtil.getColumnIndexOrThrow(query, "dataType");
            int columnIndexOrThrow78 = CursorUtil.getColumnIndexOrThrow(query, "buttonText");
            int columnIndexOrThrow79 = CursorUtil.getColumnIndexOrThrow(query, "uninstalleFilter");
            int columnIndexOrThrow80 = CursorUtil.getColumnIndexOrThrow(query, "detailPageCtrl");
            int columnIndexOrThrow81 = CursorUtil.getColumnIndexOrThrow(query, "wechatExtInfo");
            int columnIndexOrThrow82 = CursorUtil.getColumnIndexOrThrow(query, "templateId");
            int i11 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                BaseAdInfo baseAdInfo = new BaseAdInfo();
                int i12 = columnIndexOrThrow11;
                int i13 = columnIndexOrThrow12;
                baseAdInfo.setId(query.getLong(columnIndexOrThrow));
                baseAdInfo.setAdRequestId(query.isNull(columnIndexOrThrow2) ? null : query.getString(columnIndexOrThrow2));
                baseAdInfo.setAdUnitId(query.isNull(columnIndexOrThrow3) ? null : query.getString(columnIndexOrThrow3));
                baseAdInfo.setAdId(query.isNull(columnIndexOrThrow4) ? null : query.getString(columnIndexOrThrow4));
                baseAdInfo.setAppPackage(query.isNull(columnIndexOrThrow5) ? null : query.getString(columnIndexOrThrow5));
                baseAdInfo.setDpPackageName(query.isNull(columnIndexOrThrow6) ? null : query.getString(columnIndexOrThrow6));
                baseAdInfo.setAppVersion(query.isNull(columnIndexOrThrow7) ? null : query.getString(columnIndexOrThrow7));
                baseAdInfo.setPermissionsUrl(query.isNull(columnIndexOrThrow8) ? null : query.getString(columnIndexOrThrow8));
                baseAdInfo.setPrivacyAgreementUrl(query.isNull(columnIndexOrThrow9) ? null : query.getString(columnIndexOrThrow9));
                baseAdInfo.setDeveloperName(query.isNull(columnIndexOrThrow10) ? null : query.getString(columnIndexOrThrow10));
                columnIndexOrThrow11 = i12;
                baseAdInfo.setInteractType(query.getInt(columnIndexOrThrow11));
                int i14 = columnIndexOrThrow;
                columnIndexOrThrow12 = i13;
                baseAdInfo.setAdType(query.getInt(columnIndexOrThrow12));
                baseAdInfo.setTrackUrl(com.hihonor.adsdk.base.dp.a.hnadse(query.isNull(columnIndexOrThrow13) ? null : query.getString(columnIndexOrThrow13)));
                int i15 = i11;
                if (query.isNull(i15)) {
                    i = i15;
                    string = null;
                } else {
                    i = i15;
                    string = query.getString(i15);
                }
                baseAdInfo.setLandingPageUrl(string);
                int i16 = columnIndexOrThrow15;
                if (query.isNull(i16)) {
                    columnIndexOrThrow15 = i16;
                    string2 = null;
                } else {
                    columnIndexOrThrow15 = i16;
                    string2 = query.getString(i16);
                }
                baseAdInfo.setPackageUrl(string2);
                int i17 = columnIndexOrThrow16;
                if (query.isNull(i17)) {
                    columnIndexOrThrow16 = i17;
                    string3 = null;
                } else {
                    columnIndexOrThrow16 = i17;
                    string3 = query.getString(i17);
                }
                baseAdInfo.setLogo(string3);
                int i18 = columnIndexOrThrow17;
                int i19 = columnIndexOrThrow13;
                baseAdInfo.setSequence(query.getInt(i18));
                int i20 = columnIndexOrThrow18;
                if (query.isNull(i20)) {
                    i2 = i18;
                    string4 = null;
                } else {
                    i2 = i18;
                    string4 = query.getString(i20);
                }
                baseAdInfo.setStoreChannel(string4);
                columnIndexOrThrow18 = i20;
                int i21 = columnIndexOrThrow19;
                baseAdInfo.setImgWidth(query.getInt(i21));
                columnIndexOrThrow19 = i21;
                int i22 = columnIndexOrThrow20;
                baseAdInfo.setImgHeight(query.getInt(i22));
                int i23 = columnIndexOrThrow21;
                if (query.isNull(i23)) {
                    columnIndexOrThrow21 = i23;
                    string5 = null;
                } else {
                    string5 = query.getString(i23);
                    columnIndexOrThrow21 = i23;
                }
                baseAdInfo.setImgUrls(com.hihonor.adsdk.base.dp.a.hnadsc(string5));
                int i24 = columnIndexOrThrow22;
                if (query.isNull(i24)) {
                    columnIndexOrThrow22 = i24;
                    string6 = null;
                } else {
                    columnIndexOrThrow22 = i24;
                    string6 = query.getString(i24);
                }
                baseAdInfo.setVideoUrl(string6);
                int i25 = columnIndexOrThrow23;
                if (query.isNull(i25)) {
                    columnIndexOrThrow23 = i25;
                    string7 = null;
                } else {
                    columnIndexOrThrow23 = i25;
                    string7 = query.getString(i25);
                }
                baseAdInfo.setTitle(string7);
                int i26 = columnIndexOrThrow24;
                if (query.isNull(i26)) {
                    columnIndexOrThrow24 = i26;
                    string8 = null;
                } else {
                    columnIndexOrThrow24 = i26;
                    string8 = query.getString(i26);
                }
                baseAdInfo.setSubTitle(string8);
                int i27 = columnIndexOrThrow25;
                if (query.isNull(i27)) {
                    columnIndexOrThrow25 = i27;
                    string9 = null;
                } else {
                    columnIndexOrThrow25 = i27;
                    string9 = query.getString(i27);
                }
                baseAdInfo.setBrand(string9);
                int i28 = columnIndexOrThrow26;
                if (query.isNull(i28)) {
                    columnIndexOrThrow26 = i28;
                    string10 = null;
                } else {
                    columnIndexOrThrow26 = i28;
                    string10 = query.getString(i28);
                }
                baseAdInfo.setAppName(string10);
                int i29 = columnIndexOrThrow27;
                if (query.isNull(i29)) {
                    columnIndexOrThrow27 = i29;
                    string11 = null;
                } else {
                    columnIndexOrThrow27 = i29;
                    string11 = query.getString(i29);
                }
                baseAdInfo.setHomePage(string11);
                int i30 = columnIndexOrThrow28;
                if (query.isNull(i30)) {
                    columnIndexOrThrow28 = i30;
                    string12 = null;
                } else {
                    columnIndexOrThrow28 = i30;
                    string12 = query.getString(i30);
                }
                baseAdInfo.setAppIntro(string12);
                int i31 = columnIndexOrThrow29;
                if (query.isNull(i31)) {
                    columnIndexOrThrow29 = i31;
                    string13 = null;
                } else {
                    columnIndexOrThrow29 = i31;
                    string13 = query.getString(i31);
                }
                baseAdInfo.setIntroUrl(string13);
                int i32 = columnIndexOrThrow30;
                if (query.isNull(i32)) {
                    columnIndexOrThrow30 = i32;
                    string14 = null;
                } else {
                    columnIndexOrThrow30 = i32;
                    string14 = query.getString(i32);
                }
                baseAdInfo.setAppIconUrl(string14);
                int i33 = columnIndexOrThrow2;
                int i34 = columnIndexOrThrow31;
                baseAdInfo.setPkgSizeBytes(query.getLong(i34));
                int i35 = columnIndexOrThrow32;
                baseAdInfo.setInstallPkgType(query.getInt(i35));
                int i36 = columnIndexOrThrow33;
                baseAdInfo.setSubType(query.getInt(i36));
                int i37 = columnIndexOrThrow34;
                baseAdInfo.setPromotionPurpose(query.getInt(i37));
                columnIndexOrThrow34 = i37;
                int i38 = columnIndexOrThrow35;
                baseAdInfo.setAdFlag(query.getInt(i38));
                columnIndexOrThrow35 = i38;
                int i39 = columnIndexOrThrow36;
                baseAdInfo.setCloseFlag(query.getInt(i39));
                int i40 = columnIndexOrThrow37;
                if (query.isNull(i40)) {
                    i3 = i39;
                    string15 = null;
                } else {
                    i3 = i39;
                    string15 = query.getString(i40);
                }
                baseAdInfo.setDeeplinkUrl(string15);
                int i41 = columnIndexOrThrow38;
                if (query.isNull(i41)) {
                    columnIndexOrThrow38 = i41;
                    string16 = null;
                } else {
                    string16 = query.getString(i41);
                    columnIndexOrThrow38 = i41;
                }
                baseAdInfo.setStyle(com.hihonor.adsdk.base.dp.a.hnadsd(string16));
                int i42 = columnIndexOrThrow39;
                baseAdInfo.setMiniProgramType(query.getInt(i42));
                int i43 = columnIndexOrThrow40;
                if (query.isNull(i43)) {
                    i4 = i42;
                    string17 = null;
                } else {
                    i4 = i42;
                    string17 = query.getString(i43);
                }
                baseAdInfo.setMiniProgramId(string17);
                int i44 = columnIndexOrThrow41;
                if (query.isNull(i44)) {
                    columnIndexOrThrow41 = i44;
                    string18 = null;
                } else {
                    columnIndexOrThrow41 = i44;
                    string18 = query.getString(i44);
                }
                baseAdInfo.setMiniProgramPath(string18);
                int i45 = columnIndexOrThrow42;
                if (query.isNull(i45)) {
                    columnIndexOrThrow42 = i45;
                    string19 = null;
                } else {
                    columnIndexOrThrow42 = i45;
                    string19 = query.getString(i45);
                }
                baseAdInfo.setPkgSign(string19);
                int i46 = columnIndexOrThrow43;
                baseAdInfo.setAdSpecTemplateType(query.getInt(i46));
                int i47 = columnIndexOrThrow3;
                int i48 = columnIndexOrThrow44;
                baseAdInfo.setExpirationTime(query.getLong(i48));
                int i49 = columnIndexOrThrow45;
                int i50 = columnIndexOrThrow4;
                baseAdInfo.setResponseTimeMillis(query.getLong(i49));
                int i51 = columnIndexOrThrow46;
                baseAdInfo.setActionType(query.isNull(i51) ? null : query.getString(i51));
                int i52 = columnIndexOrThrow47;
                if (query.isNull(i52)) {
                    i5 = i46;
                    string20 = null;
                } else {
                    i5 = i46;
                    string20 = query.getString(i52);
                }
                baseAdInfo.setActionTips(string20);
                int i53 = columnIndexOrThrow48;
                if (query.isNull(i53)) {
                    columnIndexOrThrow48 = i53;
                    string21 = null;
                } else {
                    columnIndexOrThrow48 = i53;
                    string21 = query.getString(i53);
                }
                baseAdInfo.setTargetTips(string21);
                int i54 = columnIndexOrThrow49;
                baseAdInfo.setImpDuration(query.getInt(i54));
                columnIndexOrThrow49 = i54;
                int i55 = columnIndexOrThrow50;
                baseAdInfo.setBrandFontSize(query.getInt(i55));
                columnIndexOrThrow50 = i55;
                int i56 = columnIndexOrThrow51;
                baseAdInfo.setAdFlagFontSize(query.getInt(i56));
                columnIndexOrThrow51 = i56;
                int i57 = columnIndexOrThrow52;
                baseAdInfo.setSkipFontSize(query.getInt(i57));
                int i58 = columnIndexOrThrow53;
                baseAdInfo.setShakeAngle(query.getDouble(i58));
                int i59 = columnIndexOrThrow54;
                baseAdInfo.setShakeAcc(query.getDouble(i59));
                int i60 = columnIndexOrThrow55;
                baseAdInfo.setShakeDuration(query.getDouble(i60));
                int i61 = columnIndexOrThrow56;
                baseAdInfo.setVideo(com.hihonor.adsdk.base.dp.a.hnadsf(query.isNull(i61) ? null : query.getString(i61)));
                int i62 = columnIndexOrThrow57;
                baseAdInfo.setPkgType(query.getInt(i62));
                int i63 = columnIndexOrThrow58;
                baseAdInfo.setLandingPageType(query.getInt(i63));
                columnIndexOrThrow58 = i63;
                int i64 = columnIndexOrThrow59;
                baseAdInfo.setNewLandingPageType(query.getInt(i64));
                int i65 = columnIndexOrThrow60;
                baseAdInfo.setPrice(query.getLong(i65));
                int i66 = columnIndexOrThrow61;
                baseAdInfo.setForwardInterval(query.getInt(i66));
                int i67 = columnIndexOrThrow62;
                baseAdInfo.setOrientation(query.getInt(i67));
                int i68 = columnIndexOrThrow63;
                baseAdInfo.setCreativeTemplateId(query.getInt(i68));
                columnIndexOrThrow63 = i68;
                int i69 = columnIndexOrThrow64;
                baseAdInfo.setIncentiveFlag(query.getInt(i69));
                int i70 = columnIndexOrThrow65;
                if (query.isNull(i70)) {
                    columnIndexOrThrow65 = i70;
                    string22 = null;
                } else {
                    string22 = query.getString(i70);
                    columnIndexOrThrow65 = i70;
                }
                baseAdInfo.setIncentivePoints(com.hihonor.adsdk.base.dp.a.hnadsa(string22));
                columnIndexOrThrow64 = i69;
                int i71 = columnIndexOrThrow66;
                baseAdInfo.setIsCarousel(query.getInt(i71));
                columnIndexOrThrow66 = i71;
                int i72 = columnIndexOrThrow67;
                baseAdInfo.setDetailPageOpenMode(query.getInt(i72));
                int i73 = columnIndexOrThrow68;
                if (query.isNull(i73)) {
                    columnIndexOrThrow68 = i73;
                    string23 = null;
                } else {
                    columnIndexOrThrow68 = i73;
                    string23 = query.getString(i73);
                }
                baseAdInfo.setChannelInfo(string23);
                int i74 = columnIndexOrThrow69;
                if (query.isNull(i74)) {
                    columnIndexOrThrow69 = i74;
                    string24 = null;
                } else {
                    columnIndexOrThrow69 = i74;
                    string24 = query.getString(i74);
                }
                baseAdInfo.setExtraJson(string24);
                int i75 = columnIndexOrThrow70;
                if (query.isNull(i75)) {
                    columnIndexOrThrow70 = i75;
                    string25 = null;
                } else {
                    columnIndexOrThrow70 = i75;
                    string25 = query.getString(i75);
                }
                baseAdInfo.setSubChannel(string25);
                columnIndexOrThrow67 = i72;
                int i76 = columnIndexOrThrow71;
                baseAdInfo.setDetailType(query.getInt(i76));
                columnIndexOrThrow71 = i76;
                int i77 = columnIndexOrThrow72;
                baseAdInfo.setDownloadType(query.getInt(i77));
                int i78 = columnIndexOrThrow73;
                if (query.isNull(i78)) {
                    columnIndexOrThrow73 = i78;
                    string26 = null;
                } else {
                    columnIndexOrThrow73 = i78;
                    string26 = query.getString(i78);
                }
                baseAdInfo.setPartner(string26);
                int i79 = columnIndexOrThrow74;
                baseAdInfo.setTs(query.getLong(i79));
                int i80 = columnIndexOrThrow75;
                baseAdInfo.setSifSign(query.isNull(i80) ? null : query.getString(i80));
                int i81 = columnIndexOrThrow76;
                if (query.isNull(i81)) {
                    i6 = i79;
                    string27 = null;
                } else {
                    string27 = query.getString(i81);
                    i6 = i79;
                }
                baseAdInfo.setAdPositionSets(com.hihonor.adsdk.base.dp.a.hnadsa(string27));
                columnIndexOrThrow75 = i80;
                int i82 = columnIndexOrThrow77;
                baseAdInfo.setDataType(query.getInt(i82));
                int i83 = columnIndexOrThrow78;
                if (query.isNull(i83)) {
                    i7 = i82;
                    string28 = null;
                } else {
                    i7 = i82;
                    string28 = query.getString(i83);
                }
                baseAdInfo.setButtonText(string28);
                int i84 = columnIndexOrThrow79;
                baseAdInfo.setUninstalleFilter(query.getInt(i84));
                int i85 = columnIndexOrThrow80;
                if (query.isNull(i85)) {
                    i8 = i84;
                    string29 = null;
                } else {
                    string29 = query.getString(i85);
                    i8 = i84;
                }
                baseAdInfo.setDetailPageCtrl(com.hihonor.adsdk.base.dp.a.hnadsb(string29));
                int i86 = columnIndexOrThrow81;
                if (query.isNull(i86)) {
                    i9 = i85;
                    baseAdInfo.wechatExtInfo = null;
                } else {
                    i9 = i85;
                    baseAdInfo.wechatExtInfo = query.getString(i86);
                }
                int i87 = columnIndexOrThrow82;
                if (query.isNull(i87)) {
                    i10 = i86;
                    string30 = null;
                } else {
                    i10 = i86;
                    string30 = query.getString(i87);
                }
                baseAdInfo.setTemplateId(string30);
                arrayList.add(baseAdInfo);
                columnIndexOrThrow81 = i10;
                columnIndexOrThrow = i14;
                columnIndexOrThrow82 = i87;
                columnIndexOrThrow13 = i19;
                columnIndexOrThrow17 = i2;
                i11 = i;
                int i88 = i6;
                columnIndexOrThrow76 = i81;
                columnIndexOrThrow2 = i33;
                columnIndexOrThrow20 = i22;
                columnIndexOrThrow31 = i34;
                columnIndexOrThrow32 = i35;
                columnIndexOrThrow33 = i36;
                columnIndexOrThrow44 = i48;
                columnIndexOrThrow46 = i51;
                columnIndexOrThrow54 = i59;
                columnIndexOrThrow57 = i62;
                columnIndexOrThrow4 = i50;
                columnIndexOrThrow45 = i49;
                columnIndexOrThrow52 = i57;
                columnIndexOrThrow53 = i58;
                columnIndexOrThrow56 = i61;
                columnIndexOrThrow3 = i47;
                columnIndexOrThrow43 = i5;
                columnIndexOrThrow47 = i52;
                columnIndexOrThrow55 = i60;
                columnIndexOrThrow59 = i64;
                columnIndexOrThrow60 = i65;
                columnIndexOrThrow61 = i66;
                columnIndexOrThrow62 = i67;
                columnIndexOrThrow72 = i77;
                columnIndexOrThrow74 = i88;
                int i89 = i3;
                columnIndexOrThrow37 = i40;
                columnIndexOrThrow36 = i89;
                int i90 = i4;
                columnIndexOrThrow40 = i43;
                columnIndexOrThrow39 = i90;
                int i91 = i7;
                columnIndexOrThrow78 = i83;
                columnIndexOrThrow77 = i91;
                int i92 = i8;
                columnIndexOrThrow80 = i9;
                columnIndexOrThrow79 = i92;
            }
            query.close();
            roomSQLiteQuery.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            query.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // com.hihonor.adsdk.base.dp.b.c
    public List<BaseAdInfo> hnadsa(String str, String str2) {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        int i;
        String string;
        String string2;
        int i2;
        String string3;
        int i3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        int i4;
        String string15;
        String string16;
        int i5;
        String string17;
        String string18;
        String string19;
        int i6;
        String string20;
        String string21;
        String string22;
        String string23;
        String string24;
        String string25;
        String string26;
        String string27;
        int i7;
        int i8;
        String string28;
        String string29;
        int i9;
        int i10;
        int i11;
        String string30;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select * from BaseAdInfo where adUnitId = ? and adRequestId = ?", 2);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        this.hnadsa.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.hnadsa, acquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "adRequestId");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "adUnitId");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "adId");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, com.heytap.mcssdk.constant.b.e);
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "dpPackageName");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, AttributionReporter.APP_VERSION);
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "permissionsUrl");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "privacyAgreementUrl");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "developerName");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "interactType");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "adType");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, TraceUrlData.JsonKeyOld.KEY_TRACK_URL);
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "landingPageUrl");
            roomSQLiteQuery = acquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = acquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "packageUrl");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "logo");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "sequence");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "storeChannel");
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, "imgWidth");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, "imgHeight");
            int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(query, "imgUrls");
            int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(query, "videoUrl");
            int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(query, "title");
            int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(query, "subTitle");
            int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(query, "brand");
            int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(query, "appName");
            int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(query, "homePage");
            int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(query, "appIntro");
            int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(query, "introUrl");
            int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(query, "appIconUrl");
            int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(query, "pkgSizeBytes");
            int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(query, "installPkgType");
            int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(query, "subType");
            int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(query, "promotionPurpose");
            int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(query, "adFlag");
            int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(query, "closeFlag");
            int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(query, "deeplinkUrl");
            int columnIndexOrThrow38 = CursorUtil.getColumnIndexOrThrow(query, "style");
            int columnIndexOrThrow39 = CursorUtil.getColumnIndexOrThrow(query, "miniProgramType");
            int columnIndexOrThrow40 = CursorUtil.getColumnIndexOrThrow(query, "miniProgramId");
            int columnIndexOrThrow41 = CursorUtil.getColumnIndexOrThrow(query, "miniProgramPath");
            int columnIndexOrThrow42 = CursorUtil.getColumnIndexOrThrow(query, "pkgSign");
            int columnIndexOrThrow43 = CursorUtil.getColumnIndexOrThrow(query, "adSpecTemplateType");
            int columnIndexOrThrow44 = CursorUtil.getColumnIndexOrThrow(query, "expirationTime");
            int columnIndexOrThrow45 = CursorUtil.getColumnIndexOrThrow(query, "responseTimeMillis");
            int columnIndexOrThrow46 = CursorUtil.getColumnIndexOrThrow(query, VideoActivity.EXTRA_KEY_ACTION_TYPE);
            int columnIndexOrThrow47 = CursorUtil.getColumnIndexOrThrow(query, "actionTips");
            int columnIndexOrThrow48 = CursorUtil.getColumnIndexOrThrow(query, "targetTips");
            int columnIndexOrThrow49 = CursorUtil.getColumnIndexOrThrow(query, "impDuration");
            int columnIndexOrThrow50 = CursorUtil.getColumnIndexOrThrow(query, "brandFontSize");
            int columnIndexOrThrow51 = CursorUtil.getColumnIndexOrThrow(query, "adFlagFontSize");
            int columnIndexOrThrow52 = CursorUtil.getColumnIndexOrThrow(query, "skipFontSize");
            int columnIndexOrThrow53 = CursorUtil.getColumnIndexOrThrow(query, bf.aT);
            int columnIndexOrThrow54 = CursorUtil.getColumnIndexOrThrow(query, "shakeAcc");
            int columnIndexOrThrow55 = CursorUtil.getColumnIndexOrThrow(query, "shakeDuration");
            int columnIndexOrThrow56 = CursorUtil.getColumnIndexOrThrow(query, "video");
            int columnIndexOrThrow57 = CursorUtil.getColumnIndexOrThrow(query, "pkgType");
            int columnIndexOrThrow58 = CursorUtil.getColumnIndexOrThrow(query, "landingPageType");
            int columnIndexOrThrow59 = CursorUtil.getColumnIndexOrThrow(query, "newLandingPageType");
            int columnIndexOrThrow60 = CursorUtil.getColumnIndexOrThrow(query, OapsKey.KEY_PRICE);
            int columnIndexOrThrow61 = CursorUtil.getColumnIndexOrThrow(query, "forwardInterval");
            int columnIndexOrThrow62 = CursorUtil.getColumnIndexOrThrow(query, "orientation");
            int columnIndexOrThrow63 = CursorUtil.getColumnIndexOrThrow(query, "creativeTemplateId");
            int columnIndexOrThrow64 = CursorUtil.getColumnIndexOrThrow(query, "incentiveFlag");
            int columnIndexOrThrow65 = CursorUtil.getColumnIndexOrThrow(query, "incentivePoints");
            int columnIndexOrThrow66 = CursorUtil.getColumnIndexOrThrow(query, "isCarousel");
            int columnIndexOrThrow67 = CursorUtil.getColumnIndexOrThrow(query, "detailPageOpenMode");
            int columnIndexOrThrow68 = CursorUtil.getColumnIndexOrThrow(query, "channelInfo");
            int columnIndexOrThrow69 = CursorUtil.getColumnIndexOrThrow(query, "extraJson");
            int columnIndexOrThrow70 = CursorUtil.getColumnIndexOrThrow(query, "subChannel");
            int columnIndexOrThrow71 = CursorUtil.getColumnIndexOrThrow(query, "detailType");
            int columnIndexOrThrow72 = CursorUtil.getColumnIndexOrThrow(query, "downloadType");
            int columnIndexOrThrow73 = CursorUtil.getColumnIndexOrThrow(query, com.alipay.sdk.app.statistic.b.ap);
            int columnIndexOrThrow74 = CursorUtil.getColumnIndexOrThrow(query, "ts");
            int columnIndexOrThrow75 = CursorUtil.getColumnIndexOrThrow(query, "sifSign");
            int columnIndexOrThrow76 = CursorUtil.getColumnIndexOrThrow(query, "adPositionSets");
            int columnIndexOrThrow77 = CursorUtil.getColumnIndexOrThrow(query, "dataType");
            int columnIndexOrThrow78 = CursorUtil.getColumnIndexOrThrow(query, "buttonText");
            int columnIndexOrThrow79 = CursorUtil.getColumnIndexOrThrow(query, "uninstalleFilter");
            int columnIndexOrThrow80 = CursorUtil.getColumnIndexOrThrow(query, "detailPageCtrl");
            int columnIndexOrThrow81 = CursorUtil.getColumnIndexOrThrow(query, "wechatExtInfo");
            int columnIndexOrThrow82 = CursorUtil.getColumnIndexOrThrow(query, "templateId");
            int i12 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                BaseAdInfo baseAdInfo = new BaseAdInfo();
                ArrayList arrayList2 = arrayList;
                int i13 = columnIndexOrThrow13;
                baseAdInfo.setId(query.getLong(columnIndexOrThrow));
                baseAdInfo.setAdRequestId(query.isNull(columnIndexOrThrow2) ? null : query.getString(columnIndexOrThrow2));
                baseAdInfo.setAdUnitId(query.isNull(columnIndexOrThrow3) ? null : query.getString(columnIndexOrThrow3));
                baseAdInfo.setAdId(query.isNull(columnIndexOrThrow4) ? null : query.getString(columnIndexOrThrow4));
                baseAdInfo.setAppPackage(query.isNull(columnIndexOrThrow5) ? null : query.getString(columnIndexOrThrow5));
                baseAdInfo.setDpPackageName(query.isNull(columnIndexOrThrow6) ? null : query.getString(columnIndexOrThrow6));
                baseAdInfo.setAppVersion(query.isNull(columnIndexOrThrow7) ? null : query.getString(columnIndexOrThrow7));
                baseAdInfo.setPermissionsUrl(query.isNull(columnIndexOrThrow8) ? null : query.getString(columnIndexOrThrow8));
                baseAdInfo.setPrivacyAgreementUrl(query.isNull(columnIndexOrThrow9) ? null : query.getString(columnIndexOrThrow9));
                baseAdInfo.setDeveloperName(query.isNull(columnIndexOrThrow10) ? null : query.getString(columnIndexOrThrow10));
                baseAdInfo.setInteractType(query.getInt(columnIndexOrThrow11));
                baseAdInfo.setAdType(query.getInt(columnIndexOrThrow12));
                baseAdInfo.setTrackUrl(com.hihonor.adsdk.base.dp.a.hnadse(query.isNull(i13) ? null : query.getString(i13)));
                int i14 = i12;
                if (query.isNull(i14)) {
                    i = columnIndexOrThrow;
                    string = null;
                } else {
                    i = columnIndexOrThrow;
                    string = query.getString(i14);
                }
                baseAdInfo.setLandingPageUrl(string);
                int i15 = columnIndexOrThrow15;
                if (query.isNull(i15)) {
                    columnIndexOrThrow15 = i15;
                    string2 = null;
                } else {
                    columnIndexOrThrow15 = i15;
                    string2 = query.getString(i15);
                }
                baseAdInfo.setPackageUrl(string2);
                int i16 = columnIndexOrThrow16;
                if (query.isNull(i16)) {
                    i2 = i16;
                    string3 = null;
                } else {
                    i2 = i16;
                    string3 = query.getString(i16);
                }
                baseAdInfo.setLogo(string3);
                int i17 = columnIndexOrThrow17;
                baseAdInfo.setSequence(query.getInt(i17));
                int i18 = columnIndexOrThrow18;
                if (query.isNull(i18)) {
                    i3 = i17;
                    string4 = null;
                } else {
                    i3 = i17;
                    string4 = query.getString(i18);
                }
                baseAdInfo.setStoreChannel(string4);
                int i19 = columnIndexOrThrow19;
                baseAdInfo.setImgWidth(query.getInt(i19));
                columnIndexOrThrow19 = i19;
                int i20 = columnIndexOrThrow20;
                baseAdInfo.setImgHeight(query.getInt(i20));
                int i21 = columnIndexOrThrow21;
                if (query.isNull(i21)) {
                    columnIndexOrThrow21 = i21;
                    string5 = null;
                } else {
                    string5 = query.getString(i21);
                    columnIndexOrThrow21 = i21;
                }
                baseAdInfo.setImgUrls(com.hihonor.adsdk.base.dp.a.hnadsc(string5));
                int i22 = columnIndexOrThrow22;
                if (query.isNull(i22)) {
                    columnIndexOrThrow22 = i22;
                    string6 = null;
                } else {
                    columnIndexOrThrow22 = i22;
                    string6 = query.getString(i22);
                }
                baseAdInfo.setVideoUrl(string6);
                int i23 = columnIndexOrThrow23;
                if (query.isNull(i23)) {
                    columnIndexOrThrow23 = i23;
                    string7 = null;
                } else {
                    columnIndexOrThrow23 = i23;
                    string7 = query.getString(i23);
                }
                baseAdInfo.setTitle(string7);
                int i24 = columnIndexOrThrow24;
                if (query.isNull(i24)) {
                    columnIndexOrThrow24 = i24;
                    string8 = null;
                } else {
                    columnIndexOrThrow24 = i24;
                    string8 = query.getString(i24);
                }
                baseAdInfo.setSubTitle(string8);
                int i25 = columnIndexOrThrow25;
                if (query.isNull(i25)) {
                    columnIndexOrThrow25 = i25;
                    string9 = null;
                } else {
                    columnIndexOrThrow25 = i25;
                    string9 = query.getString(i25);
                }
                baseAdInfo.setBrand(string9);
                int i26 = columnIndexOrThrow26;
                if (query.isNull(i26)) {
                    columnIndexOrThrow26 = i26;
                    string10 = null;
                } else {
                    columnIndexOrThrow26 = i26;
                    string10 = query.getString(i26);
                }
                baseAdInfo.setAppName(string10);
                int i27 = columnIndexOrThrow27;
                if (query.isNull(i27)) {
                    columnIndexOrThrow27 = i27;
                    string11 = null;
                } else {
                    columnIndexOrThrow27 = i27;
                    string11 = query.getString(i27);
                }
                baseAdInfo.setHomePage(string11);
                int i28 = columnIndexOrThrow28;
                if (query.isNull(i28)) {
                    columnIndexOrThrow28 = i28;
                    string12 = null;
                } else {
                    columnIndexOrThrow28 = i28;
                    string12 = query.getString(i28);
                }
                baseAdInfo.setAppIntro(string12);
                int i29 = columnIndexOrThrow29;
                if (query.isNull(i29)) {
                    columnIndexOrThrow29 = i29;
                    string13 = null;
                } else {
                    columnIndexOrThrow29 = i29;
                    string13 = query.getString(i29);
                }
                baseAdInfo.setIntroUrl(string13);
                int i30 = columnIndexOrThrow30;
                if (query.isNull(i30)) {
                    columnIndexOrThrow30 = i30;
                    string14 = null;
                } else {
                    columnIndexOrThrow30 = i30;
                    string14 = query.getString(i30);
                }
                baseAdInfo.setAppIconUrl(string14);
                int i31 = columnIndexOrThrow31;
                baseAdInfo.setPkgSizeBytes(query.getLong(i31));
                int i32 = columnIndexOrThrow32;
                baseAdInfo.setInstallPkgType(query.getInt(i32));
                int i33 = columnIndexOrThrow33;
                baseAdInfo.setSubType(query.getInt(i33));
                int i34 = columnIndexOrThrow34;
                baseAdInfo.setPromotionPurpose(query.getInt(i34));
                columnIndexOrThrow34 = i34;
                int i35 = columnIndexOrThrow35;
                baseAdInfo.setAdFlag(query.getInt(i35));
                columnIndexOrThrow35 = i35;
                int i36 = columnIndexOrThrow36;
                baseAdInfo.setCloseFlag(query.getInt(i36));
                int i37 = columnIndexOrThrow37;
                if (query.isNull(i37)) {
                    i4 = i36;
                    string15 = null;
                } else {
                    i4 = i36;
                    string15 = query.getString(i37);
                }
                baseAdInfo.setDeeplinkUrl(string15);
                int i38 = columnIndexOrThrow38;
                if (query.isNull(i38)) {
                    columnIndexOrThrow38 = i38;
                    string16 = null;
                } else {
                    string16 = query.getString(i38);
                    columnIndexOrThrow38 = i38;
                }
                baseAdInfo.setStyle(com.hihonor.adsdk.base.dp.a.hnadsd(string16));
                int i39 = columnIndexOrThrow39;
                baseAdInfo.setMiniProgramType(query.getInt(i39));
                int i40 = columnIndexOrThrow40;
                if (query.isNull(i40)) {
                    i5 = i39;
                    string17 = null;
                } else {
                    i5 = i39;
                    string17 = query.getString(i40);
                }
                baseAdInfo.setMiniProgramId(string17);
                int i41 = columnIndexOrThrow41;
                if (query.isNull(i41)) {
                    columnIndexOrThrow41 = i41;
                    string18 = null;
                } else {
                    columnIndexOrThrow41 = i41;
                    string18 = query.getString(i41);
                }
                baseAdInfo.setMiniProgramPath(string18);
                int i42 = columnIndexOrThrow42;
                if (query.isNull(i42)) {
                    columnIndexOrThrow42 = i42;
                    string19 = null;
                } else {
                    columnIndexOrThrow42 = i42;
                    string19 = query.getString(i42);
                }
                baseAdInfo.setPkgSign(string19);
                int i43 = columnIndexOrThrow43;
                baseAdInfo.setAdSpecTemplateType(query.getInt(i43));
                int i44 = columnIndexOrThrow2;
                int i45 = columnIndexOrThrow44;
                baseAdInfo.setExpirationTime(query.getLong(i45));
                int i46 = columnIndexOrThrow45;
                int i47 = columnIndexOrThrow3;
                baseAdInfo.setResponseTimeMillis(query.getLong(i46));
                int i48 = columnIndexOrThrow46;
                baseAdInfo.setActionType(query.isNull(i48) ? null : query.getString(i48));
                int i49 = columnIndexOrThrow47;
                if (query.isNull(i49)) {
                    i6 = i43;
                    string20 = null;
                } else {
                    i6 = i43;
                    string20 = query.getString(i49);
                }
                baseAdInfo.setActionTips(string20);
                int i50 = columnIndexOrThrow48;
                if (query.isNull(i50)) {
                    columnIndexOrThrow48 = i50;
                    string21 = null;
                } else {
                    columnIndexOrThrow48 = i50;
                    string21 = query.getString(i50);
                }
                baseAdInfo.setTargetTips(string21);
                int i51 = columnIndexOrThrow49;
                baseAdInfo.setImpDuration(query.getInt(i51));
                columnIndexOrThrow49 = i51;
                int i52 = columnIndexOrThrow50;
                baseAdInfo.setBrandFontSize(query.getInt(i52));
                columnIndexOrThrow50 = i52;
                int i53 = columnIndexOrThrow51;
                baseAdInfo.setAdFlagFontSize(query.getInt(i53));
                columnIndexOrThrow51 = i53;
                int i54 = columnIndexOrThrow52;
                baseAdInfo.setSkipFontSize(query.getInt(i54));
                int i55 = columnIndexOrThrow53;
                baseAdInfo.setShakeAngle(query.getDouble(i55));
                int i56 = columnIndexOrThrow54;
                baseAdInfo.setShakeAcc(query.getDouble(i56));
                int i57 = columnIndexOrThrow55;
                baseAdInfo.setShakeDuration(query.getDouble(i57));
                int i58 = columnIndexOrThrow56;
                baseAdInfo.setVideo(com.hihonor.adsdk.base.dp.a.hnadsf(query.isNull(i58) ? null : query.getString(i58)));
                int i59 = columnIndexOrThrow57;
                baseAdInfo.setPkgType(query.getInt(i59));
                int i60 = columnIndexOrThrow58;
                baseAdInfo.setLandingPageType(query.getInt(i60));
                columnIndexOrThrow58 = i60;
                int i61 = columnIndexOrThrow59;
                baseAdInfo.setNewLandingPageType(query.getInt(i61));
                int i62 = columnIndexOrThrow60;
                baseAdInfo.setPrice(query.getLong(i62));
                int i63 = columnIndexOrThrow61;
                baseAdInfo.setForwardInterval(query.getInt(i63));
                int i64 = columnIndexOrThrow62;
                baseAdInfo.setOrientation(query.getInt(i64));
                int i65 = columnIndexOrThrow63;
                baseAdInfo.setCreativeTemplateId(query.getInt(i65));
                columnIndexOrThrow63 = i65;
                int i66 = columnIndexOrThrow64;
                baseAdInfo.setIncentiveFlag(query.getInt(i66));
                int i67 = columnIndexOrThrow65;
                if (query.isNull(i67)) {
                    columnIndexOrThrow65 = i67;
                    string22 = null;
                } else {
                    string22 = query.getString(i67);
                    columnIndexOrThrow65 = i67;
                }
                baseAdInfo.setIncentivePoints(com.hihonor.adsdk.base.dp.a.hnadsa(string22));
                columnIndexOrThrow64 = i66;
                int i68 = columnIndexOrThrow66;
                baseAdInfo.setIsCarousel(query.getInt(i68));
                columnIndexOrThrow66 = i68;
                int i69 = columnIndexOrThrow67;
                baseAdInfo.setDetailPageOpenMode(query.getInt(i69));
                int i70 = columnIndexOrThrow68;
                if (query.isNull(i70)) {
                    columnIndexOrThrow68 = i70;
                    string23 = null;
                } else {
                    columnIndexOrThrow68 = i70;
                    string23 = query.getString(i70);
                }
                baseAdInfo.setChannelInfo(string23);
                int i71 = columnIndexOrThrow69;
                if (query.isNull(i71)) {
                    columnIndexOrThrow69 = i71;
                    string24 = null;
                } else {
                    columnIndexOrThrow69 = i71;
                    string24 = query.getString(i71);
                }
                baseAdInfo.setExtraJson(string24);
                int i72 = columnIndexOrThrow70;
                if (query.isNull(i72)) {
                    columnIndexOrThrow70 = i72;
                    string25 = null;
                } else {
                    columnIndexOrThrow70 = i72;
                    string25 = query.getString(i72);
                }
                baseAdInfo.setSubChannel(string25);
                columnIndexOrThrow67 = i69;
                int i73 = columnIndexOrThrow71;
                baseAdInfo.setDetailType(query.getInt(i73));
                columnIndexOrThrow71 = i73;
                int i74 = columnIndexOrThrow72;
                baseAdInfo.setDownloadType(query.getInt(i74));
                int i75 = columnIndexOrThrow73;
                if (query.isNull(i75)) {
                    columnIndexOrThrow73 = i75;
                    string26 = null;
                } else {
                    columnIndexOrThrow73 = i75;
                    string26 = query.getString(i75);
                }
                baseAdInfo.setPartner(string26);
                int i76 = columnIndexOrThrow74;
                baseAdInfo.setTs(query.getLong(i76));
                int i77 = columnIndexOrThrow75;
                baseAdInfo.setSifSign(query.isNull(i77) ? null : query.getString(i77));
                int i78 = columnIndexOrThrow76;
                if (query.isNull(i78)) {
                    i7 = i76;
                    string27 = null;
                } else {
                    string27 = query.getString(i78);
                    i7 = i76;
                }
                baseAdInfo.setAdPositionSets(com.hihonor.adsdk.base.dp.a.hnadsa(string27));
                columnIndexOrThrow75 = i77;
                int i79 = columnIndexOrThrow77;
                baseAdInfo.setDataType(query.getInt(i79));
                int i80 = columnIndexOrThrow78;
                if (query.isNull(i80)) {
                    i8 = i79;
                    string28 = null;
                } else {
                    i8 = i79;
                    string28 = query.getString(i80);
                }
                baseAdInfo.setButtonText(string28);
                int i81 = columnIndexOrThrow79;
                baseAdInfo.setUninstalleFilter(query.getInt(i81));
                int i82 = columnIndexOrThrow80;
                if (query.isNull(i82)) {
                    i9 = i81;
                    string29 = null;
                } else {
                    string29 = query.getString(i82);
                    i9 = i81;
                }
                baseAdInfo.setDetailPageCtrl(com.hihonor.adsdk.base.dp.a.hnadsb(string29));
                int i83 = columnIndexOrThrow81;
                if (query.isNull(i83)) {
                    i10 = i82;
                    baseAdInfo.wechatExtInfo = null;
                } else {
                    i10 = i82;
                    baseAdInfo.wechatExtInfo = query.getString(i83);
                }
                int i84 = columnIndexOrThrow82;
                if (query.isNull(i84)) {
                    i11 = i83;
                    string30 = null;
                } else {
                    i11 = i83;
                    string30 = query.getString(i84);
                }
                baseAdInfo.setTemplateId(string30);
                arrayList2.add(baseAdInfo);
                columnIndexOrThrow81 = i11;
                columnIndexOrThrow82 = i84;
                arrayList = arrayList2;
                columnIndexOrThrow = i;
                int i85 = i7;
                columnIndexOrThrow76 = i78;
                columnIndexOrThrow13 = i13;
                columnIndexOrThrow16 = i2;
                i12 = i14;
                columnIndexOrThrow20 = i20;
                columnIndexOrThrow31 = i31;
                columnIndexOrThrow32 = i32;
                columnIndexOrThrow33 = i33;
                columnIndexOrThrow44 = i45;
                columnIndexOrThrow46 = i48;
                columnIndexOrThrow54 = i56;
                columnIndexOrThrow57 = i59;
                columnIndexOrThrow3 = i47;
                columnIndexOrThrow45 = i46;
                columnIndexOrThrow52 = i54;
                columnIndexOrThrow53 = i55;
                columnIndexOrThrow56 = i58;
                columnIndexOrThrow2 = i44;
                columnIndexOrThrow43 = i6;
                columnIndexOrThrow47 = i49;
                columnIndexOrThrow55 = i57;
                columnIndexOrThrow59 = i61;
                columnIndexOrThrow60 = i62;
                columnIndexOrThrow61 = i63;
                columnIndexOrThrow62 = i64;
                columnIndexOrThrow72 = i74;
                columnIndexOrThrow74 = i85;
                int i86 = i3;
                columnIndexOrThrow18 = i18;
                columnIndexOrThrow17 = i86;
                int i87 = i4;
                columnIndexOrThrow37 = i37;
                columnIndexOrThrow36 = i87;
                int i88 = i5;
                columnIndexOrThrow40 = i40;
                columnIndexOrThrow39 = i88;
                int i89 = i8;
                columnIndexOrThrow78 = i80;
                columnIndexOrThrow77 = i89;
                int i90 = i9;
                columnIndexOrThrow80 = i10;
                columnIndexOrThrow79 = i90;
            }
            ArrayList arrayList3 = arrayList;
            query.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th2) {
            th = th2;
            query.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // com.hihonor.adsdk.base.dp.b.c
    public List<BaseAdInfo> hnadsb(List<String> list) {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        int i;
        String string;
        int i2;
        String string2;
        String string3;
        int i3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        int i4;
        String string15;
        String string16;
        int i5;
        String string17;
        String string18;
        String string19;
        int i6;
        String string20;
        String string21;
        String string22;
        String string23;
        String string24;
        String string25;
        String string26;
        String string27;
        int i7;
        int i8;
        String string28;
        String string29;
        int i9;
        int i10;
        int i11;
        String string30;
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("select * from BaseAdInfo where adRequestId IN (");
        int size = list.size();
        StringUtil.appendPlaceholders(newStringBuilder, size);
        newStringBuilder.append(")");
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire(newStringBuilder.toString(), size);
        int i12 = 1;
        for (String str : list) {
            if (str == null) {
                acquire.bindNull(i12);
            } else {
                acquire.bindString(i12, str);
            }
            i12++;
        }
        this.hnadsa.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.hnadsa, acquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "adRequestId");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "adUnitId");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "adId");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, com.heytap.mcssdk.constant.b.e);
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "dpPackageName");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, AttributionReporter.APP_VERSION);
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "permissionsUrl");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "privacyAgreementUrl");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "developerName");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "interactType");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "adType");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, TraceUrlData.JsonKeyOld.KEY_TRACK_URL);
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "landingPageUrl");
            roomSQLiteQuery = acquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = acquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "packageUrl");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "logo");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "sequence");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "storeChannel");
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, "imgWidth");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, "imgHeight");
            int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(query, "imgUrls");
            int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(query, "videoUrl");
            int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(query, "title");
            int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(query, "subTitle");
            int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(query, "brand");
            int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(query, "appName");
            int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(query, "homePage");
            int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(query, "appIntro");
            int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(query, "introUrl");
            int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(query, "appIconUrl");
            int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(query, "pkgSizeBytes");
            int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(query, "installPkgType");
            int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(query, "subType");
            int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(query, "promotionPurpose");
            int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(query, "adFlag");
            int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(query, "closeFlag");
            int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(query, "deeplinkUrl");
            int columnIndexOrThrow38 = CursorUtil.getColumnIndexOrThrow(query, "style");
            int columnIndexOrThrow39 = CursorUtil.getColumnIndexOrThrow(query, "miniProgramType");
            int columnIndexOrThrow40 = CursorUtil.getColumnIndexOrThrow(query, "miniProgramId");
            int columnIndexOrThrow41 = CursorUtil.getColumnIndexOrThrow(query, "miniProgramPath");
            int columnIndexOrThrow42 = CursorUtil.getColumnIndexOrThrow(query, "pkgSign");
            int columnIndexOrThrow43 = CursorUtil.getColumnIndexOrThrow(query, "adSpecTemplateType");
            int columnIndexOrThrow44 = CursorUtil.getColumnIndexOrThrow(query, "expirationTime");
            int columnIndexOrThrow45 = CursorUtil.getColumnIndexOrThrow(query, "responseTimeMillis");
            int columnIndexOrThrow46 = CursorUtil.getColumnIndexOrThrow(query, VideoActivity.EXTRA_KEY_ACTION_TYPE);
            int columnIndexOrThrow47 = CursorUtil.getColumnIndexOrThrow(query, "actionTips");
            int columnIndexOrThrow48 = CursorUtil.getColumnIndexOrThrow(query, "targetTips");
            int columnIndexOrThrow49 = CursorUtil.getColumnIndexOrThrow(query, "impDuration");
            int columnIndexOrThrow50 = CursorUtil.getColumnIndexOrThrow(query, "brandFontSize");
            int columnIndexOrThrow51 = CursorUtil.getColumnIndexOrThrow(query, "adFlagFontSize");
            int columnIndexOrThrow52 = CursorUtil.getColumnIndexOrThrow(query, "skipFontSize");
            int columnIndexOrThrow53 = CursorUtil.getColumnIndexOrThrow(query, bf.aT);
            int columnIndexOrThrow54 = CursorUtil.getColumnIndexOrThrow(query, "shakeAcc");
            int columnIndexOrThrow55 = CursorUtil.getColumnIndexOrThrow(query, "shakeDuration");
            int columnIndexOrThrow56 = CursorUtil.getColumnIndexOrThrow(query, "video");
            int columnIndexOrThrow57 = CursorUtil.getColumnIndexOrThrow(query, "pkgType");
            int columnIndexOrThrow58 = CursorUtil.getColumnIndexOrThrow(query, "landingPageType");
            int columnIndexOrThrow59 = CursorUtil.getColumnIndexOrThrow(query, "newLandingPageType");
            int columnIndexOrThrow60 = CursorUtil.getColumnIndexOrThrow(query, OapsKey.KEY_PRICE);
            int columnIndexOrThrow61 = CursorUtil.getColumnIndexOrThrow(query, "forwardInterval");
            int columnIndexOrThrow62 = CursorUtil.getColumnIndexOrThrow(query, "orientation");
            int columnIndexOrThrow63 = CursorUtil.getColumnIndexOrThrow(query, "creativeTemplateId");
            int columnIndexOrThrow64 = CursorUtil.getColumnIndexOrThrow(query, "incentiveFlag");
            int columnIndexOrThrow65 = CursorUtil.getColumnIndexOrThrow(query, "incentivePoints");
            int columnIndexOrThrow66 = CursorUtil.getColumnIndexOrThrow(query, "isCarousel");
            int columnIndexOrThrow67 = CursorUtil.getColumnIndexOrThrow(query, "detailPageOpenMode");
            int columnIndexOrThrow68 = CursorUtil.getColumnIndexOrThrow(query, "channelInfo");
            int columnIndexOrThrow69 = CursorUtil.getColumnIndexOrThrow(query, "extraJson");
            int columnIndexOrThrow70 = CursorUtil.getColumnIndexOrThrow(query, "subChannel");
            int columnIndexOrThrow71 = CursorUtil.getColumnIndexOrThrow(query, "detailType");
            int columnIndexOrThrow72 = CursorUtil.getColumnIndexOrThrow(query, "downloadType");
            int columnIndexOrThrow73 = CursorUtil.getColumnIndexOrThrow(query, com.alipay.sdk.app.statistic.b.ap);
            int columnIndexOrThrow74 = CursorUtil.getColumnIndexOrThrow(query, "ts");
            int columnIndexOrThrow75 = CursorUtil.getColumnIndexOrThrow(query, "sifSign");
            int columnIndexOrThrow76 = CursorUtil.getColumnIndexOrThrow(query, "adPositionSets");
            int columnIndexOrThrow77 = CursorUtil.getColumnIndexOrThrow(query, "dataType");
            int columnIndexOrThrow78 = CursorUtil.getColumnIndexOrThrow(query, "buttonText");
            int columnIndexOrThrow79 = CursorUtil.getColumnIndexOrThrow(query, "uninstalleFilter");
            int columnIndexOrThrow80 = CursorUtil.getColumnIndexOrThrow(query, "detailPageCtrl");
            int columnIndexOrThrow81 = CursorUtil.getColumnIndexOrThrow(query, "wechatExtInfo");
            int columnIndexOrThrow82 = CursorUtil.getColumnIndexOrThrow(query, "templateId");
            int i13 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                BaseAdInfo baseAdInfo = new BaseAdInfo();
                int i14 = columnIndexOrThrow11;
                int i15 = columnIndexOrThrow12;
                baseAdInfo.setId(query.getLong(columnIndexOrThrow));
                baseAdInfo.setAdRequestId(query.isNull(columnIndexOrThrow2) ? null : query.getString(columnIndexOrThrow2));
                baseAdInfo.setAdUnitId(query.isNull(columnIndexOrThrow3) ? null : query.getString(columnIndexOrThrow3));
                baseAdInfo.setAdId(query.isNull(columnIndexOrThrow4) ? null : query.getString(columnIndexOrThrow4));
                baseAdInfo.setAppPackage(query.isNull(columnIndexOrThrow5) ? null : query.getString(columnIndexOrThrow5));
                baseAdInfo.setDpPackageName(query.isNull(columnIndexOrThrow6) ? null : query.getString(columnIndexOrThrow6));
                baseAdInfo.setAppVersion(query.isNull(columnIndexOrThrow7) ? null : query.getString(columnIndexOrThrow7));
                baseAdInfo.setPermissionsUrl(query.isNull(columnIndexOrThrow8) ? null : query.getString(columnIndexOrThrow8));
                baseAdInfo.setPrivacyAgreementUrl(query.isNull(columnIndexOrThrow9) ? null : query.getString(columnIndexOrThrow9));
                baseAdInfo.setDeveloperName(query.isNull(columnIndexOrThrow10) ? null : query.getString(columnIndexOrThrow10));
                columnIndexOrThrow11 = i14;
                baseAdInfo.setInteractType(query.getInt(columnIndexOrThrow11));
                int i16 = columnIndexOrThrow;
                columnIndexOrThrow12 = i15;
                baseAdInfo.setAdType(query.getInt(columnIndexOrThrow12));
                baseAdInfo.setTrackUrl(com.hihonor.adsdk.base.dp.a.hnadse(query.isNull(columnIndexOrThrow13) ? null : query.getString(columnIndexOrThrow13)));
                int i17 = i13;
                if (query.isNull(i17)) {
                    i = i17;
                    string = null;
                } else {
                    i = i17;
                    string = query.getString(i17);
                }
                baseAdInfo.setLandingPageUrl(string);
                int i18 = columnIndexOrThrow15;
                if (query.isNull(i18)) {
                    i2 = i18;
                    string2 = null;
                } else {
                    i2 = i18;
                    string2 = query.getString(i18);
                }
                baseAdInfo.setPackageUrl(string2);
                int i19 = columnIndexOrThrow16;
                if (query.isNull(i19)) {
                    columnIndexOrThrow16 = i19;
                    string3 = null;
                } else {
                    columnIndexOrThrow16 = i19;
                    string3 = query.getString(i19);
                }
                baseAdInfo.setLogo(string3);
                int i20 = columnIndexOrThrow13;
                int i21 = columnIndexOrThrow17;
                baseAdInfo.setSequence(query.getInt(i21));
                int i22 = columnIndexOrThrow18;
                if (query.isNull(i22)) {
                    i3 = i21;
                    string4 = null;
                } else {
                    i3 = i21;
                    string4 = query.getString(i22);
                }
                baseAdInfo.setStoreChannel(string4);
                int i23 = columnIndexOrThrow19;
                baseAdInfo.setImgWidth(query.getInt(i23));
                columnIndexOrThrow19 = i23;
                int i24 = columnIndexOrThrow20;
                baseAdInfo.setImgHeight(query.getInt(i24));
                int i25 = columnIndexOrThrow21;
                if (query.isNull(i25)) {
                    columnIndexOrThrow21 = i25;
                    string5 = null;
                } else {
                    string5 = query.getString(i25);
                    columnIndexOrThrow21 = i25;
                }
                baseAdInfo.setImgUrls(com.hihonor.adsdk.base.dp.a.hnadsc(string5));
                int i26 = columnIndexOrThrow22;
                if (query.isNull(i26)) {
                    columnIndexOrThrow22 = i26;
                    string6 = null;
                } else {
                    columnIndexOrThrow22 = i26;
                    string6 = query.getString(i26);
                }
                baseAdInfo.setVideoUrl(string6);
                int i27 = columnIndexOrThrow23;
                if (query.isNull(i27)) {
                    columnIndexOrThrow23 = i27;
                    string7 = null;
                } else {
                    columnIndexOrThrow23 = i27;
                    string7 = query.getString(i27);
                }
                baseAdInfo.setTitle(string7);
                int i28 = columnIndexOrThrow24;
                if (query.isNull(i28)) {
                    columnIndexOrThrow24 = i28;
                    string8 = null;
                } else {
                    columnIndexOrThrow24 = i28;
                    string8 = query.getString(i28);
                }
                baseAdInfo.setSubTitle(string8);
                int i29 = columnIndexOrThrow25;
                if (query.isNull(i29)) {
                    columnIndexOrThrow25 = i29;
                    string9 = null;
                } else {
                    columnIndexOrThrow25 = i29;
                    string9 = query.getString(i29);
                }
                baseAdInfo.setBrand(string9);
                int i30 = columnIndexOrThrow26;
                if (query.isNull(i30)) {
                    columnIndexOrThrow26 = i30;
                    string10 = null;
                } else {
                    columnIndexOrThrow26 = i30;
                    string10 = query.getString(i30);
                }
                baseAdInfo.setAppName(string10);
                int i31 = columnIndexOrThrow27;
                if (query.isNull(i31)) {
                    columnIndexOrThrow27 = i31;
                    string11 = null;
                } else {
                    columnIndexOrThrow27 = i31;
                    string11 = query.getString(i31);
                }
                baseAdInfo.setHomePage(string11);
                int i32 = columnIndexOrThrow28;
                if (query.isNull(i32)) {
                    columnIndexOrThrow28 = i32;
                    string12 = null;
                } else {
                    columnIndexOrThrow28 = i32;
                    string12 = query.getString(i32);
                }
                baseAdInfo.setAppIntro(string12);
                int i33 = columnIndexOrThrow29;
                if (query.isNull(i33)) {
                    columnIndexOrThrow29 = i33;
                    string13 = null;
                } else {
                    columnIndexOrThrow29 = i33;
                    string13 = query.getString(i33);
                }
                baseAdInfo.setIntroUrl(string13);
                int i34 = columnIndexOrThrow30;
                if (query.isNull(i34)) {
                    columnIndexOrThrow30 = i34;
                    string14 = null;
                } else {
                    columnIndexOrThrow30 = i34;
                    string14 = query.getString(i34);
                }
                baseAdInfo.setAppIconUrl(string14);
                int i35 = columnIndexOrThrow2;
                int i36 = columnIndexOrThrow31;
                baseAdInfo.setPkgSizeBytes(query.getLong(i36));
                int i37 = columnIndexOrThrow32;
                baseAdInfo.setInstallPkgType(query.getInt(i37));
                int i38 = columnIndexOrThrow33;
                baseAdInfo.setSubType(query.getInt(i38));
                int i39 = columnIndexOrThrow34;
                baseAdInfo.setPromotionPurpose(query.getInt(i39));
                columnIndexOrThrow34 = i39;
                int i40 = columnIndexOrThrow35;
                baseAdInfo.setAdFlag(query.getInt(i40));
                columnIndexOrThrow35 = i40;
                int i41 = columnIndexOrThrow36;
                baseAdInfo.setCloseFlag(query.getInt(i41));
                int i42 = columnIndexOrThrow37;
                if (query.isNull(i42)) {
                    i4 = i41;
                    string15 = null;
                } else {
                    i4 = i41;
                    string15 = query.getString(i42);
                }
                baseAdInfo.setDeeplinkUrl(string15);
                int i43 = columnIndexOrThrow38;
                if (query.isNull(i43)) {
                    columnIndexOrThrow38 = i43;
                    string16 = null;
                } else {
                    string16 = query.getString(i43);
                    columnIndexOrThrow38 = i43;
                }
                baseAdInfo.setStyle(com.hihonor.adsdk.base.dp.a.hnadsd(string16));
                int i44 = columnIndexOrThrow39;
                baseAdInfo.setMiniProgramType(query.getInt(i44));
                int i45 = columnIndexOrThrow40;
                if (query.isNull(i45)) {
                    i5 = i44;
                    string17 = null;
                } else {
                    i5 = i44;
                    string17 = query.getString(i45);
                }
                baseAdInfo.setMiniProgramId(string17);
                int i46 = columnIndexOrThrow41;
                if (query.isNull(i46)) {
                    columnIndexOrThrow41 = i46;
                    string18 = null;
                } else {
                    columnIndexOrThrow41 = i46;
                    string18 = query.getString(i46);
                }
                baseAdInfo.setMiniProgramPath(string18);
                int i47 = columnIndexOrThrow42;
                if (query.isNull(i47)) {
                    columnIndexOrThrow42 = i47;
                    string19 = null;
                } else {
                    columnIndexOrThrow42 = i47;
                    string19 = query.getString(i47);
                }
                baseAdInfo.setPkgSign(string19);
                int i48 = columnIndexOrThrow43;
                baseAdInfo.setAdSpecTemplateType(query.getInt(i48));
                int i49 = columnIndexOrThrow3;
                int i50 = columnIndexOrThrow44;
                baseAdInfo.setExpirationTime(query.getLong(i50));
                int i51 = columnIndexOrThrow45;
                int i52 = columnIndexOrThrow4;
                baseAdInfo.setResponseTimeMillis(query.getLong(i51));
                int i53 = columnIndexOrThrow46;
                baseAdInfo.setActionType(query.isNull(i53) ? null : query.getString(i53));
                int i54 = columnIndexOrThrow47;
                if (query.isNull(i54)) {
                    i6 = i48;
                    string20 = null;
                } else {
                    i6 = i48;
                    string20 = query.getString(i54);
                }
                baseAdInfo.setActionTips(string20);
                int i55 = columnIndexOrThrow48;
                if (query.isNull(i55)) {
                    columnIndexOrThrow48 = i55;
                    string21 = null;
                } else {
                    columnIndexOrThrow48 = i55;
                    string21 = query.getString(i55);
                }
                baseAdInfo.setTargetTips(string21);
                int i56 = columnIndexOrThrow49;
                baseAdInfo.setImpDuration(query.getInt(i56));
                columnIndexOrThrow49 = i56;
                int i57 = columnIndexOrThrow50;
                baseAdInfo.setBrandFontSize(query.getInt(i57));
                columnIndexOrThrow50 = i57;
                int i58 = columnIndexOrThrow51;
                baseAdInfo.setAdFlagFontSize(query.getInt(i58));
                columnIndexOrThrow51 = i58;
                int i59 = columnIndexOrThrow52;
                baseAdInfo.setSkipFontSize(query.getInt(i59));
                int i60 = columnIndexOrThrow53;
                baseAdInfo.setShakeAngle(query.getDouble(i60));
                int i61 = columnIndexOrThrow54;
                baseAdInfo.setShakeAcc(query.getDouble(i61));
                int i62 = columnIndexOrThrow55;
                baseAdInfo.setShakeDuration(query.getDouble(i62));
                int i63 = columnIndexOrThrow56;
                baseAdInfo.setVideo(com.hihonor.adsdk.base.dp.a.hnadsf(query.isNull(i63) ? null : query.getString(i63)));
                int i64 = columnIndexOrThrow57;
                baseAdInfo.setPkgType(query.getInt(i64));
                int i65 = columnIndexOrThrow58;
                baseAdInfo.setLandingPageType(query.getInt(i65));
                columnIndexOrThrow58 = i65;
                int i66 = columnIndexOrThrow59;
                baseAdInfo.setNewLandingPageType(query.getInt(i66));
                int i67 = columnIndexOrThrow60;
                baseAdInfo.setPrice(query.getLong(i67));
                int i68 = columnIndexOrThrow61;
                baseAdInfo.setForwardInterval(query.getInt(i68));
                int i69 = columnIndexOrThrow62;
                baseAdInfo.setOrientation(query.getInt(i69));
                int i70 = columnIndexOrThrow63;
                baseAdInfo.setCreativeTemplateId(query.getInt(i70));
                columnIndexOrThrow63 = i70;
                int i71 = columnIndexOrThrow64;
                baseAdInfo.setIncentiveFlag(query.getInt(i71));
                int i72 = columnIndexOrThrow65;
                if (query.isNull(i72)) {
                    columnIndexOrThrow65 = i72;
                    string22 = null;
                } else {
                    string22 = query.getString(i72);
                    columnIndexOrThrow65 = i72;
                }
                baseAdInfo.setIncentivePoints(com.hihonor.adsdk.base.dp.a.hnadsa(string22));
                columnIndexOrThrow64 = i71;
                int i73 = columnIndexOrThrow66;
                baseAdInfo.setIsCarousel(query.getInt(i73));
                columnIndexOrThrow66 = i73;
                int i74 = columnIndexOrThrow67;
                baseAdInfo.setDetailPageOpenMode(query.getInt(i74));
                int i75 = columnIndexOrThrow68;
                if (query.isNull(i75)) {
                    columnIndexOrThrow68 = i75;
                    string23 = null;
                } else {
                    columnIndexOrThrow68 = i75;
                    string23 = query.getString(i75);
                }
                baseAdInfo.setChannelInfo(string23);
                int i76 = columnIndexOrThrow69;
                if (query.isNull(i76)) {
                    columnIndexOrThrow69 = i76;
                    string24 = null;
                } else {
                    columnIndexOrThrow69 = i76;
                    string24 = query.getString(i76);
                }
                baseAdInfo.setExtraJson(string24);
                int i77 = columnIndexOrThrow70;
                if (query.isNull(i77)) {
                    columnIndexOrThrow70 = i77;
                    string25 = null;
                } else {
                    columnIndexOrThrow70 = i77;
                    string25 = query.getString(i77);
                }
                baseAdInfo.setSubChannel(string25);
                columnIndexOrThrow67 = i74;
                int i78 = columnIndexOrThrow71;
                baseAdInfo.setDetailType(query.getInt(i78));
                columnIndexOrThrow71 = i78;
                int i79 = columnIndexOrThrow72;
                baseAdInfo.setDownloadType(query.getInt(i79));
                int i80 = columnIndexOrThrow73;
                if (query.isNull(i80)) {
                    columnIndexOrThrow73 = i80;
                    string26 = null;
                } else {
                    columnIndexOrThrow73 = i80;
                    string26 = query.getString(i80);
                }
                baseAdInfo.setPartner(string26);
                int i81 = columnIndexOrThrow74;
                baseAdInfo.setTs(query.getLong(i81));
                int i82 = columnIndexOrThrow75;
                baseAdInfo.setSifSign(query.isNull(i82) ? null : query.getString(i82));
                int i83 = columnIndexOrThrow76;
                if (query.isNull(i83)) {
                    i7 = i81;
                    string27 = null;
                } else {
                    string27 = query.getString(i83);
                    i7 = i81;
                }
                baseAdInfo.setAdPositionSets(com.hihonor.adsdk.base.dp.a.hnadsa(string27));
                columnIndexOrThrow75 = i82;
                int i84 = columnIndexOrThrow77;
                baseAdInfo.setDataType(query.getInt(i84));
                int i85 = columnIndexOrThrow78;
                if (query.isNull(i85)) {
                    i8 = i84;
                    string28 = null;
                } else {
                    i8 = i84;
                    string28 = query.getString(i85);
                }
                baseAdInfo.setButtonText(string28);
                int i86 = columnIndexOrThrow79;
                baseAdInfo.setUninstalleFilter(query.getInt(i86));
                int i87 = columnIndexOrThrow80;
                if (query.isNull(i87)) {
                    i9 = i86;
                    string29 = null;
                } else {
                    string29 = query.getString(i87);
                    i9 = i86;
                }
                baseAdInfo.setDetailPageCtrl(com.hihonor.adsdk.base.dp.a.hnadsb(string29));
                int i88 = columnIndexOrThrow81;
                if (query.isNull(i88)) {
                    i10 = i87;
                    baseAdInfo.wechatExtInfo = null;
                } else {
                    i10 = i87;
                    baseAdInfo.wechatExtInfo = query.getString(i88);
                }
                int i89 = columnIndexOrThrow82;
                if (query.isNull(i89)) {
                    i11 = i88;
                    string30 = null;
                } else {
                    i11 = i88;
                    string30 = query.getString(i89);
                }
                baseAdInfo.setTemplateId(string30);
                arrayList.add(baseAdInfo);
                columnIndexOrThrow81 = i11;
                columnIndexOrThrow = i16;
                columnIndexOrThrow82 = i89;
                columnIndexOrThrow13 = i20;
                columnIndexOrThrow15 = i2;
                i13 = i;
                int i90 = i7;
                columnIndexOrThrow76 = i83;
                columnIndexOrThrow2 = i35;
                columnIndexOrThrow20 = i24;
                columnIndexOrThrow31 = i36;
                columnIndexOrThrow32 = i37;
                columnIndexOrThrow33 = i38;
                columnIndexOrThrow44 = i50;
                columnIndexOrThrow46 = i53;
                columnIndexOrThrow54 = i61;
                columnIndexOrThrow57 = i64;
                columnIndexOrThrow4 = i52;
                columnIndexOrThrow45 = i51;
                columnIndexOrThrow52 = i59;
                columnIndexOrThrow53 = i60;
                columnIndexOrThrow56 = i63;
                columnIndexOrThrow3 = i49;
                columnIndexOrThrow43 = i6;
                columnIndexOrThrow47 = i54;
                columnIndexOrThrow55 = i62;
                columnIndexOrThrow59 = i66;
                columnIndexOrThrow60 = i67;
                columnIndexOrThrow61 = i68;
                columnIndexOrThrow62 = i69;
                columnIndexOrThrow72 = i79;
                columnIndexOrThrow74 = i90;
                int i91 = i3;
                columnIndexOrThrow18 = i22;
                columnIndexOrThrow17 = i91;
                int i92 = i4;
                columnIndexOrThrow37 = i42;
                columnIndexOrThrow36 = i92;
                int i93 = i5;
                columnIndexOrThrow40 = i45;
                columnIndexOrThrow39 = i93;
                int i94 = i8;
                columnIndexOrThrow78 = i85;
                columnIndexOrThrow77 = i94;
                int i95 = i9;
                columnIndexOrThrow80 = i10;
                columnIndexOrThrow79 = i95;
            }
            query.close();
            roomSQLiteQuery.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            query.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // com.hihonor.adsdk.base.dp.b.c
    public List<BaseAdInfo> hnadsa(long j) {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        int i;
        String string;
        String string2;
        int i2;
        String string3;
        int i3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        int i4;
        String string15;
        String string16;
        int i5;
        String string17;
        String string18;
        String string19;
        int i6;
        String string20;
        String string21;
        String string22;
        String string23;
        String string24;
        String string25;
        String string26;
        String string27;
        int i7;
        int i8;
        String string28;
        String string29;
        int i9;
        int i10;
        int i11;
        String string30;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select * from BaseAdInfo where expirationTime * 1000 < ?", 1);
        acquire.bindLong(1, j);
        this.hnadsa.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.hnadsa, acquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "adRequestId");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "adUnitId");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "adId");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, com.heytap.mcssdk.constant.b.e);
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "dpPackageName");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, AttributionReporter.APP_VERSION);
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "permissionsUrl");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "privacyAgreementUrl");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "developerName");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "interactType");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "adType");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, TraceUrlData.JsonKeyOld.KEY_TRACK_URL);
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "landingPageUrl");
            roomSQLiteQuery = acquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = acquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "packageUrl");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "logo");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "sequence");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "storeChannel");
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, "imgWidth");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, "imgHeight");
            int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(query, "imgUrls");
            int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(query, "videoUrl");
            int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(query, "title");
            int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(query, "subTitle");
            int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(query, "brand");
            int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(query, "appName");
            int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(query, "homePage");
            int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(query, "appIntro");
            int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(query, "introUrl");
            int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(query, "appIconUrl");
            int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(query, "pkgSizeBytes");
            int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(query, "installPkgType");
            int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(query, "subType");
            int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(query, "promotionPurpose");
            int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(query, "adFlag");
            int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(query, "closeFlag");
            int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(query, "deeplinkUrl");
            int columnIndexOrThrow38 = CursorUtil.getColumnIndexOrThrow(query, "style");
            int columnIndexOrThrow39 = CursorUtil.getColumnIndexOrThrow(query, "miniProgramType");
            int columnIndexOrThrow40 = CursorUtil.getColumnIndexOrThrow(query, "miniProgramId");
            int columnIndexOrThrow41 = CursorUtil.getColumnIndexOrThrow(query, "miniProgramPath");
            int columnIndexOrThrow42 = CursorUtil.getColumnIndexOrThrow(query, "pkgSign");
            int columnIndexOrThrow43 = CursorUtil.getColumnIndexOrThrow(query, "adSpecTemplateType");
            int columnIndexOrThrow44 = CursorUtil.getColumnIndexOrThrow(query, "expirationTime");
            int columnIndexOrThrow45 = CursorUtil.getColumnIndexOrThrow(query, "responseTimeMillis");
            int columnIndexOrThrow46 = CursorUtil.getColumnIndexOrThrow(query, VideoActivity.EXTRA_KEY_ACTION_TYPE);
            int columnIndexOrThrow47 = CursorUtil.getColumnIndexOrThrow(query, "actionTips");
            int columnIndexOrThrow48 = CursorUtil.getColumnIndexOrThrow(query, "targetTips");
            int columnIndexOrThrow49 = CursorUtil.getColumnIndexOrThrow(query, "impDuration");
            int columnIndexOrThrow50 = CursorUtil.getColumnIndexOrThrow(query, "brandFontSize");
            int columnIndexOrThrow51 = CursorUtil.getColumnIndexOrThrow(query, "adFlagFontSize");
            int columnIndexOrThrow52 = CursorUtil.getColumnIndexOrThrow(query, "skipFontSize");
            int columnIndexOrThrow53 = CursorUtil.getColumnIndexOrThrow(query, bf.aT);
            int columnIndexOrThrow54 = CursorUtil.getColumnIndexOrThrow(query, "shakeAcc");
            int columnIndexOrThrow55 = CursorUtil.getColumnIndexOrThrow(query, "shakeDuration");
            int columnIndexOrThrow56 = CursorUtil.getColumnIndexOrThrow(query, "video");
            int columnIndexOrThrow57 = CursorUtil.getColumnIndexOrThrow(query, "pkgType");
            int columnIndexOrThrow58 = CursorUtil.getColumnIndexOrThrow(query, "landingPageType");
            int columnIndexOrThrow59 = CursorUtil.getColumnIndexOrThrow(query, "newLandingPageType");
            int columnIndexOrThrow60 = CursorUtil.getColumnIndexOrThrow(query, OapsKey.KEY_PRICE);
            int columnIndexOrThrow61 = CursorUtil.getColumnIndexOrThrow(query, "forwardInterval");
            int columnIndexOrThrow62 = CursorUtil.getColumnIndexOrThrow(query, "orientation");
            int columnIndexOrThrow63 = CursorUtil.getColumnIndexOrThrow(query, "creativeTemplateId");
            int columnIndexOrThrow64 = CursorUtil.getColumnIndexOrThrow(query, "incentiveFlag");
            int columnIndexOrThrow65 = CursorUtil.getColumnIndexOrThrow(query, "incentivePoints");
            int columnIndexOrThrow66 = CursorUtil.getColumnIndexOrThrow(query, "isCarousel");
            int columnIndexOrThrow67 = CursorUtil.getColumnIndexOrThrow(query, "detailPageOpenMode");
            int columnIndexOrThrow68 = CursorUtil.getColumnIndexOrThrow(query, "channelInfo");
            int columnIndexOrThrow69 = CursorUtil.getColumnIndexOrThrow(query, "extraJson");
            int columnIndexOrThrow70 = CursorUtil.getColumnIndexOrThrow(query, "subChannel");
            int columnIndexOrThrow71 = CursorUtil.getColumnIndexOrThrow(query, "detailType");
            int columnIndexOrThrow72 = CursorUtil.getColumnIndexOrThrow(query, "downloadType");
            int columnIndexOrThrow73 = CursorUtil.getColumnIndexOrThrow(query, com.alipay.sdk.app.statistic.b.ap);
            int columnIndexOrThrow74 = CursorUtil.getColumnIndexOrThrow(query, "ts");
            int columnIndexOrThrow75 = CursorUtil.getColumnIndexOrThrow(query, "sifSign");
            int columnIndexOrThrow76 = CursorUtil.getColumnIndexOrThrow(query, "adPositionSets");
            int columnIndexOrThrow77 = CursorUtil.getColumnIndexOrThrow(query, "dataType");
            int columnIndexOrThrow78 = CursorUtil.getColumnIndexOrThrow(query, "buttonText");
            int columnIndexOrThrow79 = CursorUtil.getColumnIndexOrThrow(query, "uninstalleFilter");
            int columnIndexOrThrow80 = CursorUtil.getColumnIndexOrThrow(query, "detailPageCtrl");
            int columnIndexOrThrow81 = CursorUtil.getColumnIndexOrThrow(query, "wechatExtInfo");
            int columnIndexOrThrow82 = CursorUtil.getColumnIndexOrThrow(query, "templateId");
            int i12 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                BaseAdInfo baseAdInfo = new BaseAdInfo();
                ArrayList arrayList2 = arrayList;
                int i13 = columnIndexOrThrow13;
                baseAdInfo.setId(query.getLong(columnIndexOrThrow));
                baseAdInfo.setAdRequestId(query.isNull(columnIndexOrThrow2) ? null : query.getString(columnIndexOrThrow2));
                baseAdInfo.setAdUnitId(query.isNull(columnIndexOrThrow3) ? null : query.getString(columnIndexOrThrow3));
                baseAdInfo.setAdId(query.isNull(columnIndexOrThrow4) ? null : query.getString(columnIndexOrThrow4));
                baseAdInfo.setAppPackage(query.isNull(columnIndexOrThrow5) ? null : query.getString(columnIndexOrThrow5));
                baseAdInfo.setDpPackageName(query.isNull(columnIndexOrThrow6) ? null : query.getString(columnIndexOrThrow6));
                baseAdInfo.setAppVersion(query.isNull(columnIndexOrThrow7) ? null : query.getString(columnIndexOrThrow7));
                baseAdInfo.setPermissionsUrl(query.isNull(columnIndexOrThrow8) ? null : query.getString(columnIndexOrThrow8));
                baseAdInfo.setPrivacyAgreementUrl(query.isNull(columnIndexOrThrow9) ? null : query.getString(columnIndexOrThrow9));
                baseAdInfo.setDeveloperName(query.isNull(columnIndexOrThrow10) ? null : query.getString(columnIndexOrThrow10));
                baseAdInfo.setInteractType(query.getInt(columnIndexOrThrow11));
                baseAdInfo.setAdType(query.getInt(columnIndexOrThrow12));
                baseAdInfo.setTrackUrl(com.hihonor.adsdk.base.dp.a.hnadse(query.isNull(i13) ? null : query.getString(i13)));
                int i14 = i12;
                if (query.isNull(i14)) {
                    i = columnIndexOrThrow;
                    string = null;
                } else {
                    i = columnIndexOrThrow;
                    string = query.getString(i14);
                }
                baseAdInfo.setLandingPageUrl(string);
                int i15 = columnIndexOrThrow15;
                if (query.isNull(i15)) {
                    columnIndexOrThrow15 = i15;
                    string2 = null;
                } else {
                    columnIndexOrThrow15 = i15;
                    string2 = query.getString(i15);
                }
                baseAdInfo.setPackageUrl(string2);
                int i16 = columnIndexOrThrow16;
                if (query.isNull(i16)) {
                    i2 = i16;
                    string3 = null;
                } else {
                    i2 = i16;
                    string3 = query.getString(i16);
                }
                baseAdInfo.setLogo(string3);
                int i17 = columnIndexOrThrow17;
                baseAdInfo.setSequence(query.getInt(i17));
                int i18 = columnIndexOrThrow18;
                if (query.isNull(i18)) {
                    i3 = i17;
                    string4 = null;
                } else {
                    i3 = i17;
                    string4 = query.getString(i18);
                }
                baseAdInfo.setStoreChannel(string4);
                int i19 = columnIndexOrThrow19;
                baseAdInfo.setImgWidth(query.getInt(i19));
                columnIndexOrThrow19 = i19;
                int i20 = columnIndexOrThrow20;
                baseAdInfo.setImgHeight(query.getInt(i20));
                int i21 = columnIndexOrThrow21;
                if (query.isNull(i21)) {
                    columnIndexOrThrow21 = i21;
                    string5 = null;
                } else {
                    string5 = query.getString(i21);
                    columnIndexOrThrow21 = i21;
                }
                baseAdInfo.setImgUrls(com.hihonor.adsdk.base.dp.a.hnadsc(string5));
                int i22 = columnIndexOrThrow22;
                if (query.isNull(i22)) {
                    columnIndexOrThrow22 = i22;
                    string6 = null;
                } else {
                    columnIndexOrThrow22 = i22;
                    string6 = query.getString(i22);
                }
                baseAdInfo.setVideoUrl(string6);
                int i23 = columnIndexOrThrow23;
                if (query.isNull(i23)) {
                    columnIndexOrThrow23 = i23;
                    string7 = null;
                } else {
                    columnIndexOrThrow23 = i23;
                    string7 = query.getString(i23);
                }
                baseAdInfo.setTitle(string7);
                int i24 = columnIndexOrThrow24;
                if (query.isNull(i24)) {
                    columnIndexOrThrow24 = i24;
                    string8 = null;
                } else {
                    columnIndexOrThrow24 = i24;
                    string8 = query.getString(i24);
                }
                baseAdInfo.setSubTitle(string8);
                int i25 = columnIndexOrThrow25;
                if (query.isNull(i25)) {
                    columnIndexOrThrow25 = i25;
                    string9 = null;
                } else {
                    columnIndexOrThrow25 = i25;
                    string9 = query.getString(i25);
                }
                baseAdInfo.setBrand(string9);
                int i26 = columnIndexOrThrow26;
                if (query.isNull(i26)) {
                    columnIndexOrThrow26 = i26;
                    string10 = null;
                } else {
                    columnIndexOrThrow26 = i26;
                    string10 = query.getString(i26);
                }
                baseAdInfo.setAppName(string10);
                int i27 = columnIndexOrThrow27;
                if (query.isNull(i27)) {
                    columnIndexOrThrow27 = i27;
                    string11 = null;
                } else {
                    columnIndexOrThrow27 = i27;
                    string11 = query.getString(i27);
                }
                baseAdInfo.setHomePage(string11);
                int i28 = columnIndexOrThrow28;
                if (query.isNull(i28)) {
                    columnIndexOrThrow28 = i28;
                    string12 = null;
                } else {
                    columnIndexOrThrow28 = i28;
                    string12 = query.getString(i28);
                }
                baseAdInfo.setAppIntro(string12);
                int i29 = columnIndexOrThrow29;
                if (query.isNull(i29)) {
                    columnIndexOrThrow29 = i29;
                    string13 = null;
                } else {
                    columnIndexOrThrow29 = i29;
                    string13 = query.getString(i29);
                }
                baseAdInfo.setIntroUrl(string13);
                int i30 = columnIndexOrThrow30;
                if (query.isNull(i30)) {
                    columnIndexOrThrow30 = i30;
                    string14 = null;
                } else {
                    columnIndexOrThrow30 = i30;
                    string14 = query.getString(i30);
                }
                baseAdInfo.setAppIconUrl(string14);
                int i31 = columnIndexOrThrow31;
                baseAdInfo.setPkgSizeBytes(query.getLong(i31));
                int i32 = columnIndexOrThrow32;
                baseAdInfo.setInstallPkgType(query.getInt(i32));
                int i33 = columnIndexOrThrow33;
                baseAdInfo.setSubType(query.getInt(i33));
                int i34 = columnIndexOrThrow34;
                baseAdInfo.setPromotionPurpose(query.getInt(i34));
                columnIndexOrThrow34 = i34;
                int i35 = columnIndexOrThrow35;
                baseAdInfo.setAdFlag(query.getInt(i35));
                columnIndexOrThrow35 = i35;
                int i36 = columnIndexOrThrow36;
                baseAdInfo.setCloseFlag(query.getInt(i36));
                int i37 = columnIndexOrThrow37;
                if (query.isNull(i37)) {
                    i4 = i36;
                    string15 = null;
                } else {
                    i4 = i36;
                    string15 = query.getString(i37);
                }
                baseAdInfo.setDeeplinkUrl(string15);
                int i38 = columnIndexOrThrow38;
                if (query.isNull(i38)) {
                    columnIndexOrThrow38 = i38;
                    string16 = null;
                } else {
                    string16 = query.getString(i38);
                    columnIndexOrThrow38 = i38;
                }
                baseAdInfo.setStyle(com.hihonor.adsdk.base.dp.a.hnadsd(string16));
                int i39 = columnIndexOrThrow39;
                baseAdInfo.setMiniProgramType(query.getInt(i39));
                int i40 = columnIndexOrThrow40;
                if (query.isNull(i40)) {
                    i5 = i39;
                    string17 = null;
                } else {
                    i5 = i39;
                    string17 = query.getString(i40);
                }
                baseAdInfo.setMiniProgramId(string17);
                int i41 = columnIndexOrThrow41;
                if (query.isNull(i41)) {
                    columnIndexOrThrow41 = i41;
                    string18 = null;
                } else {
                    columnIndexOrThrow41 = i41;
                    string18 = query.getString(i41);
                }
                baseAdInfo.setMiniProgramPath(string18);
                int i42 = columnIndexOrThrow42;
                if (query.isNull(i42)) {
                    columnIndexOrThrow42 = i42;
                    string19 = null;
                } else {
                    columnIndexOrThrow42 = i42;
                    string19 = query.getString(i42);
                }
                baseAdInfo.setPkgSign(string19);
                int i43 = columnIndexOrThrow43;
                baseAdInfo.setAdSpecTemplateType(query.getInt(i43));
                int i44 = columnIndexOrThrow2;
                int i45 = columnIndexOrThrow44;
                baseAdInfo.setExpirationTime(query.getLong(i45));
                int i46 = columnIndexOrThrow45;
                int i47 = columnIndexOrThrow3;
                baseAdInfo.setResponseTimeMillis(query.getLong(i46));
                int i48 = columnIndexOrThrow46;
                baseAdInfo.setActionType(query.isNull(i48) ? null : query.getString(i48));
                int i49 = columnIndexOrThrow47;
                if (query.isNull(i49)) {
                    i6 = i43;
                    string20 = null;
                } else {
                    i6 = i43;
                    string20 = query.getString(i49);
                }
                baseAdInfo.setActionTips(string20);
                int i50 = columnIndexOrThrow48;
                if (query.isNull(i50)) {
                    columnIndexOrThrow48 = i50;
                    string21 = null;
                } else {
                    columnIndexOrThrow48 = i50;
                    string21 = query.getString(i50);
                }
                baseAdInfo.setTargetTips(string21);
                int i51 = columnIndexOrThrow49;
                baseAdInfo.setImpDuration(query.getInt(i51));
                columnIndexOrThrow49 = i51;
                int i52 = columnIndexOrThrow50;
                baseAdInfo.setBrandFontSize(query.getInt(i52));
                columnIndexOrThrow50 = i52;
                int i53 = columnIndexOrThrow51;
                baseAdInfo.setAdFlagFontSize(query.getInt(i53));
                columnIndexOrThrow51 = i53;
                int i54 = columnIndexOrThrow52;
                baseAdInfo.setSkipFontSize(query.getInt(i54));
                int i55 = columnIndexOrThrow53;
                baseAdInfo.setShakeAngle(query.getDouble(i55));
                int i56 = columnIndexOrThrow54;
                baseAdInfo.setShakeAcc(query.getDouble(i56));
                int i57 = columnIndexOrThrow55;
                baseAdInfo.setShakeDuration(query.getDouble(i57));
                int i58 = columnIndexOrThrow56;
                baseAdInfo.setVideo(com.hihonor.adsdk.base.dp.a.hnadsf(query.isNull(i58) ? null : query.getString(i58)));
                int i59 = columnIndexOrThrow57;
                baseAdInfo.setPkgType(query.getInt(i59));
                int i60 = columnIndexOrThrow58;
                baseAdInfo.setLandingPageType(query.getInt(i60));
                columnIndexOrThrow58 = i60;
                int i61 = columnIndexOrThrow59;
                baseAdInfo.setNewLandingPageType(query.getInt(i61));
                int i62 = columnIndexOrThrow60;
                baseAdInfo.setPrice(query.getLong(i62));
                int i63 = columnIndexOrThrow61;
                baseAdInfo.setForwardInterval(query.getInt(i63));
                int i64 = columnIndexOrThrow62;
                baseAdInfo.setOrientation(query.getInt(i64));
                int i65 = columnIndexOrThrow63;
                baseAdInfo.setCreativeTemplateId(query.getInt(i65));
                columnIndexOrThrow63 = i65;
                int i66 = columnIndexOrThrow64;
                baseAdInfo.setIncentiveFlag(query.getInt(i66));
                int i67 = columnIndexOrThrow65;
                if (query.isNull(i67)) {
                    columnIndexOrThrow65 = i67;
                    string22 = null;
                } else {
                    string22 = query.getString(i67);
                    columnIndexOrThrow65 = i67;
                }
                baseAdInfo.setIncentivePoints(com.hihonor.adsdk.base.dp.a.hnadsa(string22));
                columnIndexOrThrow64 = i66;
                int i68 = columnIndexOrThrow66;
                baseAdInfo.setIsCarousel(query.getInt(i68));
                columnIndexOrThrow66 = i68;
                int i69 = columnIndexOrThrow67;
                baseAdInfo.setDetailPageOpenMode(query.getInt(i69));
                int i70 = columnIndexOrThrow68;
                if (query.isNull(i70)) {
                    columnIndexOrThrow68 = i70;
                    string23 = null;
                } else {
                    columnIndexOrThrow68 = i70;
                    string23 = query.getString(i70);
                }
                baseAdInfo.setChannelInfo(string23);
                int i71 = columnIndexOrThrow69;
                if (query.isNull(i71)) {
                    columnIndexOrThrow69 = i71;
                    string24 = null;
                } else {
                    columnIndexOrThrow69 = i71;
                    string24 = query.getString(i71);
                }
                baseAdInfo.setExtraJson(string24);
                int i72 = columnIndexOrThrow70;
                if (query.isNull(i72)) {
                    columnIndexOrThrow70 = i72;
                    string25 = null;
                } else {
                    columnIndexOrThrow70 = i72;
                    string25 = query.getString(i72);
                }
                baseAdInfo.setSubChannel(string25);
                columnIndexOrThrow67 = i69;
                int i73 = columnIndexOrThrow71;
                baseAdInfo.setDetailType(query.getInt(i73));
                columnIndexOrThrow71 = i73;
                int i74 = columnIndexOrThrow72;
                baseAdInfo.setDownloadType(query.getInt(i74));
                int i75 = columnIndexOrThrow73;
                if (query.isNull(i75)) {
                    columnIndexOrThrow73 = i75;
                    string26 = null;
                } else {
                    columnIndexOrThrow73 = i75;
                    string26 = query.getString(i75);
                }
                baseAdInfo.setPartner(string26);
                int i76 = columnIndexOrThrow74;
                baseAdInfo.setTs(query.getLong(i76));
                int i77 = columnIndexOrThrow75;
                baseAdInfo.setSifSign(query.isNull(i77) ? null : query.getString(i77));
                int i78 = columnIndexOrThrow76;
                if (query.isNull(i78)) {
                    i7 = i76;
                    string27 = null;
                } else {
                    string27 = query.getString(i78);
                    i7 = i76;
                }
                baseAdInfo.setAdPositionSets(com.hihonor.adsdk.base.dp.a.hnadsa(string27));
                columnIndexOrThrow75 = i77;
                int i79 = columnIndexOrThrow77;
                baseAdInfo.setDataType(query.getInt(i79));
                int i80 = columnIndexOrThrow78;
                if (query.isNull(i80)) {
                    i8 = i79;
                    string28 = null;
                } else {
                    i8 = i79;
                    string28 = query.getString(i80);
                }
                baseAdInfo.setButtonText(string28);
                int i81 = columnIndexOrThrow79;
                baseAdInfo.setUninstalleFilter(query.getInt(i81));
                int i82 = columnIndexOrThrow80;
                if (query.isNull(i82)) {
                    i9 = i81;
                    string29 = null;
                } else {
                    string29 = query.getString(i82);
                    i9 = i81;
                }
                baseAdInfo.setDetailPageCtrl(com.hihonor.adsdk.base.dp.a.hnadsb(string29));
                int i83 = columnIndexOrThrow81;
                if (query.isNull(i83)) {
                    i10 = i82;
                    baseAdInfo.wechatExtInfo = null;
                } else {
                    i10 = i82;
                    baseAdInfo.wechatExtInfo = query.getString(i83);
                }
                int i84 = columnIndexOrThrow82;
                if (query.isNull(i84)) {
                    i11 = i83;
                    string30 = null;
                } else {
                    i11 = i83;
                    string30 = query.getString(i84);
                }
                baseAdInfo.setTemplateId(string30);
                arrayList2.add(baseAdInfo);
                columnIndexOrThrow81 = i11;
                columnIndexOrThrow82 = i84;
                arrayList = arrayList2;
                columnIndexOrThrow = i;
                int i85 = i7;
                columnIndexOrThrow76 = i78;
                columnIndexOrThrow13 = i13;
                columnIndexOrThrow16 = i2;
                i12 = i14;
                columnIndexOrThrow20 = i20;
                columnIndexOrThrow31 = i31;
                columnIndexOrThrow32 = i32;
                columnIndexOrThrow33 = i33;
                columnIndexOrThrow44 = i45;
                columnIndexOrThrow46 = i48;
                columnIndexOrThrow54 = i56;
                columnIndexOrThrow57 = i59;
                columnIndexOrThrow3 = i47;
                columnIndexOrThrow45 = i46;
                columnIndexOrThrow52 = i54;
                columnIndexOrThrow53 = i55;
                columnIndexOrThrow56 = i58;
                columnIndexOrThrow2 = i44;
                columnIndexOrThrow43 = i6;
                columnIndexOrThrow47 = i49;
                columnIndexOrThrow55 = i57;
                columnIndexOrThrow59 = i61;
                columnIndexOrThrow60 = i62;
                columnIndexOrThrow61 = i63;
                columnIndexOrThrow62 = i64;
                columnIndexOrThrow72 = i74;
                columnIndexOrThrow74 = i85;
                int i86 = i3;
                columnIndexOrThrow18 = i18;
                columnIndexOrThrow17 = i86;
                int i87 = i4;
                columnIndexOrThrow37 = i37;
                columnIndexOrThrow36 = i87;
                int i88 = i5;
                columnIndexOrThrow40 = i40;
                columnIndexOrThrow39 = i88;
                int i89 = i8;
                columnIndexOrThrow78 = i80;
                columnIndexOrThrow77 = i89;
                int i90 = i9;
                columnIndexOrThrow80 = i10;
                columnIndexOrThrow79 = i90;
            }
            ArrayList arrayList3 = arrayList;
            query.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th2) {
            th = th2;
            query.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    public static List<Class<?>> hnadsa() {
        return Collections.emptyList();
    }
}
