.class public final LWorkMgr_tQx4CXUq;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final AAWjF6fH:LH0pt5S;

.field public final ADIKda:LWb0Ld2SK;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "EnqueueRunnable"

    invoke-static {v0}, LDepthMeshTextureRenderer;->A05T2PMh(Ljava/lang/String;)Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(LWb0Ld2SK;)V
    .locals 1

    new-instance v0, LH0pt5S;

    invoke-direct {v0}, LH0pt5S;-><init>()V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWorkMgr_tQx4CXUq;->ADIKda:LWb0Ld2SK;

    iput-object v0, p0, LWorkMgr_tQx4CXUq;->AAWjF6fH:LH0pt5S;

    return-void
.end method

.method public static f6rOkeW(LWb0Ld2SK;)Z
    .locals 24

    move-object/from16 v0, p0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, LWb0Ld2SK;->f6rOkeW(LWb0Ld2SK;)Ljava/util/HashSet;

    move-result-object v1

    iget-object v2, v0, LWb0Ld2SK;->f6rOkeW:LWorkMgr_w6epFAJOX;

    iget-object v3, v0, LWb0Ld2SK;->whjgU:Ljava/util/List;

    const/4 v4, 0x0

    new-array v5, v4, [Ljava/lang/String;

    invoke-virtual {v1, v5}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    iget-object v5, v2, LWorkMgr_w6epFAJOX;->whjgU:LNUGcc17J;

    iget-object v5, v5, LNUGcc17J;->ezDzCv6:LPoseTrack_SidGeT8;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    iget-object v7, v2, LWorkMgr_w6epFAJOX;->ezDzCv6:Landroidx/work/impl/WorkDatabase;

    if-eqz v1, :cond_0

    array-length v9, v1

    if-lez v9, :cond_0

    const/4 v9, 0x1

    goto :goto_0

    :cond_0
    move v9, v4

    :goto_0
    const/4 v10, 0x6

    const/4 v11, 0x4

    if-eqz v9, :cond_5

    array-length v12, v1

    move v13, v4

    move v15, v13

    move/from16 v16, v15

    const/4 v14, 0x1

    :goto_1
    if-ge v13, v12, :cond_6

    aget-object v4, v1, v13

    invoke-virtual {v7}, Landroidx/work/impl/WorkDatabase;->rGxYDgGQl()LWorkMgr_xPpWBp;

    move-result-object v8

    invoke-virtual {v8, v4}, LWorkMgr_xPpWBp;->LyrUgTu(Ljava/lang/String;)LWorkMgr_JfxwV;

    move-result-object v4

    if-nez v4, :cond_1

    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v4, 0x0

    :goto_2
    const/4 v7, 0x1

    goto/16 :goto_12

    :cond_1
    iget v4, v4, LWorkMgr_JfxwV;->whjgU:I

    const/4 v8, 0x3

    if-ne v4, v8, :cond_2

    const/4 v8, 0x1

    goto :goto_3

    :cond_2
    const/4 v8, 0x0

    :goto_3
    and-int/2addr v14, v8

    if-ne v4, v11, :cond_3

    const/16 v16, 0x1

    goto :goto_4

    :cond_3
    if-ne v4, v10, :cond_4

    const/4 v15, 0x1

    :cond_4
    :goto_4
    add-int/lit8 v13, v13, 0x1

    const/4 v4, 0x0

    goto :goto_1

    :cond_5
    const/4 v14, 0x1

    const/4 v15, 0x0

    const/16 v16, 0x0

    :cond_6
    const/4 v4, 0x0

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v8

    if-nez v8, :cond_f

    if-nez v9, :cond_f

    invoke-virtual {v7}, Landroidx/work/impl/WorkDatabase;->rGxYDgGQl()LWorkMgr_xPpWBp;

    move-result-object v12

    iget-object v12, v12, LWorkMgr_xPpWBp;->f6rOkeW:Ljava/lang/Object;

    check-cast v12, Landroidx/work/impl/WorkDatabase_Impl;

    const-string v13, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)"

    move-object/from16 v18, v4

    const/4 v4, 0x1

    invoke-static {v4, v13}, Lef6Xt5S3;->ezDzCv6(ILjava/lang/String;)Lef6Xt5S3;

    move-result-object v13

    invoke-virtual {v13, v4}, Lef6Xt5S3;->rj2oTU(I)V

    invoke-virtual {v12}, Landroidx/work/impl/WorkDatabase;->whjgU()V

    invoke-virtual {v12, v13}, Landroidx/work/impl/WorkDatabase;->yzolvGg(LpY2wlgm;)Landroid/database/Cursor;

    move-result-object v4

    :try_start_0
    new-instance v12, Ljava/util/ArrayList;

    invoke-interface {v4}, Landroid/database/Cursor;->getCount()I

    move-result v10

    invoke-direct {v12, v10}, Ljava/util/ArrayList;-><init>(I)V

    :goto_5
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    move-result v10

    if-eqz v10, :cond_8

    const/4 v10, 0x0

    invoke-interface {v4, v10}, Landroid/database/Cursor;->isNull(I)Z

    move-result v17

    if-eqz v17, :cond_7

    move-object/from16 v19, v18

    :goto_6
    const/4 v10, 0x1

    goto :goto_7

    :cond_7
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v17

    move-object/from16 v19, v17

    goto :goto_6

    :goto_7
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v20

    invoke-static/range {v20 .. v20}, LBitmapEffectRenderer_Merged;->j8bBm6Bc(I)I

    move-result v10

    new-instance v11, LvXkXn3LY;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    move-object/from16 v21, v3

    move-object/from16 v3, v19

    iput-object v3, v11, LvXkXn3LY;->f6rOkeW:Ljava/lang/String;

    iput v10, v11, LvXkXn3LY;->whjgU:I

    invoke-virtual {v12, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object/from16 v3, v21

    const/4 v11, 0x4

    goto :goto_5

    :catchall_0
    move-exception v0

    goto/16 :goto_b

    :cond_8
    move-object/from16 v21, v3

    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    invoke-virtual {v13}, Lef6Xt5S3;->ul9uLJUM()V

    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_e

    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v4, 0x0

    :cond_9
    if-ge v4, v3, :cond_b

    invoke-virtual {v12, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    add-int/lit8 v4, v4, 0x1

    check-cast v10, LvXkXn3LY;

    iget v10, v10, LvXkXn3LY;->whjgU:I

    const/4 v11, 0x1

    if-eq v10, v11, :cond_a

    const/4 v13, 0x2

    if-ne v10, v13, :cond_9

    :cond_a
    move v7, v11

    const/4 v4, 0x0

    goto/16 :goto_12

    :cond_b
    const/4 v11, 0x1

    new-instance v3, LWorkMgr_pIgol;

    invoke-direct {v3, v2, v11}, LWorkMgr_pIgol;-><init>(LWorkMgr_w6epFAJOX;I)V

    invoke-virtual {v3}, LWorkMgr_oNs2ozoXF;->run()V

    invoke-virtual {v7}, Landroidx/work/impl/WorkDatabase;->rGxYDgGQl()LWorkMgr_xPpWBp;

    move-result-object v3

    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v10, 0x0

    :goto_8
    if-ge v10, v4, :cond_d

    invoke-virtual {v12, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    add-int/lit8 v10, v10, 0x1

    check-cast v11, LvXkXn3LY;

    iget-object v11, v11, LvXkXn3LY;->f6rOkeW:Ljava/lang/String;

    iget-object v13, v3, LWorkMgr_xPpWBp;->f6rOkeW:Ljava/lang/Object;

    check-cast v13, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->whjgU()V

    move/from16 v19, v4

    iget-object v4, v3, LWorkMgr_xPpWBp;->ezDzCv6:Ljava/lang/Object;

    check-cast v4, LWorkMgr_yEzJerM;

    move-object/from16 v22, v3

    invoke-virtual {v4}, LWorkMgr_feZA0;->f6rOkeW()LiIivHb;

    move-result-object v3

    if-nez v11, :cond_c

    move-object/from16 v23, v7

    const/4 v7, 0x1

    invoke-interface {v3, v7}, LbhAGZAh5t;->rj2oTU(I)V

    goto :goto_9

    :cond_c
    move-object/from16 v23, v7

    const/4 v7, 0x1

    invoke-interface {v3, v7, v11}, LbhAGZAh5t;->l844Z(ILjava/lang/String;)V

    :goto_9
    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V

    :try_start_1
    invoke-virtual {v3}, LiIivHb;->f6rOkeW()I

    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {v4, v3}, LWorkMgr_feZA0;->ezDzCv6(LiIivHb;)V

    move/from16 v4, v19

    move-object/from16 v3, v22

    move-object/from16 v7, v23

    goto :goto_8

    :catchall_1
    move-exception v0

    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    invoke-virtual {v4, v3}, LWorkMgr_feZA0;->ezDzCv6(LiIivHb;)V

    throw v0

    :cond_d
    move-object/from16 v23, v7

    const/4 v3, 0x1

    goto :goto_d

    :cond_e
    :goto_a
    move-object/from16 v23, v7

    goto :goto_c

    :goto_b
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    invoke-virtual {v13}, Lef6Xt5S3;->ul9uLJUM()V

    throw v0

    :cond_f
    move-object/from16 v21, v3

    move-object/from16 v18, v4

    goto :goto_a

    :goto_c
    const/4 v3, 0x0

    :goto_d
    invoke-interface/range {v21 .. v21}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_e
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_17

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LRHzaV3u;

    iget-object v10, v7, LRHzaV3u;->whjgU:LWorkMgr_JfxwV;

    iget-object v11, v7, LRHzaV3u;->f6rOkeW:Ljava/util/UUID;

    if-eqz v9, :cond_12

    if-nez v14, :cond_12

    if-eqz v16, :cond_10

    const/4 v12, 0x4

    iput v12, v10, LWorkMgr_JfxwV;->whjgU:I

    const/4 v13, 0x6

    goto :goto_f

    :cond_10
    const/4 v12, 0x4

    if-eqz v15, :cond_11

    const/4 v13, 0x6

    iput v13, v10, LWorkMgr_JfxwV;->whjgU:I

    goto :goto_f

    :cond_11
    const/4 v13, 0x6

    const/4 v12, 0x5

    iput v12, v10, LWorkMgr_JfxwV;->whjgU:I

    goto :goto_f

    :cond_12
    const/4 v13, 0x6

    iput-wide v5, v10, LWorkMgr_JfxwV;->LyrUgTu:J

    :goto_f
    iget v12, v10, LWorkMgr_JfxwV;->whjgU:I

    const/4 v13, 0x1

    if-ne v12, v13, :cond_13

    const/4 v3, 0x1

    :cond_13
    invoke-virtual/range {v23 .. v23}, Landroidx/work/impl/WorkDatabase;->rGxYDgGQl()LWorkMgr_xPpWBp;

    move-result-object v12

    iget-object v13, v2, LWorkMgr_w6epFAJOX;->l844Z:Ljava/util/List;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v13, v12, LWorkMgr_xPpWBp;->f6rOkeW:Ljava/lang/Object;

    check-cast v13, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->whjgU()V

    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V

    :try_start_2
    iget-object v12, v12, LWorkMgr_xPpWBp;->whjgU:Ljava/lang/Object;

    check-cast v12, LWorkMgr_SxV8nZO;

    invoke-virtual {v12, v10}, LWorkMgr_SxV8nZO;->l844Z(Ljava/lang/Object;)V

    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    if-eqz v9, :cond_14

    array-length v10, v1

    const/4 v12, 0x0

    :goto_10
    if-ge v12, v10, :cond_14

    aget-object v13, v1, v12

    move-object/from16 v19, v1

    new-instance v1, Ly1R9E8N;

    move-object/from16 v21, v2

    invoke-virtual {v11}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v1, v2, v13}, Ly1R9E8N;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual/range {v23 .. v23}, Landroidx/work/impl/WorkDatabase;->UgSSdblux()LWorkMgr_kKz4q;

    move-result-object v2

    iget-object v13, v2, LWorkMgr_kKz4q;->AAWjF6fH:Ljava/lang/Object;

    check-cast v13, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->whjgU()V

    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V

    :try_start_3
    iget-object v2, v2, LWorkMgr_kKz4q;->QVd7WzeM:Ljava/lang/Object;

    check-cast v2, LWorkMgr_SxV8nZO;

    invoke-virtual {v2, v1}, LWorkMgr_SxV8nZO;->l844Z(Ljava/lang/Object;)V

    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    add-int/lit8 v12, v12, 0x1

    move-object/from16 v1, v19

    move-object/from16 v2, v21

    goto :goto_10

    :catchall_2
    move-exception v0

    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    throw v0

    :cond_14
    move-object/from16 v19, v1

    move-object/from16 v21, v2

    invoke-virtual/range {v23 .. v23}, Landroidx/work/impl/WorkDatabase;->O6GpiiET()LAssetMgmt_rZXh6A5;

    move-result-object v1

    invoke-virtual {v11}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v7, v7, LRHzaV3u;->ezDzCv6:Ljava/util/Set;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v7, Ljava/lang/Iterable;

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_11
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_15

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    new-instance v12, LCzvzkT;

    invoke-direct {v12, v10, v2}, LCzvzkT;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v10, v1, LAssetMgmt_rZXh6A5;->ADIKda:Ljava/lang/Object;

    check-cast v10, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v10}, Landroidx/work/impl/WorkDatabase;->whjgU()V

    invoke-virtual {v10}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V

    :try_start_4
    iget-object v13, v1, LAssetMgmt_rZXh6A5;->AAWjF6fH:Ljava/lang/Object;

    check-cast v13, LWorkMgr_SxV8nZO;

    invoke-virtual {v13, v12}, LWorkMgr_SxV8nZO;->l844Z(Ljava/lang/Object;)V

    invoke-virtual {v10}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    invoke-virtual {v10}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    goto :goto_11

    :catchall_3
    move-exception v0

    invoke-virtual {v10}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    throw v0

    :cond_15
    if-eqz v8, :cond_16

    move-object/from16 v1, v19

    move-object/from16 v2, v21

    goto/16 :goto_e

    :cond_16
    invoke-virtual/range {v23 .. v23}, Landroidx/work/impl/WorkDatabase;->qLct9R1Ik()LWorkMgr_ODfsaj;

    invoke-virtual {v11}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    throw v18

    :catchall_4
    move-exception v0

    invoke-virtual {v13}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    throw v0

    :cond_17
    move v4, v3

    goto/16 :goto_2

    :goto_12
    iput-boolean v7, v0, LWb0Ld2SK;->l844Z:Z

    return v4
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget-object v0, p0, LWorkMgr_tQx4CXUq;->AAWjF6fH:LH0pt5S;

    iget-object p0, p0, LWorkMgr_tQx4CXUq;->ADIKda:LWb0Ld2SK;

    const-string v1, "WorkContinuation has cycles ("

    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, p0, LWb0Ld2SK;->f6rOkeW:LWorkMgr_w6epFAJOX;

    new-instance v3, Ljava/util/HashSet;

    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    iget-object v4, p0, LWb0Ld2SK;->ezDzCv6:Ljava/util/ArrayList;

    invoke-interface {v3, v4}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    invoke-static {p0}, LWb0Ld2SK;->f6rOkeW(LWb0Ld2SK;)Ljava/util/HashSet;

    move-result-object v4

    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    const/4 v7, 0x1

    if-eqz v6, :cond_1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v4, v6}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    move v3, v7

    goto :goto_0

    :cond_1
    iget-object v4, p0, LWb0Ld2SK;->ezDzCv6:Ljava/util/ArrayList;

    invoke-interface {v3, v4}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    const/4 v3, 0x0

    :goto_0
    if-nez v3, :cond_3

    iget-object v1, v2, LWorkMgr_w6epFAJOX;->ezDzCv6:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v3, v2, LWorkMgr_w6epFAJOX;->whjgU:LNUGcc17J;

    invoke-static {v1, v3, p0}, LEffectDef_wUzRf;->K9OlLG(Landroidx/work/impl/WorkDatabase;LNUGcc17J;LWb0Ld2SK;)V

    invoke-static {p0}, LWorkMgr_tQx4CXUq;->f6rOkeW(LWb0Ld2SK;)Z

    move-result p0

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    if-eqz p0, :cond_2

    iget-object p0, v2, LWorkMgr_w6epFAJOX;->f6rOkeW:Landroid/content/Context;

    const-class v1, Landroidx/work/impl/background/systemalarm/RescheduleReceiver;

    invoke-static {p0, v1, v7}, LSqeX2;->f6rOkeW(Landroid/content/Context;Ljava/lang/Class;Z)V

    iget-object p0, v2, LWorkMgr_w6epFAJOX;->whjgU:LNUGcc17J;

    iget-object v1, v2, LWorkMgr_w6epFAJOX;->ezDzCv6:Landroidx/work/impl/WorkDatabase;

    iget-object v2, v2, LWorkMgr_w6epFAJOX;->l844Z:Ljava/util/List;

    invoke-static {p0, v1, v2}, LWorkMgr_bwZjasqjM;->whjgU(LNUGcc17J;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_2

    :cond_2
    :goto_1
    sget-object p0, LH0pt5S;->ezDzCv6:LIEjdB;

    invoke-virtual {v0, p0}, LH0pt5S;->f6rOkeW(LEffectDef_kpF3wsvz;)V

    return-void

    :catchall_1
    move-exception p0

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    throw p0

    :cond_3
    new-instance v2, Ljava/lang/IllegalStateException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, ")"

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_2
    new-instance v1, LTKLeNi;

    invoke-direct {v1, p0}, LTKLeNi;-><init>(Ljava/lang/Throwable;)V

    invoke-virtual {v0, v1}, LH0pt5S;->f6rOkeW(LEffectDef_kpF3wsvz;)V

    return-void
.end method
