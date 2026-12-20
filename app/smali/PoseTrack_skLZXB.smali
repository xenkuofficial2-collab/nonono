.class public final synthetic LPoseTrack_skLZXB;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:Ljava/lang/String;

.field public final synthetic ADIKda:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    iput p2, p0, LPoseTrack_skLZXB;->ADIKda:I

    iput-object p1, p0, LPoseTrack_skLZXB;->AAWjF6fH:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 8
    iput p3, p0, LPoseTrack_skLZXB;->ADIKda:I

    iput-object p1, p0, LPoseTrack_skLZXB;->AAWjF6fH:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 55

    move-object/from16 v0, p0

    iget v1, v0, LPoseTrack_skLZXB;->ADIKda:I

    const/high16 v2, 0x41800000    # 16.0f

    sget-object v3, LAg92vGOx1;->f6rOkeW:LAg92vGOx1;

    const/16 v4, 0xc

    const/4 v5, 0x0

    const/4 v6, 0x2

    iget-object v7, v0, LPoseTrack_skLZXB;->AAWjF6fH:Ljava/lang/String;

    sget-object v8, LRHta768t;->f6rOkeW:LRHta768t;

    const/4 v9, 0x1

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x3

    if-eq v3, v6, :cond_0

    move v5, v9

    :cond_0
    and-int/2addr v2, v9

    invoke-virtual {v1, v2, v5}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v4}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v14

    sget-wide v12, LXcKdE5p6S;->IexGxNR:J

    const/16 v32, 0x0

    const v33, 0x3ffea

    iget-object v10, v0, LPoseTrack_skLZXB;->AAWjF6fH:Ljava/lang/String;

    const/4 v11, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x6180

    move-object/from16 v30, v1

    invoke-static/range {v10 .. v33}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    goto :goto_0

    :cond_1
    move-object/from16 v30, v1

    invoke-virtual/range {v30 .. v30}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_0
    return-object v8

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x3

    if-eq v3, v6, :cond_2

    move v5, v9

    :cond_2
    and-int/2addr v2, v9

    invoke-virtual {v1, v2, v5}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-static {v4}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v35

    sget-wide v33, LXcKdE5p6S;->IexGxNR:J

    const/16 v53, 0x0

    const v54, 0x3ffea

    iget-object v0, v0, LPoseTrack_skLZXB;->AAWjF6fH:Ljava/lang/String;

    const/16 v32, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const-wide/16 v40, 0x0

    const/16 v42, 0x0

    const-wide/16 v43, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v52, 0x6180

    move-object/from16 v31, v0

    move-object/from16 v51, v1

    invoke-static/range {v31 .. v54}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    goto :goto_1

    :cond_3
    move-object/from16 v51, v1

    invoke-virtual/range {v51 .. v51}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_1
    return-object v8

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x3

    if-eq v3, v6, :cond_4

    move v5, v9

    :cond_4
    and-int/2addr v2, v9

    invoke-virtual {v1, v2, v5}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-static {v4}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v13

    sget-wide v11, LXcKdE5p6S;->IexGxNR:J

    const/16 v31, 0x0

    const v32, 0x3ffea

    iget-object v9, v0, LPoseTrack_skLZXB;->AAWjF6fH:Ljava/lang/String;

    const/4 v10, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v30, 0x6180

    move-object/from16 v29, v1

    invoke-static/range {v9 .. v32}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    goto :goto_2

    :cond_5
    move-object/from16 v29, v1

    invoke-virtual/range {v29 .. v29}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_2
    return-object v8

    :pswitch_2
    move v1, v5

    move-object/from16 v5, p1

    check-cast v5, LPoseTrack_A9wpCYS;

    move-object/from16 v4, p2

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    and-int/lit8 v7, v4, 0x3

    if-eq v7, v6, :cond_6

    move v1, v9

    :cond_6
    and-int/2addr v4, v9

    invoke-virtual {v5, v4, v1}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v1

    if-eqz v1, :cond_7

    sget-object v1, LMJlnE7;->UgSSdblux:LxTCUf4aI;

    invoke-virtual {v1}, LxTCUf4aI;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LPKZt48;

    sget-wide v6, LXcKdE5p6S;->nxY6Wnl:J

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/K1RHrz;->wZgCypW(LxxxBs8;F)LxxxBs8;

    move-result-object v2

    move-wide v3, v6

    const/16 v6, 0xd80

    const/4 v7, 0x0

    move-object v9, v1

    iget-object v1, v0, LPoseTrack_skLZXB;->AAWjF6fH:Ljava/lang/String;

    move-object v0, v9

    invoke-static/range {v0 .. v7}, LPoseTrack_kDhNd;->f6rOkeW(LPKZt48;Ljava/lang/String;LxxxBs8;JLPoseTrack_A9wpCYS;II)V

    goto :goto_3

    :cond_7
    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_3
    return-object v8

    :pswitch_3
    move-object/from16 v0, p1

    check-cast v0, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v1

    invoke-static {v7, v0, v1}, LEffectDef_BglaSBzKQ;->HFMOOd6dn(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    return-object v8

    :pswitch_4
    move-object/from16 v0, p1

    check-cast v0, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v1

    invoke-static {v7, v0, v1}, LEffectDef_sTjtLM2WD;->LyrUgTu(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    return-object v8

    :pswitch_5
    move-object/from16 v0, p1

    check-cast v0, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v1

    invoke-static {v7, v0, v1}, LPoseTrack_Khpuoz;->f6rOkeW(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    return-object v8

    :pswitch_6
    move v1, v5

    move-object/from16 v2, p1

    check-cast v2, LPoseTrack_A9wpCYS;

    move-object/from16 v3, p2

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    and-int/lit8 v4, v3, 0x3

    if-eq v4, v6, :cond_8

    move v5, v9

    goto :goto_4

    :cond_8
    move v5, v1

    :goto_4
    and-int/lit8 v1, v3, 0x1

    invoke-virtual {v2, v1, v5}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v1

    if-eqz v1, :cond_9

    const/16 v31, 0x6180

    const v32, 0x3affe

    iget-object v9, v0, LPoseTrack_skLZXB;->AAWjF6fH:Ljava/lang/String;

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x2

    const/16 v24, 0x0

    const/16 v25, 0x1

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v30, 0x0

    move-object/from16 v29, v2

    invoke-static/range {v9 .. v32}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    goto :goto_5

    :cond_9
    move-object/from16 v29, v2

    invoke-virtual/range {v29 .. v29}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_5
    return-object v8

    :pswitch_7
    move v1, v5

    move-object/from16 v5, p1

    check-cast v5, LPoseTrack_A9wpCYS;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    and-int/lit8 v4, v2, 0x3

    if-eq v4, v6, :cond_a

    move v1, v9

    :cond_a
    and-int/2addr v2, v9

    invoke-virtual {v5, v2, v1}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v1

    if-eqz v1, :cond_b

    invoke-static {}, LEffectDef_a21;->w1oFEcp8()LPKZt48;

    move-result-object v1

    sget-wide v6, LXcKdE5p6S;->nxY6Wnl:J

    const/high16 v2, 0x41900000    # 18.0f

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/K1RHrz;->wZgCypW(LxxxBs8;F)LxxxBs8;

    move-result-object v2

    move-wide v3, v6

    const/16 v6, 0xd80

    const/4 v7, 0x0

    move-object v9, v1

    iget-object v1, v0, LPoseTrack_skLZXB;->AAWjF6fH:Ljava/lang/String;

    move-object v0, v9

    invoke-static/range {v0 .. v7}, LPoseTrack_kDhNd;->f6rOkeW(LPKZt48;Ljava/lang/String;LxxxBs8;JLPoseTrack_A9wpCYS;II)V

    goto :goto_6

    :cond_b
    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_6
    return-object v8

    :pswitch_8
    move-object/from16 v0, p1

    check-cast v0, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v1

    invoke-static {v7, v0, v1}, LEffectDef_wMIEmhTEE;->ABtCvv(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    return-object v8

    :pswitch_9
    move v1, v5

    move-object/from16 v2, p1

    check-cast v2, LPoseTrack_A9wpCYS;

    move-object/from16 v3, p2

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    and-int/lit8 v4, v3, 0x3

    if-eq v4, v6, :cond_c

    move v5, v9

    goto :goto_7

    :cond_c
    move v5, v1

    :goto_7
    and-int/lit8 v1, v3, 0x1

    invoke-virtual {v2, v1, v5}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v1

    if-eqz v1, :cond_d

    sget-wide v11, LXcKdE5p6S;->IexGxNR:J

    const/16 v1, 0xe

    invoke-static {v1}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v13

    const/16 v31, 0x0

    const v32, 0x3ffea

    iget-object v9, v0, LPoseTrack_skLZXB;->AAWjF6fH:Ljava/lang/String;

    const/4 v10, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v30, 0x6180

    move-object/from16 v29, v2

    invoke-static/range {v9 .. v32}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    goto :goto_8

    :cond_d
    move-object/from16 v29, v2

    invoke-virtual/range {v29 .. v29}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_8
    return-object v8

    :pswitch_a
    move-object/from16 v0, p1

    check-cast v0, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v1

    invoke-static {v7, v0, v1}, LTimeline_lEaEuxc;->whjgU(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    return-object v8

    :pswitch_b
    move-object/from16 v0, p1

    check-cast v0, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v1

    invoke-static {v7, v0, v1}, LTimeline_lEaEuxc;->ul9uLJUM(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    return-object v8

    :pswitch_c
    move v1, v5

    move-object/from16 v0, p1

    check-cast v0, LPoseTrack_A9wpCYS;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x3

    if-eq v3, v6, :cond_e

    move v3, v9

    goto :goto_9

    :cond_e
    move v3, v1

    :goto_9
    and-int/2addr v2, v9

    invoke-virtual {v0, v2, v3}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v2

    if-eqz v2, :cond_f

    invoke-static {v7, v0, v1}, LEffectDef_P7QN3tBz;->UgSSdblux(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    goto :goto_a

    :cond_f
    invoke-virtual {v0}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_a
    return-object v8

    :pswitch_d
    move-object/from16 v0, p1

    check-cast v0, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v1

    invoke-static {v7, v0, v1}, LEffectDef_P7QN3tBz;->UgSSdblux(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    return-object v8

    :pswitch_e
    move v1, v5

    move-object/from16 v2, p1

    check-cast v2, LPoseTrack_A9wpCYS;

    move-object/from16 v3, p2

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    and-int/lit8 v4, v3, 0x3

    if-eq v4, v6, :cond_10

    move v5, v9

    goto :goto_b

    :cond_10
    move v5, v1

    :goto_b
    and-int/lit8 v1, v3, 0x1

    invoke-virtual {v2, v1, v5}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v1

    if-eqz v1, :cond_11

    sget-wide v11, LXcKdE5p6S;->IexGxNR:J

    const/16 v31, 0x0

    const v32, 0x3fffa

    iget-object v9, v0, LPoseTrack_skLZXB;->AAWjF6fH:Ljava/lang/String;

    const/4 v10, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v30, 0x180

    move-object/from16 v29, v2

    invoke-static/range {v9 .. v32}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    goto :goto_c

    :cond_11
    move-object/from16 v29, v2

    invoke-virtual/range {v29 .. v29}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_c
    return-object v8

    :pswitch_f
    move-object/from16 v0, p1

    check-cast v0, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v1

    invoke-static {v7, v0, v1}, LEffectDef_a21;->ADIKda(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    return-object v8

    :pswitch_10
    move-object/from16 v0, p1

    check-cast v0, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v1

    invoke-static {v7, v0, v1}, LPoseTrack_NsY7FF5b;->ul9uLJUM(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    return-object v8

    :pswitch_11
    move-object/from16 v0, p1

    check-cast v0, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v1

    invoke-static {v7, v0, v1}, LEffectDef_s4;->rDKpR1(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    return-object v8

    :pswitch_12
    move-object/from16 v0, p1

    check-cast v0, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v1

    invoke-static {v7, v0, v1}, LEffectDef_s4;->ezDzCv6(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    return-object v8

    :pswitch_13
    move v1, v5

    move-object/from16 v14, p1

    check-cast v14, LPoseTrack_A9wpCYS;

    move-object/from16 v4, p2

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    and-int/lit8 v5, v4, 0x3

    if-eq v5, v6, :cond_12

    move v5, v9

    goto :goto_d

    :cond_12
    move v5, v1

    :goto_d
    and-int/lit8 v1, v4, 0x1

    invoke-virtual {v14, v1, v5}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v1

    if-eqz v1, :cond_13

    invoke-static {}, LEffectDef_bapWYK;->QVd7WzeM()LPKZt48;

    move-result-object v9

    sget-wide v12, LXcKdE5p6S;->LjzdkTaiR:J

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/K1RHrz;->wZgCypW(LxxxBs8;F)LxxxBs8;

    move-result-object v11

    const/16 v15, 0xd80

    const/16 v16, 0x0

    iget-object v10, v0, LPoseTrack_skLZXB;->AAWjF6fH:Ljava/lang/String;

    invoke-static/range {v9 .. v16}, LPoseTrack_kDhNd;->f6rOkeW(LPKZt48;Ljava/lang/String;LxxxBs8;JLPoseTrack_A9wpCYS;II)V

    goto :goto_e

    :cond_13
    invoke-virtual {v14}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_e
    return-object v8

    :pswitch_14
    move v1, v5

    move-object/from16 v2, p1

    check-cast v2, LPoseTrack_A9wpCYS;

    move-object/from16 v3, p2

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    and-int/lit8 v4, v3, 0x3

    if-eq v4, v6, :cond_14

    move v5, v9

    goto :goto_f

    :cond_14
    move v5, v1

    :goto_f
    and-int/lit8 v1, v3, 0x1

    invoke-virtual {v2, v1, v5}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v1

    if-eqz v1, :cond_15

    sget-wide v17, LXcKdE5p6S;->udFZ2CUi:J

    const/16 v37, 0x0

    const v38, 0x3fffa

    iget-object v15, v0, LPoseTrack_skLZXB;->AAWjF6fH:Ljava/lang/String;

    const/16 v16, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v36, 0x180

    move-object/from16 v35, v2

    invoke-static/range {v15 .. v38}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    goto :goto_10

    :cond_15
    move-object/from16 v35, v2

    invoke-virtual/range {v35 .. v35}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_10
    return-object v8

    :pswitch_15
    move-object/from16 v0, p1

    check-cast v0, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v1

    invoke-static {v7, v0, v1}, LTimeline_L4D3H2;->ezDzCv6(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    return-object v8

    :pswitch_16
    move v1, v5

    move-object/from16 v2, p1

    check-cast v2, LPoseTrack_A9wpCYS;

    move-object/from16 v3, p2

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    and-int/lit8 v4, v3, 0x3

    if-eq v4, v6, :cond_16

    move v5, v9

    goto :goto_11

    :cond_16
    move v5, v1

    :goto_11
    and-int/lit8 v1, v3, 0x1

    invoke-virtual {v2, v1, v5}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v1

    if-eqz v1, :cond_17

    sget-wide v11, LXcKdE5p6S;->IexGxNR:J

    const/16 v1, 0xf

    invoke-static {v1}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v13

    sget-object v16, LZSYDwg6;->wZgCypW:LZSYDwg6;

    const/16 v31, 0x0

    const v32, 0x3ffaa

    iget-object v9, v0, LPoseTrack_skLZXB;->AAWjF6fH:Ljava/lang/String;

    const/4 v10, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const v30, 0x186180

    move-object/from16 v29, v2

    invoke-static/range {v9 .. v32}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    goto :goto_12

    :cond_17
    move-object/from16 v29, v2

    invoke-virtual/range {v29 .. v29}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_12
    return-object v8

    :pswitch_17
    move-object/from16 v0, p1

    check-cast v0, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v1

    invoke-static {v7, v0, v1}, LEffectDef_yk;->HFMOOd6dn(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    return-object v8

    :pswitch_18
    move v1, v5

    move-object/from16 v2, p1

    check-cast v2, LPoseTrack_A9wpCYS;

    move-object/from16 v3, p2

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    and-int/lit8 v4, v3, 0x3

    if-eq v4, v6, :cond_18

    move v5, v9

    goto :goto_13

    :cond_18
    move v5, v1

    :goto_13
    and-int/lit8 v1, v3, 0x1

    invoke-virtual {v2, v1, v5}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v1

    if-eqz v1, :cond_19

    const/16 v1, 0xa

    invoke-static {v1}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v13

    const/16 v31, 0x0

    const v32, 0x3ffee

    iget-object v9, v0, LPoseTrack_skLZXB;->AAWjF6fH:Ljava/lang/String;

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v30, 0x6000

    move-object/from16 v29, v2

    invoke-static/range {v9 .. v32}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    goto :goto_14

    :cond_19
    move-object/from16 v29, v2

    invoke-virtual/range {v29 .. v29}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_14
    return-object v8

    :pswitch_19
    move-object/from16 v0, p1

    check-cast v0, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v1

    invoke-static {v7, v0, v1}, LPoseTrack_nUSbh9Ev;->yzolvGg(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    return-object v8

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
