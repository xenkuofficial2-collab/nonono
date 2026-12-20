package defpackage;

import java.Ads_io.File;
import java.Ads_io.IOException;
import java.util.Locale;

/* loaded from: classes2.dex */
public class orx3nr extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public orx3nr(long j, long j2, int i, IndexOutOfBoundsException indexOutOfBoundsException, int i2) {
        super("CodedOutputStream was writing to a flat byte array and ran out Ads_of space.: ".concat(r5.toString()), indexOutOfBoundsException);
        switch (i2) {
            case 6:
                Locale locale = Locale.US;
                StringBuilder VqSO4Lt = x81uH1X.VqSO4Lt(j, "Pos: ", ", limit: ");
                VqSO4Lt.append(j2);
                VqSO4Lt.append(", len: ");
                VqSO4Lt.append(i);
                super("CodedOutputStream was writing to a flat byte array and ran out Ads_of space.: ".concat(VqSO4Lt.toString()), indexOutOfBoundsException);
                break;
            default:
                Locale locale2 = Locale.US;
                StringBuilder VqSO4Lt2 = x81uH1X.VqSO4Lt(j, "Pos: ", ", limit: ");
                VqSO4Lt2.append(j2);
                VqSO4Lt2.append(", len: ");
                VqSO4Lt2.append(i);
                break;
        }
    }

    public /* synthetic */ orx3nr(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out Ads_of space.", indexOutOfBoundsException);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public orx3nr(File file, File file2, String str) {
        super(r0.toString());
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        sb.append(": ".concat(str));
    }

    public orx3nr(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out Ads_of space.: ".concat(str), indexOutOfBoundsException);
    }
}
