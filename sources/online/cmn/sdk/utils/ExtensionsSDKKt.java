package online.cmn.sdk.utils;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import online.cmn.sdk.ui.view_model.GetConfigVM;
import online.cmn.sdk.ui.view_model.check_update.PostCheckUpdateVM;
import online.cmn.sdk.ui.view_model.event_config.GetEventConfigVM;
import online.cmn.sdk.ui.view_model.payment.GetChargeToGameVM;
import online.cmn.sdk.ui.view_model.payment.GetCreateTransVM;
import online.cmn.sdk.ui.view_model.payment.GetDefinePackageVM;
import online.cmn.sdk.ui.view_model.payment.PostIAPTrackVM;
import online.cmn.sdk.ui.view_model.user.PostForgotPasswordVM;
import online.cmn.sdk.ui.view_model.user.PostGetUserByAccessTokenVM;
import online.cmn.sdk.ui.view_model.user.PostLoginFacebookVM;
import online.cmn.sdk.ui.view_model.user.PostLoginGoogleVM;
import online.cmn.sdk.ui.view_model.user.PostLoginQuickDeviceVM;
import online.cmn.sdk.ui.view_model.user.PostLoginVM;
import online.cmn.sdk.ui.view_model.user.PostRegisterVM;
import online.cmn.sdk.ui.view_model.user.PostSyncAccountVM;
import org.koin.androidx.viewmodel.dsl.ModuleExtKt;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.DefinitionFactory;
import org.koin.core.definition.Kind;
import org.koin.core.definition.Options;
import org.koin.core.module.Module;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleKt;

