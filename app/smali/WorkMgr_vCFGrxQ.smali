.class public final LWorkMgr_vCFGrxQ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static final synthetic efpUr:I


# instance fields
.field public final AAWjF6fH:Ljava/lang/String;

.field public final ADIKda:Landroid/content/Context;

.field public final ETXmI:LWorkMgr_JfxwV;

.field public final K9OlLG:LNUGcc17J;

.field public LjzdkTaiR:Ljava/lang/String;

.field public final LyrUgTu:LOfzvRP;

.field public final O6GpiiET:LWorkMgr_kKz4q;

.field public final QVd7WzeM:LUI_un0;

.field public final VqSO4Lt:LPoseTrack_SidGeT8;

.field public final kYyJL6z:LtakxJWGp5;

.field public volatile nccOKIk2y:I

.field public final qLct9R1Ik:LWorkMgr_QuMH90fp;

.field public final rGxYDgGQl:LWorkMgr_xPpWBp;

.field public final rj2oTU:Landroidx/work/impl/WorkDatabase;

.field public final u7AVZt5:LtakxJWGp5;

.field public final v1apS:Ljava/util/ArrayList;

.field public wZgCypW:LVrbos;

.field public yzolvGg:LWorkMgr_MI3qQ;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "WorkerWrapper"

    invoke-static {v0}, LDepthMeshTextureRenderer;->A05T2PMh(Ljava/lang/String;)Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(LNet_bTOPMZH;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LKZiv2iC9;

    invoke-direct {v0}, LKZiv2iC9;-><init>()V

    iput-object v0, p0, LWorkMgr_vCFGrxQ;->wZgCypW:LVrbos;

    new-instance v0, LtakxJWGp5;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LWorkMgr_vCFGrxQ;->kYyJL6z:LtakxJWGp5;

    new-instance v0, LtakxJWGp5;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LWorkMgr_vCFGrxQ;->u7AVZt5:LtakxJWGp5;

    const/16 v0, -0x100

    iput v0, p0, LWorkMgr_vCFGrxQ;->nccOKIk2y:I

    iget-object v0, p1, LNet_bTOPMZH;->ADIKda:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iput-object v0, p0, LWorkMgr_vCFGrxQ;->ADIKda:Landroid/content/Context;

    iget-object v0, p1, LNet_bTOPMZH;->QVd7WzeM:Ljava/lang/Object;

    check-cast v0, LOfzvRP;

    iput-object v0, p0, LWorkMgr_vCFGrxQ;->LyrUgTu:LOfzvRP;

    iget-object v0, p1, LNet_bTOPMZH;->AAWjF6fH:Ljava/lang/Object;

    check-cast v0, LWorkMgr_QuMH90fp;

    iput-object v0, p0, LWorkMgr_vCFGrxQ;->qLct9R1Ik:LWorkMgr_QuMH90fp;

    iget-object v0, p1, LNet_bTOPMZH;->LyrUgTu:Ljava/lang/Object;

    check-cast v0, LWorkMgr_JfxwV;

    iput-object v0, p0, LWorkMgr_vCFGrxQ;->ETXmI:LWorkMgr_JfxwV;

    iget-object v0, v0, LWorkMgr_JfxwV;->f6rOkeW:Ljava/lang/String;

    iput-object v0, p0, LWorkMgr_vCFGrxQ;->AAWjF6fH:Ljava/lang/String;

    iget-object v0, p1, LNet_bTOPMZH;->K9OlLG:Ljava/lang/Object;

    check-cast v0, LUI_un0;

    iput-object v0, p0, LWorkMgr_vCFGrxQ;->QVd7WzeM:LUI_un0;

    const/4 v0, 0x0

    iput-object v0, p0, LWorkMgr_vCFGrxQ;->yzolvGg:LWorkMgr_MI3qQ;

    iget-object v0, p1, LNet_bTOPMZH;->ETXmI:Ljava/lang/Object;

    check-cast v0, LNUGcc17J;

    iput-object v0, p0, LWorkMgr_vCFGrxQ;->K9OlLG:LNUGcc17J;

    iget-object v0, v0, LNUGcc17J;->ezDzCv6:LPoseTrack_SidGeT8;

    iput-object v0, p0, LWorkMgr_vCFGrxQ;->VqSO4Lt:LPoseTrack_SidGeT8;

    iget-object v0, p1, LNet_bTOPMZH;->yzolvGg:Ljava/lang/Object;

    check-cast v0, Landroidx/work/impl/WorkDatabase;

    iput-object v0, p0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->rGxYDgGQl()LWorkMgr_xPpWBp;

    move-result-object v1

    iput-object v1, p0, LWorkMgr_vCFGrxQ;->rGxYDgGQl:LWorkMgr_xPpWBp;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->UgSSdblux()LWorkMgr_kKz4q;

    move-result-object v0

    iput-object v0, p0, LWorkMgr_vCFGrxQ;->O6GpiiET:LWorkMgr_kKz4q;

    iget-object p1, p1, LNet_bTOPMZH;->wZgCypW:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    iput-object p1, p0, LWorkMgr_vCFGrxQ;->v1apS:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final HFMOOd6dn()V
    .locals 8

    iget-object v0, p0, LWorkMgr_vCFGrxQ;->AAWjF6fH:Ljava/lang/String;

    iget-object v1, p0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V

    const/4 v2, 0x0

    :try_start_0
    new-instance v3, Ljava/util/LinkedList;

    invoke-direct {v3}, Ljava/util/LinkedList;-><init>()V

    invoke-virtual {v3, v0}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    :goto_0
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v5, p0, LWorkMgr_vCFGrxQ;->rGxYDgGQl:LWorkMgr_xPpWBp;

    if-nez v4, :cond_1

    :try_start_1
    invoke-virtual {v3}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v5, v4}, LWorkMgr_xPpWBp;->QVd7WzeM(Ljava/lang/String;)I

    move-result v6

    const/4 v7, 0x6

    if-eq v6, v7, :cond_0

    const/4 v6, 0x4

    invoke-virtual {v5, v6, v4}, LWorkMgr_xPpWBp;->LjzdkTaiR(ILjava/lang/String;)V

    :cond_0
    iget-object v5, p0, LWorkMgr_vCFGrxQ;->O6GpiiET:LWorkMgr_kKz4q;

    invoke-virtual {v5, v4}, LWorkMgr_kKz4q;->QVd7WzeM(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_1
    iget-object v3, p0, LWorkMgr_vCFGrxQ;->wZgCypW:LVrbos;

    check-cast v3, LKZiv2iC9;

    iget-object v3, v3, LKZiv2iC9;->f6rOkeW:Lz3SpmYI;

    iget-object v4, p0, LWorkMgr_vCFGrxQ;->ETXmI:LWorkMgr_JfxwV;

    iget v4, v4, LWorkMgr_JfxwV;->v1apS:I

    invoke-virtual {v5, v4, v0}, LWorkMgr_xPpWBp;->qLct9R1Ik(ILjava/lang/String;)V

    invoke-virtual {v5, v0, v3}, LWorkMgr_xPpWBp;->v1apS(Ljava/lang/String;Lz3SpmYI;)V

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {p0, v2}, LWorkMgr_vCFGrxQ;->l844Z(Z)V

    return-void

    :catchall_0
    move-exception v0

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {p0, v2}, LWorkMgr_vCFGrxQ;->l844Z(Z)V

    throw v0
.end method

.method public final UgSSdblux()V
    .locals 2

    iget-object v0, p0, LWorkMgr_vCFGrxQ;->rGxYDgGQl:LWorkMgr_xPpWBp;

    iget-object v1, p0, LWorkMgr_vCFGrxQ;->AAWjF6fH:Ljava/lang/String;

    invoke-virtual {v0, v1}, LWorkMgr_xPpWBp;->QVd7WzeM(Ljava/lang/String;)I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, LWorkMgr_vCFGrxQ;->l844Z(Z)V

    return-void

    :cond_0
    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LWorkMgr_vCFGrxQ;->l844Z(Z)V

    return-void
.end method

.method public final ezDzCv6()V
    .locals 6

    iget-object v0, p0, LWorkMgr_vCFGrxQ;->AAWjF6fH:Ljava/lang/String;

    iget-object v1, p0, LWorkMgr_vCFGrxQ;->rGxYDgGQl:LWorkMgr_xPpWBp;

    iget-object v2, p0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V

    const/4 v3, 0x1

    :try_start_0
    invoke-virtual {v1, v3, v0}, LWorkMgr_xPpWBp;->LjzdkTaiR(ILjava/lang/String;)V

    iget-object v4, p0, LWorkMgr_vCFGrxQ;->VqSO4Lt:LPoseTrack_SidGeT8;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {v1, v4, v5, v0}, LWorkMgr_xPpWBp;->O6GpiiET(JLjava/lang/String;)V

    iget-object v4, p0, LWorkMgr_vCFGrxQ;->ETXmI:LWorkMgr_JfxwV;

    iget v4, v4, LWorkMgr_JfxwV;->v1apS:I

    invoke-virtual {v1, v4, v0}, LWorkMgr_xPpWBp;->qLct9R1Ik(ILjava/lang/String;)V

    const-wide/16 v4, -0x1

    invoke-virtual {v1, v4, v5, v0}, LWorkMgr_xPpWBp;->wZgCypW(JLjava/lang/String;)V

    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {p0, v3}, LWorkMgr_vCFGrxQ;->l844Z(Z)V

    return-void

    :catchall_0
    move-exception v0

    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {p0, v3}, LWorkMgr_vCFGrxQ;->l844Z(Z)V

    throw v0
.end method

.method public final f6rOkeW(LVrbos;)V
    .locals 13

    instance-of v0, p1, LqY5ToOl;

    iget-object v1, p0, LWorkMgr_vCFGrxQ;->ETXmI:LWorkMgr_JfxwV;

    if-eqz v0, :cond_5

    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1}, LWorkMgr_JfxwV;->ezDzCv6()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, LWorkMgr_vCFGrxQ;->ul9uLJUM()V

    return-void

    :cond_0
    iget-object p1, p0, LWorkMgr_vCFGrxQ;->O6GpiiET:LWorkMgr_kKz4q;

    iget-object v0, p0, LWorkMgr_vCFGrxQ;->AAWjF6fH:Ljava/lang/String;

    iget-object v1, p0, LWorkMgr_vCFGrxQ;->rGxYDgGQl:LWorkMgr_xPpWBp;

    iget-object v2, p0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V

    const/4 v3, 0x0

    const/4 v4, 0x3

    :try_start_0
    invoke-virtual {v1, v4, v0}, LWorkMgr_xPpWBp;->LjzdkTaiR(ILjava/lang/String;)V

    iget-object v4, p0, LWorkMgr_vCFGrxQ;->wZgCypW:LVrbos;

    check-cast v4, LqY5ToOl;

    iget-object v4, v4, LqY5ToOl;->f6rOkeW:Lz3SpmYI;

    invoke-virtual {v1, v0, v4}, LWorkMgr_xPpWBp;->v1apS(Ljava/lang/String;Lz3SpmYI;)V

    iget-object v4, p0, LWorkMgr_vCFGrxQ;->VqSO4Lt:LPoseTrack_SidGeT8;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {p1, v0}, LWorkMgr_kKz4q;->QVd7WzeM(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v6

    move v7, v3

    :cond_1
    :goto_0
    if-ge v7, v6, :cond_4

    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    add-int/lit8 v7, v7, 0x1

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v1, v8}, LWorkMgr_xPpWBp;->QVd7WzeM(Ljava/lang/String;)I

    move-result v9

    const/4 v10, 0x5

    if-ne v9, v10, :cond_1

    iget-object v9, p1, LWorkMgr_kKz4q;->AAWjF6fH:Ljava/lang/Object;

    check-cast v9, Landroidx/work/impl/WorkDatabase_Impl;

    const-string v10, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)"

    const/4 v11, 0x1

    invoke-static {v11, v10}, Lef6Xt5S3;->ezDzCv6(ILjava/lang/String;)Lef6Xt5S3;

    move-result-object v10

    if-nez v8, :cond_2

    invoke-virtual {v10, v11}, Lef6Xt5S3;->rj2oTU(I)V

    goto :goto_1

    :cond_2
    invoke-virtual {v10, v11, v8}, Lef6Xt5S3;->l844Z(ILjava/lang/String;)V

    :goto_1
    invoke-virtual {v9}, Landroidx/work/impl/WorkDatabase;->whjgU()V

    invoke-virtual {v9, v10}, Landroidx/work/impl/WorkDatabase;->yzolvGg(LpY2wlgm;)Landroid/database/Cursor;

    move-result-object v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-interface {v9}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v12

    if-eqz v12, :cond_3

    invoke-interface {v9, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v12
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v12, :cond_3

    move v12, v11

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_3
    move v12, v3

    :goto_2
    :try_start_2
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    invoke-virtual {v10}, Lef6Xt5S3;->ul9uLJUM()V

    if-eqz v12, :cond_1

    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v11, v8}, LWorkMgr_xPpWBp;->LjzdkTaiR(ILjava/lang/String;)V

    invoke-virtual {v1, v4, v5, v8}, LWorkMgr_xPpWBp;->O6GpiiET(JLjava/lang/String;)V

    goto :goto_0

    :catchall_1
    move-exception p1

    goto :goto_4

    :goto_3
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    invoke-virtual {v10}, Lef6Xt5S3;->ul9uLJUM()V

    throw p1

    :cond_4
    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {p0, v3}, LWorkMgr_vCFGrxQ;->l844Z(Z)V

    return-void

    :goto_4
    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {p0, v3}, LWorkMgr_vCFGrxQ;->l844Z(Z)V

    throw p1

    :cond_5
    instance-of p1, p1, LmLE4kSA;

    if-eqz p1, :cond_6

    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, LWorkMgr_vCFGrxQ;->ezDzCv6()V

    return-void

    :cond_6
    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1}, LWorkMgr_JfxwV;->ezDzCv6()Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-virtual {p0}, LWorkMgr_vCFGrxQ;->ul9uLJUM()V

    return-void

    :cond_7
    invoke-virtual {p0}, LWorkMgr_vCFGrxQ;->HFMOOd6dn()V

    return-void
