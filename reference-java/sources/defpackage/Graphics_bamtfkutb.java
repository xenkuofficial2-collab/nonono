package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.util.List;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class Graphics_bamtfkutb extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ DataModel_EyVXRY AAWjF6fH;
    public /* synthetic */ Object ADIKda;
    public final /* synthetic */ int ETXmI;
    public final /* synthetic */ long K9OlLG;
    public final /* synthetic */ xIoW1C LyrUgTu;
    public final /* synthetic */ Context QVd7WzeM;
    public final /* synthetic */ long VqSO4Lt;
    public final /* synthetic */ int qLct9R1Ik;
    public final /* synthetic */ File rGxYDgGQl;
    public final /* synthetic */ QMBjA rj2oTU;
    public final /* synthetic */ Timeline_CIEeezFy wZgCypW;
    public final /* synthetic */ int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Graphics_bamtfkutb(DataModel_EyVXRY eyVXRY, Context context, int i, int i2, xIoW1C xiow1c, Timeline_CIEeezFy cIEeezFy, long j, long j2, int i3, QMBjA qMBjA, File file, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = eyVXRY;
        this.QVd7WzeM = context;
        this.ETXmI = i;
        this.yzolvGg = i2;
        this.LyrUgTu = xiow1c;
        this.wZgCypW = cIEeezFy;
        this.K9OlLG = j;
        this.VqSO4Lt = j2;
        this.qLct9R1Ik = i3;
        this.rj2oTU = qMBjA;
        this.rGxYDgGQl = file;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        Graphics_bamtfkutb bamtfkutbVar = new Graphics_bamtfkutb(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, skjdi);
        bamtfkutbVar.ADIKda = obj;
        return bamtfkutbVar;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        Graphics_bamtfkutb bamtfkutbVar = (Graphics_bamtfkutb) create((umLoksz) obj, (Skjdi) obj2);
        RHta768t rHta768t = RHta768t.f6rOkeW;
        bamtfkutbVar.invokeSuspend(rHta768t);
        return rHta768t;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb A[Catch: all -> 0x00d4, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x00d4, blocks: (B:24:0x00b7, B:28:0x00cb, B:41:0x00e2, B:42:0x00e5, B:38:0x00e0, B:26:0x00c1, B:32:0x00d6, B:33:0x00dd), top: B:23:0x00b7, inners: #3, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d6 A[Catch: all -> 0x00de, TRY_ENTER, TryCatch #10 {all -> 0x00de, blocks: (B:26:0x00c1, B:32:0x00d6, B:33:0x00dd), top: B:25:0x00c1, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fa  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Timeline_CIEeezFy cIEeezFy;
        List list;
        Context context;
        Bitmap bitmap;
        umLoksz umloksz;
        Bitmap bitmap2;
        FileOutputStream fileOutputStream;
        QMBjA qMBjA = this.rj2oTU;
        xIoW1C xiow1c = this.LyrUgTu;
        Context context2 = this.QVd7WzeM;
        Timeline_CIEeezFy cIEeezFy2 = this.wZgCypW;
        List list2 = cIEeezFy2.f6rOkeW;
        umLoksz umloksz2 = (umLoksz) this.ADIKda;
        UI_s6jImW7A.rGxYDgGQl(obj);
        this.AAWjF6fH.ADIKda = VideoFileProbe.whjgU();
        try {
            try {
            } catch (Exception e) {
                e = e;
            }
            try {
                list = list2;
                context = context2;
                try {
                    try {
                        try {
                            bitmap = new GLRender_aj514aF(context2, this.ETXmI, this.yzolvGg, xiow1c, 0, null).f6rOkeW(cIEeezFy2, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, qMBjA, new Uu1AN(umloksz2, 5));
                            cIEeezFy = cIEeezFy2;
                        } catch (Exception e2) {
                            e = e2;
                            cIEeezFy = cIEeezFy2;
                            list.getClass();
                            if (!(e instanceof UbWvtI5)) {
                                throw e;
                            }
                            if (UI_s6jImW7A.AAWjF6fH(list)) {
                                throw new UbWvtI5("Puppet mesh could not be rendered on the GPU", e);
                            }
                            if (Timeline_vOY1MgJ.LyrUgTu(list) || UI_s6jImW7A.AAWjF6fH(list)) {
                                throw new j1bB5("3D model GPU render failed", e);
                            }
                            bitmap = null;
                            if (bitmap != null) {
                            }
                            bitmap2 = bitmap;
                            EffectDef_VVuLd.rj2oTU(umloksz);
                            fileOutputStream = new FileOutputStream(this.rGxYDgGQl);
                            if (bitmap2.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        cIEeezFy = cIEeezFy2;
                    }
                } catch (Exception e4) {
                    e = e4;
                    cIEeezFy = cIEeezFy2;
                }
            } catch (Exception e5) {
                e = e5;
                xiow1c = xiow1c;
                cIEeezFy = cIEeezFy2;
                list = list2;
                context = context2;
                list.getClass();
                if (!(e instanceof UbWvtI5)) {
                }
            }
            if (bitmap != null) {
                qMBjA.whjgU(cIEeezFy);
                long j = this.K9OlLG;
                long j2 = this.VqSO4Lt;
                qMBjA.f6rOkeW(0, cIEeezFy, Graphics_yhKfRoIU.RB9Whqf(cIEeezFy, j, xiow1c, j2, null));
                umloksz = umloksz2;
                Graphics_R7s6l r7s6l = new Graphics_R7s6l(context, this.ETXmI, this.yzolvGg, xiow1c, EffectDef_VVuLd.whjgU(umloksz2.wZgCypW()), cIEeezFy.rGxYDgGQl);
                try {
                    r7s6l.f6rOkeW(cIEeezFy);
                    bitmap = r7s6l.ezDzCv6(cIEeezFy, j, j2).copy(Bitmap.Config.ARGB_8888, false);
                } finally {
                    r7s6l.whjgU();
                }
            } else {
                umloksz = umloksz2;
            }
            bitmap2 = bitmap;
            try {
                EffectDef_VVuLd.rj2oTU(umloksz);
                fileOutputStream = new FileOutputStream(this.rGxYDgGQl);
                try {
                    if (bitmap2.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                        throw new IllegalStateException("PNG encode failed");
                    }
                    fileOutputStream.close();
                    bitmap2.recycle();
                    return RHta768t.f6rOkeW;
                } finally {
                }
            } catch (Throwable th) {
                bitmap2.recycle();
                throw th;
            }
        } catch (CancellationException PoseTrack_e6) {
            throw PoseTrack_e6;
        } catch (wNMyfhe2 e7) {
            throw e7;
        }
    }
}
