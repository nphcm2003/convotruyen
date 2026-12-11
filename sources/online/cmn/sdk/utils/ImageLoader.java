package online.cmn.sdk.utils;

import android.net.Uri;
import android.widget.ImageView;
import coil.Coil;
import coil.request.ImageRequest;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.facebook.share.internal.ShareConstants;
import com.facebook.share.internal.ShareInternalUtility;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/utils/ImageLoader;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ImageLoader {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String URL_IMAGE = "";

    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nJ,\u0010\u0011\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0001\u0010\u0012\u001a\u00020\u00102\b\b\u0001\u0010\u0013\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u0011\u001a\u00020\u00072\b\b\u0001\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u0014\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u0011\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u0015\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lonline/cmn/sdk/utils/ImageLoader$Companion;", "", "<init>", "()V", "URL_IMAGE", "", "loadImage", "", "url", "imageView", "Landroid/widget/ImageView;", "loadFile", ShareInternalUtility.STAGING_PARAM, "Ljava/io/File;", "loadDrawable", "drawableImage", "", "load", "defaultImage", "imageError", "loadAvatar", "loadNoCenterCrop", ShareConstants.MEDIA_URI, "Landroid/net/Uri;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void loadImage(String url, ImageView imageView) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            Coil.imageLoader(imageView.getContext()).enqueue(new ImageRequest.Builder(imageView.getContext()).data(url).target(imageView).build());
        }

        public final void loadDrawable(int drawableImage, ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            Coil.imageLoader(imageView.getContext()).enqueue(new ImageRequest.Builder(imageView.getContext()).data(Integer.valueOf(drawableImage)).target(imageView).build());
        }

        public final void load(String url, int defaultImage, int imageError, ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            if (url == null || url.length() == 0) {
                imageView.setImageResource(defaultImage);
                return;
            }
            RequestOptions requestOptions = new RequestOptions().centerCrop().placeholder(defaultImage).error(imageError).diskCacheStrategy(DiskCacheStrategy.RESOURCE).format(DecodeFormat.PREFER_ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(requestOptions, "format(...)");
            Glide.with(imageView.getContext()).asBitmap().apply((BaseRequestOptions<?>) requestOptions).load(url).into(imageView);
        }

        public final void load(int drawableImage, ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            RequestOptions requestOptions = new RequestOptions().centerCrop().diskCacheStrategy(DiskCacheStrategy.RESOURCE).format(DecodeFormat.PREFER_ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(requestOptions, "format(...)");
            Glide.with(imageView.getContext()).asBitmap().apply((BaseRequestOptions<?>) requestOptions).load(Integer.valueOf(drawableImage)).into(imageView);
        }

        public final void loadAvatar(String url, ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            if (url == null || url.length() == 0) {
                return;
            }
            RequestOptions requestOptionsDiskCacheStrategy = new RequestOptions().centerCrop().diskCacheStrategy(DiskCacheStrategy.RESOURCE);
            Intrinsics.checkNotNullExpressionValue(requestOptionsDiskCacheStrategy, "diskCacheStrategy(...)");
            Glide.with(imageView.getContext()).asBitmap().apply((BaseRequestOptions<?>) requestOptionsDiskCacheStrategy).load(url).into(imageView);
        }

        public final void load(String url, ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            if (url == null || url.length() == 0) {
                return;
            }
            RequestOptions requestOptionsDiskCacheStrategy = new RequestOptions().centerCrop().diskCacheStrategy(DiskCacheStrategy.RESOURCE);
            Intrinsics.checkNotNullExpressionValue(requestOptionsDiskCacheStrategy, "diskCacheStrategy(...)");
            Glide.with(imageView.getContext()).asBitmap().apply((BaseRequestOptions<?>) requestOptionsDiskCacheStrategy).load(url).into(imageView);
        }

        public final void loadNoCenterCrop(String url, ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            if (url == null || url.length() == 0) {
                return;
            }
            RequestOptions requestOptionsDiskCacheStrategy = new RequestOptions().diskCacheStrategy(DiskCacheStrategy.RESOURCE);
            Intrinsics.checkNotNullExpressionValue(requestOptionsDiskCacheStrategy, "diskCacheStrategy(...)");
            Glide.with(imageView.getContext()).asBitmap().apply((BaseRequestOptions<?>) requestOptionsDiskCacheStrategy).load(url).into(imageView);
        }

        public final void load(Uri uri, ImageView imageView) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            RequestOptions requestOptionsDiskCacheStrategy = new RequestOptions().centerCrop().diskCacheStrategy(DiskCacheStrategy.RESOURCE);
            Intrinsics.checkNotNullExpressionValue(requestOptionsDiskCacheStrategy, "diskCacheStrategy(...)");
            Glide.with(imageView.getContext()).asBitmap().apply((BaseRequestOptions<?>) requestOptionsDiskCacheStrategy).load(uri).into(imageView);
        }

        public final void loadFile(File file, ImageView imageView) {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            Coil.imageLoader(imageView.getContext()).enqueue(new ImageRequest.Builder(imageView.getContext()).data(file).target(imageView).build());
        }
    }
}
