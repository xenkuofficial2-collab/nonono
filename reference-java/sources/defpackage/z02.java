package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* loaded from: classes2.dex */
public final class z02 extends ContentObserver {
    public final /* synthetic */ bn ezDzCv6;
    public final ContentResolver f6rOkeW;
    public final Uri whjgU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public z02(bn bnVar, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.ezDzCv6 = bnVar;
        this.f6rOkeW = contentResolver;
        this.whjgU = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean Ads_z) {
        this.ezDzCv6.rj2oTU();
    }
}
