package kotlinx.serialization;

import androidx.exifinterface.media.ExifInterface;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PlatformKt;
import kotlinx.serialization.internal.Platform_commonKt;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleKt;

/* JADX INFO: compiled from: SerializersJvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0007H\u0002¢\u0006\u0002\b\b\u001a/\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\n0\u0001\"\b\b\u0000\u0010\n*\u00020\u0002*\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\fH\u0002¢\u0006\u0002\b\r\u001a\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0007\u001a#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0002\b\u0010¨\u0006\u0011"}, d2 = {"serializer", "Lkotlinx/serialization/KSerializer;", "", "type", "Ljava/lang/reflect/Type;", "genericArraySerializer", "Lkotlinx/serialization/modules/SerializersModule;", "Ljava/lang/reflect/GenericArrayType;", "genericArraySerializer$SerializersKt__SerializersJvmKt", "reflectiveOrContextual", ExifInterface.GPS_DIRECTION_TRUE, "kClass", "Lkotlin/reflect/KClass;", "reflectiveOrContextual$SerializersKt__SerializersJvmKt", "typeSerializer", "Ljava/lang/Class;", "typeSerializer$SerializersKt__SerializersJvmKt", "kotlinx-serialization-core"}, k = 5, mv = {1, 4, 0}, xs = "kotlinx/serialization/SerializersKt")
final /* synthetic */ class SerializersKt__SerializersJvmKt {
    @ExperimentalSerializationApi
    public static final KSerializer<Object> serializer(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return SerializersKt.serializer(SerializersModuleKt.getEmptySerializersModule(), type);
    }

    @ExperimentalSerializationApi
    public static final KSerializer<Object> serializer(SerializersModule serializer, Type type) {
        Intrinsics.checkNotNullParameter(serializer, "$this$serializer");
        Intrinsics.checkNotNullParameter(type, "type");
        if (type instanceof GenericArrayType) {
            return genericArraySerializer$SerializersKt__SerializersJvmKt(serializer, (GenericArrayType) type);
        }
        if (type instanceof Class) {
            return typeSerializer$SerializersKt__SerializersJvmKt(serializer, (Class) type);
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            if (rawType == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<*>");
            }
            Class cls = (Class) rawType;
            Type[] args = parameterizedType.getActualTypeArguments();
            if (List.class.isAssignableFrom(cls)) {
                Type type2 = args[0];
                Intrinsics.checkNotNullExpressionValue(type2, "args[0]");
                KSerializer<Object> kSerializerListSerializer = BuiltinSerializersKt.ListSerializer(SerializersKt.serializer(serializer, type2));
                if (kSerializerListSerializer != null) {
                    return kSerializerListSerializer;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            }
            if (Set.class.isAssignableFrom(cls)) {
                Type type3 = args[0];
                Intrinsics.checkNotNullExpressionValue(type3, "args[0]");
                KSerializer<Object> kSerializerSetSerializer = BuiltinSerializersKt.SetSerializer(SerializersKt.serializer(serializer, type3));
                if (kSerializerSetSerializer != null) {
                    return kSerializerSetSerializer;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            }
            if (Map.class.isAssignableFrom(cls)) {
                Type type4 = args[0];
                Intrinsics.checkNotNullExpressionValue(type4, "args[0]");
                KSerializer<Object> kSerializerSerializer = SerializersKt.serializer(serializer, type4);
                Type type5 = args[1];
                Intrinsics.checkNotNullExpressionValue(type5, "args[1]");
                KSerializer<Object> kSerializerMapSerializer = BuiltinSerializersKt.MapSerializer(kSerializerSerializer, SerializersKt.serializer(serializer, type5));
                if (kSerializerMapSerializer != null) {
                    return kSerializerMapSerializer;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            }
            if (Map.Entry.class.isAssignableFrom(cls)) {
                Type type6 = args[0];
                Intrinsics.checkNotNullExpressionValue(type6, "args[0]");
                KSerializer<Object> kSerializerSerializer2 = SerializersKt.serializer(serializer, type6);
                Type type7 = args[1];
                Intrinsics.checkNotNullExpressionValue(type7, "args[1]");
                KSerializer<Object> kSerializerMapEntrySerializer = BuiltinSerializersKt.MapEntrySerializer(kSerializerSerializer2, SerializersKt.serializer(serializer, type7));
                if (kSerializerMapEntrySerializer != null) {
                    return kSerializerMapEntrySerializer;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            }
            if (Pair.class.isAssignableFrom(cls)) {
                Type type8 = args[0];
                Intrinsics.checkNotNullExpressionValue(type8, "args[0]");
                KSerializer<Object> kSerializerSerializer3 = SerializersKt.serializer(serializer, type8);
                Type type9 = args[1];
                Intrinsics.checkNotNullExpressionValue(type9, "args[1]");
                KSerializer<Object> kSerializerPairSerializer = BuiltinSerializersKt.PairSerializer(kSerializerSerializer3, SerializersKt.serializer(serializer, type9));
                if (kSerializerPairSerializer != null) {
                    return kSerializerPairSerializer;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            }
            if (Triple.class.isAssignableFrom(cls)) {
                Type type10 = args[0];
                Intrinsics.checkNotNullExpressionValue(type10, "args[0]");
                KSerializer<Object> kSerializerSerializer4 = SerializersKt.serializer(serializer, type10);
                Type type11 = args[1];
                Intrinsics.checkNotNullExpressionValue(type11, "args[1]");
                KSerializer<Object> kSerializerSerializer5 = SerializersKt.serializer(serializer, type11);
                Type type12 = args[2];
                Intrinsics.checkNotNullExpressionValue(type12, "args[2]");
                KSerializer<Object> kSerializerTripleSerializer = BuiltinSerializersKt.TripleSerializer(kSerializerSerializer4, kSerializerSerializer5, SerializersKt.serializer(serializer, type12));
                if (kSerializerTripleSerializer != null) {
                    return kSerializerTripleSerializer;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            }
            Intrinsics.checkNotNullExpressionValue(args, "args");
            ArrayList arrayList = new ArrayList(args.length);
            for (Type it : args) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                KSerializer<Object> kSerializerSerializer6 = SerializersKt.serializer(serializer, it);
                if (kSerializerSerializer6 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any?>");
                }
                arrayList.add(kSerializerSerializer6);
            }
            Object[] array = arrayList.toArray(new KSerializer[0]);
            if (array != null) {
                KSerializer[] kSerializerArr = (KSerializer[]) array;
                KSerializer<Object> kSerializerConstructSerializerForGivenTypeArgs = PlatformKt.constructSerializerForGivenTypeArgs(JvmClassMappingKt.getKotlinClass(cls), (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length));
                if (!(kSerializerConstructSerializerForGivenTypeArgs instanceof KSerializer)) {
                    kSerializerConstructSerializerForGivenTypeArgs = null;
                }
                if (kSerializerConstructSerializerForGivenTypeArgs != null) {
                    return kSerializerConstructSerializerForGivenTypeArgs;
                }
                KClass kotlinClass = JvmClassMappingKt.getKotlinClass(cls);
                if (kotlinClass != null) {
                    return reflectiveOrContextual$SerializersKt__SerializersJvmKt(serializer, kotlinClass);
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "type.upperBounds");
            Object objFirst = ArraysKt.first(upperBounds);
            Intrinsics.checkNotNullExpressionValue(objFirst, "type.upperBounds.first()");
            return SerializersKt.serializer(serializer, (Type) objFirst);
        }
        throw new IllegalArgumentException("typeToken should be an instance of Class<?>, GenericArray, ParametrizedType or WildcardType, but actual type is " + type + ' ' + Reflection.getOrCreateKotlinClass(type.getClass()));
    }

    private static final KSerializer<Object> typeSerializer$SerializersKt__SerializersJvmKt(SerializersModule serializersModule, Class<?> cls) {
        if (!cls.isArray()) {
            KClass kotlinClass = JvmClassMappingKt.getKotlinClass(cls);
            if (kotlinClass != null) {
                return reflectiveOrContextual$SerializersKt__SerializersJvmKt(serializersModule, kotlinClass);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        }
        Class<?> componentType = cls.getComponentType();
        Intrinsics.checkNotNullExpressionValue(componentType, "type.componentType");
        KSerializer<Object> kSerializerSerializer = SerializersKt.serializer(serializersModule, componentType);
        KClass kotlinClass2 = JvmClassMappingKt.getKotlinClass(componentType);
        if (kotlinClass2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        }
        KSerializer<Object> kSerializerArraySerializer = BuiltinSerializersKt.ArraySerializer(kotlinClass2, kSerializerSerializer);
        if (kSerializerArraySerializer != null) {
            return kSerializerArraySerializer;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
    }

    private static final KSerializer<Object> genericArraySerializer$SerializersKt__SerializersJvmKt(SerializersModule serializersModule, GenericArrayType genericArrayType) {
        KClass kotlinClass;
        Type eType = genericArrayType.getGenericComponentType();
        if (eType instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) eType).getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "it.upperBounds");
            eType = (Type) ArraysKt.first(upperBounds);
        }
        Intrinsics.checkNotNullExpressionValue(eType, "eType");
        KSerializer<Object> kSerializerSerializer = SerializersKt.serializer(serializersModule, eType);
        if (eType instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) eType).getRawType();
            if (rawType == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<*>");
            }
            kotlinClass = JvmClassMappingKt.getKotlinClass((Class) rawType);
        } else {
            if (!(eType instanceof KClass)) {
                throw new IllegalStateException("unsupported type in GenericArray: " + Reflection.getOrCreateKotlinClass(eType.getClass()));
            }
            kotlinClass = (KClass) eType;
        }
        if (kotlinClass == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        }
        KSerializer<Object> kSerializerArraySerializer = BuiltinSerializersKt.ArraySerializer(kotlinClass, kSerializerSerializer);
        if (kSerializerArraySerializer != null) {
            return kSerializerArraySerializer;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
    }

    private static final <T> KSerializer<T> reflectiveOrContextual$SerializersKt__SerializersJvmKt(SerializersModule serializersModule, KClass<T> kClass) {
        KSerializer<T> kSerializerSerializerOrNull = SerializersKt.serializerOrNull(kClass);
        if (kSerializerSerializerOrNull == null) {
            kSerializerSerializerOrNull = serializersModule.getContextual(kClass);
        }
        if (kSerializerSerializerOrNull != null) {
            return kSerializerSerializerOrNull;
        }
        Platform_commonKt.serializerNotRegistered(kClass);
        throw new KotlinNothingValueException();
    }
}
