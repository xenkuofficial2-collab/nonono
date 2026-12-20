.class public final Landroidx/work/impl/WorkDatabase_Impl;
.super Landroidx/work/impl/WorkDatabase;
.source "SourceFile"


# instance fields
.field public volatile ETXmI:LWorkMgr_kKz4q;

.field public volatile K9OlLG:LPoseTrack_BwRocq;

.field public volatile LyrUgTu:LUI_ktUO5n5xH;

.field public volatile QVd7WzeM:LWorkMgr_xPpWBp;

.field public volatile VqSO4Lt:LWorkMgr_UtE8I3HR0;

.field public volatile wZgCypW:LWorkMgr_ODfsaj;

.field public volatile yzolvGg:LAssetMgmt_rZXh6A5;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroidx/work/impl/WorkDatabase;-><init>()V

    return-void
.end method


# virtual methods
.method public final AAWjF6fH()Ljava/util/Map;
    .locals 2

    new-instance p0, Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    const-class v1, LWorkMgr_xPpWBp;

    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v1, LWorkMgr_kKz4q;

    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v1, LAssetMgmt_rZXh6A5;

    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v1, LUI_ktUO5n5xH;

    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v1, LWorkMgr_ODfsaj;

    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v1, LPoseTrack_BwRocq;

    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v1, LWorkMgr_UtE8I3HR0;

    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v1, LEffectDef_wMIEmhTEE;

    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object p0
.end method

.method public final ADIKda()Ljava/util/Set;
    .locals 0

    new-instance p0, Ljava/util/HashSet;

    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    return-object p0
.end method

