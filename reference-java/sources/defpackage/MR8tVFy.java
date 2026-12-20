package defpackage;

import android.content.Context;
import com.alluka.keyflawx.export.ExportCodecCompatHelper;
import com.alluka.keyflawx.export.PreExportAudioHelper;
import java.Ads_io.File;
import java.util.List;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class MR8tVFy extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ DataModel_EyVXRY AAWjF6fH;
    public /* synthetic */ Object ADIKda;
    public final /* synthetic */ int ETXmI;
    public final /* synthetic */ Timeline_CIEeezFy K9OlLG;
    public final /* synthetic */ int LjzdkTaiR;
    public final /* synthetic */ xIoW1C LyrUgTu;
    public final /* synthetic */ QMBjA O6GpiiET;
    public final /* synthetic */ Context QVd7WzeM;
    public final /* synthetic */ long VqSO4Lt;
    public final /* synthetic */ int kYyJL6z;
    public final /* synthetic */ int qLct9R1Ik;
    public final /* synthetic */ File rGxYDgGQl;
    public final /* synthetic */ int rj2oTU;
    public final /* synthetic */ dLG4I v1apS;
    public final /* synthetic */ MqzS0vao wZgCypW;
    public final /* synthetic */ int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public MR8tVFy(DataModel_EyVXRY eyVXRY, Context context, int i, int i2, xIoW1C xiow1c, MqzS0vao mqzS0vao, Timeline_CIEeezFy cIEeezFy, long j, int i3, int i4, File file, QMBjA qMBjA, dLG4I dlg4i, int i5, int i6, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = eyVXRY;
        this.QVd7WzeM = context;
        this.ETXmI = i;
        this.yzolvGg = i2;
        this.LyrUgTu = xiow1c;
        this.wZgCypW = mqzS0vao;
        this.K9OlLG = cIEeezFy;
        this.VqSO4Lt = j;
        this.qLct9R1Ik = i3;
        this.rj2oTU = i4;
        this.rGxYDgGQl = file;
        this.O6GpiiET = qMBjA;
        this.v1apS = dlg4i;
        this.LjzdkTaiR = i5;
        this.kYyJL6z = i6;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        MR8tVFy mR8tVFy = new MR8tVFy(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, skjdi);
        mR8tVFy.ADIKda = obj;
        return mR8tVFy;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        MR8tVFy mR8tVFy = (MR8tVFy) create((umLoksz) obj, (Skjdi) obj2);
        RHta768t rHta768t = RHta768t.f6rOkeW;
        mR8tVFy.invokeSuspend(rHta768t);
        return rHta768t;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        List list;
        umLoksz umloksz;
        MqzS0vao mqzS0vao = this.wZgCypW;
        File file = this.rGxYDgGQl;
        Timeline_CIEeezFy cIEeezFy = this.K9OlLG;
        List list2 = cIEeezFy.f6rOkeW;
        umLoksz umloksz2 = (umLoksz) this.ADIKda;
        UI_s6jImW7A.rGxYDgGQl(obj);
        this.AAWjF6fH.ADIKda = VideoFileProbe.whjgU();
        try {
            try {
                GLRender_aj514aF aj514af = new GLRender_aj514aF(this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, mqzS0vao.l844Z, mqzS0vao.pCMOplmOO);
                long j = this.VqSO4Lt;
                try {
                    int i = this.qLct9R1Ik;
                    int i2 = this.rj2oTU;
                    String absolutePath = file.getAbsolutePath();
                    absolutePath.getClass();
                    try {
                        try {
                            try {
                                umloksz = umloksz2;
                                list = list2;
                            } catch (Exception e) {
                                e = e;
                                list = list2;
                                umloksz = umloksz2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            umloksz = umloksz2;
                            list = list2;
                        }
                        try {
                            GLRender_aj514aF.ul9uLJUM(aj514af, cIEeezFy, j, i, i2, absolutePath, this.O6GpiiET, new Uu1AN(umloksz2, 8), this.v1apS, this.LjzdkTaiR, this.kYyJL6z, null, 0, 12288);
                        } catch (Exception e3) {
                            e = e3;
                            list.getClass();
                            if (!(e instanceof UbWvtI5)) {
                                if (!ExportCodecCompatHelper.isEncoderOrMediaException(e)) {
                                    if (UI_s6jImW7A.AAWjF6fH(list)) {
                                        throw new UbWvtI5("Puppet mesh could not be rendered on the GPU", e);
                                    }
                                    if (Timeline_vOY1MgJ.LyrUgTu(list) || UI_s6jImW7A.AAWjF6fH(list)) {
                                        throw new j1bB5("3D model GPU render failed", e);
                                    }
                                    file.delete();
                                    Graphics_R7s6l r7s6l = new Graphics_R7s6l(this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, EffectDef_VVuLd.whjgU(umloksz.wZgCypW()), cIEeezFy.rGxYDgGQl);
                                    String absolutePath2 = file.getAbsolutePath();
                                    absolutePath2.getClass();
                                    int i3 = mqzS0vao.l844Z;
                                    String str = mqzS0vao.pCMOplmOO;
                                    int i4 = this.ETXmI;
                                    int i5 = this.yzolvGg;
                                    int i6 = this.qLct9R1Ik;
                                    GLRender_LGOwEirfL lGOwEirfL = new GLRender_LGOwEirfL(i4, i5, i6, this.rj2oTU, absolutePath2, i3, str, null, i6);
                                    try {
                                        r7s6l.f6rOkeW(cIEeezFy);
                                        int i7 = 0;
                                        while (true) {
                                            int Ads_i8 = this.kYyJL6z;
                                            if (i7 >= Ads_i8) {
                                                break;
                                            }
                                            EffectDef_gFtJR2g0.DeqBrqJkz(umloksz.wZgCypW());
                                            double d = (this.LjzdkTaiR + i7) * 1000.0d;
                                            int UI_i9 = this.qLct9R1Ik;
                                            long floor = (long) Math.floor((d / (UI_i9 >= 1 ? UI_i9 : 1)) + 0.5d);
                                            long j2 = this.VqSO4Lt;
                                            if (floor > j2) {
                                                floor = j2;
                                            }
                                            lGOwEirfL.l844Z((i7 * 1000000) / UI_i9, r7s6l.ezDzCv6(cIEeezFy, floor, j2));
                                            i7++;
                                            this.v1apS.invoke(new Float(i7 / Ads_i8));
                                        }
                                        MediaCodec_GaELp gaELp = (MediaCodec_GaELp) lGOwEirfL.ETXmI;
                                        ExportCodecCompatHelper.signalEndOfStream(gaELp);
                                        gaELp.ezDzCv6(true);
                                        lGOwEirfL.UgSSdblux();
                                        r7s6l.whjgU();
                                        PreExportAudioHelper.muxAudioForPreExport(this.QVd7WzeM, this.K9OlLG, this.VqSO4Lt, this.LjzdkTaiR, this.kYyJL6z, this.qLct9R1Ik, this.rGxYDgGQl);
                                        return RHta768t.f6rOkeW;
                                    } catch (Throwable th) {
                                        lGOwEirfL.UgSSdblux();
                                        r7s6l.whjgU();
                                        throw th;
                                    }
                                }
                                if (ExportCodecCompatHelper.shouldWrapAsEncoderException(e)) {
                                    throw new aE66pd("Encoder/media export failed", e);
                                }
                            }
                            throw e;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        list = list2;
                        umloksz = umloksz2;
                    }
                } catch (Exception e5) {
                    e = e5;
                    umloksz = umloksz2;
                    list = list2;
                }
            } catch (Exception PoseTrack_e6) {
                e = PoseTrack_e6;
                list = list2;
                umloksz = umloksz2;
            }
            PreExportAudioHelper.muxAudioForPreExport(this.QVd7WzeM, this.K9OlLG, this.VqSO4Lt, this.LjzdkTaiR, this.kYyJL6z, this.qLct9R1Ik, this.rGxYDgGQl);
            return RHta768t.f6rOkeW;
        } catch (CancellationException e7) {
            throw e7;
        } catch (wNMyfhe2 e8) {
            throw e8;
        }
    }
}
