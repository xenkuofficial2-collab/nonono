package defpackage;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class yn {
    public int UgSSdblux;
    public MediaCodec_yw1 ezDzCv6;
    public final t21 f6rOkeW;
    public mq pCMOplmOO;
    public kz ul9uLJUM;
    public final Handler whjgU;
    public float HFMOOd6dn = 1.0f;
    public int l844Z = 0;

    public yn(Context context, Looper looper, MediaCodec_yw1 yw1Var) {
        this.f6rOkeW = PoseTrack_RG1xsfDXV.wG8XtF(new nM0A15(context, 1));
        this.ezDzCv6 = yw1Var;
        this.whjgU = new Handler(looper);
    }

    public final void ezDzCv6() {
        this.ezDzCv6 = null;
        ul9uLJUM();
        l844Z(0);
    }

    public final void f6rOkeW(kz kzVar) {
        if (Objects.equals(this.ul9uLJUM, kzVar)) {
            return;
        }
        this.ul9uLJUM = kzVar;
        this.UgSSdblux = kzVar == null ? 0 : 1;
    }

    public final void l844Z(int i) {
        if (this.l844Z == i) {
            return;
        }
        this.l844Z = i;
        float f = i == 4 ? 0.2f : 1.0f;
        if (this.HFMOOd6dn != f) {
            this.HFMOOd6dn = f;
            MediaCodec_yw1 yw1Var = this.ezDzCv6;
            if (yw1Var != null) {
                yw1Var.wZgCypW.l844Z(34);
            }
        }
    }

    public final void ul9uLJUM() {
        int i = this.l844Z;
        if (i == 1 || i == 0 || this.pCMOplmOO == null) {
            return;
        }
        AudioManager audioManager = (AudioManager) this.f6rOkeW.mo308f6rOkeW();
        AudioFocusRequest audioFocusRequest = this.pCMOplmOO.ul9uLJUM;
        audioFocusRequest.getClass();
        audioManager.abandonAudioFocusRequest(audioFocusRequest);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [im] */
    public final int whjgU(int i, boolean Ads_z) {
        if (i == 1 || this.UgSSdblux != 1) {
            ul9uLJUM();
            l844Z(0);
            return 1;
        }
        int i2 = this.l844Z;
        if (Ads_z) {
            if (i2 != 2) {
                if (this.pCMOplmOO == null) {
                    kz kzVar = kz.whjgU;
                    kz kzVar2 = this.ul9uLJUM;
                    kzVar2.getClass();
                    ?? r0 = new AudioManager.OnAudioFocusChangeListener() { // from class: im
                        @Override // android.media.AudioManager.OnAudioFocusChangeListener
                        public final void onAudioFocusChange(int i3) {
                            yn ynVar = yn.this;
                            ynVar.getClass();
                            if (i3 == -3 || i3 == -2) {
                                if (i3 != -2) {
                                    ynVar.l844Z(4);
                                    return;
                                }
                                MediaCodec_yw1 yw1Var = ynVar.ezDzCv6;
                                if (yw1Var != null) {
                                    Handler handler = yw1Var.wZgCypW.f6rOkeW;
                                    nm0 ADIKda = rm0.ADIKda();
                                    ADIKda.f6rOkeW = handler.obtainMessage(33, 0, 0);
                                    ADIKda.f6rOkeW();
                                }
                                ynVar.l844Z(3);
                                return;
                            }
                            if (i3 == -1) {
                                MediaCodec_yw1 yw1Var2 = ynVar.ezDzCv6;
                                if (yw1Var2 != null) {
                                    Handler handler2 = yw1Var2.wZgCypW.f6rOkeW;
                                    nm0 ADIKda2 = rm0.ADIKda();
                                    ADIKda2.f6rOkeW = handler2.obtainMessage(33, -1, 0);
                                    ADIKda2.f6rOkeW();
                                }
                                ynVar.ul9uLJUM();
                                ynVar.l844Z(1);
                                return;
                            }
                            if (i3 != 1) {
                                cJndfciT.u7AVZt5("Unknown focus change type: ", i3, new StringBuilder(String.valueOf(i3).length() + 27));
                                return;
                            }
                            ynVar.l844Z(2);
                            MediaCodec_yw1 yw1Var3 = ynVar.ezDzCv6;
                            if (yw1Var3 != null) {
                                Handler handler3 = yw1Var3.wZgCypW.f6rOkeW;
                                nm0 ADIKda3 = rm0.ADIKda();
                                ADIKda3.f6rOkeW = handler3.obtainMessage(33, 1, 0);
                                ADIKda3.f6rOkeW();
                            }
                        }
                    };
                    Handler handler = this.whjgU;
                    handler.getClass();
                    this.pCMOplmOO = new mq(r0, handler, kzVar2);
                }
                AudioManager audioManager = (AudioManager) this.f6rOkeW.mo308f6rOkeW();
                AudioFocusRequest audioFocusRequest = this.pCMOplmOO.ul9uLJUM;
                audioFocusRequest.getClass();
                int requestAudioFocus = audioManager.requestAudioFocus(audioFocusRequest);
                if (requestAudioFocus == 1 || requestAudioFocus == 2) {
                    l844Z(2);
                    return 1;
                }
                l844Z(1);
                return -1;
            }
        } else {
            if (i2 == 1) {
                return -1;
            }
            if (i2 == 3) {
                return 0;
            }
        }
        return 1;
    }
}
