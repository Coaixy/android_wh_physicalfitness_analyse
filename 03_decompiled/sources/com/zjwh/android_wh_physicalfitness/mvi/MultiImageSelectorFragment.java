package com.zjwh.android_wh_physicalfitness.mvi;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.CursorLoader;
import androidx.loader.content.Loader;
import com.bumptech.glide.Glide;
import com.gtups.sdk.core.ErrorCode;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.FolderAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.ImageGridAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentMultiImageBinding;
import com.zjwh.android_wh_physicalfitness.entity.Folder;
import com.zjwh.android_wh_physicalfitness.entity.ImageEntity;
import com.zjwh.android_wh_physicalfitness.listener.MultiImageSelectorCallback;
import com.zjwh.android_wh_physicalfitness.mvi.MultiImageSelectorFragment;
import com.zjwh.android_wh_physicalfitness.utils.FileUtil;
import com.zjwh.android_wh_physicalfitness.utils.SdkVersionUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 :2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001:B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u0010 \u001a\u0004\u0018\u00010\u00182\u0006\u0010!\u001a\u00020\u001dH\u0002J\b\u0010\"\u001a\u00020\u001fH\u0014J\b\u0010#\u001a\u00020\u001fH\u0014J\u0012\u0010$\u001a\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\"\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0010\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020.H\u0016J\u0010\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020\u001f2\u0006\u00103\u001a\u00020&H\u0016J\u0012\u00104\u001a\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u001a\u00105\u001a\u00020\u001f2\b\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u00020\tH\u0002J\b\u00109\u001a\u00020\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u0017j\b\u0012\u0004\u0012\u00020\u001d`\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/MultiImageSelectorFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentMultiImageBinding;", "()V", "hasFolderGened", "", "mCallback", "Lcom/zjwh/android_wh_physicalfitness/listener/MultiImageSelectorCallback;", "mDesireImageCount", "", "mFolderAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/FolderAdapter;", "mFolderPopupWindow", "Landroidx/appcompat/widget/ListPopupWindow;", "mImageAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ImageGridAdapter;", "mIsShowCamera", "mLoaderCallback", "Landroidx/loader/app/LoaderManager$LoaderCallbacks;", "Landroid/database/Cursor;", "mPopupAnchorView", "Landroid/view/View;", "mResultFolder", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/Folder;", "Lkotlin/collections/ArrayList;", "mTmpFile", "Ljava/io/File;", "resultList", "", "createPopupFolderList", "", "getFolderByPath", "path", "initView", "loadData", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onAttach", "context", "Landroid/content/Context;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onSaveInstanceState", "outState", "onViewStateRestored", "selectImageFromGrid", "image", "Lcom/zjwh/android_wh_physicalfitness/entity/ImageEntity;", "mode", "showCameraAction", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MultiImageSelectorFragment extends BaseFragment<FragmentMultiImageBinding> {

    @NotNull
    public static final String EXTRA_DEFAULT_SELECTED_LIST = "default_result";

    @NotNull
    public static final String EXTRA_SELECT_COUNT = "max_select_count";

    @NotNull
    public static final String EXTRA_SELECT_MODE = "select_count_mode";

    @NotNull
    public static final String EXTRA_SHOW_CAMERA = "show_camera";

    @NotNull
    private static final String KEY_TEMP_FILE = "key_temp_file";
    private static final int LOADER_ALL = 0;
    private static final int LOADER_CATEGORY = 1;
    public static final int MODE_MULTI = 1;
    public static final int MODE_SINGLE = 0;
    private static final int REQUEST_CAMERA = 100;
    private boolean hasFolderGened;

    @Nullable
    private MultiImageSelectorCallback mCallback;
    private int mDesireImageCount;

    @Nullable
    private FolderAdapter mFolderAdapter;

    @Nullable
    private ListPopupWindow mFolderPopupWindow;

    @Nullable
    private ImageGridAdapter mImageAdapter;
    private boolean mIsShowCamera;

    @Nullable
    private View mPopupAnchorView;

    @Nullable
    private File mTmpFile;

    @NotNull
    private ArrayList<String> resultList = new ArrayList<>();

    @NotNull
    private final ArrayList<Folder> mResultFolder = new ArrayList<>();

    @NotNull
    private final LoaderManager.LoaderCallbacks<Cursor> mLoaderCallback = new LoaderManager.LoaderCallbacks<Cursor>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.MultiImageSelectorFragment$mLoaderCallback$1

        @NotNull
        private final String[] IMAGE_PROJECTION = {"_data", "_display_name", "date_added", "mime_type", "_size", "_id"};

        private final boolean fileExist(String path) {
            if (TextUtils.isEmpty(path)) {
                return false;
            }
            return new File(path).exists();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        @NotNull
        public Loader<Cursor> onCreateLoader(int id, @Nullable Bundle args) {
            if (id == 0) {
                FragmentActivity activity = MultiImageSelectorFragment.this.getActivity();
                Intrinsics.checkNotNull(activity);
                Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                String[] strArr = this.IMAGE_PROJECTION;
                String str = strArr[4];
                String str2 = strArr[3];
                return new CursorLoader(activity, uri, strArr, str + ">0 AND " + str2 + "=? OR " + str2 + "=? ", new String[]{"image/jpeg", "image/png"}, this.IMAGE_PROJECTION[2] + " DESC");
            }
            FragmentActivity activity2 = MultiImageSelectorFragment.this.getActivity();
            Intrinsics.checkNotNull(activity2);
            Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            String[] strArr2 = this.IMAGE_PROJECTION;
            String str3 = strArr2[4];
            String str4 = strArr2[0];
            Intrinsics.checkNotNull(args);
            return new CursorLoader(activity2, uri2, strArr2, str3 + ">0 AND " + str4 + " like '%" + args.getString("path") + "%'", null, this.IMAGE_PROJECTION[2] + " DESC");
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(@NotNull Loader<Cursor> loader) {
            Intrinsics.checkNotNullParameter(loader, "loader");
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoadFinished(@NotNull Loader<Cursor> loader, @Nullable Cursor data) {
            ImageEntity imageEntity;
            boolean z;
            ImageGridAdapter imageGridAdapter;
            ArrayList arrayList;
            boolean z2;
            FolderAdapter folderAdapter;
            ArrayList arrayList2;
            ImageGridAdapter imageGridAdapter2;
            ArrayList<String> arrayList3;
            File parentFile;
            Folder folderByPath;
            ArrayList arrayList4;
            Intrinsics.checkNotNullParameter(loader, "loader");
            if (data == null || data.getCount() <= 0) {
                return;
            }
            try {
                ArrayList arrayList5 = new ArrayList();
                data.moveToFirst();
                do {
                    String string = data.getString(data.getColumnIndexOrThrow(this.IMAGE_PROJECTION[0]));
                    String string2 = data.getString(data.getColumnIndexOrThrow(this.IMAGE_PROJECTION[1]));
                    long j = data.getLong(data.getColumnIndexOrThrow(this.IMAGE_PROJECTION[2]));
                    int i = data.getInt(data.getColumnIndexOrThrow(this.IMAGE_PROJECTION[5]));
                    if (SdkVersionUtil.greaterOrEqualQ()) {
                        String uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI.buildUpon().appendPath(String.valueOf(i)).build().toString();
                        Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
                        imageEntity = new ImageEntity(uri, string, string2, j);
                        arrayList5.add(imageEntity);
                    } else {
                        Intrinsics.checkNotNull(string);
                        if (fileExist(string)) {
                            imageEntity = new ImageEntity(string, string, string2, j);
                            arrayList5.add(imageEntity);
                        } else {
                            imageEntity = null;
                        }
                    }
                    z = MultiImageSelectorFragment.this.hasFolderGened;
                    if (!z && (parentFile = new File(string).getParentFile()) != null && parentFile.exists()) {
                        String absolutePath = parentFile.getAbsolutePath();
                        MultiImageSelectorFragment multiImageSelectorFragment = MultiImageSelectorFragment.this;
                        Intrinsics.checkNotNull(absolutePath);
                        folderByPath = multiImageSelectorFragment.getFolderByPath(absolutePath);
                        if (folderByPath == null) {
                            Folder folder = new Folder();
                            folder.name = parentFile.getName();
                            folder.path = absolutePath;
                            folder.cover = imageEntity;
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(imageEntity);
                            folder.images = arrayList6;
                            arrayList4 = MultiImageSelectorFragment.this.mResultFolder;
                            arrayList4.add(folder);
                        } else {
                            folderByPath.images.add(imageEntity);
                        }
                    }
                } while (data.moveToNext());
                imageGridAdapter = MultiImageSelectorFragment.this.mImageAdapter;
                Intrinsics.checkNotNull(imageGridAdapter);
                imageGridAdapter.setData(arrayList5);
                arrayList = MultiImageSelectorFragment.this.resultList;
                if (arrayList.size() > 0) {
                    imageGridAdapter2 = MultiImageSelectorFragment.this.mImageAdapter;
                    Intrinsics.checkNotNull(imageGridAdapter2);
                    arrayList3 = MultiImageSelectorFragment.this.resultList;
                    imageGridAdapter2.setDefaultSelected(arrayList3);
                }
                z2 = MultiImageSelectorFragment.this.hasFolderGened;
                if (z2) {
                    return;
                }
                folderAdapter = MultiImageSelectorFragment.this.mFolderAdapter;
                Intrinsics.checkNotNull(folderAdapter);
                arrayList2 = MultiImageSelectorFragment.this.mResultFolder;
                folderAdapter.setData(arrayList2);
                MultiImageSelectorFragment.this.hasFolderGened = true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    private final void createPopupFolderList() {
        int i = Utils.getScreenSize(getActivity()).x;
        ListPopupWindow listPopupWindow = new ListPopupWindow(requireContext());
        this.mFolderPopupWindow = listPopupWindow;
        Intrinsics.checkNotNull(listPopupWindow);
        listPopupWindow.setBackgroundDrawable(new ColorDrawable(-1));
        ListPopupWindow listPopupWindow2 = this.mFolderPopupWindow;
        Intrinsics.checkNotNull(listPopupWindow2);
        listPopupWindow2.setAdapter(this.mFolderAdapter);
        ListPopupWindow listPopupWindow3 = this.mFolderPopupWindow;
        Intrinsics.checkNotNull(listPopupWindow3);
        listPopupWindow3.setContentWidth(i);
        ListPopupWindow listPopupWindow4 = this.mFolderPopupWindow;
        Intrinsics.checkNotNull(listPopupWindow4);
        listPopupWindow4.setWidth(i);
        ListPopupWindow listPopupWindow5 = this.mFolderPopupWindow;
        Intrinsics.checkNotNull(listPopupWindow5);
        listPopupWindow5.setHeight((int) (r0.y * 0.5625f));
        ListPopupWindow listPopupWindow6 = this.mFolderPopupWindow;
        Intrinsics.checkNotNull(listPopupWindow6);
        listPopupWindow6.setAnchorView(this.mPopupAnchorView);
        ListPopupWindow listPopupWindow7 = this.mFolderPopupWindow;
        Intrinsics.checkNotNull(listPopupWindow7);
        listPopupWindow7.setModal(true);
        ListPopupWindow listPopupWindow8 = this.mFolderPopupWindow;
        Intrinsics.checkNotNull(listPopupWindow8);
        listPopupWindow8.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: dd0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                MultiImageSelectorFragment.createPopupFolderList$lambda$7(MultiImageSelectorFragment.this, adapterView, view, i2, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createPopupFolderList$lambda$7(final MultiImageSelectorFragment this$0, final AdapterView adapterView, View view, final int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FolderAdapter folderAdapter = this$0.mFolderAdapter;
        Intrinsics.checkNotNull(folderAdapter);
        folderAdapter.setSelectIndex(i);
        new Handler().postDelayed(new Runnable() { // from class: cd0
            @Override // java.lang.Runnable
            public final void run() {
                MultiImageSelectorFragment.createPopupFolderList$lambda$7$lambda$6(MultiImageSelectorFragment.this, i, adapterView);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createPopupFolderList$lambda$7$lambda$6(MultiImageSelectorFragment this$0, int i, AdapterView adapterView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ListPopupWindow listPopupWindow = this$0.mFolderPopupWindow;
        Intrinsics.checkNotNull(listPopupWindow);
        listPopupWindow.dismiss();
        if (i == 0) {
            this$0.requireActivity().getSupportLoaderManager().restartLoader(0, null, this$0.mLoaderCallback);
            this$0.getBinding().categoryBtn.setText(R.string.folder_all);
            if (this$0.mIsShowCamera) {
                ImageGridAdapter imageGridAdapter = this$0.mImageAdapter;
                Intrinsics.checkNotNull(imageGridAdapter);
                imageGridAdapter.setShowCamera(true);
            } else {
                ImageGridAdapter imageGridAdapter2 = this$0.mImageAdapter;
                Intrinsics.checkNotNull(imageGridAdapter2);
                imageGridAdapter2.setShowCamera(false);
            }
        } else {
            Object item = adapterView.getAdapter().getItem(i);
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.entity.Folder");
            Folder folder = (Folder) item;
            ImageGridAdapter imageGridAdapter3 = this$0.mImageAdapter;
            Intrinsics.checkNotNull(imageGridAdapter3);
            imageGridAdapter3.setData(folder.images);
            this$0.getBinding().categoryBtn.setText(folder.name);
            if (this$0.resultList.size() > 0) {
                ImageGridAdapter imageGridAdapter4 = this$0.mImageAdapter;
                Intrinsics.checkNotNull(imageGridAdapter4);
                imageGridAdapter4.setDefaultSelected(this$0.resultList);
            }
            ImageGridAdapter imageGridAdapter5 = this$0.mImageAdapter;
            Intrinsics.checkNotNull(imageGridAdapter5);
            imageGridAdapter5.setShowCamera(false);
        }
        this$0.getBinding().grid.smoothScrollToPosition(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Folder getFolderByPath(String path) {
        ArrayList<Folder> arrayList = this.mResultFolder;
        if (arrayList == null) {
            return null;
        }
        Iterator<Folder> it = arrayList.iterator();
        while (it.hasNext()) {
            Folder next = it.next();
            if (TextUtils.equals(next.path, path)) {
                return next;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1$lambda$0(MultiImageSelectorFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.mFolderPopupWindow == null) {
            this$0.createPopupFolderList();
        }
        ListPopupWindow listPopupWindow = this$0.mFolderPopupWindow;
        Intrinsics.checkNotNull(listPopupWindow);
        if (listPopupWindow.isShowing()) {
            ListPopupWindow listPopupWindow2 = this$0.mFolderPopupWindow;
            Intrinsics.checkNotNull(listPopupWindow2);
            listPopupWindow2.dismiss();
            return;
        }
        ListPopupWindow listPopupWindow3 = this$0.mFolderPopupWindow;
        Intrinsics.checkNotNull(listPopupWindow3);
        listPopupWindow3.show();
        FolderAdapter folderAdapter = this$0.mFolderAdapter;
        Intrinsics.checkNotNull(folderAdapter);
        int selectIndex = folderAdapter.getSelectIndex();
        if (selectIndex != 0) {
            selectIndex--;
        }
        ListPopupWindow listPopupWindow4 = this$0.mFolderPopupWindow;
        Intrinsics.checkNotNull(listPopupWindow4);
        ListView listView = listPopupWindow4.getListView();
        Intrinsics.checkNotNull(listView);
        listView.setSelection(selectIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3$lambda$2(MultiImageSelectorFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MultiImageSelectorCallback multiImageSelectorCallback = this$0.mCallback;
        if (multiImageSelectorCallback == null || multiImageSelectorCallback == null) {
            return;
        }
        multiImageSelectorCallback.onMultiImageSelect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5$lambda$4(MultiImageSelectorFragment this$0, int i, AdapterView adapterView, View view, int i2, long j) {
        Adapter adapter;
        Adapter adapter2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ImageGridAdapter imageGridAdapter = this$0.mImageAdapter;
        Intrinsics.checkNotNull(imageGridAdapter);
        Object obj = null;
        if (!imageGridAdapter.isShowCamera()) {
            if (adapterView != null && (adapter = adapterView.getAdapter()) != null) {
                obj = adapter.getItem(i2);
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.entity.ImageEntity");
            this$0.selectImageFromGrid((ImageEntity) obj, i);
            return;
        }
        if (i2 == 0) {
            this$0.showCameraAction();
            return;
        }
        if (adapterView != null && (adapter2 = adapterView.getAdapter()) != null) {
            obj = adapter2.getItem(i2);
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.entity.ImageEntity");
        this$0.selectImageFromGrid((ImageEntity) obj, i);
    }

    private final void selectImageFromGrid(ImageEntity image, int mode) {
        if (image != null) {
            if (mode == 0) {
                MultiImageSelectorCallback multiImageSelectorCallback = this.mCallback;
                if (multiImageSelectorCallback != null) {
                    Intrinsics.checkNotNull(multiImageSelectorCallback);
                    multiImageSelectorCallback.onSingleImageSelected(image);
                    return;
                }
                return;
            }
            if (mode != 1) {
                return;
            }
            if (this.resultList.contains(image.path)) {
                this.resultList.remove(image.path);
                if (this.resultList.size() != 0) {
                    getBinding().preview.setEnabled(true);
                    getBinding().preview.setText(getString(R.string.preview) + "(" + this.resultList.size() + ")");
                } else {
                    getBinding().preview.setEnabled(false);
                    getBinding().preview.setText(R.string.preview);
                }
                MultiImageSelectorCallback multiImageSelectorCallback2 = this.mCallback;
                if (multiImageSelectorCallback2 != null) {
                    Intrinsics.checkNotNull(multiImageSelectorCallback2);
                    multiImageSelectorCallback2.onImageUnselected(image);
                }
            } else {
                if (this.mDesireImageCount == this.resultList.size()) {
                    Toast.makeText(getActivity(), R.string.msg_amount_limit, 0).show();
                    return;
                }
                this.resultList.add(image.path);
                getBinding().preview.setEnabled(true);
                getBinding().preview.setText(getString(R.string.preview) + "(" + this.resultList.size() + ")");
                MultiImageSelectorCallback multiImageSelectorCallback3 = this.mCallback;
                if (multiImageSelectorCallback3 != null) {
                    Intrinsics.checkNotNull(multiImageSelectorCallback3);
                    multiImageSelectorCallback3.onImageSelected(image);
                }
            }
            ImageGridAdapter imageGridAdapter = this.mImageAdapter;
            Intrinsics.checkNotNull(imageGridAdapter);
            imageGridAdapter.select(image);
        }
    }

    private final void showCameraAction() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(requireContext().getPackageManager()) == null) {
            Toast.makeText(getActivity(), R.string.msg_no_camera, 0).show();
            return;
        }
        try {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            this.mTmpFile = FileUtil.createTmpFile(requireContext);
        } catch (IOException e) {
            e.printStackTrace();
        }
        File file = this.mTmpFile;
        if (file != null) {
            Intrinsics.checkNotNull(file);
            if (file.exists()) {
                intent.putExtra("output", Uri.fromFile(this.mTmpFile));
                startActivityForResult(intent, 100);
                return;
            }
        }
        Toast.makeText(getActivity(), "图片错误", 0).show();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        Bundle arguments = getArguments();
        this.mDesireImageCount = arguments != null ? arguments.getInt("max_select_count") : 0;
        Bundle arguments2 = getArguments();
        final int i = arguments2 != null ? arguments2.getInt("select_count_mode") : 0;
        if (i == 1) {
            Bundle arguments3 = getArguments();
            ArrayList<String> stringArrayList = arguments3 != null ? arguments3.getStringArrayList(EXTRA_DEFAULT_SELECTED_LIST) : null;
            if (stringArrayList != null && stringArrayList.size() > 0) {
                this.resultList = stringArrayList;
            }
        }
        Bundle arguments4 = getArguments();
        this.mIsShowCamera = arguments4 != null ? arguments4.getBoolean("show_camera", true) : true;
        ImageGridAdapter imageGridAdapter = new ImageGridAdapter(getActivity(), this.mIsShowCamera, 3);
        this.mImageAdapter = imageGridAdapter;
        Intrinsics.checkNotNull(imageGridAdapter);
        imageGridAdapter.showSelectIndicator(i == 1);
        this.mPopupAnchorView = getBinding().footer;
        Button button = getBinding().categoryBtn;
        button.setOnClickListener(new View.OnClickListener() { // from class: zc0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiImageSelectorFragment.initView$lambda$1$lambda$0(MultiImageSelectorFragment.this, view);
            }
        });
        button.setText(R.string.folder_all);
        Button button2 = getBinding().preview;
        button2.setVisibility(i == 1 ? 0 : 8);
        if (this.resultList.size() <= 0) {
            button2.setText(R.string.preview);
            button2.setEnabled(false);
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: ad0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiImageSelectorFragment.initView$lambda$3$lambda$2(MultiImageSelectorFragment.this, view);
            }
        });
        GridView gridView = getBinding().grid;
        gridView.setAdapter((ListAdapter) this.mImageAdapter);
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: bd0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                MultiImageSelectorFragment.initView$lambda$5$lambda$4(MultiImageSelectorFragment.this, i, adapterView, view, i2, j);
            }
        });
        gridView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.MultiImageSelectorFragment$initView$3$2
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(@Nullable AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(@Nullable AbsListView view, int scrollState) {
                if (!MultiImageSelectorFragment.this.isAdded() || MultiImageSelectorFragment.this.isDetached()) {
                    return;
                }
                if (scrollState == 2) {
                    Intrinsics.checkNotNull(view);
                    Glide.with(view.getContext()).pauseRequests();
                } else {
                    Intrinsics.checkNotNull(view);
                    Glide.with(view.getContext()).resumeRequests();
                }
            }
        });
        this.mFolderAdapter = new FolderAdapter(getBaseActivity());
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        requireActivity().getSupportLoaderManager().initLoader(0, null, this.mLoaderCallback);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        MultiImageSelectorCallback multiImageSelectorCallback;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 100) {
            return;
        }
        if (resultCode == -1) {
            if (this.mTmpFile == null || (multiImageSelectorCallback = this.mCallback) == null) {
                return;
            }
            Intrinsics.checkNotNull(multiImageSelectorCallback);
            File file = this.mTmpFile;
            Intrinsics.checkNotNull(file);
            multiImageSelectorCallback.onCameraShot(file);
            return;
        }
        while (true) {
            File file2 = this.mTmpFile;
            if (file2 == null) {
                return;
            }
            Intrinsics.checkNotNull(file2);
            if (!file2.exists()) {
                return;
            }
            File file3 = this.mTmpFile;
            Intrinsics.checkNotNull(file3);
            if (file3.delete()) {
                this.mTmpFile = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            this.mCallback = (MultiImageSelectorCallback) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException("The Activity must implement MultiImageSelectorFragment.Callback interface...");
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        ListPopupWindow listPopupWindow = this.mFolderPopupWindow;
        if (listPopupWindow != null) {
            Intrinsics.checkNotNull(listPopupWindow);
            if (listPopupWindow.isShowing()) {
                ListPopupWindow listPopupWindow2 = this.mFolderPopupWindow;
                Intrinsics.checkNotNull(listPopupWindow2);
                listPopupWindow2.dismiss();
            }
        }
        super.onConfigurationChanged(newConfig);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putSerializable(KEY_TEMP_FILE, this.mTmpFile);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(@Nullable Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        if (savedInstanceState != null) {
            this.mTmpFile = (File) savedInstanceState.getSerializable(KEY_TEMP_FILE);
        }
    }
}
