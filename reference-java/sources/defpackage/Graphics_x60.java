package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class Graphics_x60 {
    public final Executor ezDzCv6;
    public final ld f6rOkeW;
    public final W5H5um5N whjgU;

    public Graphics_x60(ld ldVar, W5H5um5N w5H5um5N, jq jqVar) {
        this.f6rOkeW = ldVar;
        this.whjgU = w5H5um5N;
        this.ezDzCv6 = jqVar;
    }

    public final Bitmap f6rOkeW(byte[] bArr, double d, boolean Ads_z) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = (int) (d * 160.0d);
        if (!Ads_z) {
            options.inPreferredConfig = Bitmap.Config.RGB_565;
        }
        qc qcVar = PoseTrack_tc.Dcf7y;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            options.inJustDecodeBounds = true;
            whjgU(bArr, options);
            options.inJustDecodeBounds = false;
            int i = options.outWidth * options.outHeight;
            if (i > 0) {
                options.inSampleSize = 1 << ((33 - Integer.numberOfLeadingZeros((i - 1) / ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.YclJE)).intValue())) / 2);
            }
        }
        return whjgU(bArr, options);
    }

    public final Bitmap whjgU(byte[] bArr, BitmapFactory.Options options) {
        this.whjgU.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (decodeByteArray != null) {
            long j = elapsedRealtime2 - elapsedRealtime;
            int width = decodeByteArray.getWidth();
            int height = decodeByteArray.getHeight();
            int allocationByteCount = decodeByteArray.getAllocationByteCount();
            boolean Ads_z = Looper.getMainLooper().getThread() == Thread.currentThread();
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + String.valueOf(width).length() + 20 + String.valueOf(height).length() + 8 + String.valueOf(allocationByteCount).length() + 7 + 15 + String.valueOf(Ads_z).length());
            cJndfciT.O6GpiiET(width, height, "Decoded image w: ", " h:", sb);
            sb.append(" bytes: ");
            sb.append(allocationByteCount);
            sb.append(" time: ");
            sb.append(j);
            sb.append(" on ui thread: ");
            sb.append(Ads_z);
            s90.f6rOkeW(sb.toString());
        }
        return decodeByteArray;
    }
}
