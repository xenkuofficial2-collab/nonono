package defpackage;

import android.app.Activity;
import androidx.work.CoroutineWorker;

/* loaded from: classes.dex */
public final class WorkMgr_EZX81a extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public WorkMgr_EZX81a(PoseTrack_PGGFC5a1 pGGFC5a1, int i, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 8;
        this.QVd7WzeM = pGGFC5a1;
        this.AAWjF6fH = i;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.QVd7WzeM;
        switch (i) {
            case 0:
                return new WorkMgr_EZX81a((NcSTs2) obj2, skjdi, 0);
            case 1:
                return new WorkMgr_EZX81a((CoroutineWorker) obj2, skjdi, 1);
            case 2:
                return new WorkMgr_EZX81a((hxZtdR5l) obj2, skjdi, 2);
            case 3:
                return new WorkMgr_EZX81a(this.AAWjF6fH, (EAtHAUGGw) obj2, skjdi);
            case 4:
                return new WorkMgr_EZX81a((PoseTrack_kuJfbbBj) obj2, skjdi, 4);
            case 5:
                return new WorkMgr_EZX81a((JGojcDECM) obj2, skjdi, 5);
            case 6:
                return new WorkMgr_EZX81a((zAx5jKgdG) obj2, skjdi, 6);
            case 7:
                return new WorkMgr_EZX81a((WorkMgr_UtE8I3HR0) obj2, skjdi, 7);
            case 8:
                return new WorkMgr_EZX81a((PoseTrack_PGGFC5a1) obj2, this.AAWjF6fH, skjdi);
            case 9:
                return new WorkMgr_EZX81a((UI_fiqUS) obj2, skjdi, 9);
            case 10:
                return new WorkMgr_EZX81a((DhbmbeV) obj2, skjdi, 10);
            case 11:
                return new WorkMgr_EZX81a((k4hyHiqu) obj2, skjdi, 11);
            case 12:
                return new WorkMgr_EZX81a((qx9TyZzY) obj2, skjdi, 12);
            case 13:
                return new WorkMgr_EZX81a((YWKho) obj2, skjdi, 13);
            case 14:
                return new WorkMgr_EZX81a((BpNwn) obj2, skjdi, 14);
            case 15:
                return new WorkMgr_EZX81a((GrIF41zF) obj2, skjdi, 15);
            case 16:
                return new WorkMgr_EZX81a((uHflR) obj2, skjdi, 16);
            case 17:
                return new WorkMgr_EZX81a((Activity) obj2, skjdi, 17);
            case 18:
                return new WorkMgr_EZX81a((HCQru4) obj2, skjdi, 18);
            case 19:
                return new WorkMgr_EZX81a((PoseTrack_QktTpJUK) obj2, skjdi, 19);
            case 20:
                return new WorkMgr_EZX81a((i54hsDt) obj2, skjdi, 20);
            case 21:
                return new WorkMgr_EZX81a((kbytK) obj2, skjdi, 21);
            case 22:
                return new WorkMgr_EZX81a((dLG4I) obj2, skjdi, 22);
            case 23:
                return new WorkMgr_EZX81a((vit9f) obj2, skjdi, 23);
            case 24:
                return new WorkMgr_EZX81a((PoseTrack_ClAra) obj2, skjdi, 24);
            default:
                return new WorkMgr_EZX81a((TNtcjhSZ) obj2, skjdi, 25);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 3:
                ((WorkMgr_EZX81a) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                break;
            case 8:
                ((WorkMgr_EZX81a) create((LFbKM) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                break;
            case 9:
                ((WorkMgr_EZX81a) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                break;
        }
        return ((WorkMgr_EZX81a) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x030a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:171:0x0308 -> B:164:0x02f9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:173:0x0323 -> B:162:0x0327). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 1264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.WorkMgr_EZX81a.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public WorkMgr_EZX81a(int i, EAtHAUGGw eAtHAUGGw, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 3;
        this.AAWjF6fH = i;
        this.QVd7WzeM = eAtHAUGGw;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ WorkMgr_EZX81a(Object obj, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = obj;
    }
}