/* JADX INFO: compiled from: ExtensionsSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u001a&\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00072\b\b\u0002\u0010\b\u001a\u00020\t\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\n"}, d2 = {"viewModelModule", "Lorg/koin/core/module/Module;", "getViewModelModule", "()Lorg/koin/core/module/Module;", "debounce", "Landroidx/lifecycle/MediatorLiveData;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/LiveData;", "duration", "", "sdk_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ExtensionsSDKKt {
    private static final Module viewModelModule = ModuleKt.module$default(false, false, new Function1() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ExtensionsSDKKt.viewModelModule$lambda$0((Module) obj);
        }
    }, 3, null);

    public static final Module getViewModelModule() {
        return viewModelModule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit viewModelModule$lambda$0(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionsSDKKt.viewModelModule$lambda$0$0((Scope) obj, (DefinitionParameters) obj2);
            }
        };
        DefinitionFactory definitionFactory = DefinitionFactory.INSTANCE;
        Kind kind = Kind.Factory;
        BeanDefinition beanDefinition = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(PostLoginVM.class));
        beanDefinition.setDefinition(function2);
        beanDefinition.setKind(kind);
        module.declareDefinition(beanDefinition, new Options(false, false, 1, null));
        ModuleExtKt.setIsViewModel(beanDefinition);
        Function2 function3 = new Function2() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionsSDKKt.viewModelModule$lambda$0$1((Scope) obj, (DefinitionParameters) obj2);
            }
        };
        DefinitionFactory definitionFactory2 = DefinitionFactory.INSTANCE;
        Kind kind2 = Kind.Factory;
        BeanDefinition beanDefinition2 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(GetEventConfigVM.class));
        beanDefinition2.setDefinition(function3);
        beanDefinition2.setKind(kind2);
        module.declareDefinition(beanDefinition2, new Options(false, false, 1, null));
        ModuleExtKt.setIsViewModel(beanDefinition2);
        Function2 function4 = new Function2() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionsSDKKt.viewModelModule$lambda$0$2((Scope) obj, (DefinitionParameters) obj2);
            }
        };
        DefinitionFactory definitionFactory3 = DefinitionFactory.INSTANCE;
        Kind kind3 = Kind.Factory;
        BeanDefinition beanDefinition3 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(GetConfigVM.class));
        beanDefinition3.setDefinition(function4);
        beanDefinition3.setKind(kind3);
        module.declareDefinition(beanDefinition3, new Options(false, false, 1, null));
        ModuleExtKt.setIsViewModel(beanDefinition3);
        Function2 function5 = new Function2() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionsSDKKt.viewModelModule$lambda$0$3((Scope) obj, (DefinitionParameters) obj2);
            }
        };
        DefinitionFactory definitionFactory4 = DefinitionFactory.INSTANCE;
        Kind kind4 = Kind.Factory;
        BeanDefinition beanDefinition4 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(PostLoginQuickDeviceVM.class));
        beanDefinition4.setDefinition(function5);
        beanDefinition4.setKind(kind4);
        module.declareDefinition(beanDefinition4, new Options(false, false, 1, null));
        ModuleExtKt.setIsViewModel(beanDefinition4);
        Function2 function6 = new Function2() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionsSDKKt.viewModelModule$lambda$0$4((Scope) obj, (DefinitionParameters) obj2);
            }
        };
        DefinitionFactory definitionFactory5 = DefinitionFactory.INSTANCE;
        Kind kind5 = Kind.Factory;
        BeanDefinition beanDefinition5 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(PostLoginGoogleVM.class));
        beanDefinition5.setDefinition(function6);
        beanDefinition5.setKind(kind5);
        module.declareDefinition(beanDefinition5, new Options(false, false, 1, null));
        ModuleExtKt.setIsViewModel(beanDefinition5);
        Function2 function7 = new Function2() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionsSDKKt.viewModelModule$lambda$0$5((Scope) obj, (DefinitionParameters) obj2);
            }
        };
        DefinitionFactory definitionFactory6 = DefinitionFactory.INSTANCE;
        Kind kind6 = Kind.Factory;
        BeanDefinition beanDefinition6 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(PostLoginFacebookVM.class));
        beanDefinition6.setDefinition(function7);
        beanDefinition6.setKind(kind6);
        module.declareDefinition(beanDefinition6, new Options(false, false, 1, null));
        ModuleExtKt.setIsViewModel(beanDefinition6);
        Function2 function8 = new Function2() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionsSDKKt.viewModelModule$lambda$0$6((Scope) obj, (DefinitionParameters) obj2);
            }
        };
        DefinitionFactory definitionFactory7 = DefinitionFactory.INSTANCE;
        Kind kind7 = Kind.Factory;
        BeanDefinition beanDefinition7 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(PostGetUserByAccessTokenVM.class));
        beanDefinition7.setDefinition(function8);
        beanDefinition7.setKind(kind7);
        module.declareDefinition(beanDefinition7, new Options(false, false, 1, null));
        ModuleExtKt.setIsViewModel(beanDefinition7);
        Function2 function9 = new Function2() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionsSDKKt.viewModelModule$lambda$0$7((Scope) obj, (DefinitionParameters) obj2);
            }
        };
        DefinitionFactory definitionFactory8 = DefinitionFactory.INSTANCE;
        Kind kind8 = Kind.Factory;
        BeanDefinition beanDefinition8 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(PostForgotPasswordVM.class));
        beanDefinition8.setDefinition(function9);
        beanDefinition8.setKind(kind8);
        module.declareDefinition(beanDefinition8, new Options(false, false, 1, null));
        ModuleExtKt.setIsViewModel(beanDefinition8);
        Function2 function10 = new Function2() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionsSDKKt.viewModelModule$lambda$0$8((Scope) obj, (DefinitionParameters) obj2);
            }
        };
        DefinitionFactory definitionFactory9 = DefinitionFactory.INSTANCE;
        Kind kind9 = Kind.Factory;
        BeanDefinition beanDefinition9 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(PostRegisterVM.class));
        beanDefinition9.setDefinition(function10);
        beanDefinition9.setKind(kind9);
        module.declareDefinition(beanDefinition9, new Options(false, false, 1, null));
        ModuleExtKt.setIsViewModel(beanDefinition9);
        Function2 function11 = new Function2() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionsSDKKt.viewModelModule$lambda$0$9((Scope) obj, (DefinitionParameters) obj2);
            }
        };
        DefinitionFactory definitionFactory10 = DefinitionFactory.INSTANCE;
        Kind kind10 = Kind.Factory;
        BeanDefinition beanDefinition10 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(GetDefinePackageVM.class));
        beanDefinition10.setDefinition(function11);
        beanDefinition10.setKind(kind10);
        module.declareDefinition(beanDefinition10, new Options(false, false, 1, null));
        ModuleExtKt.setIsViewModel(beanDefinition10);
        Function2 function12 = new Function2() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionsSDKKt.viewModelModule$lambda$0$10((Scope) obj, (DefinitionParameters) obj2);
            }
        };
        DefinitionFactory definitionFactory11 = DefinitionFactory.INSTANCE;
        Kind kind11 = Kind.Factory;
        BeanDefinition beanDefinition11 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(GetCreateTransVM.class));
        beanDefinition11.setDefinition(function12);
        beanDefinition11.setKind(kind11);
        module.declareDefinition(beanDefinition11, new Options(false, false, 1, null));
        ModuleExtKt.setIsViewModel(beanDefinition11);
        Function2 function13 = new Function2() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionsSDKKt.viewModelModule$lambda$0$11((Scope) obj, (DefinitionParameters) obj2);
            }
        };
        DefinitionFactory definitionFactory12 = DefinitionFactory.INSTANCE;
        Kind kind12 = Kind.Factory;
        BeanDefinition beanDefinition12 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(GetChargeToGameVM.class));
        beanDefinition12.setDefinition(function13);
        beanDefinition12.setKind(kind12);
        module.declareDefinition(beanDefinition12, new Options(false, false, 1, null));
        ModuleExtKt.setIsViewModel(beanDefinition12);
        Function2 function14 = new Function2() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionsSDKKt.viewModelModule$lambda$0$12((Scope) obj, (DefinitionParameters) obj2);
            }
        };
        DefinitionFactory definitionFactory13 = DefinitionFactory.INSTANCE;
        Kind kind13 = Kind.Factory;
        BeanDefinition beanDefinition13 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(PostCheckUpdateVM.class));
        beanDefinition13.setDefinition(function14);
        beanDefinition13.setKind(kind13);
        module.declareDefinition(beanDefinition13, new Options(false, false, 1, null));
        ModuleExtKt.setIsViewModel(beanDefinition13);
        Function2 function15 = new Function2() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionsSDKKt.viewModelModule$lambda$0$13((Scope) obj, (DefinitionParameters) obj2);
            }
        };
        DefinitionFactory definitionFactory14 = DefinitionFactory.INSTANCE;
        Kind kind14 = Kind.Factory;
        BeanDefinition beanDefinition14 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(PostIAPTrackVM.class));
        beanDefinition14.setDefinition(function15);
        beanDefinition14.setKind(kind14);
        module.declareDefinition(beanDefinition14, new Options(false, false, 1, null));
        ModuleExtKt.setIsViewModel(beanDefinition14);
        Function2 function16 = new Function2() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionsSDKKt.viewModelModule$lambda$0$14((Scope) obj, (DefinitionParameters) obj2);
            }
        };
        DefinitionFactory definitionFactory15 = DefinitionFactory.INSTANCE;
        Kind kind15 = Kind.Factory;
        BeanDefinition beanDefinition15 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(PostSyncAccountVM.class));
        beanDefinition15.setDefinition(function16);
        beanDefinition15.setKind(kind15);
        module.declareDefinition(beanDefinition15, new Options(false, false, 1, null));
        ModuleExtKt.setIsViewModel(beanDefinition15);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostLoginVM viewModelModule$lambda$0$0(Scope viewModel, DefinitionParameters it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PostLoginVM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetEventConfigVM viewModelModule$lambda$0$1(Scope viewModel, DefinitionParameters it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GetEventConfigVM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetConfigVM viewModelModule$lambda$0$2(Scope viewModel, DefinitionParameters it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GetConfigVM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostLoginQuickDeviceVM viewModelModule$lambda$0$3(Scope viewModel, DefinitionParameters it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PostLoginQuickDeviceVM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostLoginGoogleVM viewModelModule$lambda$0$4(Scope viewModel, DefinitionParameters it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PostLoginGoogleVM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostLoginFacebookVM viewModelModule$lambda$0$5(Scope viewModel, DefinitionParameters it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PostLoginFacebookVM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostGetUserByAccessTokenVM viewModelModule$lambda$0$6(Scope viewModel, DefinitionParameters it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PostGetUserByAccessTokenVM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostForgotPasswordVM viewModelModule$lambda$0$7(Scope viewModel, DefinitionParameters it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PostForgotPasswordVM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostRegisterVM viewModelModule$lambda$0$8(Scope viewModel, DefinitionParameters it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PostRegisterVM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetDefinePackageVM viewModelModule$lambda$0$9(Scope viewModel, DefinitionParameters it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GetDefinePackageVM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetCreateTransVM viewModelModule$lambda$0$10(Scope viewModel, DefinitionParameters it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GetCreateTransVM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetChargeToGameVM viewModelModule$lambda$0$11(Scope viewModel, DefinitionParameters it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GetChargeToGameVM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostCheckUpdateVM viewModelModule$lambda$0$12(Scope viewModel, DefinitionParameters it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PostCheckUpdateVM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostIAPTrackVM viewModelModule$lambda$0$13(Scope viewModel, DefinitionParameters it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PostIAPTrackVM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostSyncAccountVM viewModelModule$lambda$0$14(Scope viewModel, DefinitionParameters it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PostSyncAccountVM();
    }

    public static final <T> MediatorLiveData<T> debounce(final LiveData<T> liveData, final long j) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        final MediatorLiveData<T> mediatorLiveData = new MediatorLiveData<>();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        mediatorLiveData.addSource(liveData, new ExtensionsSDKKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: online.cmn.sdk.utils.ExtensionsSDKKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExtensionsSDKKt.debounce$lambda$0$0(objectRef, j, mediatorLiveData, liveData, obj);
            }
        }));
        return mediatorLiveData;
    }

    public static /* synthetic */ MediatorLiveData debounce$default(LiveData liveData, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 1000;
        }
        return debounce(liveData, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, kotlinx.coroutines.Job] */
    public static final Unit debounce$lambda$0$0(Ref.ObjectRef objectRef, long j, MediatorLiveData mediatorLiveData, LiveData liveData, Object obj) {
        Job job = (Job) objectRef.element;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        objectRef.element = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ExtensionsSDKKt$debounce$1$1$1(j, mediatorLiveData, liveData, null), 3, null);
        return Unit.INSTANCE;
    }
}