.end method

.method public final l844Z(Z)V
    .locals 5

    iget-object v0, p0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V

    :try_start_0
    iget-object v0, p0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->rGxYDgGQl()LWorkMgr_xPpWBp;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"

    const/4 v2, 0x0

    invoke-static {v2, v1}, Lef6Xt5S3;->ezDzCv6(ILjava/lang/String;)Lef6Xt5S3;

    move-result-object v1

    iget-object v0, v0, LWorkMgr_xPpWBp;->f6rOkeW:Ljava/lang/Object;

    check-cast v0, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->whjgU()V

    invoke-virtual {v0, v1}, Landroidx/work/impl/WorkDatabase;->yzolvGg(LpY2wlgm;)Landroid/database/Cursor;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_0

    invoke-interface {v0, v2}, Landroid/database/Cursor;->getInt(I)I

    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v3, :cond_0

    move v3, v4

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    move v3, v2

    :goto_0
    :try_start_2
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    invoke-virtual {v1}, Lef6Xt5S3;->ul9uLJUM()V

    if-nez v3, :cond_1

    iget-object v0, p0, LWorkMgr_vCFGrxQ;->ADIKda:Landroid/content/Context;

    const-class v1, Landroidx/work/impl/background/systemalarm/RescheduleReceiver;

    invoke-static {v0, v1, v2}, LSqeX2;->f6rOkeW(Landroid/content/Context;Ljava/lang/Class;Z)V

    goto :goto_1

    :catchall_1
    move-exception p1

    goto :goto_3

    :cond_1
    :goto_1
    if-eqz p1, :cond_2

    iget-object v0, p0, LWorkMgr_vCFGrxQ;->rGxYDgGQl:LWorkMgr_xPpWBp;

    iget-object v1, p0, LWorkMgr_vCFGrxQ;->AAWjF6fH:Ljava/lang/String;

    invoke-virtual {v0, v4, v1}, LWorkMgr_xPpWBp;->LjzdkTaiR(ILjava/lang/String;)V

    iget-object v0, p0, LWorkMgr_vCFGrxQ;->rGxYDgGQl:LWorkMgr_xPpWBp;

    iget-object v1, p0, LWorkMgr_vCFGrxQ;->AAWjF6fH:Ljava/lang/String;

    iget v2, p0, LWorkMgr_vCFGrxQ;->nccOKIk2y:I

    invoke-virtual {v0, v2, v1}, LWorkMgr_xPpWBp;->kYyJL6z(ILjava/lang/String;)V

    iget-object v0, p0, LWorkMgr_vCFGrxQ;->rGxYDgGQl:LWorkMgr_xPpWBp;

    iget-object v1, p0, LWorkMgr_vCFGrxQ;->AAWjF6fH:Ljava/lang/String;

    const-wide/16 v2, -0x1

    invoke-virtual {v0, v2, v3, v1}, LWorkMgr_xPpWBp;->wZgCypW(JLjava/lang/String;)V

    :cond_2
    iget-object v0, p0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    iget-object v0, p0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    iget-object p0, p0, LWorkMgr_vCFGrxQ;->kYyJL6z:LtakxJWGp5;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p0, p1}, LtakxJWGp5;->AAWjF6fH(Ljava/lang/Object;)Z

    return-void

    :goto_2
    :try_start_3
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    invoke-virtual {v1}, Lef6Xt5S3;->ul9uLJUM()V

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_3
    iget-object p0, p0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {p0}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    throw p1
