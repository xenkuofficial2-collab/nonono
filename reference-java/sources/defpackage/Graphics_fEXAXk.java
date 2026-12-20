package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.util.UUID;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class Graphics_fEXAXk extends ml5g8EE implements HZG6iE9 {
    public long AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Context ETXmI;
    public Object K9OlLG;
    public Object LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public Object wZgCypW;
    public Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Graphics_fEXAXk(wrznDVW wrzndvw, Context context, FLGIkr fLGIkr, long j, HZG6iE9 hZG6iE9, Skjdi skjdi) {
        super(2, skjdi);
        this.wZgCypW = wrzndvw;
        this.ETXmI = context;
        this.K9OlLG = fLGIkr;
        this.AAWjF6fH = j;
        this.VqSO4Lt = hZG6iE9;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.VqSO4Lt;
        switch (i) {
            case 0:
                Graphics_fEXAXk fexaxk = new Graphics_fEXAXk((wrznDVW) this.wZgCypW, this.ETXmI, (FLGIkr) this.K9OlLG, this.AAWjF6fH, (HZG6iE9) obj2, skjdi);
                fexaxk.LyrUgTu = obj;
                return fexaxk;
            default:
                return new Graphics_fEXAXk((String) obj2, this.ETXmI, skjdi);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return ((Graphics_fEXAXk) create((zmkw5BaB) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            default:
                return ((Graphics_fEXAXk) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0114  */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CancellationException cancellationException;
        Bitmap bitmap;
        Throwable th;
        N0EFTfx n0EFTfx;
        long j;
        tvAmOQAiJ tvamoqaij;
        N0EFTfx n0EFTfx2;
        int i = this.ADIKda;
        Object obj2 = this.VqSO4Lt;
        cHVQD chvqd = cHVQD.ADIKda;
        File file = null;
        switch (i) {
            case 0:
                zmkw5BaB zmkw5bab = (zmkw5BaB) this.LyrUgTu;
                int i2 = this.QVd7WzeM;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    DataModel_yluye rDKpR1 = Timeline_G5BExk.rDKpR1(this.AAWjF6fH, (HZG6iE9) obj2, (wrznDVW) this.wZgCypW);
                    long longValue = ((Number) rDKpR1.ADIKda).longValue();
                    long longValue2 = ((Number) rDKpR1.AAWjF6fH).longValue();
                    this.LyrUgTu = null;
                    this.yzolvGg = zmkw5bab;
                    this.QVd7WzeM = 1;
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    obj = EffectDef_kpF3wsvz.K54fJgGL(Mw1GEbyG.QVd7WzeM, new dutOXH(this.ETXmI, ((FLGIkr) this.K9OlLG).whjgU, longValue, longValue2 + 1, null), this);
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i2 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zmkw5bab = (zmkw5BaB) this.yzolvGg;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                zmkw5bab.setValue(obj);
                return RHta768t.f6rOkeW;
            default:
                int i3 = this.QVd7WzeM;
                try {
                } catch (CancellationException e) {
                    cancellationException = e;
                    file = this;
                } catch (Exception unused) {
                } catch (OutOfMemoryError unused2) {
                }
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    try {
                        try {
                            File file2 = new File((String) obj2);
                            if (file2.isFile()) {
                                rQxAQQ rqxaqq = rQxAQQ.pCMOplmOO;
                                long length = file2.length();
                                try {
                                    rqxaqq.getClass();
                                    rQxAQQ.f6rOkeW(length, 67108864L, "image bytes");
                                    Bitmap QVd7WzeM = Graphics_yhKfRoIU.QVd7WzeM(file2, 2048);
                                    if (QVd7WzeM != null) {
                                        try {
                                            boolean hasAlpha = QVd7WzeM.hasAlpha();
                                            File file3 = new File(this.ETXmI.getFilesDir(), "modeltex_" + UUID.randomUUID() + "." + (hasAlpha ? "png" : "jpg"));
                                            try {
                                                N0EFTfx yzolvGg = Graphics_yhKfRoIU.yzolvGg(QVd7WzeM);
                                                long ETXmI = Graphics_yhKfRoIU.ETXmI(QVd7WzeM, yzolvGg);
                                                Bitmap ul9uLJUM = hasAlpha ? Graphics_yhKfRoIU.ul9uLJUM(QVd7WzeM, (int) ETXmI) : QVd7WzeM;
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                                    try {
                                                        if (!ul9uLJUM.compress(hasAlpha ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 92, fileOutputStream)) {
                                                            throw new IllegalStateException("Check failed.");
                                                        }
                                                        fileOutputStream.close();
                                                        if (ul9uLJUM != QVd7WzeM) {
                                                            ul9uLJUM.recycle();
                                                        }
                                                        String absolutePath = file3.getAbsolutePath();
                                                        absolutePath.getClass();
                                                        tvAmOQAiJ tvamoqaij2 = new tvAmOQAiJ(33071, 33071, 98, absolutePath, "srgb");
                                                        String absolutePath2 = file3.getAbsolutePath();
                                                        absolutePath2.getClass();
                                                        this.yzolvGg = file3;
                                                        this.LyrUgTu = QVd7WzeM;
                                                        this.wZgCypW = yzolvGg;
                                                        this.K9OlLG = tvamoqaij2;
                                                        this.AAWjF6fH = ETXmI;
                                                        this.QVd7WzeM = 1;
                                                        NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                                                        Object K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(Mw1GEbyG.QVd7WzeM, new Graphics_CmFSidgo(absolutePath2, null, 3), this);
                                                        if (K54fJgGL == chvqd) {
                                                            return chvqd;
                                                        }
                                                        bitmap = QVd7WzeM;
                                                        n0EFTfx = yzolvGg;
                                                        j = ETXmI;
                                                        obj = K54fJgGL;
                                                        tvamoqaij = tvamoqaij2;
                                                        n0EFTfx2 = (N0EFTfx) obj;
                                                        if (n0EFTfx2 == null) {
                                                        }
                                                        IOFdep iOFdep = new IOFdep(tvamoqaij, n0EFTfx, j);
                                                        bitmap.recycle();
                                                        return iOFdep;
                                                    } catch (Throwable th2) {
                                                        try {
                                                            throw th2;
                                                        } catch (Throwable th3) {
                                                            EffectDef_ts0.DeqBrqJkz(fileOutputStream, th2);
                                                            throw th3;
                                                        }
                                                    }
                                                } finally {
                                                }
                                            } catch (Throwable th4) {
                                                bitmap = QVd7WzeM;
                                                th = th4;
                                            }
                                        } catch (Throwable th5) {
                                            bitmap = QVd7WzeM;
                                            th = th5;
                                        }
                                    }
                                } catch (CancellationException e2) {
                                    cancellationException = e2;
                                    if (file == null) {
                                        throw cancellationException;
                                    }
                                    file.delete();
                                    throw cancellationException;
                                }
                            }
                        } catch (CancellationException e3) {
                            cancellationException = e3;
                        }
                    } catch (Exception unused3) {
                        this = 0;
                        if (this != 0) {
                            this.delete();
                        }
                        return null;
                    } catch (OutOfMemoryError unused4) {
                        this = 0;
                        if (this != 0) {
                            this.delete();
                        }
                        return null;
                    }
                    return null;
                }
                if (i3 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = this.AAWjF6fH;
                tvamoqaij = (tvAmOQAiJ) this.K9OlLG;
                n0EFTfx = (N0EFTfx) this.wZgCypW;
                bitmap = (Bitmap) this.LyrUgTu;
                try {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    n0EFTfx2 = (N0EFTfx) obj;
                    if (n0EFTfx2 == null) {
                        n0EFTfx = n0EFTfx2;
                    }
                    IOFdep iOFdep2 = new IOFdep(tvamoqaij, n0EFTfx, j);
                    bitmap.recycle();
                    return iOFdep2;
                } catch (Throwable th6) {
                    th = th6;
                }
                th = th6;
                bitmap.recycle();
                throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Graphics_fEXAXk(String str, Context context, Skjdi skjdi) {
        super(2, skjdi);
        this.VqSO4Lt = str;
        this.ETXmI = context;
    }
}
