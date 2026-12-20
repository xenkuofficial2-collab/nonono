package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.Ads_io.File;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Graphics_o0M0spE8d extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ Context AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ x1tKun QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Graphics_o0M0spE8d(Context context, x1tKun x1tkun, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.AAWjF6fH = context;
        this.QVd7WzeM = x1tkun;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        x1tKun x1tkun = this.QVd7WzeM;
        Context context = this.AAWjF6fH;
        switch (i) {
            case 0:
                return new Graphics_o0M0spE8d(context, x1tkun, skjdi, 0);
            default:
                return new Graphics_o0M0spE8d(context, x1tkun, skjdi, 1);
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
        return ((Graphics_o0M0spE8d) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Graphics_Pn2XICq1N pn2XICq1N;
        Object qTFpCLH;
        Bitmap bitmap;
        switch (this.ADIKda) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                AssetMgmt_lT3o2S3jQ lt3o2s3jq = AssetMgmt_lT3o2S3jQ.f6rOkeW;
                Context context = this.AAWjF6fH;
                x1tKun x1tkun = this.QVd7WzeM;
                context.getClass();
                File filesDir = context.getFilesDir();
                filesDir.getClass();
                String AAWjF6fH = AssetMgmt_lT3o2S3jQ.AAWjF6fH(filesDir, x1tkun, 2.75f);
                long j = 0;
                if (AAWjF6fH == null) {
                    return new Xpxkep(0L, 0);
                }
                List nccOKIk2y = EffectDef_ahYTF0COw.nccOKIk2y(AAWjF6fH, AssetMgmt_lT3o2S3jQ.f6rOkeW(filesDir));
                Iterator it = nccOKIk2y.iterator();
                while (it.hasNext()) {
                    j += new File((String) it.next()).length();
                }
                return new Xpxkep(j, nccOKIk2y.size());
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                Context context2 = this.AAWjF6fH;
                String str = this.QVd7WzeM.l844Z;
                context2.getClass();
                str.getClass();
                File f6rOkeW = mPlfdLu.f6rOkeW(context2, str);
                if (f6rOkeW.exists()) {
                    long lastModified = f6rOkeW.lastModified();
                    ZiYF2Xle ziYF2Xle = mPlfdLu.f6rOkeW;
                    synchronized (ziYF2Xle) {
                        pn2XICq1N = (Graphics_Pn2XICq1N) ziYF2Xle.get(str);
                    }
                    if (pn2XICq1N == null || pn2XICq1N.f6rOkeW != lastModified) {
                        try {
                            qTFpCLH = BitmapFactory.decodeFile(f6rOkeW.getPath());
                        } catch (Throwable th) {
                            qTFpCLH = new DataModel_QTFpCLH(th);
                        }
                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                            qTFpCLH = null;
                        }
                        Bitmap bitmap2 = (Bitmap) qTFpCLH;
                        if (bitmap2 != null) {
                            ZiYF2Xle ziYF2Xle2 = mPlfdLu.f6rOkeW;
                            synchronized (ziYF2Xle2) {
                                ziYF2Xle2.put(str, new Graphics_Pn2XICq1N(lastModified, bitmap2));
                                while (true) {
                                    ZiYF2Xle ziYF2Xle3 = mPlfdLu.f6rOkeW;
                                    if (ziYF2Xle3.size() > 32) {
                                        Iterable keySet = ziYF2Xle3.keySet();
                                        keySet.getClass();
                                        String str2 = (String) BVWVeKmIb.fOimT(keySet);
                                        if (str2 != null) {
                                            ziYF2Xle3.remove(str2);
                                        }
                                    }
                                }
                            }
                            bitmap = bitmap2;
                        }
                    } else {
                        bitmap = pn2XICq1N.whjgU;
                    }
                    if (bitmap == null) {
                        return new Graphics_d1CbL(bitmap);
                    }
                    return null;
                }
                ZiYF2Xle ziYF2Xle4 = mPlfdLu.f6rOkeW;
                synchronized (ziYF2Xle4) {
                    ziYF2Xle4.remove(str);
                }
                bitmap = null;
                if (bitmap == null) {
                }
                break;
        }
    }
}
