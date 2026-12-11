package androidx.core.view.autofill;

import android.view.autofill.AutofillId;
import coil.fetch.ContentUriFetcher$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes.dex */
public class AutofillIdCompat {
    private final Object mWrappedObj;

    private AutofillIdCompat(AutofillId autofillId) {
        this.mWrappedObj = autofillId;
    }

    public static AutofillIdCompat toAutofillIdCompat(AutofillId autofillId) {
        return new AutofillIdCompat(autofillId);
    }

    public AutofillId toAutofillId() {
        return ContentUriFetcher$$ExternalSyntheticApiModelOutline0.m205m(this.mWrappedObj);
    }
}
