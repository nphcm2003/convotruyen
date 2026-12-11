package online.cmn.sdk.ui.main.fragment.main;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.viewpager.widget.ViewPager;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import online.cmn.sdk.R;
import online.cmn.sdk.data.manager.SessionManagerSDK;
import online.cmn.sdk.data.manager.WebViewManager;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.DataEventButtonModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.data.model.data_api.DataEventConfigPostAPI;
import online.cmn.sdk.data.model.data_api.DataGetUserByAccessTokenPostAPI;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ResourceKt;
import online.cmn.sdk.data.network.utils_network.ServiceResponse;
import online.cmn.sdk.databinding.FragmentEventBinding;
import online.cmn.sdk.ui.SDKManager;
import online.cmn.sdk.ui.adapter.ViewPagerAdapter;
import online.cmn.sdk.ui.base.BaseFragmentSDK;
import online.cmn.sdk.ui.main.activity.MainSDKActivity;
import online.cmn.sdk.ui.main.fragment.TabEventSDKFragment;
import online.cmn.sdk.ui.view_model.event_config.GetEventConfigVM;
import online.cmn.sdk.ui.view_model.user.PostGetUserByAccessTokenVM;
import online.cmn.sdk.ui.views.ButtonCustomView;
import online.cmn.sdk.ui.views.NonSwipeViewPager;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.AppMessage;
import online.cmn.sdk.utils.ConstantSDK;
import online.cmn.sdk.utils.DateTimeUtilsSDK;
import online.cmn.sdk.utils.HashUtilsSDK;
import online.cmn.sdk.utils.internet.NetworkUtils;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: compiled from: EventSDKFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u001cH\u0002J\b\u0010\"\u001a\u00020\u001cH\u0002J\b\u0010#\u001a\u00020\u001cH\u0002J\b\u0010$\u001a\u00020\u001cH\u0002J\u001a\u0010%\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010(\u001a\u00020\bJ\u0010\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020+H\u0002J\u0014\u0010,\u001a\u00020\u001c2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+H\u0002J\u0010\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020/H\u0002J\u0010\u00100\u001a\u00020\u001c2\u0006\u00101\u001a\u00020\bH\u0002J\u0010\u00102\u001a\u00020\u001c2\u0006\u00101\u001a\u00020\bH\u0002J \u00103\u001a\u00020\u001c2\u0006\u00104\u001a\u00020/2\u0006\u00105\u001a\u00020/2\b\u0010*\u001a\u0004\u0018\u000106R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R.\u0010\u0014\u001a\u001c\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u00068"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/EventSDKFragment;", "Lonline/cmn/sdk/ui/base/BaseFragmentSDK;", "Lonline/cmn/sdk/databinding/FragmentEventBinding;", "<init>", "()V", "viewPagerAdapter", "Lonline/cmn/sdk/ui/adapter/ViewPagerAdapter;", "userIdOld", "", "postGetUserByAccessTokenVM", "Lonline/cmn/sdk/ui/view_model/user/PostGetUserByAccessTokenVM;", "getPostGetUserByAccessTokenVM", "()Lonline/cmn/sdk/ui/view_model/user/PostGetUserByAccessTokenVM;", "postGetUserByAccessTokenVM$delegate", "Lkotlin/Lazy;", "getEventConfigVM", "Lonline/cmn/sdk/ui/view_model/event_config/GetEventConfigVM;", "getGetEventConfigVM", "()Lonline/cmn/sdk/ui/view_model/event_config/GetEventConfigVM;", "getEventConfigVM$delegate", "bindingInflater", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "getBindingInflater", "()Lkotlin/jvm/functions/Function3;", "initValue", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "init", "initAPI", "callAPIRefreshUser", "callApiGetEventConfig", "setConfigApp", "config", "Lonline/cmn/sdk/data/model/ConfigModel;", "typeGetConfig", "initViewPager", "data", "Lonline/cmn/sdk/data/model/DataEventButtonModel;", "initListenerViews", "refreshTab", "position", "", "handleClickButtonEvent", "url", "openLinkInBrowser", "handleResult", "requestCode", "resultCode", "Landroid/content/Intent;", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EventSDKFragment extends BaseFragmentSDK<FragmentEventBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int REQUEST_CODE_REFRESH_ACCESS_TOKEN = 2102;

    /* JADX INFO: renamed from: getEventConfigVM$delegate, reason: from kotlin metadata */
    private final Lazy getEventConfigVM;

    /* JADX INFO: renamed from: postGetUserByAccessTokenVM$delegate, reason: from kotlin metadata */
    private final Lazy postGetUserByAccessTokenVM;
    private String userIdOld = "";
    private ViewPagerAdapter viewPagerAdapter;

    private final void init() {
    }

    public EventSDKFragment() {
        final EventSDKFragment eventSDKFragment = this;
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.postGetUserByAccessTokenVM = LazyKt.lazy(new Function0<PostGetUserByAccessTokenVM>() { // from class: online.cmn.sdk.ui.main.fragment.main.EventSDKFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.user.PostGetUserByAccessTokenVM] */
            @Override // kotlin.jvm.functions.Function0
            public final PostGetUserByAccessTokenVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(eventSDKFragment, Reflection.getOrCreateKotlinClass(PostGetUserByAccessTokenVM.class), qualifier, b);
            }
        });
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.getEventConfigVM = LazyKt.lazy(new Function0<GetEventConfigVM>() { // from class: online.cmn.sdk.ui.main.fragment.main.EventSDKFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.event_config.GetEventConfigVM] */
            @Override // kotlin.jvm.functions.Function0
            public final GetEventConfigVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(eventSDKFragment, Reflection.getOrCreateKotlinClass(GetEventConfigVM.class), b2, b3);
            }
        });
    }

    private final PostGetUserByAccessTokenVM getPostGetUserByAccessTokenVM() {
        return (PostGetUserByAccessTokenVM) this.postGetUserByAccessTokenVM.getValue();
    }

    private final GetEventConfigVM getGetEventConfigVM() {
        return (GetEventConfigVM) this.getEventConfigVM.getValue();
    }

    /* JADX INFO: compiled from: EventSDKFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/EventSDKFragment$Companion;", "", "<init>", "()V", "REQUEST_CODE_REFRESH_ACCESS_TOKEN", "", "newInstance", "Lonline/cmn/sdk/ui/main/fragment/main/EventSDKFragment;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EventSDKFragment newInstance() {
            EventSDKFragment eventSDKFragment = new EventSDKFragment();
            eventSDKFragment.setArguments(new Bundle());
            return eventSDKFragment;
        }
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public Function3<LayoutInflater, ViewGroup, Boolean, FragmentEventBinding> getBindingInflater() {
        return EventSDKFragment$bindingInflater$1.INSTANCE;
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public void initValue(View view, Bundle savedInstanceState) {
        init();
        initAPI();
        initListenerViews$default(this, null, 1, null);
        ConfigModel config = getMainSDKActivity().getConfig();
        if (config != null) {
            setConfigApp(config, MainSDKActivity.TYPE_GET_CONFIG_INIT);
        }
    }

    private final void initAPI() {
        EventSDKFragment eventSDKFragment = this;
        getPostGetUserByAccessTokenVM().getResponse().observe(eventSDKFragment, new Observer() { // from class: online.cmn.sdk.ui.main.fragment.main.EventSDKFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EventSDKFragment.initAPI$lambda$0(this.f$0, (Resource) obj);
            }
        });
        getGetEventConfigVM().getResponse().observe(eventSDKFragment, new Observer() { // from class: online.cmn.sdk.ui.main.fragment.main.EventSDKFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EventSDKFragment.initAPI$lambda$1(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$0(final EventSDKFragment eventSDKFragment, Resource resource) {
        switch (resource.getStatus()) {
            case 90:
                eventSDKFragment.callApiGetEventConfig();
                eventSDKFragment.hideLoading();
                break;
            case 91:
                eventSDKFragment.showLoading();
                break;
            case 92:
                eventSDKFragment.hideLoading();
                AppMessage.ShowMessageConfirm showMessageConfirm = new AppMessage.ShowMessageConfirm(eventSDKFragment.getMainSDKActivity(), null, null, null, null, null, 62, null);
                String string = eventSDKFragment.getString(R.string.notification);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                showMessageConfirm.setTitle(string);
                String string2 = eventSDKFragment.getString(R.string.access_token_expired_request_login);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                showMessageConfirm.setMessage(string2);
                showMessageConfirm.setListener(new AppMessage.EventMessage() { // from class: online.cmn.sdk.ui.main.fragment.main.EventSDKFragment$initAPI$1$1$1
                    @Override // online.cmn.sdk.utils.AppMessage.EventMessage
                    public void onClickCancel() {
                        AppMessage.EventMessage.CC.$default$onClickCancel(this);
                        this.this$0.getMainSDKActivity().closeScreen();
                        this.this$0.getMainSDKActivity().finish();
                    }

                    @Override // online.cmn.sdk.utils.AppMessage.EventMessage
                    public void onClickConfirm() {
                        AppMessage.EventMessage.CC.$default$onClickConfirm(this);
                        EventSDKFragment eventSDKFragment2 = this.this$0;
                        UserModel user = eventSDKFragment2.getMainSDKActivity().getUserManager().getUser();
                        eventSDKFragment2.userIdOld = AppFuncSDKKt.checkNull(user != null ? user.getUserId() : null);
                        this.this$0.getMainSDKActivity().getUserManager().logout();
                        MainSDKActivity.INSTANCE.startMainSDKActivityRefreshUserEvent(this.this$0.getMainSDKActivity(), ConstantSDK.KeyScreen.keyScreenLogin, true);
                    }
                });
                showMessageConfirm.show();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$1(final EventSDKFragment eventSDKFragment, Resource resource) {
        switch (resource.getStatus()) {
            case 90:
                Intrinsics.checkNotNull(resource);
                ResourceKt.getResponse(resource, new Function1() { // from class: online.cmn.sdk.ui.main.fragment.main.EventSDKFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EventSDKFragment.initAPI$lambda$1$0(this.f$0, (ServiceResponse) obj);
                    }
                }, new Function0() { // from class: online.cmn.sdk.ui.main.fragment.main.EventSDKFragment$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EventSDKFragment.initAPI$lambda$1$1(this.f$0);
                    }
                });
                eventSDKFragment.hideLoading();
                break;
            case 91:
                eventSDKFragment.showLoading();
                break;
            case 92:
                eventSDKFragment.hideLoading();
                AppFuncSDKKt.toast$default((Fragment) eventSDKFragment, resource.getMessage(), false, 2, (Object) null);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$1$0(EventSDKFragment eventSDKFragment, ServiceResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        eventSDKFragment.initListenerViews((DataEventButtonModel) response.getData());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$1$1(EventSDKFragment eventSDKFragment) {
        EventSDKFragment eventSDKFragment2 = eventSDKFragment;
        String string = eventSDKFragment.getString(R.string.there_was_an_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppFuncSDKKt.toast$default((Fragment) eventSDKFragment2, string, false, 2, (Object) null);
        return Unit.INSTANCE;
    }

    private final void callAPIRefreshUser() {
        UserModel user;
        Context context = getContext();
        if (context == null || (user = getMainSDKActivity().getUserManager().getUser()) == null || !getMainSDKActivity().getUserManager().isLogged()) {
            return;
        }
        ConfigModel config = getMainSDKActivity().getConfig();
        if (config != null) {
            String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
            String myDeviceId = AppFuncSDKKt.getMyDeviceId(context);
            String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
            String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
            String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
            String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
            String str = config.getDomainApi() + "/" + config.getUrlGetUserToken();
            String string = getString(R.string.APP_KEY);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (getPostGetUserByAccessTokenVM().callAPI(new DataGetUserByAccessTokenPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string, user.getAccessToken(), myDeviceId, null, AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeGetUser(context, user.getAccessToken(), timeToNumber), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode(), 256, null)) != null) {
                return;
            }
        }
        getMainSDKActivity().getConfigApp("type-get-config-refresh-user");
        Unit unit = Unit.INSTANCE;
    }

    private final void callApiGetEventConfig() {
        Context context = getContext();
        if (context != null) {
            if (NetworkUtils.INSTANCE.isNetworkConnected(context)) {
                try {
                    UserModel user = getMainSDKActivity().getUserManager().getUser();
                    if (user != null) {
                        showLoading();
                        String string = getString(R.string.APP_KEY);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        getGetEventConfigVM().callAPI(new DataEventConfigPostAPI(string, AppFuncSDKKt.getMyDeviceId(context), "android", user.getAccessToken()));
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    Unit unit = Unit.INSTANCE;
                    return;
                }
            }
            String string2 = getString(R.string.not_connect_internet);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string2, false, 2, (Object) null);
        }
    }

    public static /* synthetic */ void setConfigApp$default(EventSDKFragment eventSDKFragment, ConfigModel configModel, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        eventSDKFragment.setConfigApp(configModel, str);
    }

    public final void setConfigApp(ConfigModel config, String typeGetConfig) {
        Intrinsics.checkNotNullParameter(typeGetConfig, "typeGetConfig");
        if (config != null) {
            if (Intrinsics.areEqual(typeGetConfig, "type-get-config-refresh-user")) {
                callAPIRefreshUser();
            } else if (Intrinsics.areEqual(typeGetConfig, MainSDKActivity.TYPE_GET_CONFIG_INIT)) {
                callAPIRefreshUser();
            }
        }
    }

    private final void initViewPager(DataEventButtonModel data) {
        ViewPagerAdapter viewPagerAdapter = new ViewPagerAdapter(getChildFragmentManager());
        this.viewPagerAdapter = viewPagerAdapter;
        viewPagerAdapter.addFrag(TabEventSDKFragment.INSTANCE.newInstance(data.getNotifications().getLink(), data.getNotifications().getSetBrowser()), data.getNotifications().getText());
        ViewPagerAdapter viewPagerAdapter2 = this.viewPagerAdapter;
        ViewPagerAdapter viewPagerAdapter3 = null;
        if (viewPagerAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerAdapter");
            viewPagerAdapter2 = null;
        }
        viewPagerAdapter2.addFrag(TabEventSDKFragment.INSTANCE.newInstance(data.getEvents().getLink(), data.getEvents().getSetBrowser()), data.getEvents().getText());
        ViewPagerAdapter viewPagerAdapter4 = this.viewPagerAdapter;
        if (viewPagerAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerAdapter");
            viewPagerAdapter4 = null;
        }
        viewPagerAdapter4.addFrag(TabEventSDKFragment.INSTANCE.newInstance(data.getKul().getLink(), data.getKul().getSetBrowser()), data.getKul().getText());
        ViewPagerAdapter viewPagerAdapter5 = this.viewPagerAdapter;
        if (viewPagerAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerAdapter");
            viewPagerAdapter5 = null;
        }
        viewPagerAdapter5.addFrag(TabEventSDKFragment.INSTANCE.newInstance(data.getVip().getLink(), data.getVip().getSetBrowser()), data.getVip().getText());
        NonSwipeViewPager nonSwipeViewPager = getBinding().viewPager;
        ViewPagerAdapter viewPagerAdapter6 = this.viewPagerAdapter;
        if (viewPagerAdapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerAdapter");
        } else {
            viewPagerAdapter3 = viewPagerAdapter6;
        }
        nonSwipeViewPager.setAdapter(viewPagerAdapter3);
        getBinding().viewPager.setOffscreenPageLimit(3);
        getBinding().tabBarCustomView.setViewPager(getBinding().viewPager);
    }

    static /* synthetic */ void initListenerViews$default(EventSDKFragment eventSDKFragment, DataEventButtonModel dataEventButtonModel, int i, Object obj) {
        if ((i & 1) != 0) {
            dataEventButtonModel = null;
        }
        eventSDKFragment.initListenerViews(dataEventButtonModel);
    }

    private final void initListenerViews(DataEventButtonModel data) {
        getMainSDKActivity().getAnalyticsAppManager().setEventShowEvent();
        getMainSDKActivity().hideShowScreen(true);
        getBinding().imgClose.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.main.fragment.main.EventSDKFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EventSDKFragment.initListenerViews$lambda$0(this.f$0, view);
            }
        });
        if (data != null) {
            initViewPager(data);
            getBinding().tabBarCustomView.setCustomTab(data);
            getBinding().btnLinkToWebView.setCustomButton(data);
        }
        getBinding().viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: online.cmn.sdk.ui.main.fragment.main.EventSDKFragment.initListenerViews.3
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                try {
                    EventSDKFragment.this.refreshTab(position);
                } catch (Exception e) {
                    Log.e(ConstantSDK.LOG_TAG_ERROR, "onPageSelected: " + e);
                }
            }
        });
        getBinding().btnLinkToWebView.setListener(new ButtonCustomView.EventClickButton() { // from class: online.cmn.sdk.ui.main.fragment.main.EventSDKFragment.initListenerViews.4
            @Override // online.cmn.sdk.ui.views.ButtonCustomView.EventClickButton
            public void onClickButtonOne(String link, String setBrowser) {
                Intrinsics.checkNotNullParameter(link, "link");
                Intrinsics.checkNotNullParameter(setBrowser, "setBrowser");
                EventSDKFragment.this.handleClickButtonEvent(link);
            }

            @Override // online.cmn.sdk.ui.views.ButtonCustomView.EventClickButton
            public void onClickButtonTwo(String link, String setBrowser) {
                Intrinsics.checkNotNullParameter(link, "link");
                Intrinsics.checkNotNullParameter(setBrowser, "setBrowser");
                EventSDKFragment.this.handleClickButtonEvent(link);
            }

            @Override // online.cmn.sdk.ui.views.ButtonCustomView.EventClickButton
            public void onClickButtonThree(String link, String setBrowser) {
                Intrinsics.checkNotNullParameter(link, "link");
                Intrinsics.checkNotNullParameter(setBrowser, "setBrowser");
                EventSDKFragment.this.handleClickButtonEvent(link);
            }

            @Override // online.cmn.sdk.ui.views.ButtonCustomView.EventClickButton
            public void onClickButtonFour(String link, String setBrowser) {
                Intrinsics.checkNotNullParameter(link, "link");
                Intrinsics.checkNotNullParameter(setBrowser, "setBrowser");
                EventSDKFragment.this.handleClickButtonEvent(link);
            }

            @Override // online.cmn.sdk.ui.views.ButtonCustomView.EventClickButton
            public void onClickButtonFive(String link, String setBrowser) {
                Intrinsics.checkNotNullParameter(link, "link");
                Intrinsics.checkNotNullParameter(setBrowser, "setBrowser");
                EventSDKFragment.this.handleClickButtonEvent(link);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListenerViews$lambda$0(EventSDKFragment eventSDKFragment, View view) {
        eventSDKFragment.getMainSDKActivity().closeScreen();
        eventSDKFragment.getMainSDKActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshTab(int position) {
        ViewPagerAdapter viewPagerAdapter = this.viewPagerAdapter;
        if (viewPagerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerAdapter");
            viewPagerAdapter = null;
        }
        Fragment item = viewPagerAdapter.getItem(position);
        TabEventSDKFragment tabEventSDKFragment = item instanceof TabEventSDKFragment ? (TabEventSDKFragment) item : null;
        if (tabEventSDKFragment != null) {
            tabEventSDKFragment.init();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleClickButtonEvent(String url) {
        UserModel user = getMainSDKActivity().getUserManager().getUser();
        Context context = getContext();
        if (context == null || user == null) {
            return;
        }
        String mergedUrl = WebViewManager.INSTANCE.getMergedUrl(context, url, user.getAccessToken());
        if (WebViewManager.INSTANCE.isSpecialLink(url)) {
            mergedUrl = WebViewManager.INSTANCE.cleanUrl(url);
        }
        openLinkInBrowser(mergedUrl);
    }

    private final void openLinkInBrowser(String url) {
        EventSDKFragment eventSDKFragment = this;
        if (WebViewManager.INSTANCE.isTelURL(url)) {
            url = WebViewManager.INSTANCE.cleanTelUrl(url);
        }
        AppFuncSDKKt.navigateToUrl(eventSDKFragment, url);
    }

    public final void handleResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 2102 && resultCode == -1 && data != null && data.getBooleanExtra(ConstantSDK.KeyIntent.keyIsRefreshUserEvent, false)) {
            UserModel user = getMainSDKActivity().getUserManager().getUser();
            String strCheckNull = AppFuncSDKKt.checkNull(user != null ? user.getUserId() : null);
            if (Intrinsics.areEqual(this.userIdOld, strCheckNull) && strCheckNull.length() > 0) {
                callAPIRefreshUser();
                return;
            }
            String string = getString(R.string.account_invalid_please_login_again_to_continue);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string, false, 2, (Object) null);
            getMainSDKActivity().getUserManager().logout();
            MainSDKActivity.INSTANCE.startMainSDKActivityRefreshUserEvent(getMainSDKActivity(), ConstantSDK.KeyScreen.keyScreenLogin, true);
        }
    }
}