.end method

.method public final pCMOplmOO()Z
    .locals 3

    iget v0, p0, LWorkMgr_vCFGrxQ;->nccOKIk2y:I

    const/16 v1, -0x100

    const/4 v2, 0x0

    if-eq v0, v1, :cond_1

    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LWorkMgr_vCFGrxQ;->rGxYDgGQl:LWorkMgr_xPpWBp;

    iget-object v1, p0, LWorkMgr_vCFGrxQ;->AAWjF6fH:Ljava/lang/String;

    invoke-virtual {v0, v1}, LWorkMgr_xPpWBp;->QVd7WzeM(Ljava/lang/String;)I

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    invoke-virtual {p0, v2}, LWorkMgr_vCFGrxQ;->l844Z(Z)V

    return v1

    :cond_0
    invoke-static {v0}, LcJndfciT;->whjgU(I)Z

    move-result v0

    xor-int/2addr v0, v1

    invoke-virtual {p0, v0}, LWorkMgr_vCFGrxQ;->l844Z(Z)V

    return v1

    :cond_1
    return v2
.end method

.method public final run()V
    .locals 22

    move-object/from16 v0, p0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Work [ id="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, v0, LWorkMgr_vCFGrxQ;->AAWjF6fH:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ", tags={ "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v0, LWorkMgr_vCFGrxQ;->v1apS:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v5, 0x0

    const/4 v6, 0x1

    move v8, v5

    move v7, v6

    :goto_0
    if-ge v8, v4, :cond_1

    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    add-int/lit8 v8, v8, 0x1

    check-cast v9, Ljava/lang/String;

    if-eqz v7, :cond_0

    move v7, v5

    goto :goto_1

    :cond_0
    const-string v10, ", "

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_1
    const-string v4, " } ]"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, LWorkMgr_vCFGrxQ;->LjzdkTaiR:Ljava/lang/String;

    iget-object v1, v0, LWorkMgr_vCFGrxQ;->ETXmI:LWorkMgr_JfxwV;

    invoke-virtual {v0}, LWorkMgr_vCFGrxQ;->pCMOplmOO()Z

    move-result v4

    if-eqz v4, :cond_2

    goto/16 :goto_a

    :cond_2
    iget-object v4, v0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V

    :try_start_0
    iget v7, v1, LWorkMgr_JfxwV;->whjgU:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget v8, v1, LWorkMgr_JfxwV;->QVd7WzeM:I

    if-eq v7, v6, :cond_3

    :try_start_1
    invoke-virtual {v0}, LWorkMgr_vCFGrxQ;->UgSSdblux()V

    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V

    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    return-void

    :catchall_0
    move-exception v0

    goto/16 :goto_d

    :cond_3
    :try_start_2
    invoke-virtual {v1}, LWorkMgr_JfxwV;->ezDzCv6()Z

    move-result v7

    if-nez v7, :cond_5

    iget v7, v1, LWorkMgr_JfxwV;->whjgU:I

    if-ne v7, v6, :cond_4

    if-lez v8, :cond_4

    move v7, v6

    goto :goto_2

    :cond_4
    move v7, v5

    :goto_2
    if-eqz v7, :cond_6

    :cond_5
    iget-object v7, v0, LWorkMgr_vCFGrxQ;->VqSO4Lt:LPoseTrack_SidGeT8;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    invoke-virtual {v1}, LWorkMgr_JfxwV;->f6rOkeW()J

    move-result-wide v11

    cmp-long v7, v9, v11

    if-gez v7, :cond_6

    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, v6}, LWorkMgr_vCFGrxQ;->l844Z(Z)V

    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    return-void

    :cond_6
    :try_start_3
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {v1}, LWorkMgr_JfxwV;->ezDzCv6()Z

    move-result v7

    iget-object v9, v0, LWorkMgr_vCFGrxQ;->rGxYDgGQl:LWorkMgr_xPpWBp;

    iget-object v10, v0, LWorkMgr_vCFGrxQ;->K9OlLG:LNUGcc17J;

    if-eqz v7, :cond_7

    iget-object v7, v1, LWorkMgr_JfxwV;->l844Z:Lz3SpmYI;

    goto/16 :goto_7

    :cond_7
    iget-object v7, v10, LNUGcc17J;->l844Z:LTimeline_t78RT;

    iget-object v11, v1, LWorkMgr_JfxwV;->ul9uLJUM:Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v7, LX9riqR;->f6rOkeW:I

    const/4 v7, 0x0

    :try_start_4
    invoke-static {v11}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v11

    invoke-virtual {v11, v7}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v11

    invoke-virtual {v11, v7}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v11, LCa41iXcC1;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    goto :goto_3

    :catch_0
    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v11, v7

    :goto_3
    if-nez v11, :cond_8

    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, LWorkMgr_vCFGrxQ;->HFMOOd6dn()V

    goto/16 :goto_a

    :cond_8
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    iget-object v13, v1, LWorkMgr_JfxwV;->l844Z:Lz3SpmYI;

    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v13, v9, LWorkMgr_xPpWBp;->f6rOkeW:Ljava/lang/Object;

    check-cast v13, Landroidx/work/impl/WorkDatabase_Impl;

    const-string v14, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)"

    invoke-static {v6, v14}, Lef6Xt5S3;->ezDzCv6(ILjava/lang/String;)Lef6Xt5S3;

    move-result-object v14

    if-nez v2, :cond_9

    invoke-virtual {v14, v6}, Lef6Xt5S3;->rj2oTU(I)V

    goto :goto_4

    :cond_9
    invoke-virtual {v14, v6, v2}, Lef6Xt5S3;->l844Z(ILjava/lang/String;)V

    :goto_4
    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->whjgU()V

    invoke-virtual {v13, v14}, Landroidx/work/impl/WorkDatabase;->yzolvGg(LpY2wlgm;)Landroid/database/Cursor;

    move-result-object v13

    :try_start_5
    new-instance v15, Ljava/util/ArrayList;

    invoke-interface {v13}, Landroid/database/Cursor;->getCount()I

    move-result v7

    invoke-direct {v15, v7}, Ljava/util/ArrayList;-><init>(I)V

    :goto_5
    invoke-interface {v13}, Landroid/database/Cursor;->moveToNext()Z

    move-result v7

    if-eqz v7, :cond_b

    invoke-interface {v13, v5}, Landroid/database/Cursor;->isNull(I)Z

    move-result v7

    if-eqz v7, :cond_a

    const/4 v7, 0x0

    goto :goto_6

    :cond_a
    invoke-interface {v13, v5}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v7

    :goto_6
    invoke-static {v7}, Lz3SpmYI;->f6rOkeW([B)Lz3SpmYI;

    move-result-object v7

    invoke-virtual {v15, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    goto :goto_5

    :catchall_1
    move-exception v0

    goto/16 :goto_c

    :cond_b
    invoke-interface {v13}, Landroid/database/Cursor;->close()V

    invoke-virtual {v14}, Lef6Xt5S3;->ul9uLJUM()V

    invoke-virtual {v12, v15}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v11, v12}, LCa41iXcC1;->f6rOkeW(Ljava/util/ArrayList;)Lz3SpmYI;

    move-result-object v7

    :goto_7
    new-instance v11, Landroidx/work/WorkerParameters;

    invoke-static {v2}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    move-result-object v12

    iget-object v13, v10, LNUGcc17J;->f6rOkeW:Ljava/util/concurrent/ExecutorService;

    iget-object v10, v10, LNUGcc17J;->ul9uLJUM:Lc7XlsOM;

    new-instance v14, LWorkMgr_uLNew;

    iget-object v15, v0, LWorkMgr_vCFGrxQ;->LyrUgTu:LOfzvRP;

    invoke-direct {v14, v4, v15}, LWorkMgr_uLNew;-><init>(Landroidx/work/impl/WorkDatabase;LOfzvRP;)V

    new-instance v5, LWorkMgr_vahYiNtn;

    iget-object v6, v0, LWorkMgr_vCFGrxQ;->qLct9R1Ik:LWorkMgr_QuMH90fp;

    invoke-direct {v5, v4, v6, v15}, LWorkMgr_vahYiNtn;-><init>(Landroidx/work/impl/WorkDatabase;LWorkMgr_QuMH90fp;LOfzvRP;)V

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    iput-object v12, v11, Landroidx/work/WorkerParameters;->f6rOkeW:Ljava/util/UUID;

    iput-object v7, v11, Landroidx/work/WorkerParameters;->whjgU:Lz3SpmYI;

    new-instance v6, Ljava/util/HashSet;

    invoke-direct {v6, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    iput-object v6, v11, Landroidx/work/WorkerParameters;->ezDzCv6:Ljava/util/HashSet;

    iget-object v3, v0, LWorkMgr_vCFGrxQ;->QVd7WzeM:LUI_un0;

    iput-object v3, v11, Landroidx/work/WorkerParameters;->ul9uLJUM:LUI_un0;

    iput v8, v11, Landroidx/work/WorkerParameters;->l844Z:I

    iput-object v13, v11, Landroidx/work/WorkerParameters;->UgSSdblux:Ljava/util/concurrent/ExecutorService;

    iput-object v15, v11, Landroidx/work/WorkerParameters;->HFMOOd6dn:LOfzvRP;

    iput-object v10, v11, Landroidx/work/WorkerParameters;->pCMOplmOO:Lc7XlsOM;

    iput-object v14, v11, Landroidx/work/WorkerParameters;->ADIKda:LWorkMgr_uLNew;

    iput-object v5, v11, Landroidx/work/WorkerParameters;->AAWjF6fH:LWorkMgr_vahYiNtn;

    iget-object v3, v0, LWorkMgr_vCFGrxQ;->yzolvGg:LWorkMgr_MI3qQ;

    if-nez v3, :cond_c

    iget-object v3, v0, LWorkMgr_vCFGrxQ;->ADIKda:Landroid/content/Context;

    iget-object v1, v1, LWorkMgr_JfxwV;->ezDzCv6:Ljava/lang/String;

    invoke-virtual {v10, v3, v1, v11}, LWorkMgr_vk5Ld;->f6rOkeW(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)LWorkMgr_MI3qQ;

    move-result-object v1

    iput-object v1, v0, LWorkMgr_vCFGrxQ;->yzolvGg:LWorkMgr_MI3qQ;

    :cond_c
    iget-object v1, v0, LWorkMgr_vCFGrxQ;->yzolvGg:LWorkMgr_MI3qQ;

    if-nez v1, :cond_d

    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, LWorkMgr_vCFGrxQ;->HFMOOd6dn()V

    goto/16 :goto_a

    :cond_d
    invoke-virtual {v1}, LWorkMgr_MI3qQ;->isUsed()Z

    move-result v1

    if-eqz v1, :cond_e

    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, LWorkMgr_vCFGrxQ;->HFMOOd6dn()V

    goto/16 :goto_a

    :cond_e
    iget-object v1, v0, LWorkMgr_vCFGrxQ;->yzolvGg:LWorkMgr_MI3qQ;

    invoke-virtual {v1}, LWorkMgr_MI3qQ;->setUsed()V

    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V

    :try_start_6
    invoke-virtual {v9, v2}, LWorkMgr_xPpWBp;->QVd7WzeM(Ljava/lang/String;)I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_10

    const/4 v1, 0x2

    invoke-virtual {v9, v1, v2}, LWorkMgr_xPpWBp;->LjzdkTaiR(ILjava/lang/String;)V

    iget-object v1, v9, LWorkMgr_xPpWBp;->f6rOkeW:Ljava/lang/Object;

    check-cast v1, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->whjgU()V

    iget-object v3, v9, LWorkMgr_xPpWBp;->ADIKda:Ljava/lang/Object;

    check-cast v3, LWorkMgr_yEzJerM;

    invoke-virtual {v3}, LWorkMgr_feZA0;->f6rOkeW()LiIivHb;

    move-result-object v6

    if-nez v2, :cond_f

    const/4 v7, 0x1

    invoke-interface {v6, v7}, LbhAGZAh5t;->rj2oTU(I)V

    goto :goto_8

    :cond_f
    const/4 v7, 0x1

    invoke-interface {v6, v7, v2}, LbhAGZAh5t;->l844Z(ILjava/lang/String;)V

    :goto_8
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :try_start_7
    invoke-virtual {v6}, LiIivHb;->f6rOkeW()I

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    :try_start_8
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {v3, v6}, LWorkMgr_feZA0;->ezDzCv6(LiIivHb;)V

    const/16 v1, -0x100

    invoke-virtual {v9, v1, v2}, LWorkMgr_xPpWBp;->kYyJL6z(ILjava/lang/String;)V

    const/4 v3, 0x1

    goto :goto_9

    :catchall_2
    move-exception v0

    goto :goto_b

    :catchall_3
    move-exception v0

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {v3, v6}, LWorkMgr_feZA0;->ezDzCv6(LiIivHb;)V

    throw v0

    :cond_10
    const/4 v3, 0x0

    :goto_9
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    if-eqz v3, :cond_12

    invoke-virtual {v0}, LWorkMgr_vCFGrxQ;->pCMOplmOO()Z

    move-result v1

    if-eqz v1, :cond_11

    goto :goto_a

    :cond_11
    new-instance v16, LBS7ZrDz;

    iget-object v1, v0, LWorkMgr_vCFGrxQ;->yzolvGg:LWorkMgr_MI3qQ;

    iget-object v2, v0, LWorkMgr_vCFGrxQ;->LyrUgTu:LOfzvRP;

    iget-object v3, v0, LWorkMgr_vCFGrxQ;->ADIKda:Landroid/content/Context;

    iget-object v4, v0, LWorkMgr_vCFGrxQ;->ETXmI:LWorkMgr_JfxwV;

    move-object/from16 v19, v1

    move-object/from16 v21, v2

    move-object/from16 v17, v3

    move-object/from16 v18, v4

    move-object/from16 v20, v5

    invoke-direct/range {v16 .. v21}, LBS7ZrDz;-><init>(Landroid/content/Context;LWorkMgr_JfxwV;LWorkMgr_MI3qQ;LWorkMgr_vahYiNtn;LOfzvRP;)V

    move-object/from16 v1, v16

    iget-object v2, v15, LOfzvRP;->ul9uLJUM:LLyJpA2v7m;

    invoke-virtual {v2, v1}, LLyJpA2v7m;->execute(Ljava/lang/Runnable;)V

    new-instance v2, LGraphics_gSRIzyH7;

    const/16 v3, 0x1d

    iget-object v1, v1, LBS7ZrDz;->ADIKda:LtakxJWGp5;

    invoke-direct {v2, v0, v3, v1}, LGraphics_gSRIzyH7;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    new-instance v3, LYX9p0MOML;

    const/4 v7, 0x1

    invoke-direct {v3, v7}, LYX9p0MOML;-><init>(I)V

    iget-object v4, v0, LWorkMgr_vCFGrxQ;->u7AVZt5:LtakxJWGp5;

    invoke-virtual {v4, v2, v3}, LFgrKOuA9F;->l844Z(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    new-instance v2, LGraphics_d10;

    const/4 v3, 0x7

    const/4 v5, 0x0

    invoke-direct {v2, v0, v1, v5, v3}, LGraphics_d10;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZI)V

    iget-object v3, v15, LOfzvRP;->ul9uLJUM:LLyJpA2v7m;

    invoke-virtual {v1, v2, v3}, LFgrKOuA9F;->l844Z(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    iget-object v1, v0, LWorkMgr_vCFGrxQ;->LjzdkTaiR:Ljava/lang/String;

    new-instance v2, LUI_Q0IZm;

    invoke-direct {v2, v0, v1}, LUI_Q0IZm;-><init>(LWorkMgr_vCFGrxQ;Ljava/lang/String;)V

    iget-object v0, v15, LOfzvRP;->f6rOkeW:LZZggHg;

    invoke-virtual {v4, v2, v0}, LFgrKOuA9F;->l844Z(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    goto :goto_a

    :cond_12
    invoke-virtual {v0}, LWorkMgr_vCFGrxQ;->UgSSdblux()V

    :goto_a
    return-void

    :goto_b
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    throw v0

    :goto_c
    invoke-interface {v13}, Landroid/database/Cursor;->close()V

    invoke-virtual {v14}, Lef6Xt5S3;->ul9uLJUM()V

    throw v0

    :goto_d
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    throw v0
.end method

.method public final ul9uLJUM()V
    .locals 8

    iget-object v0, p0, LWorkMgr_vCFGrxQ;->AAWjF6fH:Ljava/lang/String;

    iget-object v1, p0, LWorkMgr_vCFGrxQ;->rGxYDgGQl:LWorkMgr_xPpWBp;

    iget-object v2, p0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V

    const/4 v3, 0x0

    :try_start_0
    iget-object v4, p0, LWorkMgr_vCFGrxQ;->VqSO4Lt:LPoseTrack_SidGeT8;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {v1, v4, v5, v0}, LWorkMgr_xPpWBp;->O6GpiiET(JLjava/lang/String;)V

    iget-object v4, v1, LWorkMgr_xPpWBp;->f6rOkeW:Ljava/lang/Object;

    check-cast v4, Landroidx/work/impl/WorkDatabase_Impl;

    const/4 v5, 0x1

    invoke-virtual {v1, v5, v0}, LWorkMgr_xPpWBp;->LjzdkTaiR(ILjava/lang/String;)V

    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->whjgU()V

    iget-object v6, v1, LWorkMgr_xPpWBp;->AAWjF6fH:Ljava/lang/Object;

    check-cast v6, LWorkMgr_yEzJerM;

    invoke-virtual {v6}, LWorkMgr_feZA0;->f6rOkeW()LiIivHb;

    move-result-object v7

    if-nez v0, :cond_0

    invoke-interface {v7, v5}, LbhAGZAh5t;->rj2oTU(I)V

    goto :goto_0

    :cond_0
    invoke-interface {v7, v5, v0}, LbhAGZAh5t;->l844Z(ILjava/lang/String;)V

    :goto_0
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {v7}, LiIivHb;->f6rOkeW()I

    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {v6, v7}, LWorkMgr_feZA0;->ezDzCv6(LiIivHb;)V

    iget-object v6, p0, LWorkMgr_vCFGrxQ;->ETXmI:LWorkMgr_JfxwV;

    iget v6, v6, LWorkMgr_JfxwV;->v1apS:I

    invoke-virtual {v1, v6, v0}, LWorkMgr_xPpWBp;->qLct9R1Ik(ILjava/lang/String;)V

    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->whjgU()V

    iget-object v6, v1, LWorkMgr_xPpWBp;->UgSSdblux:Ljava/lang/Object;

    check-cast v6, LWorkMgr_yEzJerM;

    invoke-virtual {v6}, LWorkMgr_feZA0;->f6rOkeW()LiIivHb;

    move-result-object v7

    if-nez v0, :cond_1

    invoke-interface {v7, v5}, LbhAGZAh5t;->rj2oTU(I)V

    goto :goto_1

    :cond_1
    invoke-interface {v7, v5, v0}, LbhAGZAh5t;->l844Z(ILjava/lang/String;)V

    :goto_1
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {v7}, LiIivHb;->f6rOkeW()I

    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {v6, v7}, LWorkMgr_feZA0;->ezDzCv6(LiIivHb;)V

    const-wide/16 v4, -0x1

    invoke-virtual {v1, v4, v5, v0}, LWorkMgr_xPpWBp;->wZgCypW(JLjava/lang/String;)V

    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {p0, v3}, LWorkMgr_vCFGrxQ;->l844Z(Z)V

    return-void

    :catchall_0
    move-exception v0

    goto :goto_2

    :catchall_1
    move-exception v0

    :try_start_5
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {v6, v7}, LWorkMgr_feZA0;->ezDzCv6(LiIivHb;)V

    throw v0

    :catchall_2
    move-exception v0

    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {v6, v7}, LWorkMgr_feZA0;->ezDzCv6(LiIivHb;)V

    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_2
    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {p0, v3}, LWorkMgr_vCFGrxQ;->l844Z(Z)V

    throw v0
.end method

.method public final whjgU()V
    .locals 6

    invoke-virtual {p0}, LWorkMgr_vCFGrxQ;->pCMOplmOO()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V

    :try_start_0
    iget-object v0, p0, LWorkMgr_vCFGrxQ;->rGxYDgGQl:LWorkMgr_xPpWBp;

    iget-object v1, p0, LWorkMgr_vCFGrxQ;->AAWjF6fH:Ljava/lang/String;

    invoke-virtual {v0, v1}, LWorkMgr_xPpWBp;->QVd7WzeM(Ljava/lang/String;)I

    move-result v0

    iget-object v1, p0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->rj2oTU()LPoseTrack_BwRocq;

    move-result-object v1

    iget-object v2, p0, LWorkMgr_vCFGrxQ;->AAWjF6fH:Ljava/lang/String;

    iget-object v3, v1, LPoseTrack_BwRocq;->ADIKda:Ljava/lang/Object;

    check-cast v3, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v3}, Landroidx/work/impl/WorkDatabase;->whjgU()V

    iget-object v1, v1, LPoseTrack_BwRocq;->QVd7WzeM:Ljava/lang/Object;

    check-cast v1, LWorkMgr_yEzJerM;

    invoke-virtual {v1}, LWorkMgr_feZA0;->f6rOkeW()LiIivHb;

    move-result-object v4

    const/4 v5, 0x1

    if-nez v2, :cond_0

    invoke-interface {v4, v5}, LbhAGZAh5t;->rj2oTU(I)V

    goto :goto_0

    :cond_0
    invoke-interface {v4, v5, v2}, LbhAGZAh5t;->l844Z(ILjava/lang/String;)V

    :goto_0
    invoke-virtual {v3}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {v4}, LiIivHb;->f6rOkeW()I

    invoke-virtual {v3}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {v3}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {v1, v4}, LWorkMgr_feZA0;->ezDzCv6(LiIivHb;)V

    if-nez v0, :cond_1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LWorkMgr_vCFGrxQ;->l844Z(Z)V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_1
    const/4 v1, 0x2

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LWorkMgr_vCFGrxQ;->wZgCypW:LVrbos;

    invoke-virtual {p0, v0}, LWorkMgr_vCFGrxQ;->f6rOkeW(LVrbos;)V

    goto :goto_1

    :cond_2
    invoke-static {v0}, LcJndfciT;->whjgU(I)Z

    move-result v0

    if-nez v0, :cond_3

    const/16 v0, -0x200

    iput v0, p0, LWorkMgr_vCFGrxQ;->nccOKIk2y:I

    invoke-virtual {p0}, LWorkMgr_vCFGrxQ;->ezDzCv6()V

    :cond_3
    :goto_1
    iget-object v0, p0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    iget-object p0, p0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {p0}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    return-void

    :catchall_1
    move-exception v0

    :try_start_3
    invoke-virtual {v3}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {v1, v4}, LWorkMgr_feZA0;->ezDzCv6(LiIivHb;)V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_2
    iget-object p0, p0, LWorkMgr_vCFGrxQ;->rj2oTU:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {p0}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    throw v0

    :cond_4
    return-void
.end method
