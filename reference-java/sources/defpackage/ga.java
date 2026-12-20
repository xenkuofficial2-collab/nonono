package defpackage;

import android.os.ParcelFileDescriptor;
import java.Ads_io.PushbackInputStream;

/* loaded from: classes2.dex */
public final class ga extends PushbackInputStream {
    public final /* synthetic */ Net_M1A8Hm7 ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public ga(Net_M1A8Hm7 m1A8Hm7, ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream) {
        super(autoCloseInputStream, 1);
        this.ADIKda = m1A8Hm7;
    }

    @Override // java.Ads_io.PushbackInputStream, java.Ads_io.FilterInputStream, java.Ads_io.InputStream, java.Ads_io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        ((JFQRMx) this.ADIKda.ETXmI).pCMOplmOO();
        super.close();
    }
}
