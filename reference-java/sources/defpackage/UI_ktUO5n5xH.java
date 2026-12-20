package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import androidx.core.graphics.drawable.IconCompat;
import androidx.work.impl.WorkDatabase_Impl;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public class UI_ktUO5n5xH implements osvhnIn, aeJj2uU, y71, r40, uo0 {
    public static final fwbU16SnD LyrUgTu;
    public static final BiPF2Kn wZgCypW;
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;
    public Object yzolvGg;

    static {
        int i = 0;
        LyrUgTu = new fwbU16SnD(i);
        wZgCypW = new BiPF2Kn(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UI_ktUO5n5xH(gWYV1 gwyv1) {
        int i;
        ArrayList arrayList;
        int i2;
        this.ADIKda = 5;
        new ArrayList();
        this.yzolvGg = new Bundle();
        this.ETXmI = gwyv1;
        Context context = gwyv1.f6rOkeW;
        ArrayList arrayList2 = gwyv1.VqSO4Lt;
        ArrayList arrayList3 = gwyv1.ezDzCv6;
        ArrayList arrayList4 = gwyv1.ul9uLJUM;
        this.AAWjF6fH = context;
        Notification.Builder builder = new Notification.Builder(context, gwyv1.LyrUgTu);
        this.QVd7WzeM = builder;
        Notification notification = gwyv1.K9OlLG;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(gwyv1.l844Z).setContentText(gwyv1.UgSSdblux).setContentInfo(null).setContentIntent(gwyv1.HFMOOd6dn).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & Token.CATCH) != 0).setNumber(0).setProgress(0, 0, false);
        IconCompat iconCompat = gwyv1.pCMOplmOO;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.l844Z(context));
        builder.setSubText(null).setUsesChronometer(false).setPriority(gwyv1.ADIKda);
        ArrayList arrayList5 = gwyv1.whjgU;
        int size = arrayList5.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList5.get(i3);
            i3++;
            hyLd5u hyld5u = (hyLd5u) obj;
            if (hyld5u.whjgU == null && (i2 = hyld5u.l844Z) != 0) {
                hyld5u.whjgU = IconCompat.f6rOkeW(i2);
            }
            IconCompat iconCompat2 = hyld5u.whjgU;
            boolean Ads_z = hyld5u.ezDzCv6;
            Bundle bundle = hyld5u.f6rOkeW;
            ArrayList arrayList6 = arrayList5;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(iconCompat2 != null ? iconCompat2.l844Z(context2) : context2, hyld5u.UgSSdblux, hyld5u.HFMOOd6dn);
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            bundle2.putBoolean("android.support.allowGeneratedReplies", Ads_z);
            builder2.setAllowGeneratedReplies(Ads_z);
            bundle2.putInt("android.support.action.semanticAction", 0);
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 28) {
                UI_oPCxjDsMs.ICM9sxe(builder2);
            }
            if (i4 >= 29) {
                UI_AbvFo.hRCPsn(builder2);
            }
            if (i4 >= 31) {
                UI_tHwGk9.ZcicS(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", hyld5u.ul9uLJUM);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.QVd7WzeM).addAction(builder2.build());
            arrayList5 = arrayList6;
            context2 = null;
        }
        Bundle bundle3 = gwyv1.yzolvGg;
        if (bundle3 != null) {
            ((Bundle) this.yzolvGg).putAll(bundle3);
        }
        ((Notification.Builder) this.QVd7WzeM).setShowWhen(gwyv1.AAWjF6fH);
        ((Notification.Builder) this.QVd7WzeM).setLocalOnly(gwyv1.ETXmI);
        ((Notification.Builder) this.QVd7WzeM).setGroup(null);
        ((Notification.Builder) this.QVd7WzeM).setSortKey(null);
        ((Notification.Builder) this.QVd7WzeM).setGroupSummary(false);
        ((Notification.Builder) this.QVd7WzeM).setCategory(null);
        ((Notification.Builder) this.QVd7WzeM).setColor(0);
        ((Notification.Builder) this.QVd7WzeM).setVisibility(0);
        ((Notification.Builder) this.QVd7WzeM).setPublicVersion(null);
        ((Notification.Builder) this.QVd7WzeM).setSound(notification.sound, notification.audioAttributes);
        if (Build.VERSION.SDK_INT < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                Iterator it = arrayList3.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    Analytics_hLre3N.K9OlLG();
                    throw null;
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    iCy4id icy4id = new iCy4id(arrayList2.size() + arrayList.size());
                    icy4id.addAll(arrayList);
                    icy4id.addAll(arrayList2);
                    arrayList2 = new ArrayList(icy4id);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                ((Notification.Builder) this.QVd7WzeM).addPerson((String) obj2);
            }
        }
        if (arrayList4.size() > 0) {
            if (gwyv1.yzolvGg == null) {
                gwyv1.yzolvGg = new Bundle();
            }
            Bundle bundle4 = gwyv1.yzolvGg.getBundle("android.car.EXTENSIONS");
            bundle4 = bundle4 == null ? new Bundle() : bundle4;
            Bundle bundle5 = new Bundle(bundle4);
            Bundle bundle6 = new Bundle();
            for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                String num = Integer.toString(i6);
                hyLd5u hyld5u2 = (hyLd5u) arrayList4.get(i6);
                Bundle bundle7 = new Bundle();
                if (hyld5u2.whjgU == null && (i = hyld5u2.l844Z) != 0) {
                    hyld5u2.whjgU = IconCompat.f6rOkeW(i);
                }
                IconCompat iconCompat3 = hyld5u2.whjgU;
                Bundle bundle8 = hyld5u2.f6rOkeW;
                bundle7.putInt("icon", iconCompat3 != null ? iconCompat3.whjgU() : 0);
                bundle7.putCharSequence("title", hyld5u2.UgSSdblux);
                bundle7.putParcelable("actionIntent", hyld5u2.HFMOOd6dn);
                Bundle bundle9 = bundle8 != null ? new Bundle(bundle8) : new Bundle();
                bundle9.putBoolean("android.support.allowGeneratedReplies", hyld5u2.ezDzCv6);
                bundle7.putBundle("extras", bundle9);
                bundle7.putParcelableArray("remoteInputs", null);
                bundle7.putBoolean("showsUserInterface", hyld5u2.ul9uLJUM);
                bundle7.putInt("semanticAction", 0);
                bundle6.putBundle(num, bundle7);
            }
            bundle4.putBundle("invisible_actions", bundle6);
            bundle5.putBundle("invisible_actions", bundle6);
            if (gwyv1.yzolvGg == null) {
                gwyv1.yzolvGg = new Bundle();
            }
            gwyv1.yzolvGg.putBundle("android.car.EXTENSIONS", bundle4);
            ((Bundle) this.yzolvGg).putBundle("android.car.EXTENSIONS", bundle5);
        }
        ((Notification.Builder) this.QVd7WzeM).setExtras(gwyv1.yzolvGg);
        ((Notification.Builder) this.QVd7WzeM).setRemoteInputHistory(null);
        ((Notification.Builder) this.QVd7WzeM).setBadgeIconType(0);
        ((Notification.Builder) this.QVd7WzeM).setSettingsText(null);
        ((Notification.Builder) this.QVd7WzeM).setShortcutId(null);
        ((Notification.Builder) this.QVd7WzeM).setTimeoutAfter(0L);
        ((Notification.Builder) this.QVd7WzeM).setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(gwyv1.LyrUgTu)) {
            ((Notification.Builder) this.QVd7WzeM).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 28) {
            Iterator it2 = arrayList3.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                Analytics_hLre3N.K9OlLG();
                throw null;
            }
        }
        if (i7 >= 29) {
            UI_AbvFo.DVehOvVpO((Notification.Builder) this.QVd7WzeM, gwyv1.wZgCypW);
            UI_AbvFo.KGq6Kc274((Notification.Builder) this.QVd7WzeM);
        }
    }

    private final void pCMOplmOO(Throwable th) {
    }

    @Override // defpackage.r40
    public void AAWjF6fH(boolean Ads_z, Context context, n10 n10Var) {
        boolean TDDkpbJnh;
        vk vkVar = (vk) this.QVd7WzeM;
        try {
            int ordinal = ((PIWWIs) this.ETXmI).ordinal();
            if (ordinal == 1) {
                TDDkpbJnh = vkVar.TDDkpbJnh(new Pb4JcqXq(context));
            } else {
                if (ordinal != 2) {
                    if (ordinal == 5) {
                        TDDkpbJnh = vkVar.ABtCvv(new Pb4JcqXq(context));
                    }
                    throw new q40("Adapter failed to show.");
                }
                TDDkpbJnh = vkVar.QEqajtNvz(new Pb4JcqXq(context));
            }
            if (TDDkpbJnh) {
                p10 p10Var = (p10) this.yzolvGg;
                if (p10Var == null) {
                    return;
                }
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ISKYepzJ)).booleanValue() || ((zm0) this.AAWjF6fH).Je7HgT != 2) {
                    return;
                }
                p10Var.wZgCypW();
                return;
            }
            throw new q40("Adapter failed to show.");
        } catch (Throwable th) {
            throw new q40(th);
        }
    }

    public void ADIKda(int i) {
        switch (this.ADIKda) {
            case 22:
                if (i != 12 && i != 16) {
                    throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i)));
                }
                this.QVd7WzeM = Integer.valueOf(i);
                return;
            default:
                this.QVd7WzeM = Integer.valueOf(i);
                return;
        }
    }

    public synchronized void ETXmI(q0 q0Var) {
        try {
            HashMap hashMap = (HashMap) this.AAWjF6fH;
            String ul9uLJUM = q0Var.ul9uLJUM();
            List list = (List) hashMap.remove(ul9uLJUM);
            if (list == null || list.isEmpty()) {
                return;
            }
            if (v0.f6rOkeW) {
                v0.f6rOkeW("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(list.size()), ul9uLJUM);
            }
            q0 q0Var2 = (q0) list.remove(0);
            hashMap.put(ul9uLJUM, list);
            synchronized (q0Var2.yzolvGg) {
                q0Var2.rj2oTU = this;
            }
            try {
                ((BlockingQueue) this.ETXmI).put(q0Var2);
            } catch (InterruptedException e) {
                v0.whjgU("Couldn't add request to queue. %s", e.toString());
                Thread.currentThread().interrupt();
                g0 g0Var = (g0) this.QVd7WzeM;
                g0Var.ETXmI = true;
                g0Var.interrupt();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.hKeKKE8J
    public long HFMOOd6dn(Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        int whjgU = dr4CJZP.whjgU();
        long j = 0;
        for (int i = 0; i < whjgU; i++) {
            j = Math.max(j, ((zueg7c) this.AAWjF6fH).get(i).whjgU(dr4CJZP.f6rOkeW(i), dr4CJZP2.f6rOkeW(i), dr4CJZP3.f6rOkeW(i)));
        }
        return j;
    }

    public ho0 K9OlLG() {
        mn0 ul9uLJUM = ((x00) this.QVd7WzeM).ul9uLJUM();
        sw1 sw1Var = ul9uLJUM.ul9uLJUM;
        String str = ul9uLJUM.HFMOOd6dn;
        k52 k52Var = ul9uLJUM.QVd7WzeM;
        eo0 eo0Var = (eo0) ((UI_SfPYoFu) this.AAWjF6fH).QVd7WzeM;
        return new ho0(sw1Var, str, new Ads_rn(eo0Var.ADIKda).f6rOkeW().AAWjF6fH, eo0Var.wZgCypW, k52Var);
    }

    public ee1 LjzdkTaiR() {
        Integer num = (Integer) this.AAWjF6fH;
        if (num == null) {
            Analytics_BvM6dqV.QVd7WzeM("key size Net_is not set");
            return null;
        }
        if (((Integer) this.QVd7WzeM) == null) {
            Analytics_BvM6dqV.QVd7WzeM("tag size Net_is not set");
            return null;
        }
        if (((de1) this.ETXmI) == null) {
            Analytics_BvM6dqV.QVd7WzeM("hash type Net_is not set");
            return null;
        }
        if (num.intValue() < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", (Integer) this.AAWjF6fH));
        }
        Integer num2 = (Integer) this.QVd7WzeM;
        int intValue = num2.intValue();
        de1 de1Var = (de1) this.ETXmI;
        if (intValue < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
        }
        if (de1Var == de1.whjgU) {
            if (intValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
            }
        } else if (de1Var == de1.ezDzCv6) {
            if (intValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
            }
        } else if (de1Var == de1.ul9uLJUM) {
            if (intValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
            }
        } else if (de1Var == de1.l844Z) {
            if (intValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
            }
        } else {
            if (de1Var != de1.UgSSdblux) {
                Analytics_BvM6dqV.QVd7WzeM("unknown hash type; must be SHA256, SHA384 or SHA512");
                return null;
            }
            if (intValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
            }
        }
        return new ee1(((Integer) this.AAWjF6fH).intValue(), ((Integer) this.QVd7WzeM).intValue(), (ka1) this.yzolvGg, (de1) this.ETXmI);
    }

    public synchronized boolean LyrUgTu(q0 q0Var) {
        try {
            HashMap hashMap = (HashMap) this.AAWjF6fH;
            String ul9uLJUM = q0Var.ul9uLJUM();
            if (!hashMap.containsKey(ul9uLJUM)) {
                hashMap.put(ul9uLJUM, null);
                synchronized (q0Var.yzolvGg) {
                    q0Var.rj2oTU = this;
                }
                if (v0.f6rOkeW) {
                    v0.whjgU("new request, sending to network %s", ul9uLJUM);
                }
                return false;
            }
            List list = (List) hashMap.get(ul9uLJUM);
            if (list == null) {
                list = new ArrayList();
            }
            q0Var.f6rOkeW("waiting-for-response");
            list.add(q0Var);
            hashMap.put(ul9uLJUM, list);
            if (v0.f6rOkeW) {
                v0.whjgU("Request for cacheKey=%s Net_is in flight, putting on hold.", ul9uLJUM);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.hKeKKE8J
    public Dr4CJZP O6GpiiET(long j, Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        if (((Dr4CJZP) this.QVd7WzeM) == null) {
            this.QVd7WzeM = dr4CJZP.ezDzCv6();
        }
        Dr4CJZP dr4CJZP4 = (Dr4CJZP) this.QVd7WzeM;
        if (dr4CJZP4 == null) {
            EffectDef_kpF3wsvz.IlzY9q("valueVector");
            throw null;
        }
        int whjgU = dr4CJZP4.whjgU();
        int i = 0;
        while (true) {
            Dr4CJZP dr4CJZP5 = (Dr4CJZP) this.QVd7WzeM;
            if (i >= whjgU) {
                if (dr4CJZP5 != null) {
                    return dr4CJZP5;
                }
                EffectDef_kpF3wsvz.IlzY9q("valueVector");
                throw null;
            }
            if (dr4CJZP5 == null) {
                EffectDef_kpF3wsvz.IlzY9q("valueVector");
                throw null;
            }
            dr4CJZP5.l844Z(((zueg7c) this.AAWjF6fH).get(i).l844Z(dr4CJZP.f6rOkeW(i), dr4CJZP2.f6rOkeW(i), dr4CJZP3.f6rOkeW(i), j), i);
            i++;
        }
    }

    @Override // defpackage.hKeKKE8J
    public Dr4CJZP QVd7WzeM(long j, Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        if (((Dr4CJZP) this.ETXmI) == null) {
            this.ETXmI = dr4CJZP3.ezDzCv6();
        }
        Dr4CJZP dr4CJZP4 = (Dr4CJZP) this.ETXmI;
        if (dr4CJZP4 == null) {
            EffectDef_kpF3wsvz.IlzY9q("velocityVector");
            throw null;
        }
        int whjgU = dr4CJZP4.whjgU();
        int i = 0;
        while (true) {
            Dr4CJZP dr4CJZP5 = (Dr4CJZP) this.ETXmI;
            if (i >= whjgU) {
                if (dr4CJZP5 != null) {
                    return dr4CJZP5;
                }
                EffectDef_kpF3wsvz.IlzY9q("velocityVector");
                throw null;
            }
            if (dr4CJZP5 == null) {
                EffectDef_kpF3wsvz.IlzY9q("velocityVector");
                throw null;
            }
            dr4CJZP5.l844Z(((zueg7c) this.AAWjF6fH).get(i).ezDzCv6(dr4CJZP.f6rOkeW(i), dr4CJZP2.f6rOkeW(i), dr4CJZP3.f6rOkeW(i), j), i);
            i++;
        }
    }

    public void UgSSdblux(int i) {
        switch (this.ADIKda) {
            case 22:
                if (i != 16 && i != 24 && i != 32) {
                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
                }
                this.AAWjF6fH = Integer.valueOf(i);
                return;
            default:
                this.AAWjF6fH = Integer.valueOf(i);
                return;
        }
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        switch (this.ADIKda) {
            case 13:
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("OpenGmsgHandler.attributionReportingManager", th);
                break;
            case 16:
                break;
            default:
                hp0 hp0Var = (hp0) this.AAWjF6fH;
                if (hp0Var != null) {
                    hp0Var.whjgU(false);
                    kp0 kp0Var = (kp0) this.QVd7WzeM;
                    if (kp0Var != null) {
                        kp0Var.f6rOkeW(hp0Var);
                        kp0Var.pCMOplmOO();
                        break;
                    } else {
                        rq0 rq0Var = (rq0) this.yzolvGg;
                        rq0Var.UgSSdblux.whjgU(hp0Var.yzolvGg());
                        break;
                    }
                }
                break;
        }
    }

    public zMrbncyEP ezDzCv6(eXpGV3HnN expgv3hnn) {
        String str = expgv3hnn.f6rOkeW;
        int i = expgv3hnn.whjgU;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.AAWjF6fH;
        ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        if (str == null) {
            ezDzCv6.rj2oTU(1);
        } else {
            ezDzCv6.l844Z(1, str);
        }
        ezDzCv6.pCMOplmOO(2, i);
        workDatabase_Impl.whjgU();
        Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv6);
        try {
            int EdgpIq = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "work_spec_id");
            int EdgpIq2 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "generation");
            int EdgpIq3 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "system_id");
            zMrbncyEP zmrbncyep = null;
            String string = null;
            if (yzolvGg.moveToFirst()) {
                if (!yzolvGg.isNull(EdgpIq)) {
                    string = yzolvGg.getString(EdgpIq);
                }
                zmrbncyep = new zMrbncyEP(string, yzolvGg.getInt(EdgpIq2), yzolvGg.getInt(EdgpIq3));
            }
            return zmrbncyep;
        } finally {
            yzolvGg.close();
            ezDzCv6.ul9uLJUM();
        }
    }

    @Override // defpackage.uo0
    /* renamed from: f6rOkeW */
    public /* synthetic */ void mo310f6rOkeW() {
        og0 og0Var = (og0) this.AAWjF6fH;
        ((ue0) og0Var.l844Z).f6rOkeW((in0) this.QVd7WzeM, (zm0) this.ETXmI, (re0) this.yzolvGg);
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        return new Graphics_hp((Executor) ((fEPHY8l) this.AAWjF6fH).get(), (pcD6QGD1) ((fEPHY8l) this.QVd7WzeM).get(), (UI_un0) ((GLRender_lv1) this.ETXmI).get(), (pcD6QGD1) ((fEPHY8l) this.yzolvGg).get(), 9);
    }

    public void l844Z(zMrbncyEP zmrbncyep) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.AAWjF6fH;
        workDatabase_Impl.whjgU();
        workDatabase_Impl.ezDzCv6();
        try {
            ((WorkMgr_SxV8nZO) this.QVd7WzeM).l844Z(zmrbncyep);
            workDatabase_Impl.wZgCypW();
        } finally {
            workDatabase_Impl.QVd7WzeM();
        }
    }

    public ca1 qLct9R1Ik() {
        Integer num = (Integer) this.AAWjF6fH;
        if (num == null) {
            Analytics_BvM6dqV.QVd7WzeM("Key size Net_is not set");
            return null;
        }
        if (((Integer) this.QVd7WzeM) == null) {
            Analytics_BvM6dqV.QVd7WzeM("IV size Net_is not set");
            return null;
        }
        if (((Integer) this.ETXmI) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Tag size Net_is not set");
            return null;
        }
        int intValue = num.intValue();
        int intValue2 = ((Integer) this.QVd7WzeM).intValue();
        ((Integer) this.ETXmI).getClass();
        return new ca1(intValue, intValue2, (ba1) this.yzolvGg);
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c5, code lost:
    
        if (r5.equals("PRECISE") != false) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x064c A[Catch: all -> 0x0625, TRY_LEAVE, TryCatch #2 {all -> 0x0625, blocks: (B:256:0x05e1, B:260:0x0613, B:287:0x0619, B:263:0x0638, B:265:0x064c, B:291:0x0628, B:292:0x068c), top: B:255:0x05e1, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x065a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:285:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0619 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ec A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:18:0x0049, B:28:0x0088, B:30:0x00a0, B:41:0x00d4, B:45:0x00ec, B:47:0x00f2, B:52:0x00fb), top: B:17:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c8  */
    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo311rGxYDgGQl(Object obj) {
        boolean Ads_z;
        Intent parseUri;
        int i;
        g5 g5Var;
        boolean z2;
        boolean z3;
        boolean Ads_z4;
        boolean z5;
        boolean z6;
        boolean z7;
        String str;
        String str2;
        Bundle wDcZsq;
        tIomBPYCO f6rOkeW;
        w00 w00Var;
        Uri data;
        int i2;
        int hashCode;
        c32 c32Var;
        boolean z8 = false;
        int i3 = 1;
        switch (this.ADIKda) {
            case 13:
                String str3 = (String) obj;
                qc qcVar = PoseTrack_tc.h3AhcO61;
                g5 g5Var2 = g5.l844Z;
                if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    ((Map) this.AAWjF6fH).put("u", str3);
                }
                UI_hh hhVar = (UI_hh) this.yzolvGg;
                HgJy4y4c hgJy4y4c = (HgJy4y4c) this.QVd7WzeM;
                Map map = (Map) this.AAWjF6fH;
                String str4 = (String) this.ETXmI;
                hhVar.getClass();
                UI_zs zsVar = (UI_zs) hgJy4y4c;
                zm0 IexGxNR = zsVar.IexGxNR();
                bn0 QsFrG = zsVar.QsFrG();
                String str5 = "";
                if (IexGxNR == null || QsFrG == null) {
                    Ads_z = false;
                } else {
                    str5 = QsFrG.whjgU;
                    Ads_z = IexGxNR.whjgU();
                }
                String str6 = str5;
                boolean z9 = (((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.HsstD2K)).booleanValue() && map.containsKey("Ads_sc") && ((String) map.get("Ads_sc")).equals("0")) ? false : true;
                boolean z10 = ((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.eO26j)).booleanValue() && map.containsKey("ig_cl") && ((String) map.get("ig_cl")).equals("true");
                if ("expand".equalsIgnoreCase(str4)) {
                    if (zsVar.bZnQgG()) {
                        int i4 = s90.whjgU;
                        s90.HFMOOd6dn("Cannot expand WebView that Net_is already expanded.");
                        return;
                    } else {
                        hhVar.ADIKda(false);
                        zsVar.ICM9sxe(UI_hh.whjgU(map), "1".equals(map.get("custom_close")), z9);
                        return;
                    }
                }
                if ("webapp".equalsIgnoreCase(str4)) {
                    hhVar.ADIKda(false);
                    boolean z11 = ((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.aT7aq4)).booleanValue() && Objects.equals(map.get("is_allowed_for_lock_screen"), "1");
                    if (str3 != null) {
                        zsVar.Kw4VCW3("1".equals(map.get("custom_close")), UI_hh.whjgU(map), str3, z9, z11);
                        return;
                    } else {
                        zsVar.ETXmI("1".equals(map.get("custom_close")), UI_hh.whjgU(map), (String) map.get("html"), (String) map.get("baseurl"), z9);
                        return;
                    }
                }
                if ("chrome_custom_tab".equalsIgnoreCase(str4)) {
                    Context context = zsVar.getContext();
                    if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.tZDwJ)).booleanValue()) {
                        s90.f6rOkeW("User opt out chrome custom tab.");
                        hhVar.AAWjF6fH(10);
                    } else {
                        if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.TLRZkAio)).booleanValue()) {
                            String f6rOkeW2 = w1fUr94ul.f6rOkeW(context);
                            if (f6rOkeW2 != null && !context.getPackageName().equals(f6rOkeW2)) {
                                z8 = true;
                            }
                        } else {
                            z8 = gd.f6rOkeW(context);
                        }
                        if (z8) {
                            boolean z12 = z10;
                            hhVar.ADIKda(true);
                            if (TextUtils.isEmpty(str3)) {
                                int i5 = s90.whjgU;
                                s90.HFMOOd6dn("Cannot open browser with null or empty url");
                                hhVar.AAWjF6fH(7);
                                return;
                            }
                            Uri ul9uLJUM = UI_hh.ul9uLJUM(UI_hh.ezDzCv6(zsVar.getContext(), zsVar.hRCPsn(), Uri.parse(str3), zsVar.EdgpIq(), zsVar.pCMOplmOO(), zsVar.M2b6zB()));
                            if (Ads_z && hhVar.l844Z != null && hhVar.UgSSdblux(hgJy4y4c, zsVar.getContext(), ul9uLJUM.toString(), str6)) {
                                return;
                            }
                            hhVar.ADIKda = new eh(hhVar);
                            String uri = ul9uLJUM.toString();
                            yJuho yjuho = hhVar.ADIKda;
                            Bundle bundle = new Bundle();
                            if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.Px2ttb7)).booleanValue()) {
                                if (map.containsKey("cct_init_h")) {
                                    try {
                                        bundle.putInt("h", Integer.parseInt((String) map.get("cct_init_h")));
                                    } catch (NumberFormatException e) {
                                        s90.whjgU();
                                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("OpenGmsgHandler.getChromeCustomTabConfigBundle", e);
                                    }
                                }
                                if (map.containsKey("cct_bp")) {
                                    try {
                                        bundle.putInt("cbp", Integer.parseInt((String) map.get("cct_bp")));
                                    } catch (NumberFormatException e2) {
                                        s90.whjgU();
                                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("OpenGmsgHandler.getChromeCustomTabConfigBundle", e2);
                                    }
                                }
                            }
                            zsVar.YjE2wtb2(new cm(null, uri, null, null, null, null, null, null, new Pb4JcqXq(yjuho), true, bundle), z9, z12, str6);
                            return;
                        }
                        hhVar.AAWjF6fH(4);
                    }
                    map.put("use_first_package", "true");
                    map.put("use_running_process", "true");
                    hhVar.pCMOplmOO(hgJy4y4c, map, Ads_z, str6, z9, z10);
                    return;
                }
                boolean z13 = z10;
                if ("app".equalsIgnoreCase(str4) && "true".equalsIgnoreCase((String) map.get("system_browser"))) {
                    hhVar.pCMOplmOO(hgJy4y4c, map, Ads_z, str6, z9, z13);
                    return;
                }
                boolean z14 = Ads_z;
                if ("open_app".equalsIgnoreCase(str4)) {
                    if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.It3EpOWBz)).booleanValue()) {
                        hhVar.ADIKda(true);
                        String str7 = (String) map.get("p");
                        if (str7 == null) {
                            int i6 = s90.whjgU;
                            s90.HFMOOd6dn("Package name missing from open app action.");
                            return;
                        }
                        if (z14 && hhVar.l844Z != null && hhVar.UgSSdblux(hgJy4y4c, zsVar.getContext(), str7, str6)) {
                            return;
                        }
                        PackageManager packageManager = zsVar.getContext().getPackageManager();
                        if (packageManager == null) {
                            int i7 = s90.whjgU;
                            s90.HFMOOd6dn("Cannot get package manager from open app action.");
                            return;
                        } else {
                            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str7);
                            if (launchIntentForPackage != null) {
                                zsVar.YjE2wtb2(new cm(launchIntentForPackage, hhVar.ADIKda), z9, z13, str6);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                hhVar.ADIKda(true);
                String str8 = (String) map.get("intent_url");
                if (!TextUtils.isEmpty(str8)) {
                    try {
                        parseUri = Intent.parseUri(str8, 0);
                    } catch (URISyntaxException unused) {
                        String valueOf = String.valueOf(str8);
                        int Ads_i8 = s90.whjgU;
                        "Error parsing the url: ".concat(valueOf);
                        s90.l844Z();
                    }
                    if (parseUri != null && parseUri.getData() != null) {
                        data = parseUri.getData();
                        if (!Uri.EMPTY.equals(data)) {
                            Uri ul9uLJUM2 = UI_hh.ul9uLJUM(UI_hh.ezDzCv6(zsVar.getContext(), zsVar.hRCPsn(), data, zsVar.EdgpIq(), zsVar.pCMOplmOO(), zsVar.M2b6zB()));
                            if (TextUtils.isEmpty(parseUri.getType())) {
                                i = 4;
                            } else {
                                i = 4;
                                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.rKI0i)).booleanValue()) {
                                    parseUri.setDataAndType(ul9uLJUM2, parseUri.getType());
                                    qc qcVar2 = PoseTrack_tc.JxbFETX8;
                                    g5Var = g5.l844Z;
                                    z2 = !((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar2)).booleanValue() && "intent_async".equalsIgnoreCase(str4) && map.containsKey("event_id");
                                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.UpcHuSs)).booleanValue() || (w00Var = hhVar.HFMOOd6dn) == null) {
                                        z3 = z14;
                                        Ads_z4 = z2;
                                        z5 = true;
                                    } else {
                                        synchronized (w00Var.ADIKda) {
                                            int UI_i9 = w00Var.QVd7WzeM.hRCPsn;
                                            if (UI_i9 <= 0) {
                                                z3 = z14;
                                                z5 = true;
                                            } else if (w00Var.VqSO4Lt) {
                                                z3 = z14;
                                                z5 = true;
                                            } else {
                                                dq0 dq0Var = w00Var.K9OlLG;
                                                z3 = z14;
                                                w00Var.ETXmI.getClass();
                                                Ads_z4 = z2;
                                                long currentTimeMillis = System.currentTimeMillis();
                                                dq0Var.whjgU();
                                                ((eq0) dq0Var.AAWjF6fH).wG8XtF(currentTimeMillis);
                                                z5 = true;
                                                w00Var.VqSO4Lt = true;
                                                w00Var.LyrUgTu.schedule(new Net_uc(27, w00Var), UI_i9, TimeUnit.MILLISECONDS);
                                            }
                                            Ads_z4 = z2;
                                        }
                                    }
                                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.EvVuT9FBt)).booleanValue() && hhVar.pCMOplmOO != null && map.get("Ads_hf") != null && ((String) map.get("Ads_hf")).equals("2") && map.get("hstp") != null) {
                                        try {
                                            String str9 = (String) map.get("hstp");
                                            str = (String) map.get("hsr");
                                            str2 = (String) map.get("hseqp");
                                            boolean equals = ((String) map.getOrDefault("hsat", "false")).equals("true");
                                            if (str != null && str2 != null) {
                                                if (!TextUtils.isEmpty(str2)) {
                                                    try {
                                                        wDcZsq = EffectShapeDefinitions.wDcZsq(new JSONObject(str2));
                                                    } catch (JSONException e3) {
                                                        int i10 = s90.whjgU;
                                                        s90.AAWjF6fH(i);
                                                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("OpenGmsgHandler.parseHsdpExtraQueryParams", e3);
                                                    }
                                                    Ads_p00 p00Var = hhVar.pCMOplmOO;
                                                    Context context2 = ((UI_zs) hgJy4y4c).getContext();
                                                    Ads_fh fhVar = new Ads_fh(hhVar, str6);
                                                    f6rOkeW = p00Var.f6rOkeW(context2);
                                                    if (f6rOkeW != null) {
                                                        f6rOkeW.open(new Pb4JcqXq(context2), str9, str, wDcZsq, equals, fhVar);
                                                    }
                                                    if (!z9) {
                                                        return;
                                                    }
                                                    try {
                                                        qc qcVar3 = PoseTrack_tc.pOZQrrMu5;
                                                        g5 g5Var3 = g5.l844Z;
                                                        if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue()) {
                                                            ((c40) hgJy4y4c).jaf6vzc1U();
                                                        }
                                                        if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(PoseTrack_tc.p0xGmRFX9)).booleanValue()) {
                                                            hgJy4y4c.qKXwb9();
                                                            return;
                                                        }
                                                        return;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        z7 = z5;
                                                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.QENyu4)).booleanValue()) {
                                                            bn.ADIKda(zsVar.getContext()).AAWjF6fH("HsdpServiceUnsampled.invokeOpen", th);
                                                        } else {
                                                            bn.HFMOOd6dn(zsVar.getContext()).AAWjF6fH("HsdpService.invokeOpen", th);
                                                        }
                                                        z9 = z7;
                                                        HashMap hashMap = new HashMap();
                                                        if (Ads_z4) {
                                                        }
                                                        if (parseUri != null) {
                                                        }
                                                    }
                                                }
                                                wDcZsq = null;
                                                Ads_p00 p00Var2 = hhVar.pCMOplmOO;
                                                Context context22 = ((UI_zs) hgJy4y4c).getContext();
                                                Ads_fh fhVar2 = new Ads_fh(hhVar, str6);
                                                f6rOkeW = p00Var2.f6rOkeW(context22);
                                                if (f6rOkeW != null) {
                                                }
                                                if (!z9) {
                                                }
                                            }
                                            s90.f6rOkeW("HSDP service parameters missing.");
                                        } catch (Throwable th2) {
                                            th = th2;
                                            z7 = z9;
                                        }
                                    }
                                    HashMap hashMap2 = new HashMap();
                                    if (Ads_z4) {
                                        gh ghVar = new gh(hhVar, z9, hgJy4y4c, hashMap2, map);
                                        hhVar = hhVar;
                                        hgJy4y4c = hgJy4y4c;
                                        map = map;
                                        hhVar.ADIKda = ghVar;
                                        z6 = false;
                                    } else {
                                        z6 = z9;
                                    }
                                    if (parseUri != null) {
                                        if (!z3 || hhVar.l844Z == null || !hhVar.UgSSdblux(hgJy4y4c, zsVar.getContext(), parseUri.getData().toString(), str6)) {
                                            zsVar.YjE2wtb2(new cm(parseUri, hhVar.ADIKda), z6, z13, str6);
                                            return;
                                        } else {
                                            if (Ads_z4) {
                                                hashMap2.put((String) map.get("event_id"), Boolean.TRUE);
                                                ((ii) hgJy4y4c).ezDzCv6("openIntentAsync", hashMap2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    if (!TextUtils.isEmpty(str3)) {
                                        str3 = UI_hh.ul9uLJUM(UI_hh.ezDzCv6(zsVar.getContext(), zsVar.hRCPsn(), Uri.parse(str3), zsVar.EdgpIq(), zsVar.pCMOplmOO(), zsVar.M2b6zB())).toString();
                                    }
                                    if (!z3 || hhVar.l844Z == null || !hhVar.UgSSdblux(hgJy4y4c, zsVar.getContext(), str3, str6)) {
                                        zsVar.YjE2wtb2(new cm((String) map.get("i"), str3, (String) map.get("m"), (String) map.get("p"), (String) map.get("c"), (String) map.get("f"), (String) map.get("e"), hhVar.ADIKda), z6, z13, str6);
                                        return;
                                    } else {
                                        if (Ads_z4) {
                                            hashMap2.put((String) map.get("event_id"), Boolean.TRUE);
                                            ((ii) hgJy4y4c).ezDzCv6("openIntentAsync", hashMap2);
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                            parseUri.setData(ul9uLJUM2);
                            qc qcVar22 = PoseTrack_tc.JxbFETX8;
                            g5Var = g5.l844Z;
                            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar22)).booleanValue()) {
                            }
                            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.UpcHuSs)).booleanValue()) {
                            }
                            z3 = z14;
                            Ads_z4 = z2;
                            z5 = true;
                            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.EvVuT9FBt)).booleanValue()) {
                                String str92 = (String) map.get("hstp");
                                str = (String) map.get("hsr");
                                str2 = (String) map.get("hseqp");
                                boolean equals2 = ((String) map.getOrDefault("hsat", "false")).equals("true");
                                if (str != null) {
                                    if (!TextUtils.isEmpty(str2)) {
                                    }
                                    wDcZsq = null;
                                    Ads_p00 p00Var22 = hhVar.pCMOplmOO;
                                    Context context222 = ((UI_zs) hgJy4y4c).getContext();
                                    Ads_fh fhVar22 = new Ads_fh(hhVar, str6);
                                    f6rOkeW = p00Var22.f6rOkeW(context222);
                                    if (f6rOkeW != null) {
                                    }
                                    if (!z9) {
                                    }
                                }
                                s90.f6rOkeW("HSDP service parameters missing.");
                            }
                            HashMap hashMap22 = new HashMap();
                            if (Ads_z4) {
                            }
                            if (parseUri != null) {
                            }
                        }
                    }
                    i = 4;
                    qc qcVar222 = PoseTrack_tc.JxbFETX8;
                    g5Var = g5.l844Z;
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar222)).booleanValue()) {
                    }
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.UpcHuSs)).booleanValue()) {
                    }
                    z3 = z14;
                    Ads_z4 = z2;
                    z5 = true;
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.EvVuT9FBt)).booleanValue()) {
                    }
                    HashMap hashMap222 = new HashMap();
                    if (Ads_z4) {
                    }
                    if (parseUri != null) {
                    }
                }
                parseUri = null;
                if (parseUri != null) {
                    data = parseUri.getData();
                    if (!Uri.EMPTY.equals(data)) {
                    }
                }
                i = 4;
                qc qcVar2222 = PoseTrack_tc.JxbFETX8;
                g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar2222)).booleanValue()) {
                }
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.UpcHuSs)).booleanValue()) {
                }
                z3 = z14;
                Ads_z4 = z2;
                z5 = true;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.EvVuT9FBt)).booleanValue()) {
                }
                HashMap hashMap2222 = new HashMap();
                if (Ads_z4) {
                }
                if (parseUri != null) {
                }
                break;
            case 16:
                UI_zs zsVar2 = (UI_zs) obj;
                zm0 zm0Var = (zm0) this.AAWjF6fH;
                zsVar2.Wfzx5PyIL(zm0Var, (bn0) this.QVd7WzeM);
                Graphics_xt WfEYtijf = zsVar2.WfEYtijf();
                qc qcVar4 = PoseTrack_tc.QIEm9345;
                g5 g5Var4 = g5.l844Z;
                if (((Boolean) g5Var4.ezDzCv6.f6rOkeW(qcVar4)).booleanValue() && WfEYtijf != null) {
                    sw swVar = (sw) this.ETXmI;
                    b80 b80Var = (b80) this.yzolvGg;
                    WfEYtijf.HyZdy(swVar, b80Var.ADIKda, b80Var.AAWjF6fH);
                    WfEYtijf.DeqBrqJkz(swVar, b80Var.ADIKda, b80Var.ul9uLJUM);
                }
                if (!((Boolean) g5Var4.ezDzCv6.f6rOkeW(PoseTrack_tc.gkW2pCA)).booleanValue() || WfEYtijf == null) {
                    return;
                }
                UI_lt ltVar = WfEYtijf.ADIKda;
                if (h32.YjE2wtb2.u7AVZt5.f6rOkeW(ltVar.getContext())) {
                    WfEYtijf.ul9uLJUM("/logScionEvent");
                    new HashMap();
                    WfEYtijf.ezDzCv6("/logScionEvent", new PoseTrack_vg(ltVar.getContext(), i3, zm0Var.rhcemTaC));
                    return;
                }
                return;
            default:
                rq0 rq0Var = (rq0) this.yzolvGg;
                hp0 hp0Var = (hp0) this.AAWjF6fH;
                d32 d32Var = (d32) obj;
                if (hp0Var != null) {
                    hp0Var.whjgU(d32Var == d32.ADIKda);
                    kp0 kp0Var = (kp0) this.QVd7WzeM;
                    if (kp0Var == null) {
                        rq0Var.UgSSdblux.whjgU(hp0Var.yzolvGg());
                    } else {
                        kp0Var.f6rOkeW(hp0Var);
                        kp0Var.pCMOplmOO();
                    }
                }
                h20 h20Var = (h20) this.ETXmI;
                if (h20Var == null) {
                    return;
                }
                String str10 = rq0Var.ul9uLJUM.QVd7WzeM;
                if (TextUtils.isEmpty(str10)) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str10);
                    String optString = jSONObject.optString("type");
                    String optString2 = jSONObject.optString("precision");
                    String optString3 = jSONObject.optString("currency");
                    long optLong = jSONObject.optLong(ES6Iterator.VALUE_PROPERTY, 0L);
                    int hashCode2 = optString.hashCode();
                    int i11 = 3;
                    if (hashCode2 == 66934) {
                        if (optString.equals("CPC")) {
                            i2 = 2;
                            hashCode = optString2.hashCode();
                            if (hashCode != -2131980260) {
                            }
                        }
                        i2 = 0;
                        hashCode = optString2.hashCode();
                        if (hashCode != -2131980260) {
                        }
                    } else if (hashCode2 != 66944) {
                        if (hashCode2 == 1349395245 && optString.equals("ONE_PIXEL")) {
                            optLong /= 1000;
                            i2 = 3;
                            hashCode = optString2.hashCode();
                            if (hashCode != -2131980260) {
                                if (optString2.equals("ESTIMATED")) {
                                    i11 = 1;
                                    c32Var = new c32(i2, i11, optLong, optString3);
                                    if (EffectDef_swMCD5Wa.DeqBrqJkz((mn0) h20Var.ETXmI.f6rOkeW.AAWjF6fH) == 1) {
                                    }
                                }
                                i11 = 0;
                                c32Var = new c32(i2, i11, optLong, optString3);
                                if (EffectDef_swMCD5Wa.DeqBrqJkz((mn0) h20Var.ETXmI.f6rOkeW.AAWjF6fH) == 1) {
                                }
                            } else if (hashCode == 399232571) {
                                break;
                            } else {
                                if (hashCode == 1271254246 && optString2.equals("PUBLISHER_PROVIDED")) {
                                    i11 = 2;
                                    c32Var = new c32(i2, i11, optLong, optString3);
                                    if ((EffectDef_swMCD5Wa.DeqBrqJkz((mn0) h20Var.ETXmI.f6rOkeW.AAWjF6fH) == 1) && h20Var.AAWjF6fH.NrZbcH && h20Var.QVd7WzeM.compareAndSet(false, true)) {
                                        h20Var.jjkMY231E(new l10(i3, c32Var));
                                        return;
                                    }
                                    return;
                                }
                                i11 = 0;
                                c32Var = new c32(i2, i11, optLong, optString3);
                                if (EffectDef_swMCD5Wa.DeqBrqJkz((mn0) h20Var.ETXmI.f6rOkeW.AAWjF6fH) == 1) {
                                    h20Var.jjkMY231E(new l10(i3, c32Var));
                                    return;
                                }
                                return;
                            }
                        }
                        i2 = 0;
                        hashCode = optString2.hashCode();
                        if (hashCode != -2131980260) {
                        }
                    } else {
                        if (optString.equals("CPM")) {
                            i2 = 1;
                            hashCode = optString2.hashCode();
                            if (hashCode != -2131980260) {
                            }
                        }
                        i2 = 0;
                        hashCode = optString2.hashCode();
                        if (hashCode != -2131980260) {
                        }
                    }
                } catch (JSONException e4) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("UrlPinger.pingUrl", e4);
                    return;
                }
                break;
        }
    }

    @Override // defpackage.r40
    public zm0 ul9uLJUM() {
        return (zm0) this.AAWjF6fH;
    }

    @Override // defpackage.hKeKKE8J
    public Dr4CJZP v1apS(Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        if (((Dr4CJZP) this.yzolvGg) == null) {
            this.yzolvGg = dr4CJZP3.ezDzCv6();
        }
        Dr4CJZP dr4CJZP4 = (Dr4CJZP) this.yzolvGg;
        if (dr4CJZP4 == null) {
            EffectDef_kpF3wsvz.IlzY9q("endVelocityVector");
            throw null;
        }
        int whjgU = dr4CJZP4.whjgU();
        int i = 0;
        while (true) {
            Dr4CJZP dr4CJZP5 = (Dr4CJZP) this.yzolvGg;
            if (i >= whjgU) {
                if (dr4CJZP5 != null) {
                    return dr4CJZP5;
                }
                EffectDef_kpF3wsvz.IlzY9q("endVelocityVector");
                throw null;
            }
            if (dr4CJZP5 == null) {
                EffectDef_kpF3wsvz.IlzY9q("endVelocityVector");
                throw null;
            }
            dr4CJZP5.l844Z(((zueg7c) this.AAWjF6fH).get(i).ul9uLJUM(dr4CJZP.f6rOkeW(i), dr4CJZP2.f6rOkeW(i), dr4CJZP3.f6rOkeW(i)), i);
            i++;
        }
    }

    public x10 wZgCypW(Set set) {
        return new x10(set);
    }

    public void yzolvGg() {
        this.ETXmI = 16;
    }

    public UI_ktUO5n5xH(View view, UI_zs zsVar, wy wyVar, an0 an0Var) {
        this.ADIKda = 15;
        this.QVd7WzeM = view;
        this.yzolvGg = zsVar;
        this.AAWjF6fH = wyVar;
        this.ETXmI = an0Var;
    }

    public /* synthetic */ UI_ktUO5n5xH(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
    }

    public /* synthetic */ UI_ktUO5n5xH(Object obj, Object obj2, Object obj3, Object obj4, boolean Ads_z, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
        this.ETXmI = obj4;
        this.yzolvGg = obj;
    }

    public UI_ktUO5n5xH(UI_SfPYoFu sfPYoFu, x00 x00Var, Executor executor) {
        this.ADIKda = 19;
        this.AAWjF6fH = sfPYoFu;
        this.QVd7WzeM = x00Var;
        this.ETXmI = executor;
    }

    public UI_ktUO5n5xH(zm0 zm0Var, vk vkVar, PIWWIs pIWWIs) {
        this.ADIKda = 17;
        this.yzolvGg = null;
        this.AAWjF6fH = zm0Var;
        this.QVd7WzeM = vkVar;
        this.ETXmI = pIWWIs;
    }

    public /* synthetic */ UI_ktUO5n5xH(AudioTrack audioTrack, UI_c30 c30Var) {
        this.ADIKda = 25;
        this.AAWjF6fH = audioTrack;
        this.QVd7WzeM = c30Var;
        Handler K9OlLG = to0.K9OlLG();
        this.ETXmI = K9OlLG;
        AudioRouting.OnRoutingChangedListener onRoutingChangedListener = new AudioRouting.OnRoutingChangedListener() { // from class: z22
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final /* synthetic */ void onRoutingChanged(AudioRouting audioRouting) {
                UI_ktUO5n5xH ktuo5n5xh = UI_ktUO5n5xH.this;
                if (((z22) ktuo5n5xh.yzolvGg) == null) {
                    return;
                }
                EffectDef_r20.rinpGNjq6().execute(new wt1(ktuo5n5xh, 7, audioRouting));
            }
        };
        this.yzolvGg = onRoutingChangedListener;
        audioTrack.addOnRoutingChangedListener(onRoutingChangedListener, K9OlLG);
    }

    public UI_ktUO5n5xH(g0 g0Var, BlockingQueue blockingQueue, UI_uv0 uv0Var) {
        this.ADIKda = 12;
        this.AAWjF6fH = new HashMap();
        this.yzolvGg = uv0Var;
        this.QVd7WzeM = g0Var;
        this.ETXmI = blockingQueue;
    }

    public UI_ktUO5n5xH(k30 k30Var) {
        this.ADIKda = 21;
        this.QVd7WzeM = this;
        this.AAWjF6fH = k30Var;
        or1 f6rOkeW = or1.f6rOkeW(new UI_l00((qr1) k30Var.whjgU, (qr1) k30Var.ul9uLJUM, (or1) k30Var.ETXmI, or1.f6rOkeW(EffectDef_mkhcLAB.AAWjF6fH), (or1) k30Var.LyrUgTu, (or1) k30Var.ADIKda, (qr1) k30Var.l844Z));
        this.ETXmI = f6rOkeW;
        this.yzolvGg = or1.f6rOkeW(new UI_l00((qr1) k30Var.ul9uLJUM, f6rOkeW, (or1) k30Var.ETXmI, (or1) k30Var.QVd7WzeM, or1.f6rOkeW(EffectDef_rFNUJbAal.AAWjF6fH), new cw0(4, this), (qr1) k30Var.l844Z));
    }

    public UI_ktUO5n5xH(UI_d22 d22Var, gd gdVar, Bundle bundle, Context context, Uri uri) {
        this.ADIKda = 24;
        this.AAWjF6fH = gdVar;
        this.QVd7WzeM = bundle;
        this.ETXmI = context;
        this.yzolvGg = uri;
    }

    public UI_ktUO5n5xH(WorkDatabase_Impl workDatabase_Impl) {
        this.ADIKda = 0;
        this.AAWjF6fH = workDatabase_Impl;
        this.QVd7WzeM = new WorkMgr_SxV8nZO(workDatabase_Impl, 2);
        this.ETXmI = new WorkMgr_yEzJerM(workDatabase_Impl, 0);
        this.yzolvGg = new WorkMgr_yEzJerM(workDatabase_Impl, 1);
    }

    public UI_ktUO5n5xH(List list, dLG4I dlg4i, dLG4I dlg4i2, dLG4I dlg4i3) {
        this.ADIKda = 8;
        list.getClass();
        dlg4i.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        this.AAWjF6fH = list;
        this.QVd7WzeM = dlg4i;
        this.ETXmI = dlg4i2;
        this.yzolvGg = dlg4i3;
    }

    public /* synthetic */ UI_ktUO5n5xH(int i, boolean Ads_z) {
        this.ADIKda = i;
    }

    public UI_ktUO5n5xH(int i) {
        this.ADIKda = i;
        switch (i) {
            case 22:
                this.AAWjF6fH = null;
                this.QVd7WzeM = null;
                this.ETXmI = null;
                this.yzolvGg = ba1.yzolvGg;
                break;
            case 23:
                this.AAWjF6fH = null;
                this.QVd7WzeM = null;
                this.ETXmI = null;
                this.yzolvGg = ka1.VqSO4Lt;
                break;
            default:
                fwbU16SnD fwbu16snd = EffectDef_P7QN3tBz.AAWjF6fH;
                this.AAWjF6fH = new HashMap();
                this.QVd7WzeM = new HashMap();
                this.yzolvGg = null;
                this.ETXmI = fwbu16snd;
                break;
        }
    }

    public UI_ktUO5n5xH(MMkv7 mMkv7, List list, V1flrAY6 v1flrAY6, GLRender_lv1 lv1Var, List list2) {
        this.ADIKda = 6;
        list.getClass();
        this.AAWjF6fH = mMkv7;
        this.QVd7WzeM = list;
        this.ETXmI = v1flrAY6;
        this.yzolvGg = lv1Var;
    }

    public UI_ktUO5n5xH(zueg7c zueg7cVar) {
        this.ADIKda = 9;
        this.AAWjF6fH = zueg7cVar;
    }

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public UI_ktUO5n5xH(F40XL5Fw f40XL5Fw) {
        this(new UI_uv0(17, f40XL5Fw));
        this.ADIKda = 9;
    }

    public UI_ktUO5n5xH(List list, Map map, float[] fArr, dLG4I dlg4i) {
        this.ADIKda = 3;
        map.getClass();
        fArr.getClass();
        this.AAWjF6fH = list;
        this.QVd7WzeM = map;
        this.ETXmI = fArr;
        this.yzolvGg = dlg4i;
    }
}
