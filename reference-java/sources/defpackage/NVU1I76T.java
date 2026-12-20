package defpackage;

import android.view.Choreographer;
import com.alluka.keyflawx.playback.FrameStepManager;
import com.alluka.keyflawx.playback.PlaybackScrubHelper;

/* loaded from: classes.dex */
public final class NVU1I76T extends otdHhCrB {
    public long AAWjF6fH;
    public String ADIKda;
    public int ETXmI;
    public int QVd7WzeM;
    public boolean UgSSdblux;
    public final DataModel_V5wTnZ whjgU = EffectDef_lpDEzQ097.Nz1TwXGk(30);
    public final DataModel_V5wTnZ ezDzCv6 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
    public final DataModel_V5wTnZ ul9uLJUM = EffectDef_lpDEzQ097.Nz1TwXGk(0);
    public final DataModel_V5wTnZ l844Z = EffectDef_lpDEzQ097.Nz1TwXGk(-1);
    public final DataModel_V5wTnZ HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk(1);
    public final DataModel_V5wTnZ pCMOplmOO = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
    public int yzolvGg = -1;
    public final WorkMgr_kKz4q LyrUgTu = new WorkMgr_kKz4q(new gXtF9NEM(this, 1));

    public NVU1I76T() {
        FrameStepManager.setPlaybackController(this);
        PlaybackScrubHelper.setPlaybackController(this);
    }

    public final void AAWjF6fH() {
        ul9uLJUM(true);
        LyrUgTu(false);
        WorkMgr_kKz4q kkz4q = this.LyrUgTu;
        kkz4q.getClass();
        Choreographer.getInstance().removeFrameCallback((JgN65q) kkz4q.QVd7WzeM);
    }

    public final int ADIKda(long j) {
        return ModelVideoImportPipeline.OR3ZV9Ue((j * ((Number) this.whjgU.getValue()).intValue()) / 1000.0d);
    }

    public final void ETXmI(long j, long j2) {
        PlaybackScrubHelper.pauseOnSeek(this);
        int ADIKda = ADIKda(j);
        int ADIKda2 = ADIKda(j2);
        if (ADIKda2 < 1) {
            ADIKda2 = 1;
        }
        if (ADIKda2 < 0) {
            ADIKda2 = 0;
        }
        yzolvGg(EffectDef_p54LN8d.Nz1TwXGk(ADIKda, 0, ADIKda2));
    }

    public final long HFMOOd6dn() {
        return l844Z(UgSSdblux());
    }

    public final void LyrUgTu(boolean Ads_z) {
        this.pCMOplmOO.setValue(Boolean.valueOf(Ads_z));
        Graphics_gYBOG gybog = Graphics_gYBOG.f6rOkeW;
        Graphics_gYBOG.ul9uLJUM = Ads_z;
    }

    public final long QVd7WzeM() {
        if (!pCMOplmOO() || this.AAWjF6fH == 0) {
            int intValue = ((Number) this.l844Z.getValue()).intValue();
            return intValue >= 0 ? l844Z(intValue) : HFMOOd6dn();
        }
        long RJNeFuOXC = ModelVideoImportPipeline.RJNeFuOXC((System.nanoTime() - this.AAWjF6fH) / 1000000.0d) + l844Z(this.QVd7WzeM);
        int i = this.yzolvGg;
        long l844Z = i >= 0 ? l844Z(i) : -1L;
        long l844Z2 = l844Z(this.ETXmI);
        if (l844Z >= 0 && l844Z2 > l844Z && RJNeFuOXC >= l844Z2) {
            RJNeFuOXC = ((RJNeFuOXC - l844Z2) % (l844Z2 - l844Z)) + l844Z;
        }
        return EffectDef_p54LN8d.BeCsUfuE(RJNeFuOXC, 0L, l844Z(this.ETXmI));
    }

    public final int UgSSdblux() {
        return ((Number) this.ul9uLJUM.getValue()).intValue();
    }

    public final long ezDzCv6(long j) {
        int ADIKda = ADIKda(j);
        if (ADIKda < 1) {
            ADIKda = 1;
        }
        return l844Z(ADIKda);
    }

    public final long l844Z(int i) {
        int intValue = ((Number) this.whjgU.getValue()).intValue();
        double d = i * 1000.0d;
        if (intValue < 1) {
            intValue = 1;
        }
        return (long) Math.floor((d / intValue) + 0.5d);
    }

    public final boolean pCMOplmOO() {
        return ((Boolean) this.pCMOplmOO.getValue()).booleanValue();
    }

    public final void ul9uLJUM(boolean Ads_z) {
        if (this.UgSSdblux) {
            DataModel_V5wTnZ v5wTnZ = this.l844Z;
            if (Ads_z && ((Number) v5wTnZ.getValue()).intValue() >= 0) {
                yzolvGg(((Number) v5wTnZ.getValue()).intValue());
            }
            v5wTnZ.setValue(-1);
            this.UgSSdblux = false;
        }
    }

    @Override // defpackage.otdHhCrB
    public final void whjgU() {
        WorkMgr_kKz4q kkz4q = this.LyrUgTu;
        kkz4q.getClass();
        Choreographer.getInstance().removeFrameCallback((JgN65q) kkz4q.QVd7WzeM);
        Graphics_gYBOG gybog = Graphics_gYBOG.f6rOkeW;
        Graphics_gYBOG.ul9uLJUM = false;
    }

    public final void yzolvGg(int i) {
        this.ul9uLJUM.setValue(Integer.valueOf(i));
    }
}
