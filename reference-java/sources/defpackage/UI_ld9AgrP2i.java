package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.RemoteException;
import android.view.View;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public class UI_ld9AgrP2i implements uOUQE, xN5HsWy5r, wYaBjj, INDktqpx, m6fd1, B1IL0ID, fj0NI, j81, Xaz5EbFQ, y71, qq, dPByL {
    public static final Object ETXmI = new Object();
    public static volatile UI_ld9AgrP2i QVd7WzeM;
    public static volatile UI_ld9AgrP2i yzolvGg;
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public UI_ld9AgrP2i(int i) {
        this.ADIKda = i;
        switch (i) {
            case 1:
                this.AAWjF6fH = new ConcurrentHashMap();
                break;
            case 7:
                this.AAWjF6fH = new FlDeH(EffectDef_VVuLd.ezDzCv6);
                break;
            case 11:
                int i2 = 3;
                this.AAWjF6fH = Build.VERSION.SDK_INT >= 28 ? new Graphics_eUIIUBuip(i2) : new Graphics_gYOzq72AO(i2);
                break;
            case 15:
                break;
            case 19:
                this.AAWjF6fH = new CountDownLatch(1);
                break;
            case 22:
                this.AAWjF6fH = new ArrayDeque();
                break;
            case 27:
                this.AAWjF6fH = new WeakHashMap();
                break;
            default:
                this.AAWjF6fH = new HashSet();
                break;
        }
    }

    public static qHHFfY4 AAWjF6fH(bY81JwVKU by81jwvku) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("work_spec_id", new x0erTkFc("work_spec_id", "TEXT", 1, null, 1, true));
        hashMap.put("prerequisite_id", new x0erTkFc("prerequisite_id", "TEXT", 2, null, 1, true));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new flQE0OxO("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        hashSet.add(new flQE0OxO("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new BHy6AwzFX("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        hashSet2.add(new BHy6AwzFX("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
        YSPW6i ySPW6i = new YSPW6i("Dependency", hashMap, hashSet, hashSet2);
        YSPW6i f6rOkeW = YSPW6i.f6rOkeW(by81jwvku, "Dependency");
        if (!ySPW6i.equals(f6rOkeW)) {
            return new qHHFfY4(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + ySPW6i + "\n Found:\n" + f6rOkeW);
        }
        HashMap hashMap2 = new HashMap(30);
        hashMap2.put("id", new x0erTkFc("id", "TEXT", 1, null, 1, true));
        hashMap2.put("state", new x0erTkFc("state", "INTEGER", 0, null, 1, true));
        hashMap2.put("worker_class_name", new x0erTkFc("worker_class_name", "TEXT", 0, null, 1, true));
        hashMap2.put("input_merger_class_name", new x0erTkFc("input_merger_class_name", "TEXT", 0, null, 1, true));
        hashMap2.put("input", new x0erTkFc("input", "BLOB", 0, null, 1, true));
        hashMap2.put("output", new x0erTkFc("output", "BLOB", 0, null, 1, true));
        hashMap2.put("initial_delay", new x0erTkFc("initial_delay", "INTEGER", 0, null, 1, true));
        hashMap2.put("interval_duration", new x0erTkFc("interval_duration", "INTEGER", 0, null, 1, true));
        hashMap2.put("flex_duration", new x0erTkFc("flex_duration", "INTEGER", 0, null, 1, true));
        hashMap2.put("run_attempt_count", new x0erTkFc("run_attempt_count", "INTEGER", 0, null, 1, true));
        hashMap2.put("backoff_policy", new x0erTkFc("backoff_policy", "INTEGER", 0, null, 1, true));
        hashMap2.put("backoff_delay_duration", new x0erTkFc("backoff_delay_duration", "INTEGER", 0, null, 1, true));
        hashMap2.put("last_enqueue_time", new x0erTkFc("last_enqueue_time", "INTEGER", 0, "-1", 1, true));
        hashMap2.put("minimum_retention_duration", new x0erTkFc("minimum_retention_duration", "INTEGER", 0, null, 1, true));
        hashMap2.put("schedule_requested_at", new x0erTkFc("schedule_requested_at", "INTEGER", 0, null, 1, true));
        hashMap2.put("run_in_foreground", new x0erTkFc("run_in_foreground", "INTEGER", 0, null, 1, true));
        hashMap2.put("out_of_quota_policy", new x0erTkFc("out_of_quota_policy", "INTEGER", 0, null, 1, true));
        hashMap2.put("period_count", new x0erTkFc("period_count", "INTEGER", 0, "0", 1, true));
        hashMap2.put("generation", new x0erTkFc("generation", "INTEGER", 0, "0", 1, true));
        hashMap2.put("next_schedule_time_override", new x0erTkFc("next_schedule_time_override", "INTEGER", 0, "9223372036854775807", 1, true));
        hashMap2.put("next_schedule_time_override_generation", new x0erTkFc("next_schedule_time_override_generation", "INTEGER", 0, "0", 1, true));
        hashMap2.put("stop_reason", new x0erTkFc("stop_reason", "INTEGER", 0, "-256", 1, true));
        hashMap2.put("required_network_type", new x0erTkFc("required_network_type", "INTEGER", 0, null, 1, true));
        hashMap2.put("requires_charging", new x0erTkFc("requires_charging", "INTEGER", 0, null, 1, true));
        hashMap2.put("requires_device_idle", new x0erTkFc("requires_device_idle", "INTEGER", 0, null, 1, true));
        hashMap2.put("requires_battery_not_low", new x0erTkFc("requires_battery_not_low", "INTEGER", 0, null, 1, true));
        hashMap2.put("requires_storage_not_low", new x0erTkFc("requires_storage_not_low", "INTEGER", 0, null, 1, true));
        hashMap2.put("trigger_content_update_delay", new x0erTkFc("trigger_content_update_delay", "INTEGER", 0, null, 1, true));
        hashMap2.put("trigger_max_content_delay", new x0erTkFc("trigger_max_content_delay", "INTEGER", 0, null, 1, true));
        hashMap2.put("content_uri_triggers", new x0erTkFc("content_uri_triggers", "BLOB", 0, null, 1, true));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new BHy6AwzFX("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
        hashSet4.add(new BHy6AwzFX("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
        YSPW6i ySPW6i2 = new YSPW6i("WorkSpec", hashMap2, hashSet3, hashSet4);
        YSPW6i f6rOkeW2 = YSPW6i.f6rOkeW(by81jwvku, "WorkSpec");
        if (!ySPW6i2.equals(f6rOkeW2)) {
            return new qHHFfY4(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + ySPW6i2 + "\n Found:\n" + f6rOkeW2);
        }
        HashMap hashMap3 = new HashMap(2);
        hashMap3.put("tag", new x0erTkFc("tag", "TEXT", 1, null, 1, true));
        hashMap3.put("work_spec_id", new x0erTkFc("work_spec_id", "TEXT", 2, null, 1, true));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new flQE0OxO("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new BHy6AwzFX("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        YSPW6i ySPW6i3 = new YSPW6i("WorkTag", hashMap3, hashSet5, hashSet6);
        YSPW6i f6rOkeW3 = YSPW6i.f6rOkeW(by81jwvku, "WorkTag");
        if (!ySPW6i3.equals(f6rOkeW3)) {
            return new qHHFfY4(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + ySPW6i3 + "\n Found:\n" + f6rOkeW3);
        }
        HashMap hashMap4 = new HashMap(3);
        hashMap4.put("work_spec_id", new x0erTkFc("work_spec_id", "TEXT", 1, null, 1, true));
        hashMap4.put("generation", new x0erTkFc("generation", "INTEGER", 2, "0", 1, true));
        hashMap4.put("system_id", new x0erTkFc("system_id", "INTEGER", 0, null, 1, true));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new flQE0OxO("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        YSPW6i ySPW6i4 = new YSPW6i("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
        YSPW6i f6rOkeW4 = YSPW6i.f6rOkeW(by81jwvku, "SystemIdInfo");
        if (!ySPW6i4.equals(f6rOkeW4)) {
            return new qHHFfY4(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + ySPW6i4 + "\n Found:\n" + f6rOkeW4);
        }
        HashMap hashMap5 = new HashMap(2);
        hashMap5.put("name", new x0erTkFc("name", "TEXT", 1, null, 1, true));
        hashMap5.put("work_spec_id", new x0erTkFc("work_spec_id", "TEXT", 2, null, 1, true));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new flQE0OxO("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new BHy6AwzFX("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        YSPW6i ySPW6i5 = new YSPW6i("WorkName", hashMap5, hashSet8, hashSet9);
        YSPW6i f6rOkeW5 = YSPW6i.f6rOkeW(by81jwvku, "WorkName");
        if (!ySPW6i5.equals(f6rOkeW5)) {
            return new qHHFfY4(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + ySPW6i5 + "\n Found:\n" + f6rOkeW5);
        }
        HashMap hashMap6 = new HashMap(2);
        hashMap6.put("work_spec_id", new x0erTkFc("work_spec_id", "TEXT", 1, null, 1, true));
        hashMap6.put("progress", new x0erTkFc("progress", "BLOB", 0, null, 1, true));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new flQE0OxO("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        YSPW6i ySPW6i6 = new YSPW6i("WorkProgress", hashMap6, hashSet10, new HashSet(0));
        YSPW6i f6rOkeW6 = YSPW6i.f6rOkeW(by81jwvku, "WorkProgress");
        if (!ySPW6i6.equals(f6rOkeW6)) {
            return new qHHFfY4(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + ySPW6i6 + "\n Found:\n" + f6rOkeW6);
        }
        HashMap hashMap7 = new HashMap(2);
        hashMap7.put("key", new x0erTkFc("key", "TEXT", 1, null, 1, true));
        hashMap7.put("long_value", new x0erTkFc("long_value", "INTEGER", 0, null, 1, false));
        YSPW6i ySPW6i7 = new YSPW6i("Preference", hashMap7, new HashSet(0), new HashSet(0));
        YSPW6i f6rOkeW7 = YSPW6i.f6rOkeW(by81jwvku, "Preference");
        if (ySPW6i7.equals(f6rOkeW7)) {
            return new qHHFfY4(true, (String) null);
        }
        return new qHHFfY4(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + ySPW6i7 + "\n Found:\n" + f6rOkeW7);
    }

    public static UI_ld9AgrP2i ADIKda() {
        if (yzolvGg == null) {
            synchronized (ETXmI) {
                try {
                    if (yzolvGg == null) {
                        yzolvGg = new UI_ld9AgrP2i(1);
                    }
                } finally {
                }
            }
        }
        UI_ld9AgrP2i ld9agrp2i = yzolvGg;
        GLRender_Nah0nt.rj2oTU(ld9agrp2i);
        return ld9agrp2i;
    }

    public static WF91rOL2 LyrUgTu(UI_ld9AgrP2i ld9agrp2i, int i) {
        PoseTrack_PGGFC5a1 pGGFC5a1 = (PoseTrack_PGGFC5a1) ld9agrp2i.AAWjF6fH;
        pXEiAqk kYyJL6z = Graphics_eUIIUBuip.kYyJL6z();
        dLG4I l844Z = kYyJL6z != null ? kYyJL6z.l844Z() : null;
        pXEiAqk u7AVZt5 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z);
        try {
            IuXBIv8 iuXBIv8 = (IuXBIv8) pGGFC5a1.UgSSdblux.getValue();
            Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
            return pGGFC5a1.K9OlLG.f6rOkeW(i, iuXBIv8.AAWjF6fH, pGGFC5a1.ul9uLJUM, new Graphics_Owk69U7t(i, iuXBIv8));
        } catch (Throwable th) {
            Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
            throw th;
        }
    }

    public static void pCMOplmOO(bY81JwVKU by81jwvku) {
        SQLiteDatabase sQLiteDatabase = by81jwvku.ADIKda;
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
    }

    public void ETXmI() {
        GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) this.AAWjF6fH;
        HashMap hashMap = qcmlacwn.rDKpR1;
        if (hashMap.isEmpty()) {
            return;
        }
        Set keySet = hashMap.keySet();
        keySet.getClass();
        for (String str : BVWVeKmIb.ChGta(keySet)) {
            str.getClass();
            qcmlacwn.UhKhm3qDn(str);
        }
    }

    public void HFMOOd6dn(MKA2OqNGg mKA2OqNGg) {
        if (!mKA2OqNGg.Nz1TwXGk()) {
            C7CkTP.whjgU("DepthSortedSet.add called on an unattached node");
        }
        ((FlDeH) this.AAWjF6fH).add(mKA2OqNGg);
    }

    public void K9OlLG(int i, Object obj, W9I6SzU w9I6SzU) {
        NVX7Z3 nvx7z3 = (NVX7Z3) this.AAWjF6fH;
        nvx7z3.u7AVZt5(i, 3);
        w9I6SzU.AAWjF6fH((fYtANAXOh) obj, nvx7z3.f6rOkeW);
        nvx7z3.u7AVZt5(i, 4);
    }

    public h2 O6GpiiET() {
        return (h2) Optional.ofNullable((h2) ((ArrayDeque) this.AAWjF6fH).peek()).orElseThrow(g2.whjgU);
    }

    @Override // defpackage.wYaBjj
    public Object QVd7WzeM(PNYoZZd pNYoZZd) {
        return ((dLG4I) this.AAWjF6fH).invoke(pNYoZZd);
    }

    @Override // defpackage.m6fd1
    public void UgSSdblux(Object obj) {
        ((CountDownLatch) this.AAWjF6fH).countDown();
    }

    public void VqSO4Lt(long j, long j2, long j3) {
        int[] iArr = {1857962504, 67802545, 822753858, 1178641841, 1658857550, -1514359837, 393474692, 1520223205, 452867621};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int Ads_i8 = iArr[7];
        h2 h2Var = new h2(j, j2, j3);
        ArrayDeque arrayDeque = (ArrayDeque) this.AAWjF6fH;
        if (arrayDeque.size() >= (cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7) ^ (Ads_i8 % 452867621))) {
            throw new i2();
        }
        arrayDeque.push(h2Var);
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("DefaultGmsgHandlers.attributionReportingManager", th);
    }

    @Override // defpackage.INDktqpx
    public Object ezDzCv6() {
        switch (this.ADIKda) {
            case 17:
                return new fJvUSwX((l9r0jK) ((VEpzW) this.AAWjF6fH).ezDzCv6());
            default:
                return WorkMgr_w6epFAJOX.whjgU(((xPgZWIjS) ((UI_uv0) this.AAWjF6fH).AAWjF6fH).AAWjF6fH);
        }
    }

    @Override // defpackage.qq
    /* renamed from: f6rOkeW */
    public void mo4f6rOkeW() {
        ((vi) this.AAWjF6fH).l844Z.qLct9R1Ik();
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        switch (this.ADIKda) {
            case 9:
                Analytics_xAHeaZ xaheaz = (Analytics_xAHeaZ) ((UGWua6aB9) this.AAWjF6fH).ADIKda;
                xaheaz.getClass();
                C6ig1 c6ig1 = C6ig1.f6rOkeW;
                return C6ig1.f6rOkeW(xaheaz);
            default:
                return new J46jf((FffiRVf) ((J64n9) this.AAWjF6fH).get());
        }
    }

    @Override // defpackage.j81
    public /* synthetic */ void l844Z(long j, xi0 xi0Var) {
        EffectDef_SzY3wFc.j8bBm6Bc(j, xi0Var, (Y9v3dfF5[]) ((Net_M1A8Hm7) this.AAWjF6fH).QVd7WzeM);
    }

    @Override // defpackage.Xaz5EbFQ
    public void oi1me3gJ() {
        GLRender_OJUnVTXYQ oJUnVTXYQ = (GLRender_OJUnVTXYQ) this.AAWjF6fH;
        synchronized (oJUnVTXYQ.QVd7WzeM) {
            try {
                Ads_ca caVar = (Ads_ca) oJUnVTXYQ.ETXmI;
                if (caVar != null) {
                    oJUnVTXYQ.LyrUgTu = (ea) caVar.rGxYDgGQl();
                }
            } catch (DeadObjectException unused) {
                int i = s90.whjgU;
                s90.l844Z();
                ((GLRender_OJUnVTXYQ) this.AAWjF6fH).v1apS();
            }
            ((GLRender_OJUnVTXYQ) this.AAWjF6fH).QVd7WzeM.notifyAll();
        }
    }

    @Override // defpackage.B1IL0ID
    public void onFailure(Exception exc) {
        ((CountDownLatch) this.AAWjF6fH).countDown();
    }

    public MediaCodec_z42[] qLct9R1Ik(Handler handler, su1 su1Var, su1 su1Var2) {
        rs rsVar = (rs) this.AAWjF6fH;
        iz1 iz1Var = iz1.ETXmI;
        Context context = rsVar.ADIKda;
        NcFkgVSma ncFkgVSma = new NcFkgVSma(context);
        PoseTrack_ATPsxy9L.QsFrG(!ncFkgVSma.whjgU);
        ncFkgVSma.whjgU = true;
        boolean Ads_z = false;
        if (((Net_M1A8Hm7) ncFkgVSma.UgSSdblux) == null) {
            ncFkgVSma.UgSSdblux = new Net_M1A8Hm7(new qu[0]);
        }
        p32 p32Var = (p32) ncFkgVSma.l844Z;
        zz1 zz1Var = (zz1) ncFkgVSma.HFMOOd6dn;
        if (p32Var == null) {
            if (zz1Var == null) {
                ncFkgVSma.HFMOOd6dn = new zz1(context);
            }
            if (((ss1) ncFkgVSma.f6rOkeW) == null) {
                ncFkgVSma.f6rOkeW = ss1.rj2oTU;
            }
            UI_SfPYoFu sfPYoFu = new UI_SfPYoFu(context);
            u02 u02Var = context != null ? null : (u02) ncFkgVSma.ul9uLJUM;
            Context context2 = (Context) sfPYoFu.AAWjF6fH;
            if (context2 == null) {
                sfPYoFu.QVd7WzeM = u02Var;
            }
            zz1 zz1Var2 = (zz1) ncFkgVSma.HFMOOd6dn;
            sfPYoFu.ETXmI = zz1Var2;
            if (zz1Var2 == null) {
                sfPYoFu.ETXmI = new zz1(context2);
            }
            ncFkgVSma.l844Z = new p32(sfPYoFu);
        } else {
            PoseTrack_ATPsxy9L.QsFrG(zz1Var == null);
            PoseTrack_ATPsxy9L.QsFrG(((ss1) ncFkgVSma.f6rOkeW) == null);
        }
        MediaCodec_z32 z32Var = new MediaCodec_z32(context, new MediaCodec_ir6TacJiO(context, Ads_z), handler, su1Var2, new x32(ncFkgVSma));
        CoGiQC coGiQC = new CoGiQC();
        coGiQC.AAWjF6fH = context;
        coGiQC.QVd7WzeM = iz1.ETXmI;
        coGiQC.ETXmI = new MediaCodec_ir6TacJiO(context, Ads_z);
        coGiQC.QVd7WzeM = iz1Var;
        coGiQC.yzolvGg = handler;
        coGiQC.LyrUgTu = su1Var;
        PoseTrack_ATPsxy9L.QsFrG(!coGiQC.ADIKda);
        Handler handler2 = (Handler) coGiQC.yzolvGg;
        PoseTrack_ATPsxy9L.QsFrG((handler2 == null && ((su1) coGiQC.LyrUgTu) == null) || !(handler2 == null || ((su1) coGiQC.LyrUgTu) == null));
        coGiQC.ADIKda = true;
        return new MediaCodec_z42[]{z32Var, new MediaCodec_gl4grg(coGiQC)};
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public /* bridge */ /* synthetic */ void mo311rGxYDgGQl(Object obj) {
        String str = (String) obj;
        UI_zs zsVar = (UI_zs) this.AAWjF6fH;
        new zh(zsVar.getContext(), zsVar.nccOKIk2y().ADIKda, str, zsVar.IexGxNR() != null ? zsVar.IexGxNR().qKXwb9 : null).UJwlhs();
    }

    @Override // defpackage.Xaz5EbFQ
    public void rinpGNjq6(int i) {
        GLRender_OJUnVTXYQ oJUnVTXYQ = (GLRender_OJUnVTXYQ) this.AAWjF6fH;
        synchronized (oJUnVTXYQ.QVd7WzeM) {
            oJUnVTXYQ.LyrUgTu = null;
            oJUnVTXYQ.QVd7WzeM.notifyAll();
        }
    }

    @Override // defpackage.fj0NI
    public void rj2oTU() {
        ((CountDownLatch) this.AAWjF6fH).countDown();
    }

    public String toString() {
        switch (this.ADIKda) {
            case 7:
                return ((FlDeH) this.AAWjF6fH).toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.uOUQE
    public void ul9uLJUM(int i) {
    }

    public boolean v1apS(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i, Executor executor) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.AAWjF6fH;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((F2hTx.f6rOkeW(context).whjgU(0, packageName).flags & 2097152) != 0) {
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof az1) {
            if (executor == null) {
                executor = null;
            }
            return (Build.VERSION.SDK_INT < 29 || executor == null) ? context.bindService(intent, serviceConnection, i) : context.bindService(intent, i, executor, serviceConnection);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction());
        }
        if (executor == null) {
            executor = null;
        }
        try {
            boolean bindService = (Build.VERSION.SDK_INT < 29 || executor == null) ? context.bindService(intent, serviceConnection, i) : context.bindService(intent, i, executor, serviceConnection);
            if (bindService) {
                return bindService;
            }
            return false;
        } finally {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
        }
    }

    @Override // defpackage.dPByL
    public void wDcZsq(kYvkGUN kyvkgun) {
        try {
            ((pk) this.AAWjF6fH).rGxYDgGQl(kyvkgun.UgSSdblux());
        } catch (RemoteException unused) {
            s90.l844Z();
        }
    }

    public void wZgCypW(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.AAWjF6fH;
        if ((serviceConnection instanceof az1) || !concurrentHashMap.containsKey(serviceConnection)) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
            }
        } else {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
                }
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
    }

    @Override // defpackage.uOUQE
    public void whjgU(int i) {
    }

    public boolean yzolvGg(MKA2OqNGg mKA2OqNGg) {
        if (!mKA2OqNGg.Nz1TwXGk()) {
            C7CkTP.whjgU("DepthSortedSet.remove called on an unattached node");
        }
        return ((FlDeH) this.AAWjF6fH).remove(mKA2OqNGg);
    }

    public UI_ld9AgrP2i(Ads_cv cvVar) {
        this.ADIKda = 29;
        this.AAWjF6fH = new tw(cvVar.HFMOOd6dn, cvVar.Je7HgT, new aw(cvVar.nRQYckxJL, 22), cvVar.vm8bbaTX, cvVar.kYyJL6z, cvVar.LjzdkTaiR);
    }

    public UI_ld9AgrP2i(vi viVar) {
        this.ADIKda = 25;
        Objects.requireNonNull(viVar);
        this.AAWjF6fH = viVar;
    }

    public UI_ld9AgrP2i(Ads_al alVar, pk pkVar) {
        this.ADIKda = 26;
        this.AAWjF6fH = pkVar;
    }

    public UI_ld9AgrP2i(NVX7Z3 nvx7z3) {
        this.ADIKda = 5;
        piv5era.f6rOkeW(nvx7z3, "output");
        this.AAWjF6fH = nvx7z3;
        nvx7z3.f6rOkeW = this;
    }

    public /* synthetic */ UI_ld9AgrP2i(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    public UI_ld9AgrP2i(View view) {
        this.ADIKda = 14;
        if (Build.VERSION.SDK_INT >= 30) {
            UI_ThxSJE thxSJE = new UI_ThxSJE(14, view);
            thxSJE.LyrUgTu = view;
            this.AAWjF6fH = thxSJE;
            return;
        }
        this.AAWjF6fH = new UI_UCRH6ME(14, view);
    }

    public UI_ld9AgrP2i(Graphics_hsVucIx hsvucix) {
        this.ADIKda = 8;
        this.AAWjF6fH = new WorkMgr_kKz4q(hsvucix);
    }
}
