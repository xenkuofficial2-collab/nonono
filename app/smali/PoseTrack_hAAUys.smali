.class public final synthetic LPoseTrack_hAAUys;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:LclnTCv2M;

.field public final synthetic ADIKda:I

.field public final synthetic ETXmI:LbcOBOeMNL;

.field public final synthetic LyrUgTu:LOeH2scV0n;

.field public final synthetic QVd7WzeM:LbcOBOeMNL;

.field public final synthetic wZgCypW:LHZG6iE9;

.field public final synthetic yzolvGg:LbcOBOeMNL;


# direct methods
.method public synthetic constructor <init>(LclnTCv2M;LbcOBOeMNL;LbcOBOeMNL;LbcOBOeMNL;LOeH2scV0n;LHZG6iE9;I)V
    .locals 0

    iput p7, p0, LPoseTrack_hAAUys;->ADIKda:I

    iput-object p1, p0, LPoseTrack_hAAUys;->AAWjF6fH:LclnTCv2M;

    iput-object p2, p0, LPoseTrack_hAAUys;->QVd7WzeM:LbcOBOeMNL;

    iput-object p3, p0, LPoseTrack_hAAUys;->ETXmI:LbcOBOeMNL;

    iput-object p4, p0, LPoseTrack_hAAUys;->yzolvGg:LbcOBOeMNL;

    iput-object p5, p0, LPoseTrack_hAAUys;->LyrUgTu:LOeH2scV0n;

    iput-object p6, p0, LPoseTrack_hAAUys;->wZgCypW:LHZG6iE9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 33

    move-object/from16 v0, p0

    iget v1, v0, LPoseTrack_hAAUys;->ADIKda:I

    sget-object v2, LRHta768t;->f6rOkeW:LRHta768t;

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    packed-switch v1, :pswitch_data_0

    move-object/from16 v14, p1

    check-cast v14, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    and-int/lit8 v7, v1, 0x3

    if-eq v7, v3, :cond_0

    move v7, v4

    goto :goto_0

    :cond_0
    move v7, v6

    :goto_0
    and-int/2addr v1, v4

    invoke-virtual {v14, v1, v7}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v1

    if-eqz v1, :cond_b

    sget-object v1, Landroidx/compose/foundation/layout/K1RHrz;->ezDzCv6:Landroidx/compose/foundation/layout/FillElement;

    sget-object v7, LEffectDef_kpF3wsvz;->ezDzCv6:LgLNyYS;

    sget-object v8, LDepthMeshTextureRenderer;->LjzdkTaiR:LNcUaWNd;

    invoke-static {v7, v8, v14, v6}, Lf5wae;->f6rOkeW(LsatMbpofb;LNcUaWNd;LPoseTrack_A9wpCYS;I)LuTZMx;

    move-result-object v7

    iget-wide v8, v14, LPoseTrack_A9wpCYS;->UhKhm3qDn:J

    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    invoke-virtual {v14}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v9

    invoke-static {v14, v1}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v1

    sget-object v10, LmsyZfDThs;->whjgU:LaeKBw8qF;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, LaeKBw8qF;->whjgU:LKJ6awnFR5;

    invoke-virtual {v14}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v11, v14, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v11, :cond_1

    invoke-virtual {v14, v10}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_1

    :cond_1
    invoke-virtual {v14}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_1
    sget-object v11, LaeKBw8qF;->UgSSdblux:LPoseTrack_B4nhmkOZi;

    invoke-static {v14, v11, v7}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v7, LaeKBw8qF;->l844Z:LPoseTrack_B4nhmkOZi;

    invoke-static {v14, v7, v9}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v9, LaeKBw8qF;->HFMOOd6dn:LPoseTrack_B4nhmkOZi;

    iget-boolean v12, v14, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v12, :cond_2

    invoke-virtual {v14}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v12, v13}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_3

    :cond_2
    invoke-static {v8, v14, v8, v9}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_3
    sget-object v8, LaeKBw8qF;->ul9uLJUM:LPoseTrack_B4nhmkOZi;

    invoke-static {v14, v8, v1}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v1, LAg92vGOx1;->f6rOkeW:LAg92vGOx1;

    invoke-static {v1, v5}, Landroidx/compose/foundation/layout/K1RHrz;->UgSSdblux(LxxxBs8;F)LxxxBs8;

    move-result-object v12

    const/high16 v13, 0x40c00000    # 6.0f

    const/high16 v15, 0x41000000    # 8.0f

    invoke-static {v12, v15, v13}, Landroidx/compose/foundation/layout/X5PRUel;->wZgCypW(LxxxBs8;FF)LxxxBs8;

    move-result-object v12

    sget-object v13, LDepthMeshTextureRenderer;->O6GpiiET:LRn7KVJ;

    sget-object v15, LEffectDef_kpF3wsvz;->f6rOkeW:Lpn7NluK0v;

    const/16 v6, 0x30

    invoke-static {v15, v13, v14, v6}, LCLSlJ9DB;->f6rOkeW(LpTHZBN5D;LRn7KVJ;LPoseTrack_A9wpCYS;I)Lwf0ukyY;

    move-result-object v6

    iget-wide v3, v14, LPoseTrack_A9wpCYS;->UhKhm3qDn:J

    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    invoke-virtual {v14}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v4

    invoke-static {v14, v12}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v12

    invoke-virtual {v14}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v13, v14, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v13, :cond_4

    invoke-virtual {v14, v10}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_2

    :cond_4
    invoke-virtual {v14}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_2
    invoke-static {v14, v11, v6}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    invoke-static {v14, v7, v4}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    iget-boolean v4, v14, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v4, :cond_5

    invoke-virtual {v14}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    :cond_5
    invoke-static {v3, v14, v3, v9}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_6
    invoke-static {v14, v8, v12}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    iget-object v3, v0, LPoseTrack_hAAUys;->AAWjF6fH:LclnTCv2M;

    invoke-interface {v3}, LclnTCv2M;->udFZ2CUi()Ljava/lang/String;

    move-result-object v7

    sget-wide v9, LXcKdE5p6S;->LjzdkTaiR:J

    const/16 v4, 0x11

    invoke-static {v4}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v11

    move-object/from16 v27, v14

    sget-object v14, LZSYDwg6;->K9OlLG:LZSYDwg6;

    new-instance v15, Landroidx/compose/foundation/layout/LayoutWeightElement;

    const/4 v4, 0x1

    invoke-direct {v15, v5, v4}, Landroidx/compose/foundation/layout/LayoutWeightElement;-><init>(FZ)V

    const/16 v19, 0x0

    const/16 v20, 0xe

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/high16 v16, 0x41000000    # 8.0f

    invoke-static/range {v15 .. v20}, Landroidx/compose/foundation/layout/X5PRUel;->qLct9R1Ik(LxxxBs8;FFFFI)LxxxBs8;

    move-result-object v8

    const/16 v29, 0x0

    const v30, 0x3ffa8

    const/4 v13, 0x0

    const/4 v15, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const v28, 0x186180

    invoke-static/range {v7 .. v30}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    move-object/from16 v14, v27

    const/high16 v4, 0x42200000    # 40.0f

    const/4 v6, 0x0

    const/4 v7, 0x2

    invoke-static {v1, v4, v6, v7}, Landroidx/compose/foundation/layout/K1RHrz;->AAWjF6fH(LxxxBs8;FFI)LxxxBs8;

    move-result-object v8

    new-instance v7, LPoseTrack_X6DnFSA29;

    const/16 v9, 0x15

    invoke-direct {v7, v9, v3}, LPoseTrack_X6DnFSA29;-><init>(ILclnTCv2M;)V

    const v9, 0x1e9fd65c

    invoke-static {v9, v7, v14}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object v13

    const v15, 0x30000030

    const/16 v16, 0x1fc

    iget-object v7, v0, LPoseTrack_hAAUys;->LyrUgTu:LOeH2scV0n;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-static/range {v7 .. v16}, LEffectDef_q6Jrxn;->yzolvGg(LOeH2scV0n;LxxxBs8;ZLQSmcwHoKz;LPoseTrack_ZG7Yauy;LzFzmRRpJ;LPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;II)V

    iget-object v9, v0, LPoseTrack_hAAUys;->QVd7WzeM:LbcOBOeMNL;

    invoke-virtual {v14, v9}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v7

    iget-object v10, v0, LPoseTrack_hAAUys;->ETXmI:LbcOBOeMNL;

    invoke-virtual {v14, v10}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v7, v8

    iget-object v11, v0, LPoseTrack_hAAUys;->yzolvGg:LbcOBOeMNL;

    invoke-virtual {v14, v11}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v7, v8

    iget-object v8, v0, LPoseTrack_hAAUys;->wZgCypW:LHZG6iE9;

    invoke-virtual {v14, v8}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v7

    invoke-virtual {v14}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v7

    sget-object v13, LFIgRr;->f6rOkeW:Lss1;

    if-nez v0, :cond_8

    if-ne v7, v13, :cond_7

    goto :goto_3

    :cond_7
    move-object v0, v9

    move-object/from16 v20, v10

    move-object/from16 v21, v11

    goto :goto_4

    :cond_8
    :goto_3
    new-instance v7, LtvhOt;

    const/4 v12, 0x4

    invoke-direct/range {v7 .. v12}, LtvhOt;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object v0, v9

    move-object/from16 v20, v10

    move-object/from16 v21, v11

    invoke-virtual {v14, v7}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :goto_4
    check-cast v7, LOeH2scV0n;

    const/4 v8, 0x2

    invoke-static {v1, v4, v6, v8}, Landroidx/compose/foundation/layout/K1RHrz;->AAWjF6fH(LxxxBs8;FFI)LxxxBs8;

    move-result-object v8

    new-instance v4, LPoseTrack_X6DnFSA29;

    const/16 v6, 0x16

    invoke-direct {v4, v6, v3}, LPoseTrack_X6DnFSA29;-><init>(ILclnTCv2M;)V

    const v6, 0x76b20105

    invoke-static {v6, v4, v14}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object v4

    const v15, 0x30000030

    const/16 v16, 0x1fc

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object/from16 v32, v13

    move-object/from16 v6, v21

    move-object v13, v4

    move-object/from16 v4, v20

    invoke-static/range {v7 .. v16}, LEffectDef_q6Jrxn;->yzolvGg(LOeH2scV0n;LxxxBs8;ZLQSmcwHoKz;LPoseTrack_ZG7Yauy;LzFzmRRpJ;LPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;II)V

    const/4 v7, 0x1

    invoke-virtual {v14, v7}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    invoke-static {v1, v5}, Landroidx/compose/foundation/layout/K1RHrz;->UgSSdblux(LxxxBs8;F)LxxxBs8;

    move-result-object v8

    invoke-static {v8, v5, v5}, Landroidx/compose/foundation/layout/K1RHrz;->ADIKda(LxxxBs8;FF)LxxxBs8;

    move-result-object v8

    sget-wide v9, LXcKdE5p6S;->rGxYDgGQl:J

    sget-object v11, LEffectDef_vg0;->l844Z:LtkGRjv;

    invoke-static {v8, v9, v10, v11}, Landroidx/compose/foundation/X5PRUel;->whjgU(LxxxBs8;JLQSmcwHoKz;)LxxxBs8;

    move-result-object v8

    const/4 v9, 0x6

    invoke-static {v8, v14, v9}, Lwu3fxQOM;->f6rOkeW(LxxxBs8;LPoseTrack_A9wpCYS;I)V

    invoke-static {v1, v5}, Landroidx/compose/foundation/layout/K1RHrz;->UgSSdblux(LxxxBs8;F)LxxxBs8;

    move-result-object v1

    new-instance v8, Landroidx/compose/foundation/layout/LayoutWeightElement;

    invoke-direct {v8, v5, v7}, Landroidx/compose/foundation/layout/LayoutWeightElement;-><init>(FZ)V

    invoke-interface {v1, v8}, LxxxBs8;->l844Z(LxxxBs8;)LxxxBs8;

    move-result-object v1

    new-instance v9, LAvma1e;

    const/high16 v5, 0x41400000    # 12.0f

    invoke-direct {v9, v5, v5, v5, v5}, LAvma1e;-><init>(FFFF)V

    new-instance v10, LxCKivj;

    new-instance v5, LEffectDef_bnwYWoiN;

    const/4 v8, 0x3

    const/4 v11, 0x0

    invoke-direct {v5, v8, v11}, LEffectDef_bnwYWoiN;-><init>(IB)V

    const/high16 v8, 0x41200000    # 10.0f

    invoke-direct {v10, v8, v7, v5}, LxCKivj;-><init>(FZLHZG6iE9;)V

    invoke-virtual {v14, v3}, LPoseTrack_A9wpCYS;->ADIKda(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v14, v0}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v5, v7

    invoke-virtual {v14, v4}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v5, v7

    invoke-virtual {v14, v6}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v5, v7

    invoke-virtual {v14}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v7

    if-nez v5, :cond_9

    move-object/from16 v5, v32

    if-ne v7, v5, :cond_a

    :cond_9
    new-instance v17, LqVqctzF;

    const/16 v22, 0x1

    move-object/from16 v19, v0

    move-object/from16 v18, v3

    move-object/from16 v20, v4

    move-object/from16 v21, v6

    invoke-direct/range {v17 .. v22}, LqVqctzF;-><init>(LclnTCv2M;LbcOBOeMNL;LbcOBOeMNL;LbcOBOeMNL;I)V

    move-object/from16 v7, v17

    invoke-virtual {v14, v7}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_a
    move-object v15, v7

    check-cast v15, LdLG4I;

    const/16 v17, 0x6180

    const/16 v18, 0x1ea

    const/4 v8, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    move-object/from16 v27, v14

    const/4 v14, 0x0

    move-object v7, v1

    move-object/from16 v16, v27

    invoke-static/range {v7 .. v18}, LEffectDef_gFtJR2g0;->QVd7WzeM(LxxxBs8;LPoseTrack_PGGFC5a1;LzFzmRRpJ;LsatMbpofb;LZ0dd3U1Ur;LdM6j60;ZLUI_VipWXoCM;LdLG4I;LPoseTrack_A9wpCYS;II)V

    move-object/from16 v14, v16

    const/4 v4, 0x1

    invoke-virtual {v14, v4}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    goto :goto_5

    :cond_b
    invoke-virtual {v14}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_5
    return-object v2

    :pswitch_0
    move v11, v6

    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v3, p2

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    and-int/lit8 v4, v3, 0x3

    const/4 v7, 0x2

    if-eq v4, v7, :cond_c

    const/4 v6, 0x1

    :goto_6
    const/16 v31, 0x1

    goto :goto_7

    :cond_c
    move v6, v11

    goto :goto_6

    :goto_7
    and-int/lit8 v3, v3, 0x1

    invoke-virtual {v1, v3, v6}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v3

    if-eqz v3, :cond_d

    sget-wide v17, LXcKdE5p6S;->QVd7WzeM:J

    sget-wide v3, LXcKdE5p6S;->rGxYDgGQl:J

    invoke-static {v3, v4, v5}, LEffectDef_mkhcLAB;->f6rOkeW(JF)LPNx7Pcb6;

    move-result-object v23

    sget-object v3, Landroidx/compose/foundation/layout/K1RHrz;->ezDzCv6:Landroidx/compose/foundation/layout/FillElement;

    new-instance v4, LPoseTrack_Bzea5;

    const/16 v5, 0x9

    invoke-direct {v4, v5}, LPoseTrack_Bzea5;-><init>(I)V

    invoke-static {v3, v4}, LEffectDef_wMIEmhTEE;->JYycKj(LxxxBs8;LGDlMcAC;)LxxxBs8;

    move-result-object v15

    new-instance v3, LPoseTrack_hAAUys;

    const/4 v10, 0x1

    iget-object v4, v0, LPoseTrack_hAAUys;->AAWjF6fH:LclnTCv2M;

    iget-object v5, v0, LPoseTrack_hAAUys;->QVd7WzeM:LbcOBOeMNL;

    iget-object v6, v0, LPoseTrack_hAAUys;->ETXmI:LbcOBOeMNL;

    iget-object v7, v0, LPoseTrack_hAAUys;->yzolvGg:LbcOBOeMNL;

    iget-object v8, v0, LPoseTrack_hAAUys;->LyrUgTu:LOeH2scV0n;

    iget-object v9, v0, LPoseTrack_hAAUys;->wZgCypW:LHZG6iE9;

    invoke-direct/range {v3 .. v10}, LPoseTrack_hAAUys;-><init>(LclnTCv2M;LbcOBOeMNL;LbcOBOeMNL;LbcOBOeMNL;LOeH2scV0n;LHZG6iE9;I)V

    const v0, -0x2d2f20ad

    invoke-static {v0, v3, v1}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object v24

    const v26, 0xd80180

    const/16 v27, 0x3a

    const/16 v16, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    move-object/from16 v25, v1

    invoke-static/range {v15 .. v27}, LPoseTrack_FkG7Z0;->f6rOkeW(LxxxBs8;LQSmcwHoKz;JJFFLPNx7Pcb6;LPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;II)V

    goto :goto_8

    :cond_d
    move-object/from16 v25, v1

    invoke-virtual/range {v25 .. v25}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_8
    return-object v2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
