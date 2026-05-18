package com.zjwh.android_wh_physicalfitness.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.Folder;
import com.zjwh.android_wh_physicalfitness.entity.ImageEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class FolderAdapter extends BaseAdapter {
    private Context mContext;
    int mImageSize;
    private LayoutInflater mInflater;
    private List<Folder> mFolders = new ArrayList();
    int lastSelected = 0;

    public class ViewHolder {
        ImageView cover;
        ImageView indicator;
        TextView name;
        TextView path;
        TextView size;

        public ViewHolder(View view) {
            this.cover = (ImageView) view.findViewById(R.id.cover);
            this.name = (TextView) view.findViewById(R.id.name);
            this.path = (TextView) view.findViewById(R.id.path);
            this.size = (TextView) view.findViewById(R.id.size);
            this.indicator = (ImageView) view.findViewById(R.id.indicator);
            view.setTag(this);
        }

        public void bindData(Folder data) {
            if (data == null) {
                return;
            }
            this.name.setText(data.name);
            this.path.setText(data.path);
            List<ImageEntity> list = data.images;
            if (list != null) {
                this.size.setText(String.format(Locale.CHINA, "%d%s", Integer.valueOf(list.size()), FolderAdapter.this.mContext.getResources().getString(R.string.photo_unit)));
            } else {
                this.size.setText("*" + FolderAdapter.this.mContext.getResources().getString(R.string.photo_unit));
            }
            if (data.cover != null) {
                Glide.with(FolderAdapter.this.mContext).load(data.cover.path).placeholder(R.drawable.image_error_ic).centerCrop().into(this.cover);
            } else {
                this.cover.setImageResource(R.drawable.image_error_ic);
            }
        }
    }

    public FolderAdapter(Context context) {
        this.mContext = context;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.mImageSize = this.mContext.getResources().getDimensionPixelOffset(R.dimen.folder_cover_size);
    }

    private int getTotalImageSize() {
        List<Folder> list = this.mFolders;
        int i = 0;
        if (list != null && list.size() > 0) {
            Iterator<Folder> it = this.mFolders.iterator();
            while (it.hasNext()) {
                i += it.next().images.size();
            }
        }
        return i;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mFolders.size() + 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public int getSelectIndex() {
        return this.lastSelected;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            view = this.mInflater.inflate(R.layout.list_item_folder, viewGroup, false);
            viewHolder = new ViewHolder(view);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        if (viewHolder != null) {
            if (i == 0) {
                viewHolder.name.setText(R.string.folder_all);
                viewHolder.path.setText("/sdcard");
                viewHolder.size.setText(String.format(Locale.CHINA, "%d%s", Integer.valueOf(getTotalImageSize()), this.mContext.getResources().getString(R.string.photo_unit)));
                if (this.mFolders.size() > 0) {
                    Folder folder = this.mFolders.get(0);
                    ImageEntity imageEntity = folder.cover;
                    if (imageEntity == null || TextUtils.isEmpty(imageEntity.path)) {
                        Glide.with(view.getContext()).load(Integer.valueOf(R.drawable.image_error_ic)).centerCrop().into(viewHolder.cover);
                    } else {
                        Glide.with(view.getContext()).load(folder.cover.path).error(R.drawable.image_error_ic).centerCrop().into(viewHolder.cover);
                    }
                }
            } else {
                viewHolder.bindData(getItem(i));
            }
            if (this.lastSelected == i) {
                viewHolder.indicator.setVisibility(0);
            } else {
                viewHolder.indicator.setVisibility(4);
            }
        }
        return view;
    }

    public void setData(List<Folder> folders) {
        if (folders == null || folders.size() <= 0) {
            this.mFolders.clear();
        } else {
            this.mFolders = folders;
        }
        notifyDataSetChanged();
    }

    public void setSelectIndex(int i) {
        if (this.lastSelected == i) {
            return;
        }
        this.lastSelected = i;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public Folder getItem(int i) {
        if (i == 0) {
            return null;
        }
        return this.mFolders.get(i - 1);
    }
}