.method public final ETXmI()LWorkMgr_UtE8I3HR0;
    .locals 1

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->VqSO4Lt:LWorkMgr_UtE8I3HR0;

    if-eqz v0, :cond_0

    iget-object p0, p0, Landroidx/work/impl/WorkDatabase_Impl;->VqSO4Lt:LWorkMgr_UtE8I3HR0;

    return-object p0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->VqSO4Lt:LWorkMgr_UtE8I3HR0;

    if-nez v0, :cond_1

    new-instance v0, LWorkMgr_UtE8I3HR0;

    invoke-direct {v0, p0}, LWorkMgr_UtE8I3HR0;-><init>(Landroidx/work/impl/WorkDatabase;)V

    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->VqSO4Lt:LWorkMgr_UtE8I3HR0;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->VqSO4Lt:LWorkMgr_UtE8I3HR0;

    monitor-exit p0

    return-object v0

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final HFMOOd6dn(Ljava/util/Map;)Ljava/util/List;
    .locals 6

    new-instance p0, LWorkMgr_no9P81zud;

    const/16 p1, 0xa

    const/16 v0, 0xd

    const/16 v1, 0xe

    invoke-direct {p0, v0, v1, p1}, LWorkMgr_no9P81zud;-><init>(III)V

    new-instance p1, LWorkMgr_no9P81zud;

    const/16 v2, 0xb

    invoke-direct {p1, v2}, LWorkMgr_no9P81zud;-><init>(I)V

    new-instance v2, LWorkMgr_no9P81zud;

    const/16 v3, 0xc

    const/16 v4, 0x10

    const/16 v5, 0x11

    invoke-direct {v2, v4, v5, v3}, LWorkMgr_no9P81zud;-><init>(III)V

    new-instance v3, LWorkMgr_no9P81zud;

    const/16 v4, 0x12

    invoke-direct {v3, v5, v4, v0}, LWorkMgr_no9P81zud;-><init>(III)V

    new-instance v0, LWorkMgr_no9P81zud;

    const/16 v5, 0x13

    invoke-direct {v0, v4, v5, v1}, LWorkMgr_no9P81zud;-><init>(III)V

    new-instance v1, LWorkMgr_no9P81zud;

    const/16 v4, 0xf

    invoke-direct {v1, v4}, LWorkMgr_no9P81zud;-><init>(I)V

    const/4 v4, 0x6

    new-array v4, v4, [LboC2Gc9;

    const/4 v5, 0x0

    aput-object p0, v4, v5

    const/4 p0, 0x1

    aput-object p1, v4, p0

    const/4 p0, 0x2

    aput-object v2, v4, p0

    const/4 p0, 0x3

    aput-object v3, v4, p0

    const/4 p0, 0x4

    aput-object v0, v4, p0

    const/4 p0, 0x5

    aput-object v1, v4, p0

    invoke-static {v4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public final K9OlLG()LUI_ktUO5n5xH;
    .locals 1

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->LyrUgTu:LUI_ktUO5n5xH;

    if-eqz v0, :cond_0

    iget-object p0, p0, Landroidx/work/impl/WorkDatabase_Impl;->LyrUgTu:LUI_ktUO5n5xH;

    return-object p0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->LyrUgTu:LUI_ktUO5n5xH;

    if-nez v0, :cond_1

    new-instance v0, LUI_ktUO5n5xH;

    invoke-direct {v0, p0}, LUI_ktUO5n5xH;-><init>(Landroidx/work/impl/WorkDatabase_Impl;)V

    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->LyrUgTu:LUI_ktUO5n5xH;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->LyrUgTu:LUI_ktUO5n5xH;

    monitor-exit p0

    return-object v0

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final O6GpiiET()LAssetMgmt_rZXh6A5;
    .locals 3

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->yzolvGg:LAssetMgmt_rZXh6A5;

    if-eqz v0, :cond_0

    iget-object p0, p0, Landroidx/work/impl/WorkDatabase_Impl;->yzolvGg:LAssetMgmt_rZXh6A5;

    return-object p0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->yzolvGg:LAssetMgmt_rZXh6A5;

    if-nez v0, :cond_1

    new-instance v0, LAssetMgmt_rZXh6A5;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p0, v0, LAssetMgmt_rZXh6A5;->ADIKda:Ljava/lang/Object;

    new-instance v1, LWorkMgr_SxV8nZO;

    const/4 v2, 0x6

    invoke-direct {v1, p0, v2}, LWorkMgr_SxV8nZO;-><init>(Landroidx/work/impl/WorkDatabase;I)V

    iput-object v1, v0, LAssetMgmt_rZXh6A5;->AAWjF6fH:Ljava/lang/Object;

    new-instance v1, LWorkMgr_yEzJerM;

    const/16 v2, 0x14

    invoke-direct {v1, p0, v2}, LWorkMgr_yEzJerM;-><init>(Landroidx/work/impl/WorkDatabase;I)V

    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->yzolvGg:LAssetMgmt_rZXh6A5;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->yzolvGg:LAssetMgmt_rZXh6A5;

    monitor-exit p0

    return-object v0

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final UgSSdblux()LWorkMgr_kKz4q;
    .locals 1

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->ETXmI:LWorkMgr_kKz4q;

    if-eqz v0, :cond_0

    iget-object p0, p0, Landroidx/work/impl/WorkDatabase_Impl;->ETXmI:LWorkMgr_kKz4q;

    return-object p0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->ETXmI:LWorkMgr_kKz4q;

    if-nez v0, :cond_1

    new-instance v0, LWorkMgr_kKz4q;

    invoke-direct {v0, p0}, LWorkMgr_kKz4q;-><init>(Landroidx/work/impl/WorkDatabase_Impl;)V

    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->ETXmI:LWorkMgr_kKz4q;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->ETXmI:LWorkMgr_kKz4q;

    monitor-exit p0

    return-object v0

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final l844Z(LOuYkTrt;)Lw6bMYA;
    .locals 6

    new-instance v3, LWorkMgr_w0;

    new-instance v0, LUI_ld9AgrP2i;

    const/16 v1, 0x10

    invoke-direct {v0, v1, p0}, LUI_ld9AgrP2i;-><init>(ILjava/lang/Object;)V

    invoke-direct {v3, p1, v0}, LWorkMgr_w0;-><init>(LOuYkTrt;LUI_ld9AgrP2i;)V

    iget-object v1, p1, LOuYkTrt;->f6rOkeW:Landroid/content/Context;

    iget-object v2, p1, LOuYkTrt;->whjgU:Ljava/lang/String;

    new-instance v0, Lss89Nh;

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Lss89Nh;-><init>(Landroid/content/Context;Ljava/lang/String;LWorkMgr_w0;ZZ)V

    iget-object p0, p1, LOuYkTrt;->ezDzCv6:LXGjaVQZv;

    invoke-interface {p0, v0}, LXGjaVQZv;->UgSSdblux(Lss89Nh;)Lw6bMYA;

    move-result-object p0

    return-object p0
.end method

.method public final qLct9R1Ik()LWorkMgr_ODfsaj;
    .locals 1

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->wZgCypW:LWorkMgr_ODfsaj;

    if-eqz v0, :cond_0

    iget-object p0, p0, Landroidx/work/impl/WorkDatabase_Impl;->wZgCypW:LWorkMgr_ODfsaj;

    return-object p0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->wZgCypW:LWorkMgr_ODfsaj;

    if-nez v0, :cond_1

    new-instance v0, LWorkMgr_ODfsaj;

    invoke-direct {v0, p0}, LWorkMgr_ODfsaj;-><init>(Landroidx/work/impl/WorkDatabase_Impl;)V

    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->wZgCypW:LWorkMgr_ODfsaj;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->wZgCypW:LWorkMgr_ODfsaj;

    monitor-exit p0

    return-object v0

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final rGxYDgGQl()LWorkMgr_xPpWBp;
    .locals 1

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->QVd7WzeM:LWorkMgr_xPpWBp;

    if-eqz v0, :cond_0

    iget-object p0, p0, Landroidx/work/impl/WorkDatabase_Impl;->QVd7WzeM:LWorkMgr_xPpWBp;

    return-object p0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->QVd7WzeM:LWorkMgr_xPpWBp;

    if-nez v0, :cond_1

    new-instance v0, LWorkMgr_xPpWBp;

    invoke-direct {v0, p0}, LWorkMgr_xPpWBp;-><init>(Landroidx/work/impl/WorkDatabase_Impl;)V

    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->QVd7WzeM:LWorkMgr_xPpWBp;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->QVd7WzeM:LWorkMgr_xPpWBp;

    monitor-exit p0

    return-object v0

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final rj2oTU()LPoseTrack_BwRocq;
    .locals 3

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->K9OlLG:LPoseTrack_BwRocq;

    if-eqz v0, :cond_0

    iget-object p0, p0, Landroidx/work/impl/WorkDatabase_Impl;->K9OlLG:LPoseTrack_BwRocq;

    return-object p0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->K9OlLG:LPoseTrack_BwRocq;

    if-nez v0, :cond_1

    new-instance v0, LPoseTrack_BwRocq;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p0, v0, LPoseTrack_BwRocq;->ADIKda:Ljava/lang/Object;

    new-instance v1, LWorkMgr_SxV8nZO;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2}, LWorkMgr_SxV8nZO;-><init>(Landroidx/work/impl/WorkDatabase;I)V

    iput-object v1, v0, LPoseTrack_BwRocq;->AAWjF6fH:Ljava/lang/Object;

    new-instance v1, LWorkMgr_yEzJerM;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, LWorkMgr_yEzJerM;-><init>(Landroidx/work/impl/WorkDatabase;I)V

    iput-object v1, v0, LPoseTrack_BwRocq;->QVd7WzeM:Ljava/lang/Object;

    new-instance v1, LWorkMgr_yEzJerM;

    const/4 v2, 0x3

    invoke-direct {v1, p0, v2}, LWorkMgr_yEzJerM;-><init>(Landroidx/work/impl/WorkDatabase;I)V

    iput-object v1, v0, LPoseTrack_BwRocq;->ETXmI:Ljava/lang/Object;

    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->K9OlLG:LPoseTrack_BwRocq;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->K9OlLG:LPoseTrack_BwRocq;

    monitor-exit p0

    return-object v0

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final ul9uLJUM()LWorkMgr_toYETLi3w;
    .locals 10

    new-instance v0, Ljava/util/HashMap;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2, v1}, Ljava/util/HashMap;-><init>(I)V

    new-instance v1, LWorkMgr_toYETLi3w;

    const-string v8, "WorkProgress"

    const-string v9, "Preference"

    const-string v3, "Dependency"

    const-string v4, "WorkSpec"

    const-string v5, "WorkTag"

    const-string v6, "SystemIdInfo"

    const-string v7, "WorkName"

    filled-new-array/range {v3 .. v9}, [Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, p0, v0, v2, v3}, LWorkMgr_toYETLi3w;-><init>(Landroidx/work/impl/WorkDatabase_Impl;Ljava/util/HashMap;Ljava/util/HashMap;[Ljava/lang/String;)V

    return-object v1
.end method
