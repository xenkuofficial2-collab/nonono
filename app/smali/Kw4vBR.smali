.class public final synthetic LKw4vBR;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LGDlMcAC;


# instance fields
.field public final synthetic AAWjF6fH:LbcOBOeMNL;

.field public final synthetic ADIKda:F

.field public final synthetic ETXmI:LDataModel_rDGEZzxE;

.field public final synthetic LyrUgTu:LDataModel_rDGEZzxE;

.field public final synthetic QVd7WzeM:Ljava/lang/String;

.field public final synthetic wZgCypW:LbcOBOeMNL;

.field public final synthetic yzolvGg:LbcOBOeMNL;


# direct methods
.method public synthetic constructor <init>(FLbcOBOeMNL;Ljava/lang/String;LDataModel_rDGEZzxE;LbcOBOeMNL;LDataModel_rDGEZzxE;LbcOBOeMNL;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LKw4vBR;->ADIKda:F

    iput-object p2, p0, LKw4vBR;->AAWjF6fH:LbcOBOeMNL;

    iput-object p3, p0, LKw4vBR;->QVd7WzeM:Ljava/lang/String;

    iput-object p4, p0, LKw4vBR;->ETXmI:LDataModel_rDGEZzxE;

    iput-object p5, p0, LKw4vBR;->yzolvGg:LbcOBOeMNL;

    iput-object p6, p0, LKw4vBR;->LyrUgTu:LDataModel_rDGEZzxE;

    iput-object p7, p0, LKw4vBR;->wZgCypW:LbcOBOeMNL;

    return-void
.end method


# virtual methods
.method public final whjgU(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 33

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, Landroidx/compose/foundation/layout/iPX7E8r;

    move-object/from16 v5, p2

    check-cast v5, LPoseTrack_A9wpCYS;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    and-int/lit8 v3, v2, 0x6

    if-nez v3, :cond_1

    invoke-virtual {v5, v1}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v2, v3

    :cond_1
    and-int/lit8 v3, v2, 0x13

    const/16 v4, 0x12

    const/4 v12, 0x1

    if-eq v3, v4, :cond_2

    move v3, v12

    goto :goto_1

    :cond_2
    const/4 v3, 0x0

    :goto_1
    and-int/2addr v2, v12

    invoke-virtual {v5, v2, v3}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v2

    if-eqz v2, :cond_18

    const/high16 v2, 0x42680000    # 58.0f

    iget v3, v0, LKw4vBR;->ADIKda:F

    invoke-static {v1, v3, v2, v5}, LEffectDef_wMIEmhTEE;->DVehOvVpO(Landroidx/compose/foundation/layout/iPX7E8r;FFLPoseTrack_A9wpCYS;)J

    move-result-wide v2

    invoke-static {v2, v3}, LZ6fZ8Q;->whjgU(J)F

    move-result v7

    new-instance v9, Lzoc2E;

    invoke-direct {v9, v7}, Lzoc2E;-><init>(F)V

    new-instance v7, Lzoc2E;

    const/high16 v10, 0x438c0000    # 280.0f

    invoke-direct {v7, v10}, Lzoc2E;-><init>(F)V

    invoke-virtual {v9, v7}, Lzoc2E;->compareTo(Ljava/lang/Object;)I

    move-result v10

    if-ltz v10, :cond_3

    goto :goto_2

    :cond_3
    move-object v9, v7

    :goto_2
    invoke-virtual {v1}, Landroidx/compose/foundation/layout/iPX7E8r;->ezDzCv6()F

    move-result v1

    new-instance v7, Lzoc2E;

    invoke-direct {v7, v1}, Lzoc2E;-><init>(F)V

    invoke-virtual {v9, v7}, Lzoc2E;->compareTo(Ljava/lang/Object;)I

    move-result v1

    if-lez v1, :cond_4

    move-object v9, v7

    :cond_4
    sget-object v1, LDepthMeshTextureRenderer;->kYyJL6z:LNcUaWNd;

    sget-object v7, LEffectDef_kpF3wsvz;->ezDzCv6:LgLNyYS;

    const/16 v10, 0x30

    invoke-static {v7, v1, v5, v10}, Lf5wae;->f6rOkeW(LsatMbpofb;LNcUaWNd;LPoseTrack_A9wpCYS;I)LuTZMx;

    move-result-object v1

    iget-wide v13, v5, LPoseTrack_A9wpCYS;->UhKhm3qDn:J

    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v13

    sget-object v14, LAg92vGOx1;->f6rOkeW:LAg92vGOx1;

    invoke-static {v5, v14}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v15

    sget-object v16, LmsyZfDThs;->whjgU:LaeKBw8qF;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, LaeKBw8qF;->whjgU:LKJ6awnFR5;

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v12, v5, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v12, :cond_5

    invoke-virtual {v5, v11}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_3

    :cond_5
    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_3
    sget-object v12, LaeKBw8qF;->UgSSdblux:LPoseTrack_B4nhmkOZi;

    invoke-static {v5, v12, v1}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v1, LaeKBw8qF;->l844Z:LPoseTrack_B4nhmkOZi;

    invoke-static {v5, v1, v13}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v13, LaeKBw8qF;->HFMOOd6dn:LPoseTrack_B4nhmkOZi;

    iget-boolean v8, v5, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v8, :cond_6

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v8, v10}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_7

    :cond_6
    invoke-static {v7, v5, v7, v13}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_7
    sget-object v8, LaeKBw8qF;->ul9uLJUM:LPoseTrack_B4nhmkOZi;

    invoke-static {v5, v8, v15}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v7, Landroidx/compose/foundation/layout/K1RHrz;->f6rOkeW:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v2, v3}, LZ6fZ8Q;->whjgU(J)F

    move-result v7

    invoke-static {v2, v3}, LZ6fZ8Q;->f6rOkeW(J)F

    move-result v2

    invoke-static {v14, v7, v2}, Landroidx/compose/foundation/layout/K1RHrz;->K9OlLG(LxxxBs8;FF)LxxxBs8;

    move-result-object v2

    sget-wide v6, LFLGa5;->whjgU:J

    const/high16 v10, 0x41800000    # 16.0f

    invoke-static {v10}, Lkw71SC;->whjgU(F)Ltjvwl;

    move-result-object v15

    invoke-static {v2, v6, v7, v15}, Landroidx/compose/foundation/X5PRUel;->whjgU(LxxxBs8;JLQSmcwHoKz;)LxxxBs8;

    move-result-object v2

    invoke-static {v10}, Lkw71SC;->whjgU(F)Ltjvwl;

    move-result-object v6

    invoke-static {v2, v6}, LEffectDef_dw;->kYyJL6z(LxxxBs8;LQSmcwHoKz;)LxxxBs8;

    move-result-object v17

    iget-object v2, v0, LKw4vBR;->AAWjF6fH:LbcOBOeMNL;

    invoke-virtual {v5, v2}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v7

    iget-object v10, v0, LKw4vBR;->yzolvGg:LbcOBOeMNL;

    sget-object v15, LFIgRr;->f6rOkeW:Lss1;

    if-nez v6, :cond_8

    if-ne v7, v15, :cond_9

    :cond_8
    new-instance v7, LTimeline_puc7ir8;

    invoke-direct {v7, v10, v2, v4}, LTimeline_puc7ir8;-><init>(LbcOBOeMNL;LbcOBOeMNL;I)V

    invoke-virtual {v5, v7}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_9
    move-object/from16 v21, v7

    check-cast v21, LOeH2scV0n;

    const/16 v22, 0xf

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-static/range {v17 .. v22}, Landroidx/compose/foundation/X5PRUel;->HFMOOd6dn(LxxxBs8;ZLjava/lang/String;LwiscaxPx;LOeH2scV0n;I)LxxxBs8;

    move-result-object v4

    iget-object v6, v0, LKw4vBR;->QVd7WzeM:Ljava/lang/String;

    invoke-virtual {v5, v6}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v7

    iget-object v3, v0, LKw4vBR;->ETXmI:LDataModel_rDGEZzxE;

    invoke-virtual {v5, v3}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v18

    or-int v7, v7, v18

    invoke-virtual {v5, v2}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v18

    or-int v7, v7, v18

    move-object/from16 v21, v2

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v2

    if-nez v7, :cond_b

    if-ne v2, v15, :cond_a

    goto :goto_4

    :cond_a
    move-object/from16 v26, v3

    move-object v3, v6

    move-object v6, v10

    move-object/from16 v10, v21

    goto :goto_5

    :cond_b
    :goto_4
    new-instance v18, LUI_vCrHxP;

    const/16 v23, 0x17

    move-object/from16 v20, v3

    move-object/from16 v19, v6

    move-object/from16 v22, v10

    invoke-direct/range {v18 .. v23}, LUI_vCrHxP;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object/from16 v2, v18

    move-object/from16 v3, v19

    move-object/from16 v26, v20

    move-object/from16 v10, v21

    move-object/from16 v6, v22

    invoke-virtual {v5, v2}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :goto_5
    check-cast v2, LdLG4I;

    invoke-virtual {v5, v3}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v7

    move-object/from16 v18, v2

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v2

    if-nez v7, :cond_c

    if-ne v2, v15, :cond_d

    :cond_c
    new-instance v2, LUI_xQfjhxRp;

    const/4 v7, 0x0

    invoke-direct {v2, v3, v6, v7}, LUI_xQfjhxRp;-><init>(Ljava/lang/String;LbcOBOeMNL;I)V

    invoke-virtual {v5, v2}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_d
    check-cast v2, LdLG4I;

    move-object/from16 v22, v6

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v3, v4

    move-object/from16 v0, v22

    move-object v4, v2

    move-object/from16 v2, v18

    invoke-static/range {v2 .. v7}, Landroidx/compose/ui/viewinterop/X5PRUel;->f6rOkeW(LdLG4I;LxxxBs8;LdLG4I;LPoseTrack_A9wpCYS;II)V

    const/high16 v2, 0x41200000    # 10.0f

    invoke-static {v14, v2}, Landroidx/compose/foundation/layout/K1RHrz;->pCMOplmOO(LxxxBs8;F)LxxxBs8;

    move-result-object v2

    invoke-static {v5, v2}, LPoseTrack_RG1xsfDXV;->l844Z(LPoseTrack_A9wpCYS;LxxxBs8;)V

    iget v2, v9, Lzoc2E;->ADIKda:F

    invoke-static {v14, v2}, Landroidx/compose/foundation/layout/K1RHrz;->rj2oTU(LxxxBs8;F)LxxxBs8;

    move-result-object v2

    sget-object v3, LDepthMeshTextureRenderer;->O6GpiiET:LRn7KVJ;

    sget-object v4, LEffectDef_kpF3wsvz;->f6rOkeW:Lpn7NluK0v;

    const/16 v6, 0x30

    invoke-static {v4, v3, v5, v6}, LCLSlJ9DB;->f6rOkeW(LpTHZBN5D;LRn7KVJ;LPoseTrack_A9wpCYS;I)Lwf0ukyY;

    move-result-object v3

    iget-wide v6, v5, LPoseTrack_A9wpCYS;->UhKhm3qDn:J

    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v6

    invoke-static {v5, v2}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v2

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v7, v5, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v7, :cond_e

    invoke-virtual {v5, v11}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_6

    :cond_e
    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_6
    invoke-static {v5, v12, v3}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    invoke-static {v5, v1, v6}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    iget-boolean v1, v5, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v1, :cond_f

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    :cond_f
    invoke-static {v4, v5, v4, v13}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_10
    invoke-static {v5, v8, v2}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    invoke-virtual {v5, v10}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_11

    if-ne v2, v15, :cond_12

    :cond_11
    new-instance v2, LTimeline_puc7ir8;

    const/16 v1, 0x13

    invoke-direct {v2, v0, v10, v1}, LTimeline_puc7ir8;-><init>(LbcOBOeMNL;LbcOBOeMNL;I)V

    invoke-virtual {v5, v2}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_12
    check-cast v2, LOeH2scV0n;

    const/high16 v1, 0x42100000    # 36.0f

    invoke-static {v14, v1}, Landroidx/compose/foundation/layout/K1RHrz;->wZgCypW(LxxxBs8;F)LxxxBs8;

    move-result-object v3

    new-instance v1, LPoseTrack_xiegq;

    const/4 v4, 0x4

    invoke-direct {v1, v10, v4}, LPoseTrack_xiegq;-><init>(LbcOBOeMNL;I)V

    const v4, -0x579a1fe6

    invoke-static {v4, v1, v5}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object v7

    const v9, 0x180030

    const/16 v10, 0x3c

    const/4 v4, 0x0

    move-object/from16 v22, v5

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object/from16 v8, v22

    invoke-static/range {v2 .. v10}, LEffectDef_ts0;->ADIKda(LOeH2scV0n;LxxxBs8;ZLdMxuUsHB;LQSmcwHoKz;LPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;II)V

    move-object/from16 v1, p0

    iget-object v2, v1, LKw4vBR;->wZgCypW:LbcOBOeMNL;

    invoke-interface {v2}, Lde0C1i;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    iget-object v1, v1, LKw4vBR;->LyrUgTu:LDataModel_rDGEZzxE;

    if-eqz v3, :cond_13

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    :goto_7
    move-object v4, v2

    goto :goto_8

    :cond_13
    invoke-virtual {v1}, LDataModel_rDGEZzxE;->HFMOOd6dn()I

    move-result v3

    goto :goto_7

    :goto_8
    invoke-static {v3}, LEffectDef_wMIEmhTEE;->OR3ZV9Ue(I)Ljava/lang/String;

    move-result-object v2

    move-object v6, v4

    sget-wide v4, LXcKdE5p6S;->nxY6Wnl:J

    const/16 v27, 0xc

    move-object v8, v6

    invoke-static/range {v27 .. v27}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v6

    const/16 v24, 0x0

    const v25, 0x3ff6a

    move v9, v3

    const/4 v3, 0x0

    move-object v10, v8

    const/4 v8, 0x0

    move v11, v9

    const/4 v9, 0x0

    move-object v12, v10

    sget-object v10, LlCFmWy0v;->ETXmI:Lr5AKkNX;

    move v13, v11

    move-object v14, v12

    const-wide/16 v11, 0x0

    move/from16 v16, v13

    const/4 v13, 0x0

    move-object/from16 v17, v14

    move-object/from16 v18, v15

    const-wide/16 v14, 0x0

    move/from16 v19, v16

    const/16 v16, 0x0

    move-object/from16 v20, v17

    const/16 v17, 0x0

    move-object/from16 v21, v18

    const/16 v18, 0x0

    move/from16 v23, v19

    const/16 v19, 0x0

    move-object/from16 v28, v20

    const/16 v20, 0x0

    move-object/from16 v29, v21

    const/16 v21, 0x0

    move/from16 v30, v23

    const/16 v23, 0x6180

    move-object/from16 p3, v0

    move-object/from16 v31, v29

    move/from16 v0, v30

    move-object/from16 v29, v28

    move-object/from16 v28, v1

    const/4 v1, 0x2

    invoke-static/range {v2 .. v25}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    move-wide/from16 v20, v4

    move-object/from16 v23, v10

    int-to-float v0, v0

    invoke-virtual/range {v26 .. v26}, LDataModel_rDGEZzxE;->HFMOOd6dn()I

    move-result v12

    const/4 v2, 0x1

    if-ge v12, v2, :cond_14

    const/4 v12, 0x1

    :cond_14
    int-to-float v2, v12

    new-instance v3, LPZx69Wt;

    const/4 v4, 0x0

    invoke-direct {v3, v4, v2}, LPZx69Wt;-><init>(FF)V

    sget-object v2, LPoseTrack_Ecl51LNZV;->f6rOkeW:LPoseTrack_Ecl51LNZV;

    move-object v6, v3

    sget-wide v2, LXcKdE5p6S;->LjzdkTaiR:J

    sget-wide v8, LXcKdE5p6S;->rGxYDgGQl:J

    const-wide/16 v16, 0x0

    const/16 v19, 0x3f4

    move-object v5, v6

    const-wide/16 v6, 0x0

    const-wide/16 v10, 0x0

    const-wide/16 v12, 0x0

    const-wide/16 v14, 0x0

    move/from16 v24, v4

    move-object/from16 v18, v5

    move-wide v4, v2

    move/from16 v32, v24

    move/from16 v24, v0

    move/from16 v0, v32

    move-object/from16 v32, v22

    move-object/from16 v22, v18

    move-object/from16 v18, v32

    invoke-static/range {v2 .. v19}, LPoseTrack_Ecl51LNZV;->l844Z(JJJJJJJJLPoseTrack_A9wpCYS;I)LPoseTrack_GAL5vw;

    move-result-object v9

    move-object/from16 v5, v18

    new-instance v2, Landroidx/compose/foundation/layout/LayoutWeightElement;

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x1

    invoke-direct {v2, v3, v4}, Landroidx/compose/foundation/layout/LayoutWeightElement;-><init>(FZ)V

    const/high16 v3, 0x41000000    # 8.0f

    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/layout/X5PRUel;->K9OlLG(LxxxBs8;FFI)LxxxBs8;

    move-result-object v4

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v31

    if-ne v0, v1, :cond_15

    new-instance v0, LvQg7V;

    const/16 v2, 0x19

    move-object/from16 v12, v29

    invoke-direct {v0, v12, v2}, LvQg7V;-><init>(LbcOBOeMNL;I)V

    invoke-virtual {v5, v0}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    goto :goto_9

    :cond_15
    move-object/from16 v12, v29

    :goto_9
    move-object v3, v0

    check-cast v3, LdLG4I;

    move-object/from16 v0, v28

    invoke-virtual {v5, v0}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v6

    if-nez v2, :cond_16

    if-ne v6, v1, :cond_17

    :cond_16
    new-instance v6, LGLRender_p0i3W26S;

    const/16 v1, 0x9

    move-object/from16 v2, p3

    invoke-direct {v6, v1, v12, v2, v0}, LGLRender_p0i3W26S;-><init>(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v5, v6}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_17
    move-object v8, v6

    check-cast v8, LOeH2scV0n;

    const/16 v12, 0x30

    const/16 v13, 0x128

    move-object/from16 v18, v5

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v10, 0x0

    move-object/from16 v11, v18

    move-object/from16 v6, v22

    move/from16 v2, v24

    invoke-static/range {v2 .. v13}, LPoseTrack_jBGSIfX;->f6rOkeW(FLdLG4I;LxxxBs8;ZLXDGk235gC;ILOeH2scV0n;LPoseTrack_GAL5vw;Lfz3a4;LPoseTrack_A9wpCYS;II)V

    move-object/from16 v22, v11

    invoke-virtual/range {v26 .. v26}, LDataModel_rDGEZzxE;->HFMOOd6dn()I

    move-result v0

    invoke-static {v0}, LEffectDef_wMIEmhTEE;->OR3ZV9Ue(I)Ljava/lang/String;

    move-result-object v2

    invoke-static/range {v27 .. v27}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v6

    const/16 v24, 0x0

    const v25, 0x3ff6a

    const/4 v3, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-wide/from16 v4, v20

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v10, v23

    const/16 v23, 0x6180

    invoke-static/range {v2 .. v25}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    move-object/from16 v5, v22

    const/4 v2, 0x1

    invoke-virtual {v5, v2}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    invoke-virtual {v5, v2}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    goto :goto_a

    :cond_18
    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_a
    sget-object v0, LRHta768t;->f6rOkeW:LRHta768t;

    return-object v0
.end method
