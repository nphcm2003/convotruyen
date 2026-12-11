package online.cmn.sdk.core;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseRVAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\b\u0012\u0004\u0012\u0002H\u00030\u0005B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0016J\u0016\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0011J\u0015\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u000f2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0011J\u0006\u0010\u0017\u001a\u00020\u000fJ\u001d\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\rJ\u0016\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rJ\u0016\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0015\u0010 \u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0019\u001a\u00020\r¢\u0006\u0002\u0010!J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011J\b\u0010#\u001a\u00020\u0007H\u0014J\n\u0010$\u001a\u0004\u0018\u00010%H\u0014J\u0012\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020\rH\u0014J/\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020\r2\u0016\u0010)\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020*\"\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0002\u0010+J\"\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u00020\u001fH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lonline/cmn/sdk/core/BaseRVAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "", "VH", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "mContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mData", "", "getItemCount", "", "addDatas", "", "datas", "", "addData", "data", "(Ljava/lang/Object;)V", "setData", "dataList", "clearData", "changeDataPosition", "position", "(ILjava/lang/Object;)V", "addDataPosition", "removeDataPosition", "positionRefresh", "isRefresh", "", "getDataPosition", "(I)Ljava/lang/Object;", "getListData", "getContext", "getResources", "Landroid/content/res/Resources;", "getString", "", "resId", "objects", "", "(I[Ljava/lang/Object;)Ljava/lang/String;", "inflateView", "Landroid/view/View;", "layout", "parent", "Landroid/view/ViewGroup;", "attachToRoot", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseRVAdapter<T, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    private Context mContext;
    private List<T> mData;

    public BaseRVAdapter(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.mData = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<T> list = this.mData;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.mData.size();
    }

    public final void addDatas(List<? extends T> datas) {
        List<? extends T> list = datas;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.mData.addAll(list);
        notifyDataSetChanged();
    }

    public final void addData(T data) {
        if (data != null) {
            this.mData.add(data);
            notifyDataSetChanged();
        }
    }

    public final void setData(List<? extends T> dataList) {
        List<? extends T> list = dataList;
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        this.mData.clear();
        this.mData.addAll(arrayList);
        notifyDataSetChanged();
    }

    public final void clearData() {
        this.mData.clear();
        notifyDataSetChanged();
    }

    public final void changeDataPosition(int position, T data) {
        if (data != null) {
            this.mData.set(position, data);
            notifyItemChanged(position);
        }
    }

    public final void addDataPosition(int position, T data) {
        if (data != null) {
            this.mData.add(position, data);
            notifyDataSetChanged();
        }
    }

    public final void removeDataPosition(int position) {
        this.mData.remove(position);
        notifyItemRemoved(position);
    }

    public final void removeDataPosition(int position, int positionRefresh) {
        this.mData.remove(position);
        notifyItemRemoved(positionRefresh);
    }

    public final void removeDataPosition(int position, boolean isRefresh) {
        this.mData.remove(position);
        if (isRefresh) {
            notifyDataSetChanged();
        } else {
            notifyItemRemoved(position);
        }
    }

    public final T getDataPosition(int position) {
        try {
            List<T> list = this.mData;
            if (list != null && !list.isEmpty() && this.mData.size() > position) {
                return this.mData.get(position);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final List<T> getListData() {
        return this.mData;
    }

    /* JADX INFO: renamed from: getContext, reason: from getter */
    protected Context getMContext() {
        return this.mContext;
    }

    protected Resources getResources() {
        return this.mContext.getResources();
    }

    protected String getString(int resId) {
        return this.mContext.getString(resId);
    }

    protected String getString(int resId, Object... objects) {
        Intrinsics.checkNotNullParameter(objects, "objects");
        return this.mContext.getString(resId, Arrays.copyOf(objects, objects.length));
    }

    public static /* synthetic */ View inflateView$default(BaseRVAdapter baseRVAdapter, int i, ViewGroup viewGroup, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflateView");
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return baseRVAdapter.inflateView(i, viewGroup, z);
    }

    protected View inflateView(int layout, ViewGroup parent, boolean attachToRoot) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.mContext).inflate(layout, parent, attachToRoot);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
