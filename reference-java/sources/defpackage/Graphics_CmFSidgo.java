package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import java.Ads_io.File;
import java.util.concurrent.CancellationException;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Graphics_CmFSidgo extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Graphics_CmFSidgo(String str, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.AAWjF6fH = str;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        String str = this.AAWjF6fH;
        switch (i) {
            case 0:
                return new Graphics_CmFSidgo(str, skjdi, 0);
            case 1:
                return new Graphics_CmFSidgo(str, skjdi, 1);
            case 2:
                return new Graphics_CmFSidgo(str, skjdi, 2);
            default:
                return new Graphics_CmFSidgo(str, skjdi, 3);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((Graphics_CmFSidgo) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        BitmapFactory.Options options;
        int i;
        Graphics_Q4i0V2 q4i0V2;
        Bitmap bitmap;
        Bitmap QVd7WzeM;
        r1 = null;
        r1 = null;
        r1 = null;
        Bitmap bitmap2 = null;
        switch (this.ADIKda) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                try {
                    Bitmap u7AVZt5 = EffectDef_vg0.u7AVZt5(Token.CATCH, this.AAWjF6fH);
                    if (u7AVZt5 != null) {
                        return new Graphics_d1CbL(u7AVZt5);
                    }
                    return null;
                } catch (Exception | OutOfMemoryError unused) {
                    return null;
                }
            case 1:
                UI_s6jImW7A.rGxYDgGQl(obj);
                String str = this.AAWjF6fH;
                try {
                    options = new BitmapFactory.Options();
                    i = 1;
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(str, options);
                } catch (Throwable th) {
                    obj2 = new DataModel_QTFpCLH(th);
                }
                while (true) {
                    int i2 = i * 2;
                    if (Math.max(options.outWidth, options.outHeight) / i2 < 1440) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = i;
                        Bitmap decodeFile = BitmapFactory.decodeFile(str, options2);
                        obj2 = decodeFile != null ? new Graphics_d1CbL(decodeFile) : null;
                        return (Graphics_d1CbL) (obj2 instanceof DataModel_QTFpCLH ? null : obj2);
                    }
                    i = i2;
                }
            case 2:
                UI_s6jImW7A.rGxYDgGQl(obj);
                File file = new File(this.AAWjF6fH);
                long lastModified = file.lastModified();
                long length = file.length();
                ZiYF2Xle ziYF2Xle = Graphics_jYbosTTwe.f6rOkeW;
                String str2 = this.AAWjF6fH;
                synchronized (ziYF2Xle) {
                    q4i0V2 = (Graphics_Q4i0V2) ziYF2Xle.get(str2);
                }
                if (q4i0V2 != null && q4i0V2.whjgU == lastModified && q4i0V2.ezDzCv6 == length) {
                    return q4i0V2.f6rOkeW;
                }
                try {
                    String str3 = this.AAWjF6fH;
                    Bitmap u7AVZt52 = EffectDef_vg0.u7AVZt5(256, str3);
                    if (u7AVZt52 != null) {
                        Rect f6rOkeW = Graphics_jYbosTTwe.f6rOkeW(u7AVZt52);
                        if (f6rOkeW == null) {
                            u7AVZt52.recycle();
                        } else {
                            if (Math.max(f6rOkeW.width(), f6rOkeW.height()) < 48) {
                                try {
                                    bitmap = Graphics_jYbosTTwe.ezDzCv6(str3, u7AVZt52, f6rOkeW);
                                } catch (Throwable unused2) {
                                    bitmap = null;
                                }
                                if (bitmap != null) {
                                    u7AVZt52.recycle();
                                    Rect f6rOkeW2 = Graphics_jYbosTTwe.f6rOkeW(bitmap);
                                    if (f6rOkeW2 == null) {
                                        bitmap.recycle();
                                    } else {
                                        bitmap2 = Graphics_jYbosTTwe.whjgU(bitmap, f6rOkeW2);
                                    }
                                }
                            }
                            bitmap2 = Graphics_jYbosTTwe.whjgU(u7AVZt52, f6rOkeW);
                        }
                    }
                } catch (Throwable unused3) {
                }
                Bitmap bitmap3 = bitmap2;
                ZiYF2Xle ziYF2Xle2 = Graphics_jYbosTTwe.f6rOkeW;
                String str4 = this.AAWjF6fH;
                synchronized (ziYF2Xle2) {
                    ziYF2Xle2.put(str4, new Graphics_Q4i0V2(bitmap3, lastModified, length));
                }
                return bitmap3;
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                try {
                    try {
                        File file2 = new File(this.AAWjF6fH);
                        if (!file2.isFile() || (QVd7WzeM = Graphics_yhKfRoIU.QVd7WzeM(file2, 512)) == null) {
                            return null;
                        }
                        try {
                            N0EFTfx yzolvGg = Graphics_yhKfRoIU.yzolvGg(QVd7WzeM);
                            QVd7WzeM.recycle();
                            return yzolvGg;
                        } catch (Throwable th2) {
                            QVd7WzeM.recycle();
                            throw th2;
                        }
                    } catch (CancellationException e) {
                        throw e;
                    }
                } catch (Exception | OutOfMemoryError unused4) {
                    return null;
                }
        }
    }
}
