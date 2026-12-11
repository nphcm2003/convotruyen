package online.cmn.sdk.ui.main.fragment.main;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.R;
import online.cmn.sdk.data.model.ChargeDirectModel;
import online.cmn.sdk.data.model.MethodModel;
import online.cmn.sdk.data.model.TransactionModel;
import online.cmn.sdk.databinding.FragmentMtSdkBinding;
import online.cmn.sdk.ui.adapter.AdapterRCVDialog;
import online.cmn.sdk.ui.base.BaseFragmentSDK;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;
import online.cmn.sdk.utils.ImageLoader;

/* JADX INFO: compiled from: MtSDKFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u001a\u0010,\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010-\u001a\u00020'H\u0002J\b\u0010.\u001a\u00020'H\u0003J\u0010\u0010/\u001a\u00020'2\u0006\u00100\u001a\u000201H\u0003J\b\u00102\u001a\u00020'H\u0002J:\u00103\u001a\u00020'2\b\b\u0002\u00104\u001a\u00020#2\b\b\u0002\u00105\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u00106\u001a\u00020'H\u0016J\u0012\u00107\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR.\u0010\u001f\u001a\u001c\u0012\u0004\u0012\u00020!\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u00069"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/MtSDKFragment;", "Lonline/cmn/sdk/ui/base/BaseFragmentSDK;", "Lonline/cmn/sdk/databinding/FragmentMtSdkBinding;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "handler", "Landroid/os/Handler;", "adapter", "Lonline/cmn/sdk/ui/adapter/AdapterRCVDialog;", "idChecked", "", "getIdChecked", "()I", "setIdChecked", "(I)V", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "str", "getStr", "setStr", "am", "", "getAm", "()J", "setAm", "(J)V", "bindingInflater", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "getBindingInflater", "()Lkotlin/jvm/functions/Function3;", "initValue", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "initRCV", "init", "initData", "data", "Lonline/cmn/sdk/data/model/TransactionModel;", "initEventClick", "handleResultMt", "isSuccess", NotificationCompat.CATEGORY_MESSAGE, "onDestroyView", "onClick", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MtSDKFragment extends BaseFragmentSDK<FragmentMtSdkBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private AdapterRCVDialog adapter;
    private long am;
    private int idChecked;
    private Handler handler = new Handler(Looper.getMainLooper());
    private String name = "";
    private String str = "";

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initEventClick$lambda$1(View view) {
    }

    public static final /* synthetic */ FragmentMtSdkBinding access$getBinding(MtSDKFragment mtSDKFragment) {
        return mtSDKFragment.getBinding();
    }

    public final int getIdChecked() {
        return this.idChecked;
    }

    public final void setIdChecked(int i) {
        this.idChecked = i;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final String getStr() {
        return this.str;
    }

    public final void setStr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.str = str;
    }

    public final long getAm() {
        return this.am;
    }

    public final void setAm(long j) {
        this.am = j;
    }

    /* JADX INFO: compiled from: MtSDKFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/MtSDKFragment$Companion;", "", "<init>", "()V", "newInstance", "Lonline/cmn/sdk/ui/main/fragment/main/MtSDKFragment;", "data", "Lonline/cmn/sdk/data/model/TransactionModel;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MtSDKFragment newInstance(TransactionModel data) {
            Intrinsics.checkNotNullParameter(data, "data");
            MtSDKFragment mtSDKFragment = new MtSDKFragment();
            Bundle bundle = new Bundle();
            bundle.putString(ConstantSDK.KeyIntent.keyData, new Gson().toJson(data));
            mtSDKFragment.setArguments(bundle);
            return mtSDKFragment;
        }
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public Function3<LayoutInflater, ViewGroup, Boolean, FragmentMtSdkBinding> getBindingInflater() {
        return MtSDKFragment$bindingInflater$1.INSTANCE;
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public void initValue(View view, Bundle savedInstanceState) {
        initRCV();
        init();
        initEventClick();
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (getResources().getConfiguration().orientation == 2) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R.id.layoutMethod);
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.width = (int) (((double) getResources().getDisplayMetrics().widthPixels) * 0.79d);
            constraintLayout.setLayoutParams(layoutParams);
        }
    }

    private final void initRCV() {
        getBinding().recycleView.setLayoutManager(new LinearLayoutManager(getContext()));
        getBinding().recycleView.setHasFixedSize(true);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.adapter = new AdapterRCVDialog(contextRequireContext, this.idChecked, new AdapterRCVDialog.EventRecyclerView() { // from class: online.cmn.sdk.ui.main.fragment.main.MtSDKFragment.initRCV.1
            @Override // online.cmn.sdk.ui.adapter.AdapterRCVDialog.EventRecyclerView
            public void onItemSelected(MethodModel data, int position) {
                Intrinsics.checkNotNullParameter(data, "data");
                MtSDKFragment.this.setIdChecked(data.getId());
                MtSDKFragment.this.setName(data.getName());
                MtSDKFragment.this.setStr(data.getUrl());
                MtSDKFragment.this.setAm(AppFuncSDKKt.removeNonNumeric(data.getAm()));
                MtSDKFragment.access$getBinding(MtSDKFragment.this).tvName.setText("Gói " + AppFuncSDKKt.formatMoney(String.valueOf(MtSDKFragment.this.getAm()), " VNĐ"));
                MtSDKFragment.access$getBinding(MtSDKFragment.this).tvAm.setText(data.getAm());
            }
        });
        RecyclerView recyclerView = getBinding().recycleView;
        AdapterRCVDialog adapterRCVDialog = this.adapter;
        if (adapterRCVDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            adapterRCVDialog = null;
        }
        recyclerView.setAdapter(adapterRCVDialog);
    }

    private final void init() {
        Bundle arguments = getArguments();
        Object objFromJson = new Gson().fromJson(arguments != null ? arguments.getString(ConstantSDK.KeyIntent.keyData) : null, new TypeToken<TransactionModel>() { // from class: online.cmn.sdk.ui.main.fragment.main.MtSDKFragment$init$dataTrans$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        final TransactionModel transactionModel = (TransactionModel) objFromJson;
        initData(transactionModel);
        this.handler.postDelayed(new Runnable() { // from class: online.cmn.sdk.ui.main.fragment.main.MtSDKFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MtSDKFragment.init$lambda$0(transactionModel, this);
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0(TransactionModel transactionModel, MtSDKFragment mtSDKFragment) {
        if (transactionModel.getChDr() != null) {
            mtSDKFragment.getBinding().layoutLoadingMethod.setVisibility(4);
            mtSDKFragment.getBinding().recycleView.setVisibility(0);
        } else {
            String string = mtSDKFragment.getString(R.string.there_was_an_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            handleResultMt$default(mtSDKFragment, false, string, null, null, 0L, 29, null);
        }
    }

    private final void initData(TransactionModel data) {
        String am;
        ApplicationInfo applicationInfo;
        Context context;
        PackageManager packageManager;
        Context context2 = getContext();
        AdapterRCVDialog adapterRCVDialog = null;
        String strCheckNull = AppFuncSDKKt.checkNull(String.valueOf((context2 == null || (applicationInfo = context2.getApplicationInfo()) == null || (context = getContext()) == null || (packageManager = context.getPackageManager()) == null) ? null : packageManager.getApplicationLabel(applicationInfo)));
        ChargeDirectModel chDr = data.getChDr();
        if (chDr != null) {
            Iterator<MethodModel> it = chDr.getMth().iterator();
            while (true) {
                if (!it.hasNext()) {
                    am = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                    break;
                }
                MethodModel next = it.next();
                if (next.getSelected() == 1) {
                    this.idChecked = next.getId();
                    this.name = next.getName();
                    this.str = next.getUrl();
                    AdapterRCVDialog adapterRCVDialog2 = this.adapter;
                    if (adapterRCVDialog2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        adapterRCVDialog2 = null;
                    }
                    adapterRCVDialog2.setIdChecked(next.getId());
                    am = next.getAm();
                    break;
                }
            }
            this.am = AppFuncSDKKt.removeNonNumeric(am);
            ImageLoader.Companion companion = ImageLoader.INSTANCE;
            String ic = chDr.getIc();
            ImageView imvApp = getBinding().imvApp;
            Intrinsics.checkNotNullExpressionValue(imvApp, "imvApp");
            companion.loadImage(ic, imvApp);
            getBinding().tvName.setText("Gói " + AppFuncSDKKt.formatMoney(String.valueOf(this.am), " VNĐ"));
            getBinding().tvAm.setText(am);
            getBinding().tvAppName.setText(strCheckNull);
            AdapterRCVDialog adapterRCVDialog3 = this.adapter;
            if (adapterRCVDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                adapterRCVDialog = adapterRCVDialog3;
            }
            adapterRCVDialog.setData(chDr.getMth());
            return;
        }
        String string = getString(R.string.there_was_an_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        handleResultMt$default(this, false, string, null, null, 0L, 29, null);
    }

    private final void initEventClick() {
        MtSDKFragment mtSDKFragment = this;
        getBinding().imvClose.setOnClickListener(mtSDKFragment);
        getBinding().btnConfirm.setOnClickListener(mtSDKFragment);
        getBinding().layoutClose.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.main.fragment.main.MtSDKFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MtSDKFragment.initEventClick$lambda$0(this.f$0, view);
            }
        });
        getBinding().layoutMethod.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.main.fragment.main.MtSDKFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MtSDKFragment.initEventClick$lambda$1(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initEventClick$lambda$0(MtSDKFragment mtSDKFragment, View view) {
        String string = mtSDKFragment.getString(R.string.payment_has_been_canceled);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        handleResultMt$default(mtSDKFragment, false, string, null, null, 0L, 29, null);
    }

    static /* synthetic */ void handleResultMt$default(MtSDKFragment mtSDKFragment, boolean z, String str, String str2, String str3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        String str4 = (i & 2) != 0 ? "" : str;
        String str5 = (i & 4) != 0 ? "" : str2;
        String str6 = (i & 8) == 0 ? str3 : "";
        if ((i & 16) != 0) {
            j = 0;
        }
        mtSDKFragment.handleResultMt(z, str4, str5, str6, j);
    }

    private final void handleResultMt(boolean isSuccess, String msg, String str, String name, long am) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(ConstantSDK.KeyIntent.keyIsSuccess, isSuccess);
        bundle.putString(ConstantSDK.KeyIntent.keyMessage, msg);
        bundle.putString(ConstantSDK.KeyIntent.keyName, name);
        bundle.putString(ConstantSDK.KeyIntent.keyStr, str);
        bundle.putLong(ConstantSDK.KeyIntent.keyAm, am);
        getParentFragmentManager().setFragmentResult(ConstantSDK.KeyResult.MT_RESULT, bundle);
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.handler.removeCallbacksAndMessages(null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.imvClose;
        if (numValueOf != null && numValueOf.intValue() == i) {
            String string = getString(R.string.payment_has_been_canceled);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            handleResultMt$default(this, false, string, null, null, 0L, 29, null);
            return;
        }
        int i2 = R.id.btnConfirm;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            if (this.idChecked != 0 && AppFuncSDKKt.checkNull(this.str).length() > 0 && AppFuncSDKKt.checkNull(this.name).length() > 0) {
                handleResultMt$default(this, true, null, this.str, this.name, this.am, 2, null);
                return;
            }
            String string2 = getString(R.string.you_have_not_selected_a_payment_method);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string2, false, 2, (Object) null);
        }
    }
}
