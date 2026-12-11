package online.cmn.sdk.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.core.BaseRVAdapter;
import online.cmn.sdk.core.BaseViewHolder;
import online.cmn.sdk.data.model.MethodModel;
import online.cmn.sdk.databinding.ItemMtSdkBinding;
import online.cmn.sdk.utils.ImageLoader;

/* JADX INFO: compiled from: AdapterRCVDialog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u001c\u001dB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\u0014\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u001c\u0010\u0018\u001a\u00020\u00192\n\u0010\u001a\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0007H\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lonline/cmn/sdk/ui/adapter/AdapterRCVDialog;", "Lonline/cmn/sdk/core/BaseRVAdapter;", "Lonline/cmn/sdk/data/model/MethodModel;", "Lonline/cmn/sdk/ui/adapter/AdapterRCVDialog$ItemViewHolder;", "context", "Landroid/content/Context;", "idChecked", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/ui/adapter/AdapterRCVDialog$EventRecyclerView;", "<init>", "(Landroid/content/Context;ILonline/cmn/sdk/ui/adapter/AdapterRCVDialog$EventRecyclerView;)V", "getIdChecked", "()I", "setIdChecked", "(I)V", "getListener", "()Lonline/cmn/sdk/ui/adapter/AdapterRCVDialog$EventRecyclerView;", InAppPurchaseConstants.METHOD_SET_LISTENER, "(Lonline/cmn/sdk/ui/adapter/AdapterRCVDialog$EventRecyclerView;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "viewholder", "position", "ItemViewHolder", "EventRecyclerView", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdapterRCVDialog extends BaseRVAdapter<MethodModel, ItemViewHolder> {
    private int idChecked;
    private EventRecyclerView listener;

    /* JADX INFO: compiled from: AdapterRCVDialog.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/ui/adapter/AdapterRCVDialog$EventRecyclerView;", "", "onItemSelected", "", "data", "Lonline/cmn/sdk/data/model/MethodModel;", "position", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface EventRecyclerView {
        void onItemSelected(MethodModel data, int position);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdapterRCVDialog(Context context, int i, EventRecyclerView listener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.idChecked = i;
        this.listener = listener;
    }

    public final int getIdChecked() {
        return this.idChecked;
    }

    public final EventRecyclerView getListener() {
        return this.listener;
    }

    public final void setIdChecked(int i) {
        this.idChecked = i;
    }

    public final void setListener(EventRecyclerView eventRecyclerView) {
        Intrinsics.checkNotNullParameter(eventRecyclerView, "<set-?>");
        this.listener = eventRecyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemMtSdkBinding itemMtSdkBindingInflate = ItemMtSdkBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemMtSdkBindingInflate, "inflate(...)");
        return new ItemViewHolder(this, itemMtSdkBindingInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ItemViewHolder viewholder, int position) {
        Intrinsics.checkNotNullParameter(viewholder, "viewholder");
        viewholder.onBind(position);
    }

    /* JADX INFO: compiled from: AdapterRCVDialog.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0017¨\u0006\n"}, d2 = {"Lonline/cmn/sdk/ui/adapter/AdapterRCVDialog$ItemViewHolder;", "Lonline/cmn/sdk/core/BaseViewHolder;", "Lonline/cmn/sdk/databinding/ItemMtSdkBinding;", "binding", "<init>", "(Lonline/cmn/sdk/ui/adapter/AdapterRCVDialog;Lonline/cmn/sdk/databinding/ItemMtSdkBinding;)V", "onBind", "", "position", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ItemViewHolder extends BaseViewHolder<ItemMtSdkBinding> {
        final /* synthetic */ AdapterRCVDialog this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(final AdapterRCVDialog adapterRCVDialog, ItemMtSdkBinding binding) {
            super(binding);
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = adapterRCVDialog;
            binding.layoutMain.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.adapter.AdapterRCVDialog$ItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AdapterRCVDialog.ItemViewHolder._init_$lambda$0(adapterRCVDialog, this, view);
                }
            });
            binding.rdoButton.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.adapter.AdapterRCVDialog$ItemViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AdapterRCVDialog.ItemViewHolder._init_$lambda$1(adapterRCVDialog, this, view);
                }
            });
        }

        @Override // online.cmn.sdk.core.BaseViewHolder
        public void onBind(int position) {
            MethodModel dataPosition = this.this$0.getDataPosition(position);
            if (dataPosition != null) {
                AdapterRCVDialog adapterRCVDialog = this.this$0;
                getBinding().tvName.setText(dataPosition.getName());
                ImageLoader.Companion companion = ImageLoader.INSTANCE;
                String icon = dataPosition.getIcon();
                ImageView imvMethod = getBinding().imvMethod;
                Intrinsics.checkNotNullExpressionValue(imvMethod, "imvMethod");
                companion.loadImage(icon, imvMethod);
                getBinding().rdoButton.setChecked(dataPosition.getId() == adapterRCVDialog.getIdChecked());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(AdapterRCVDialog adapterRCVDialog, ItemViewHolder itemViewHolder, View view) {
            MethodModel dataPosition = adapterRCVDialog.getDataPosition(itemViewHolder.getAdapterPosition());
            if (dataPosition != null) {
                adapterRCVDialog.setIdChecked(dataPosition.getId());
                adapterRCVDialog.notifyDataSetChanged();
                adapterRCVDialog.getListener().onItemSelected(dataPosition, itemViewHolder.getAdapterPosition());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(AdapterRCVDialog adapterRCVDialog, ItemViewHolder itemViewHolder, View view) {
            MethodModel dataPosition = adapterRCVDialog.getDataPosition(itemViewHolder.getAdapterPosition());
            if (dataPosition != null) {
                adapterRCVDialog.setIdChecked(dataPosition.getId());
                adapterRCVDialog.notifyDataSetChanged();
                adapterRCVDialog.getListener().onItemSelected(dataPosition, itemViewHolder.getAdapterPosition());
            }
        }
    }
}
