package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class p32 {
    public static final /* synthetic */ int AAWjF6fH = 0;
    public final zz1 ADIKda;
    public Looper HFMOOd6dn;
    public bn UgSSdblux;
    public kc0 ezDzCv6;
    public final Context f6rOkeW;
    public u02 l844Z;
    public Context pCMOplmOO;
    public Timeline_t78RT ul9uLJUM;
    public final UI_c30 whjgU;

    static {
        PoseTrack_RG1xsfDXV.wG8XtF(iz1.QVd7WzeM);
    }

    public /* synthetic */ p32(UI_SfPYoFu sfPYoFu) {
        Context context = (Context) sfPYoFu.AAWjF6fH;
        this.f6rOkeW = context;
        zz1 zz1Var = (zz1) sfPYoFu.ETXmI;
        zz1Var.getClass();
        this.ADIKda = zz1Var;
        this.l844Z = (u02) sfPYoFu.QVd7WzeM;
        this.whjgU = context == null ? null : new UI_c30(14, this);
        this.ul9uLJUM = Timeline_t78RT.nccOKIk2y;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001a, code lost:
    
        if (r0 != r1) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final n32 ezDzCv6(r12 r12Var) {
        Context context;
        Context createDeviceContext;
        int deviceId;
        try {
            int i = r12Var.UgSSdblux;
            int i2 = r12Var.HFMOOd6dn;
            Context context2 = null;
            if (i2 != -1 && (context = this.f6rOkeW) != null && Build.VERSION.SDK_INT >= 34) {
                Context context3 = this.pCMOplmOO;
                if (context3 != null) {
                    deviceId = context3.getDeviceId();
                }
                createDeviceContext = context.createDeviceContext(i2);
                this.pCMOplmOO = createDeviceContext;
                context2 = this.pCMOplmOO;
                i = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(r12Var.l844Z.f6rOkeW()).setAudioFormat(new AudioFormat.Builder().setSampleRate(r12Var.whjgU).setChannelMask(r12Var.ezDzCv6).setEncoding(r12Var.f6rOkeW).build()).setTransferMode(1).setBufferSizeInBytes(r12Var.ul9uLJUM).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(false);
            }
            if (i3 >= 34 && context2 != null) {
                sessionId.setContext(context2);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new n32(build, r12Var, this.whjgU, this.ul9uLJUM);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new o12();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new o12(e);
        }
    }

    public final m12 f6rOkeW(k12 k12Var) {
        g12 g12Var;
        int i;
        boolean booleanValue;
        int i2;
        boolean isOffloadedPlaybackSupported;
        int playbackOffloadSupport;
        int directPlaybackSupport;
        ul9uLJUM(k12Var);
        i42 i42Var = k12Var.f6rOkeW;
        kz kzVar = k12Var.whjgU;
        zz1 zz1Var = this.ADIKda;
        zz1Var.getClass();
        i42Var.getClass();
        String str = i42Var.wZgCypW;
        kzVar.getClass();
        int i3 = Build.VERSION.SDK_INT;
        int i4 = 2;
        if (i3 < 29 || (i = i42Var.IexGxNR) == -1) {
            g12Var = g12.ul9uLJUM;
        } else {
            Context context = (Context) zz1Var.ADIKda;
            Boolean bool = (Boolean) zz1Var.AAWjF6fH;
            if (bool != null) {
                booleanValue = bool.booleanValue();
            } else {
                if (context != null) {
                    String parameters = EffectDef_lr.vm8bbaTX(context).getParameters("offloadVariableRateSupported");
                    zz1Var.AAWjF6fH = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                } else {
                    zz1Var.AAWjF6fH = Boolean.FALSE;
                }
                booleanValue = ((Boolean) zz1Var.AAWjF6fH).booleanValue();
            }
            str.getClass();
            int HFMOOd6dn = n.HFMOOd6dn(str, i42Var.QVd7WzeM);
            if (HFMOOd6dn != 0) {
                switch (HFMOOd6dn) {
                    case 2:
                    case 3:
                        i2 = 3;
                        break;
                    case 4:
                    case 5:
                    case 6:
                        i2 = 21;
                        break;
                    case 7:
                    case 8:
                        i2 = 23;
                        break;
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        i2 = 28;
                        break;
                    case 13:
                    case 19:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    default:
                        i2 = Integer.MAX_VALUE;
                        break;
                    case 14:
                        i2 = 25;
                        break;
                    case 20:
                        i2 = 30;
                        break;
                    case 21:
                    case 22:
                        i2 = 31;
                        break;
                    case Token.NEW /* 30 */:
                    case Token.DELPROP /* 31 */:
                        i2 = 34;
                        break;
                }
                if (i3 >= i2) {
                    int i5 = i42Var.Nz1TwXGk;
                    if (i5 == -1) {
                        i5 = to0.l844Z(i42Var.j8bBm6Bc);
                    }
                    if (i5 != 0) {
                        try {
                            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i5).setEncoding(HFMOOd6dn).build();
                            if (i3 >= 33) {
                                directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, kzVar.f6rOkeW());
                                if ((directPlaybackSupport & 1) == 0) {
                                    g12Var = g12.ul9uLJUM;
                                } else {
                                    boolean Ads_z = (directPlaybackSupport & 3) == 3;
                                    cl5Ig7uSJ cl5ig7usj = new cl5Ig7uSJ();
                                    cl5ig7usj.f6rOkeW = true;
                                    cl5ig7usj.whjgU = Ads_z;
                                    cl5ig7usj.ezDzCv6 = booleanValue;
                                    g12Var = cl5ig7usj.f6rOkeW();
                                }
                            } else if (i3 >= 31) {
                                playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, kzVar.f6rOkeW());
                                if (playbackOffloadSupport == 0) {
                                    g12Var = g12.ul9uLJUM;
                                } else {
                                    cl5Ig7uSJ cl5ig7usj2 = new cl5Ig7uSJ();
                                    boolean z2 = i3 > 32 && playbackOffloadSupport == 2;
                                    cl5ig7usj2.f6rOkeW = true;
                                    cl5ig7usj2.whjgU = z2;
                                    cl5ig7usj2.ezDzCv6 = booleanValue;
                                    g12Var = cl5ig7usj2.f6rOkeW();
                                }
                            } else {
                                isOffloadedPlaybackSupported = AudioManager.isOffloadedPlaybackSupported(build, kzVar.f6rOkeW());
                                if (isOffloadedPlaybackSupported) {
                                    cl5Ig7uSJ cl5ig7usj3 = new cl5Ig7uSJ();
                                    cl5ig7usj3.f6rOkeW = true;
                                    cl5ig7usj3.ezDzCv6 = booleanValue;
                                    g12Var = cl5ig7usj3.f6rOkeW();
                                } else {
                                    g12Var = g12.ul9uLJUM;
                                }
                            }
                        } catch (IllegalArgumentException unused) {
                            g12Var = g12.ul9uLJUM;
                        }
                    } else {
                        g12Var = g12.ul9uLJUM;
                    }
                }
            }
            g12Var = g12.ul9uLJUM;
        }
        l12 l12Var = new l12();
        if (!Objects.equals(str, "audio/raw") ? this.l844Z.whjgU(i42Var, kzVar) == null : i42Var.BeCsUfuE != 2) {
            i4 = 0;
        }
        l12Var.ul9uLJUM = i4;
        l12Var.f6rOkeW = g12Var.f6rOkeW;
        l12Var.whjgU = g12Var.whjgU;
        l12Var.ezDzCv6 = g12Var.ezDzCv6;
        return l12Var.f6rOkeW();
    }

    public final void l844Z() {
        if (this.f6rOkeW == null) {
            return;
        }
        Looper myLooper = Looper.myLooper();
        Looper looper = this.HFMOOd6dn;
        boolean Ads_z = true;
        if (looper != null && looper != myLooper) {
            Ads_z = false;
        }
        String name = looper == null ? "null" : looper.getThread().getName();
        String name2 = myLooper != null ? myLooper.getThread().getName() : "null";
        if (Ads_z) {
            this.HFMOOd6dn = myLooper;
        } else {
            Analytics_xd5R7wH.UgSSdblux(PoseTrack_uoUWWh.LjzdkTaiR("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }

    public final void ul9uLJUM(k12 k12Var) {
        Context context;
        u02 f6rOkeW;
        AudioDeviceInfo audioDeviceInfo = k12Var.ezDzCv6;
        kz kzVar = k12Var.whjgU;
        l844Z();
        bn bnVar = this.UgSSdblux;
        if (bnVar == null && (context = this.f6rOkeW) != null) {
            bn bnVar2 = new bn(context, new Billing_jm(21, this), kzVar, audioDeviceInfo);
            this.UgSSdblux = bnVar2;
            if (bnVar2.ADIKda) {
                f6rOkeW = (u02) bnVar2.VqSO4Lt;
                f6rOkeW.getClass();
            } else {
                bnVar2.ADIKda = true;
                z02 z02Var = (z02) bnVar2.wZgCypW;
                if (z02Var != null) {
                    z02Var.f6rOkeW.registerContentObserver(z02Var.whjgU, false, z02Var);
                }
                Context context2 = (Context) bnVar2.QVd7WzeM;
                x02 x02Var = (x02) bnVar2.yzolvGg;
                Handler handler = (Handler) bnVar2.ETXmI;
                EffectDef_lr.vm8bbaTX(context2).registerAudioDeviceCallback(x02Var, handler);
                if (Build.VERSION.SDK_INT >= 32 && ((dFMsijD) bnVar2.K9OlLG) == null) {
                    bnVar2.K9OlLG = new dFMsijD(context2, new Net_rs0(18, bnVar2), Boolean.valueOf(to0.AAWjF6fH(context2)));
                }
                f6rOkeW = u02.f6rOkeW(context2, context2.registerReceiver((YBWyI1m) bnVar2.LyrUgTu, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (kz) bnVar2.rj2oTU, (AudioDeviceInfo) bnVar2.qLct9R1Ik, bnVar2.VqSO4Lt());
                bnVar2.VqSO4Lt = f6rOkeW;
            }
            this.l844Z = f6rOkeW;
        } else if (bnVar != null) {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) bnVar.qLct9R1Ik)) {
                bnVar.qLct9R1Ik = audioDeviceInfo;
                Context context3 = (Context) bnVar.QVd7WzeM;
                kz kzVar2 = (kz) bnVar.rj2oTU;
                List VqSO4Lt = bnVar.VqSO4Lt();
                l51 l51Var = u02.l844Z;
                bnVar.qLct9R1Ik(u02.f6rOkeW(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), kzVar2, audioDeviceInfo, VqSO4Lt));
            }
            bn bnVar3 = this.UgSSdblux;
            if (!Objects.equals(kzVar, (kz) bnVar3.rj2oTU)) {
                bnVar3.rj2oTU = kzVar;
                Context context4 = (Context) bnVar3.QVd7WzeM;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) bnVar3.qLct9R1Ik;
                List VqSO4Lt2 = bnVar3.VqSO4Lt();
                l51 l51Var2 = u02.l844Z;
                bnVar3.qLct9R1Ik(u02.f6rOkeW(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), kzVar, audioDeviceInfo2, VqSO4Lt2));
            }
        }
        this.l844Z.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final r12 whjgU(k12 k12Var) {
        int intValue;
        int intValue2;
        char c;
        int i;
        int AAWjF6fH2;
        int i2;
        int i3;
        int NypfFTf;
        ul9uLJUM(k12Var);
        i42 i42Var = k12Var.f6rOkeW;
        kz kzVar = k12Var.whjgU;
        String str = i42Var.wZgCypW;
        int i4 = i42Var.j8bBm6Bc;
        int i5 = i42Var.IexGxNR;
        if (Objects.equals(str, "audio/raw")) {
            intValue = i42Var.BeCsUfuE;
            PoseTrack_ATPsxy9L.IexGxNR(to0.ul9uLJUM(intValue));
            intValue2 = i42Var.Nz1TwXGk;
            if (intValue2 == -1) {
                intValue2 = to0.l844Z(i4);
            }
            i = to0.UgSSdblux(intValue) * i4;
            c = 0;
        } else {
            g12 g12Var = g12.ul9uLJUM;
            Pair whjgU = this.l844Z.whjgU(i42Var, kzVar);
            if (whjgU == null) {
                throw new j12("Unable to configure passthrough for: ".concat(String.valueOf(i42Var)));
            }
            intValue = ((Integer) whjgU.first).intValue();
            intValue2 = ((Integer) whjgU.second).intValue();
            c = 2;
            i = -1;
        }
        int i6 = i42Var.AAWjF6fH;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i6 == -1) {
            i6 = 768000;
        }
        int i7 = k12Var.UgSSdblux;
        if (i7 == -1) {
            PoseTrack_ATPsxy9L.QsFrG(AudioTrack.getMinBufferSize(i5, intValue2, intValue) != -2);
            if (i == -1) {
                i = 1;
            }
            if (c == 0) {
                AAWjF6fH2 = EffectDef_QiFiuoIc.AAWjF6fH(((i5 * 500000) * i) / 1000000);
            } else if (c != 1) {
                if (intValue == 5) {
                    i2 = 500000;
                } else if (intValue == 8) {
                    i2 = 1000000;
                    i3 = 8;
                    if (i6 == -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        NypfFTf = EffectDef_s4NUsDJA4.O6GpiiET(i6, 8);
                    } else {
                        NypfFTf = EffectDef_BglaSBzKQ.NypfFTf(i3);
                        PoseTrack_ATPsxy9L.QsFrG(NypfFTf != -2147483647);
                    }
                    AAWjF6fH2 = EffectDef_QiFiuoIc.AAWjF6fH((i2 * NypfFTf) / 1000000);
                } else {
                    i2 = 250000;
                }
                i3 = intValue;
                if (i6 == -1) {
                }
                AAWjF6fH2 = EffectDef_QiFiuoIc.AAWjF6fH((i2 * NypfFTf) / 1000000);
            } else {
                int NypfFTf2 = EffectDef_BglaSBzKQ.NypfFTf(intValue);
                PoseTrack_ATPsxy9L.QsFrG(NypfFTf2 != -2147483647);
                AAWjF6fH2 = EffectDef_QiFiuoIc.AAWjF6fH((NypfFTf2 * 50000000) / 1000000);
            }
            i7 = (((Math.max(r3, AAWjF6fH2) + i) - 1) / i) * i;
        }
        ok2etWaeM ok2etwaem = new ok2etWaeM();
        kz kzVar2 = kz.whjgU;
        ok2etwaem.whjgU = i5;
        ok2etwaem.ezDzCv6 = intValue2;
        ok2etwaem.f6rOkeW = intValue;
        ok2etwaem.ul9uLJUM = i7;
        ok2etwaem.l844Z = k12Var.ul9uLJUM;
        ok2etwaem.HFMOOd6dn = kzVar;
        ok2etwaem.UgSSdblux = k12Var.l844Z;
        return new r12(ok2etwaem);
    }
}
