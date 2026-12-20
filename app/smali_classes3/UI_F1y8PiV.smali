.class public final LUI_F1y8PiV;
.super Landroid/widget/LinearLayout;
.source "SourceFile"


# instance fields
.field public CGCJaHsiIM:Ljava/lang/String;

.field public final DPcYq08IPM:LUI_BXbbrInk;

.field public final G6qHT2S:LUI_BWDDQWP;

.field public final GEi5BTC:Landroid/widget/LinearLayout;

.field public final GKq38MfC:LGraphics_uZ2p6y15w;

.field public final GNJJJSAf:Landroid/util/DisplayMetrics;

.field public final IIZXRTC:LUI_swEDpL89Om;

.field public final KFWzVXZUa:Landroid/widget/LinearLayout;

.field public final OoSFfuaRsz:LUI_swEDpL89Om;

.field public final PQeTSVc:LUI_swEDpL89Om;

.field public final RgszFzzQd:LUI_BXbbrInk;

.field public final TmbWSdE:Landroid/widget/LinearLayout;

.field public final UHRdfFZU:LGraphics_ky8XDadFdo;

.field public final UycxZ1sk:LUI_swEDpL89Om;

.field public VjuiSz15:Z

.field public final b41aE3Xw6x:LUI_swEDpL89Om;

.field public final be1UVu8:LUI_swEDpL89Om;

.field public final c3kDDFvK3:Landroid/widget/LinearLayout;

.field public gF9zmS4:J

.field public final hwGIq43:LGraphics_ky8XDadFdo;

.field public final iAaOLnv:LUI_swEDpL89Om;

.field public final oS1pctgTVU:LUI_swEDpL89Om;

.field public final rebHBOT7M:LUI_BWDDQWP;

.field public final sJLpDVHI:LUI_swEDpL89Om;

.field public final w0KhwPmH4:LGraphics_uZ2p6y15w;

.field public final wMfnL4Ss:LUI_swEDpL89Om;


# direct methods
.method public constructor <init>(Landroid/content/Context;Z)V
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    invoke-direct/range {p0 .. p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    move/from16 v1, p2

    iput-boolean v1, v0, LUI_F1y8PiV;->VjuiSz15:Z

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v8

    iput-object v8, v0, LUI_F1y8PiV;->GNJJJSAf:Landroid/util/DisplayMetrics;

    const/4 v9, 0x1

    invoke-virtual {v0, v9}, Landroid/widget/LinearLayout;->setOrientation(I)V

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v10, -0x1

    const/4 v11, -0x2

    invoke-direct {v1, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-boolean v1, v0, LUI_F1y8PiV;->VjuiSz15:Z

    const-string v12, "Border"

    const-string v3, "Shadow"

    const-string v14, "border_size"

    const-string v15, "shadow_pos_y"

    const-string v4, "shadow_pos_x"

    const-string v5, "shadow_alpha"

    const-string v6, "shadow_size"

    const/16 p2, 0x0

    move-object/from16 v17, v4

    const/4 v4, 0x6

    const/4 v13, 0x0

    if-eqz v1, :cond_e

    const/16 v1, 0xc

    int-to-float v1, v1

    invoke-static {v8, v1}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v9

    invoke-static {v8, v1}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v1

    int-to-float v7, v4

    invoke-static {v8, v7}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v4

    invoke-virtual {v0, v9, v13, v1, v4}, Landroid/view/View;->setPadding(IIII)V

    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1, v13}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v9, 0x10

    invoke-virtual {v1, v9}, Landroid/widget/LinearLayout;->setGravity(I)V

    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v9, 0x30

    int-to-float v9, v9

    invoke-static {v8, v9}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v11

    invoke-direct {v4, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const/high16 v11, 0x41500000    # 13.0f

    const v4, -0xd0d0e

    invoke-static {v2, v3, v11, v4, v13}, LGraphics_YRGtOdXc;->IIZXRTC(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v3

    new-instance v4, LVb2kiuz;

    const/4 v11, 0x0

    invoke-direct {v4, v0, v11}, LVb2kiuz;-><init>(LUI_F1y8PiV;I)V

    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v11, 0x3f800000    # 1.0f

    const/4 v10, -0x2

    invoke-direct {v4, v13, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v3, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v3, LGraphics_ky8XDadFdo;

    new-instance v4, LEjG2QWvA;

    const/4 v10, 0x1

    invoke-direct {v4, v0, v10}, LEjG2QWvA;-><init>(LUI_F1y8PiV;I)V

    invoke-direct {v3, v2, v4}, LGraphics_ky8XDadFdo;-><init>(Landroid/content/Context;LEjG2QWvA;)V

    iput-object v3, v0, LUI_F1y8PiV;->UHRdfFZU:LGraphics_ky8XDadFdo;

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v4, 0x1e

    int-to-float v10, v4

    invoke-static {v8, v10}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v4

    invoke-static {v8, v10}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v11

    invoke-direct {v3, v4, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v4, 0xa

    int-to-float v11, v4

    invoke-static {v8, v11}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v4

    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    iget-object v4, v0, LUI_F1y8PiV;->UHRdfFZU:LGraphics_ky8XDadFdo;

    if-eqz v4, :cond_d

    invoke-virtual {v1, v4, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v3, LGraphics_uZ2p6y15w;

    invoke-direct {v3, v2}, LGraphics_uZ2p6y15w;-><init>(Landroid/content/Context;)V

    iput-object v3, v0, LUI_F1y8PiV;->GKq38MfC:LGraphics_uZ2p6y15w;

    new-instance v4, LEjG2QWvA;

    const/4 v13, 0x2

    invoke-direct {v4, v0, v13}, LEjG2QWvA;-><init>(LUI_F1y8PiV;I)V

    iput-object v4, v3, LGraphics_uZ2p6y15w;->c3kDDFvK3:LEjG2QWvA;

    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0x8

    int-to-float v13, v3

    invoke-static {v8, v13}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v3

    const/4 v4, 0x4

    int-to-float v2, v4

    invoke-static {v8, v2}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v2

    const/4 v4, 0x0

    invoke-virtual {v1, v3, v4, v4, v2}, Landroid/view/View;->setPadding(IIII)V

    iput-object v1, v0, LUI_F1y8PiV;->c3kDDFvK3:Landroid/widget/LinearLayout;

    new-instance v1, LUI_swEDpL89Om;

    new-instance v2, Ljpn83nX;

    invoke-direct {v2, v0, v6, v4}, Ljpn83nX;-><init>(LUI_F1y8PiV;Ljava/lang/String;Z)V

    const-string v3, "Ukuran"

    move/from16 v19, v4

    const/4 v4, 0x0

    move-object v6, v5

    const-string v5, ""

    move/from16 v18, v7

    const/4 v7, 0x0

    move/from16 v16, v13

    move-object/from16 v20, v14

    move-object/from16 v14, v17

    move/from16 v21, v18

    move-object v13, v6

    move/from16 v17, v11

    move/from16 v11, v19

    move-object v6, v2

    move-object/from16 v2, p1

    invoke-direct/range {v1 .. v7}, LUI_swEDpL89Om;-><init>(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljpn83nX;I)V

    iput-object v1, v0, LUI_F1y8PiV;->sJLpDVHI:LUI_swEDpL89Om;

    new-instance v1, LUI_swEDpL89Om;

    new-instance v6, Ljpn83nX;

    invoke-direct {v6, v0, v13, v11}, Ljpn83nX;-><init>(LUI_F1y8PiV;Ljava/lang/String;Z)V

    const-string v3, "Alpha"

    const/4 v4, 0x0

    const-string v5, "%"

    const/4 v7, 0x0

    move-object/from16 v2, p1

    invoke-direct/range {v1 .. v7}, LUI_swEDpL89Om;-><init>(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljpn83nX;I)V

    iput-object v1, v0, LUI_F1y8PiV;->IIZXRTC:LUI_swEDpL89Om;

    new-instance v1, LUI_swEDpL89Om;

    new-instance v6, Ljpn83nX;

    invoke-direct {v6, v0, v14, v11}, Ljpn83nX;-><init>(LUI_F1y8PiV;Ljava/lang/String;Z)V

    const-string v3, "Posisi X"

    const/high16 v4, -0x3d380000    # -100.0f

    const-string v5, ""

    const/4 v7, 0x0

    move-object/from16 v2, p1

    invoke-direct/range {v1 .. v7}, LUI_swEDpL89Om;-><init>(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljpn83nX;I)V

    iput-object v1, v0, LUI_F1y8PiV;->be1UVu8:LUI_swEDpL89Om;

    new-instance v1, LUI_swEDpL89Om;

    new-instance v6, Ljpn83nX;

    invoke-direct {v6, v0, v15, v11}, Ljpn83nX;-><init>(LUI_F1y8PiV;Ljava/lang/String;Z)V

    const-string v3, "Posisi Y"

    const/high16 v4, -0x3d380000    # -100.0f

    const-string v5, ""

    const/4 v7, 0x0

    move-object/from16 v2, p1

    invoke-direct/range {v1 .. v7}, LUI_swEDpL89Om;-><init>(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljpn83nX;I)V

    iput-object v1, v0, LUI_F1y8PiV;->PQeTSVc:LUI_swEDpL89Om;

    iget-object v1, v0, LUI_F1y8PiV;->c3kDDFvK3:Landroid/widget/LinearLayout;

    const-string v3, "shapeShadowBody"

    if-eqz v1, :cond_c

    iget-object v4, v0, LUI_F1y8PiV;->sJLpDVHI:LUI_swEDpL89Om;

    if-eqz v4, :cond_b

    const/4 v5, 0x6

    invoke-virtual {v0, v1, v4, v5}, LUI_F1y8PiV;->VjuiSz15(Landroid/widget/LinearLayout;Landroid/view/View;I)V

    iget-object v1, v0, LUI_F1y8PiV;->c3kDDFvK3:Landroid/widget/LinearLayout;

    if-eqz v1, :cond_a

    iget-object v4, v0, LUI_F1y8PiV;->IIZXRTC:LUI_swEDpL89Om;

    if-eqz v4, :cond_9

    invoke-virtual {v0, v1, v4, v5}, LUI_F1y8PiV;->VjuiSz15(Landroid/widget/LinearLayout;Landroid/view/View;I)V

    iget-object v1, v0, LUI_F1y8PiV;->c3kDDFvK3:Landroid/widget/LinearLayout;

    if-eqz v1, :cond_8

    iget-object v4, v0, LUI_F1y8PiV;->be1UVu8:LUI_swEDpL89Om;

    if-eqz v4, :cond_7

    invoke-virtual {v0, v1, v4, v5}, LUI_F1y8PiV;->VjuiSz15(Landroid/widget/LinearLayout;Landroid/view/View;I)V

    iget-object v1, v0, LUI_F1y8PiV;->c3kDDFvK3:Landroid/widget/LinearLayout;

    if-eqz v1, :cond_6

    iget-object v4, v0, LUI_F1y8PiV;->PQeTSVc:LUI_swEDpL89Om;

    if-eqz v4, :cond_5

    const/4 v5, 0x4

    invoke-virtual {v0, v1, v4, v5}, LUI_F1y8PiV;->VjuiSz15(Landroid/widget/LinearLayout;Landroid/view/View;I)V

    iget-object v1, v0, LUI_F1y8PiV;->c3kDDFvK3:Landroid/widget/LinearLayout;

    if-eqz v1, :cond_4

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    const/4 v11, 0x2

    invoke-static {v2, v8, v11, v11}, LGraphics_YRGtOdXc;->CGCJaHsiIM(Landroid/content/Context;Landroid/util/DisplayMetrics;II)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v4, 0x0

    invoke-virtual {v1, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0x10

    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-static {v8, v9}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v5

    const/4 v6, -0x1

    invoke-direct {v3, v6, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const/high16 v3, 0x41500000    # 13.0f

    const v5, -0xd0d0e

    invoke-static {v2, v12, v3, v5, v4}, LGraphics_YRGtOdXc;->IIZXRTC(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v3

    new-instance v5, LVb2kiuz;

    const/4 v6, 0x1

    invoke-direct {v5, v0, v6}, LVb2kiuz;-><init>(LUI_F1y8PiV;I)V

    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v6, -0x2

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-direct {v5, v4, v6, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v3, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v3, LGraphics_ky8XDadFdo;

    new-instance v4, LEjG2QWvA;

    const/4 v5, 0x4

    invoke-direct {v4, v0, v5}, LEjG2QWvA;-><init>(LUI_F1y8PiV;I)V

    invoke-direct {v3, v2, v4}, LGraphics_ky8XDadFdo;-><init>(Landroid/content/Context;LEjG2QWvA;)V

    iput-object v3, v0, LUI_F1y8PiV;->hwGIq43:LGraphics_ky8XDadFdo;

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-static {v8, v10}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v4

    invoke-static {v8, v10}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v5

    invoke-direct {v3, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    move/from16 v4, v17

    invoke-static {v8, v4}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v4

    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    iget-object v4, v0, LUI_F1y8PiV;->hwGIq43:LGraphics_ky8XDadFdo;

    if-eqz v4, :cond_3

    invoke-virtual {v1, v4, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v3, LGraphics_uZ2p6y15w;

    invoke-direct {v3, v2}, LGraphics_uZ2p6y15w;-><init>(Landroid/content/Context;)V

    iput-object v3, v0, LUI_F1y8PiV;->w0KhwPmH4:LGraphics_uZ2p6y15w;

    new-instance v4, LEjG2QWvA;

    const/4 v5, 0x5

    invoke-direct {v4, v0, v5}, LEjG2QWvA;-><init>(LUI_F1y8PiV;I)V

    iput-object v4, v3, LGraphics_uZ2p6y15w;->c3kDDFvK3:LEjG2QWvA;

    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    move/from16 v3, v16

    invoke-static {v8, v3}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v3

    move/from16 v4, v21

    invoke-static {v8, v4}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v4

    const/4 v11, 0x0

    invoke-virtual {v1, v3, v11, v11, v4}, Landroid/view/View;->setPadding(IIII)V

    iput-object v1, v0, LUI_F1y8PiV;->TmbWSdE:Landroid/widget/LinearLayout;

    new-instance v1, LUI_BWDDQWP;

    new-instance v3, LEjG2QWvA;

    const/4 v4, 0x6

    invoke-direct {v3, v0, v4}, LEjG2QWvA;-><init>(LUI_F1y8PiV;I)V

    invoke-direct {v1, v2, v3}, LUI_BWDDQWP;-><init>(Landroid/content/Context;LEjG2QWvA;)V

    iput-object v1, v0, LUI_F1y8PiV;->rebHBOT7M:LUI_BWDDQWP;

    iget-object v3, v0, LUI_F1y8PiV;->TmbWSdE:Landroid/widget/LinearLayout;

    const-string v8, "shapeBorderBody"

    if-eqz v3, :cond_2

    const/4 v5, 0x6

    invoke-virtual {v0, v3, v1, v5}, LUI_F1y8PiV;->VjuiSz15(Landroid/widget/LinearLayout;Landroid/view/View;I)V

    new-instance v1, LUI_swEDpL89Om;

    new-instance v6, Ljpn83nX;

    move-object/from16 v9, v20

    const/4 v4, 0x0

    invoke-direct {v6, v0, v9, v4}, Ljpn83nX;-><init>(LUI_F1y8PiV;Ljava/lang/String;Z)V

    const-string v3, "Ukuran"

    const/4 v4, 0x0

    const-string v5, ""

    const/4 v7, 0x0

    invoke-direct/range {v1 .. v7}, LUI_swEDpL89Om;-><init>(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljpn83nX;I)V

    iput-object v1, v0, LUI_F1y8PiV;->iAaOLnv:LUI_swEDpL89Om;

    iget-object v2, v0, LUI_F1y8PiV;->TmbWSdE:Landroid/widget/LinearLayout;

    if-eqz v2, :cond_1

    const/4 v4, 0x4

    invoke-virtual {v0, v2, v1, v4}, LUI_F1y8PiV;->VjuiSz15(Landroid/widget/LinearLayout;Landroid/view/View;I)V

    iget-object v1, v0, LUI_F1y8PiV;->TmbWSdE:Landroid/widget/LinearLayout;

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void

    :cond_0
    invoke-static {v8}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_1
    invoke-static {v8}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_2
    invoke-static {v8}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_3
    const-string v1, "shapeBorderSwatch"

    invoke-static {v1}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_4
    invoke-static {v3}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_5
    const-string v1, "shapeShadowPosYRuler"

    invoke-static {v1}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_6
    invoke-static {v3}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_7
    const-string v1, "shapeShadowPosXRuler"

    invoke-static {v1}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_8
    invoke-static {v3}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_9
    const-string v1, "shapeShadowAlphaRuler"

    invoke-static {v1}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_a
    invoke-static {v3}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_b
    const-string v1, "shapeShadowSizeRuler"

    invoke-static {v1}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_c
    invoke-static {v3}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_d
    const-string v1, "shapeShadowSwatch"

    invoke-static {v1}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_e
    move-object v13, v5

    move-object v9, v14

    move-object/from16 v14, v17

    const/4 v11, 0x2

    const/16 v1, 0xe

    int-to-float v1, v1

    invoke-static {v8, v1}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v4

    int-to-float v10, v11

    invoke-static {v8, v10}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v5

    invoke-static {v8, v1}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v1

    const/16 v7, 0xa

    int-to-float v7, v7

    invoke-static {v8, v7}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v7

    invoke-virtual {v0, v4, v5, v1, v7}, Landroid/view/View;->setPadding(IIII)V

    new-instance v1, LUI_BXbbrInk;

    new-instance v4, LEjG2QWvA;

    const/16 v5, 0x8

    invoke-direct {v4, v0, v5}, LEjG2QWvA;-><init>(LUI_F1y8PiV;I)V

    const/4 v5, 0x1

    invoke-direct {v1, v2, v5, v3, v4}, LUI_BXbbrInk;-><init>(Landroid/content/Context;ZLjava/lang/String;LEjG2QWvA;)V

    iput-object v1, v0, LUI_F1y8PiV;->DPcYq08IPM:LUI_BXbbrInk;

    const/4 v4, 0x4

    invoke-virtual {v0, v0, v1, v4}, LUI_F1y8PiV;->VjuiSz15(Landroid/widget/LinearLayout;Landroid/view/View;I)V

    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1, v5}, Landroid/widget/LinearLayout;->setOrientation(I)V

    int-to-float v3, v4

    invoke-static {v8, v3}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v4

    invoke-static {v8, v10}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v5

    const/4 v7, 0x0

    invoke-virtual {v1, v7, v4, v7, v5}, Landroid/view/View;->setPadding(IIII)V

    iput-object v1, v0, LUI_F1y8PiV;->KFWzVXZUa:Landroid/widget/LinearLayout;

    new-instance v1, LUI_swEDpL89Om;

    new-instance v4, Ljpn83nX;

    const/4 v5, 0x1

    invoke-direct {v4, v0, v6, v5}, Ljpn83nX;-><init>(LUI_F1y8PiV;Ljava/lang/String;Z)V

    move v5, v3

    const-string v3, "Ukuran"

    move-object v6, v4

    const/4 v4, 0x0

    move v7, v5

    const-string v5, ""

    move/from16 v16, v7

    const/4 v7, 0x1

    move/from16 v22, v16

    invoke-direct/range {v1 .. v7}, LUI_swEDpL89Om;-><init>(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljpn83nX;I)V

    iput-object v1, v0, LUI_F1y8PiV;->OoSFfuaRsz:LUI_swEDpL89Om;

    new-instance v1, LUI_swEDpL89Om;

    new-instance v6, Ljpn83nX;

    const/4 v4, 0x0

    invoke-direct {v6, v0, v13, v4}, Ljpn83nX;-><init>(LUI_F1y8PiV;Ljava/lang/String;Z)V

    const-string v3, "Alpha"

    const/4 v4, 0x0

    const-string v5, "%"

    const/4 v7, 0x1

    move-object/from16 v2, p1

    invoke-direct/range {v1 .. v7}, LUI_swEDpL89Om;-><init>(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljpn83nX;I)V

    iput-object v1, v0, LUI_F1y8PiV;->oS1pctgTVU:LUI_swEDpL89Om;

    new-instance v1, LUI_swEDpL89Om;

    new-instance v6, Ljpn83nX;

    const/4 v13, 0x1

    invoke-direct {v6, v0, v14, v13}, Ljpn83nX;-><init>(LUI_F1y8PiV;Ljava/lang/String;Z)V

    const-string v3, "Posisi X"

    const/high16 v4, -0x3d380000    # -100.0f

    const-string v5, ""

    const/4 v7, 0x1

    move-object/from16 v2, p1

    invoke-direct/range {v1 .. v7}, LUI_swEDpL89Om;-><init>(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljpn83nX;I)V

    iput-object v1, v0, LUI_F1y8PiV;->wMfnL4Ss:LUI_swEDpL89Om;

    new-instance v1, LUI_swEDpL89Om;

    new-instance v6, Ljpn83nX;

    invoke-direct {v6, v0, v15, v13}, Ljpn83nX;-><init>(LUI_F1y8PiV;Ljava/lang/String;Z)V

    const-string v3, "Posisi Y"

    const/high16 v4, -0x3d380000    # -100.0f

    const-string v5, ""

    const/4 v7, 0x1

    move-object/from16 v2, p1

    invoke-direct/range {v1 .. v7}, LUI_swEDpL89Om;-><init>(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljpn83nX;I)V

    iput-object v1, v0, LUI_F1y8PiV;->UycxZ1sk:LUI_swEDpL89Om;

    iget-object v1, v0, LUI_F1y8PiV;->KFWzVXZUa:Landroid/widget/LinearLayout;

    const-string v3, "textShadowBody"

    if-eqz v1, :cond_1a

    iget-object v4, v0, LUI_F1y8PiV;->OoSFfuaRsz:LUI_swEDpL89Om;

    if-eqz v4, :cond_19

    const/4 v5, 0x4

    invoke-virtual {v0, v1, v4, v5}, LUI_F1y8PiV;->VjuiSz15(Landroid/widget/LinearLayout;Landroid/view/View;I)V

    iget-object v1, v0, LUI_F1y8PiV;->KFWzVXZUa:Landroid/widget/LinearLayout;

    if-eqz v1, :cond_18

    iget-object v4, v0, LUI_F1y8PiV;->oS1pctgTVU:LUI_swEDpL89Om;

    if-eqz v4, :cond_17

    invoke-virtual {v0, v1, v4, v5}, LUI_F1y8PiV;->VjuiSz15(Landroid/widget/LinearLayout;Landroid/view/View;I)V

    iget-object v1, v0, LUI_F1y8PiV;->KFWzVXZUa:Landroid/widget/LinearLayout;

    if-eqz v1, :cond_16

    iget-object v4, v0, LUI_F1y8PiV;->wMfnL4Ss:LUI_swEDpL89Om;

    if-eqz v4, :cond_15

    invoke-virtual {v0, v1, v4, v5}, LUI_F1y8PiV;->VjuiSz15(Landroid/widget/LinearLayout;Landroid/view/View;I)V

    iget-object v1, v0, LUI_F1y8PiV;->KFWzVXZUa:Landroid/widget/LinearLayout;

    if-eqz v1, :cond_14

    iget-object v4, v0, LUI_F1y8PiV;->UycxZ1sk:LUI_swEDpL89Om;

    if-eqz v4, :cond_13

    invoke-virtual {v0, v1, v4, v11}, LUI_F1y8PiV;->VjuiSz15(Landroid/widget/LinearLayout;Landroid/view/View;I)V

    iget-object v1, v0, LUI_F1y8PiV;->KFWzVXZUa:Landroid/widget/LinearLayout;

    if-eqz v1, :cond_12

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    const/16 v3, 0x8

    const/4 v5, 0x6

    invoke-static {v2, v8, v5, v3}, LGraphics_YRGtOdXc;->CGCJaHsiIM(Landroid/content/Context;Landroid/util/DisplayMetrics;II)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance v1, LUI_BXbbrInk;

    new-instance v3, LEjG2QWvA;

    const/16 v4, 0xa

    invoke-direct {v3, v0, v4}, LEjG2QWvA;-><init>(LUI_F1y8PiV;I)V

    const/4 v4, 0x0

    invoke-direct {v1, v2, v4, v12, v3}, LUI_BXbbrInk;-><init>(Landroid/content/Context;ZLjava/lang/String;LEjG2QWvA;)V

    iput-object v1, v0, LUI_F1y8PiV;->RgszFzzQd:LUI_BXbbrInk;

    const/4 v4, 0x4

    invoke-virtual {v0, v0, v1, v4}, LUI_F1y8PiV;->VjuiSz15(Landroid/widget/LinearLayout;Landroid/view/View;I)V

    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    move/from16 v5, v22

    invoke-static {v8, v5}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v3

    invoke-static {v8, v10}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result v4

    const/4 v7, 0x0

    invoke-virtual {v1, v7, v3, v7, v4}, Landroid/view/View;->setPadding(IIII)V

    iput-object v1, v0, LUI_F1y8PiV;->GEi5BTC:Landroid/widget/LinearLayout;

    new-instance v1, LUI_BWDDQWP;

    new-instance v3, LEjG2QWvA;

    const/16 v4, 0xb

    invoke-direct {v3, v0, v4}, LEjG2QWvA;-><init>(LUI_F1y8PiV;I)V

    invoke-direct {v1, v2, v3}, LUI_BWDDQWP;-><init>(Landroid/content/Context;LEjG2QWvA;)V

    iput-object v1, v0, LUI_F1y8PiV;->G6qHT2S:LUI_BWDDQWP;

    iget-object v3, v0, LUI_F1y8PiV;->GEi5BTC:Landroid/widget/LinearLayout;

    const-string v8, "textBorderBody"

    if-eqz v3, :cond_11

    const/4 v5, 0x6

    invoke-virtual {v0, v3, v1, v5}, LUI_F1y8PiV;->VjuiSz15(Landroid/widget/LinearLayout;Landroid/view/View;I)V

    new-instance v1, LUI_swEDpL89Om;

    new-instance v6, Ljpn83nX;

    const/4 v4, 0x0

    invoke-direct {v6, v0, v9, v4}, Ljpn83nX;-><init>(LUI_F1y8PiV;Ljava/lang/String;Z)V

    const-string v3, "Ukuran"

    const/4 v4, 0x0

    const-string v5, ""

    const/4 v7, 0x1

    invoke-direct/range {v1 .. v7}, LUI_swEDpL89Om;-><init>(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljpn83nX;I)V

    iput-object v1, v0, LUI_F1y8PiV;->b41aE3Xw6x:LUI_swEDpL89Om;

    iget-object v2, v0, LUI_F1y8PiV;->GEi5BTC:Landroid/widget/LinearLayout;

    if-eqz v2, :cond_10

    invoke-virtual {v0, v2, v1, v11}, LUI_F1y8PiV;->VjuiSz15(Landroid/widget/LinearLayout;Landroid/view/View;I)V

    iget-object v1, v0, LUI_F1y8PiV;->GEi5BTC:Landroid/widget/LinearLayout;

    if-eqz v1, :cond_f

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void

    :cond_f
    invoke-static {v8}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_10
    invoke-static {v8}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_11
    invoke-static {v8}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_12
    invoke-static {v3}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_13
    const-string v1, "textShadowPosYSlider"

    invoke-static {v1}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_14
    invoke-static {v3}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_15
    const-string v1, "textShadowPosXSlider"

    invoke-static {v1}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_16
    invoke-static {v3}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_17
    const-string v1, "textShadowAlphaSlider"

    invoke-static {v1}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_18
    invoke-static {v3}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_19
    const-string v1, "textShadowSizeSlider"

    invoke-static {v1}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2

    :cond_1a
    invoke-static {v3}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw p2
.end method


# virtual methods
.method public final GNJJJSAf()V
    .locals 11

    iget-object v0, p0, LUI_F1y8PiV;->CGCJaHsiIM:Ljava/lang/String;

    invoke-static {v0}, Lcom/alluka/keyflawx/style/LayerStyleManager;->wMfnL4Ss(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-wide v1, p0, LUI_F1y8PiV;->gF9zmS4:J

    invoke-static {v1, v2}, Lcom/alluka/keyflawx/style/LayerStyleManager;->UycxZ1sk(J)J

    move-result-wide v1

    invoke-static {v0}, Lcom/alluka/keyflawx/style/LayerStyleManager;->hwGIq43(Ljava/lang/String;)LzZMjorsI;

    move-result-object v3

    iget-boolean v4, p0, LUI_F1y8PiV;->VjuiSz15:Z

    invoke-static {v0, v1, v2, v4}, Lcom/alluka/keyflawx/style/LayerStyleManager;->CGCJaHsiIM(Ljava/lang/String;JZ)LQigpcTxW;

    move-result-object v4

    sget-object v5, Lcom/alluka/keyflawx/style/LayerStyleManager;->GKq38MfC:Ljava/lang/String;

    iget-boolean v6, p0, LUI_F1y8PiV;->VjuiSz15:Z

    const/4 v7, 0x0

    const/16 v8, 0x8

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz v6, :cond_11

    if-eqz v3, :cond_0

    iget-boolean v0, v3, LzZMjorsI;->VjuiSz15:Z

    if-eqz v0, :cond_0

    move v0, v9

    goto :goto_0

    :cond_0
    move v0, v10

    :goto_0
    iget-object v1, p0, LUI_F1y8PiV;->GKq38MfC:LGraphics_uZ2p6y15w;

    if-eqz v1, :cond_10

    invoke-virtual {v1, v0}, LGraphics_uZ2p6y15w;->VjuiSz15(Z)V

    iget-object v1, p0, LUI_F1y8PiV;->UHRdfFZU:LGraphics_ky8XDadFdo;

    if-eqz v1, :cond_f

    iget v2, v4, LQigpcTxW;->GNJJJSAf:I

    const-string v6, "shadow_color"

    invoke-virtual {v6, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v1, v0, v2, v6}, LGraphics_ky8XDadFdo;->VjuiSz15(ZIZ)V

    iget-object v1, p0, LUI_F1y8PiV;->c3kDDFvK3:Landroid/widget/LinearLayout;

    if-eqz v1, :cond_e

    if-eqz v0, :cond_1

    move v0, v10

    goto :goto_1

    :cond_1
    move v0, v8

    :goto_1
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, LUI_F1y8PiV;->sJLpDVHI:LUI_swEDpL89Om;

    if-eqz v0, :cond_d

    iget v1, v4, LQigpcTxW;->CGCJaHsiIM:F

    invoke-virtual {v0, v1}, LUI_swEDpL89Om;->VjuiSz15(F)V

    iget-object v0, p0, LUI_F1y8PiV;->IIZXRTC:LUI_swEDpL89Om;

    if-eqz v0, :cond_c

    iget v1, v4, LQigpcTxW;->gF9zmS4:F

    invoke-virtual {v0, v1}, LUI_swEDpL89Om;->VjuiSz15(F)V

    iget-object v0, p0, LUI_F1y8PiV;->be1UVu8:LUI_swEDpL89Om;

    if-eqz v0, :cond_b

    iget v1, v4, LQigpcTxW;->UHRdfFZU:F

    invoke-virtual {v0, v1}, LUI_swEDpL89Om;->VjuiSz15(F)V

    iget-object v0, p0, LUI_F1y8PiV;->PQeTSVc:LUI_swEDpL89Om;

    if-eqz v0, :cond_a

    iget v1, v4, LQigpcTxW;->GKq38MfC:F

    invoke-virtual {v0, v1}, LUI_swEDpL89Om;->VjuiSz15(F)V

    if-eqz v3, :cond_2

    iget-boolean v0, v3, LzZMjorsI;->c3kDDFvK3:Z

    if-eqz v0, :cond_2

    goto :goto_2

    :cond_2
    move v9, v10

    :goto_2
    iget-object v0, p0, LUI_F1y8PiV;->w0KhwPmH4:LGraphics_uZ2p6y15w;

    if-eqz v0, :cond_9

    invoke-virtual {v0, v9}, LGraphics_uZ2p6y15w;->VjuiSz15(Z)V

    iget-object v0, p0, LUI_F1y8PiV;->hwGIq43:LGraphics_ky8XDadFdo;

    if-eqz v0, :cond_8

    iget v1, v4, LQigpcTxW;->IIZXRTC:I

    const-string v2, "border_color"

    invoke-virtual {v2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v0, v9, v1, v2}, LGraphics_ky8XDadFdo;->VjuiSz15(ZIZ)V

    iget-object v0, p0, LUI_F1y8PiV;->TmbWSdE:Landroid/widget/LinearLayout;

    if-eqz v0, :cond_7

    if-eqz v9, :cond_3

    move v8, v10

    :cond_3
    invoke-virtual {v0, v8}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, LUI_F1y8PiV;->rebHBOT7M:LUI_BWDDQWP;

    if-eqz v0, :cond_6

    iget v1, v4, LQigpcTxW;->sJLpDVHI:I

    iget v2, v0, LUI_BWDDQWP;->UHRdfFZU:I

    if-eq v2, v1, :cond_4

    iput v1, v0, LUI_BWDDQWP;->UHRdfFZU:I

    invoke-virtual {v0}, LUI_BWDDQWP;->CGCJaHsiIM()V

    :cond_4
    iget-object v0, p0, LUI_F1y8PiV;->iAaOLnv:LUI_swEDpL89Om;

    if-eqz v0, :cond_5

    iget v1, v4, LQigpcTxW;->be1UVu8:F

    invoke-virtual {v0, v1}, LUI_swEDpL89Om;->VjuiSz15(F)V

    return-void

    :cond_5
    const-string v0, "shapeBorderSizeRuler"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_6
    const-string v0, "shapeBorderPosSegment"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_7
    const-string v0, "shapeBorderBody"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_8
    const-string v0, "shapeBorderSwatch"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_9
    const-string v0, "shapeBorderSwitch"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_a
    const-string v0, "shapeShadowPosYRuler"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_b
    const-string v0, "shapeShadowPosXRuler"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_c
    const-string v0, "shapeShadowAlphaRuler"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_d
    const-string v0, "shapeShadowSizeRuler"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_e
    const-string v0, "shapeShadowBody"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_f
    const-string v0, "shapeShadowSwatch"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_10
    const-string v0, "shapeShadowSwitch"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_11
    invoke-static {v0, v1, v2, v10}, Lcom/alluka/keyflawx/style/LayerStyleManager;->CGCJaHsiIM(Ljava/lang/String;JZ)LQigpcTxW;

    move-result-object v3

    iget-boolean v3, v3, LQigpcTxW;->VjuiSz15:Z

    if-eqz v3, :cond_12

    move v5, v9

    goto :goto_5

    :cond_12
    invoke-static {v0}, Lcom/alluka/keyflawx/style/LayerStyleManager;->hwGIq43(Ljava/lang/String;)LzZMjorsI;

    move-result-object v3

    if-nez v3, :cond_13

    move v5, v10

    goto :goto_5

    :cond_13
    monitor-enter v3

    :try_start_0
    iget-boolean v5, v3, LzZMjorsI;->VjuiSz15:Z

    if-nez v5, :cond_15

    const-string v5, "shadow_alpha"

    invoke-static {v3, v5}, Lcom/alluka/keyflawx/style/LayerStyleManager;->w0KhwPmH4(LzZMjorsI;Ljava/lang/String;)Z

    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v5, :cond_14

    goto :goto_3

    :cond_14
    move v5, v10

    goto :goto_4

    :catchall_0
    move-exception v0

    goto/16 :goto_a

    :cond_15
    :goto_3
    move v5, v9

    :goto_4
    monitor-exit v3

    :goto_5
    iget-object v3, p0, LUI_F1y8PiV;->DPcYq08IPM:LUI_BXbbrInk;

    if-eqz v3, :cond_26

    iget v6, v4, LQigpcTxW;->GNJJJSAf:I

    invoke-virtual {v3, v6, v5}, LUI_BXbbrInk;->VjuiSz15(IZ)V

    iget-object v3, p0, LUI_F1y8PiV;->KFWzVXZUa:Landroid/widget/LinearLayout;

    if-eqz v3, :cond_25

    if-eqz v5, :cond_16

    move v5, v10

    goto :goto_6

    :cond_16
    move v5, v8

    :goto_6
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    iget-object v3, p0, LUI_F1y8PiV;->OoSFfuaRsz:LUI_swEDpL89Om;

    if-eqz v3, :cond_24

    iget v5, v4, LQigpcTxW;->CGCJaHsiIM:F

    invoke-virtual {v3, v5}, LUI_swEDpL89Om;->VjuiSz15(F)V

    iget-object v3, p0, LUI_F1y8PiV;->oS1pctgTVU:LUI_swEDpL89Om;

    if-eqz v3, :cond_23

    iget v5, v4, LQigpcTxW;->gF9zmS4:F

    invoke-virtual {v3, v5}, LUI_swEDpL89Om;->VjuiSz15(F)V

    iget-object v3, p0, LUI_F1y8PiV;->wMfnL4Ss:LUI_swEDpL89Om;

    if-eqz v3, :cond_22

    iget v5, v4, LQigpcTxW;->UHRdfFZU:F

    invoke-virtual {v3, v5}, LUI_swEDpL89Om;->VjuiSz15(F)V

    iget-object v3, p0, LUI_F1y8PiV;->UycxZ1sk:LUI_swEDpL89Om;

    if-eqz v3, :cond_21

    iget v5, v4, LQigpcTxW;->GKq38MfC:F

    invoke-virtual {v3, v5}, LUI_swEDpL89Om;->VjuiSz15(F)V

    invoke-static {v0, v1, v2, v10}, Lcom/alluka/keyflawx/style/LayerStyleManager;->CGCJaHsiIM(Ljava/lang/String;JZ)LQigpcTxW;

    move-result-object v1

    iget-boolean v1, v1, LQigpcTxW;->c3kDDFvK3:Z

    if-eqz v1, :cond_17

    goto :goto_8

    :cond_17
    invoke-static {v0}, Lcom/alluka/keyflawx/style/LayerStyleManager;->hwGIq43(Ljava/lang/String;)LzZMjorsI;

    move-result-object v0

    if-nez v0, :cond_18

    move v9, v10

    goto :goto_8

    :cond_18
    monitor-enter v0

    :try_start_1
    iget-boolean v1, v0, LzZMjorsI;->c3kDDFvK3:Z

    if-nez v1, :cond_1a

    const-string v1, "border_size"

    invoke-static {v0, v1}, Lcom/alluka/keyflawx/style/LayerStyleManager;->w0KhwPmH4(LzZMjorsI;Ljava/lang/String;)Z

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v1, :cond_19

    goto :goto_7

    :cond_19
    move v9, v10

    goto :goto_7

    :catchall_1
    move-exception v1

    goto :goto_9

    :cond_1a
    :goto_7
    monitor-exit v0

    :goto_8
    iget-object v0, p0, LUI_F1y8PiV;->RgszFzzQd:LUI_BXbbrInk;

    if-eqz v0, :cond_20

    iget v1, v4, LQigpcTxW;->IIZXRTC:I

    invoke-virtual {v0, v1, v9}, LUI_BXbbrInk;->VjuiSz15(IZ)V

    iget-object v0, p0, LUI_F1y8PiV;->GEi5BTC:Landroid/widget/LinearLayout;

    if-eqz v0, :cond_1f

    if-eqz v9, :cond_1b

    move v8, v10

    :cond_1b
    invoke-virtual {v0, v8}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, LUI_F1y8PiV;->G6qHT2S:LUI_BWDDQWP;

    if-eqz v0, :cond_1e

    iget v1, v4, LQigpcTxW;->sJLpDVHI:I

    iget v2, v0, LUI_BWDDQWP;->UHRdfFZU:I

    if-eq v2, v1, :cond_1c

    iput v1, v0, LUI_BWDDQWP;->UHRdfFZU:I

    invoke-virtual {v0}, LUI_BWDDQWP;->CGCJaHsiIM()V

    :cond_1c
    iget-object v0, p0, LUI_F1y8PiV;->b41aE3Xw6x:LUI_swEDpL89Om;

    if-eqz v0, :cond_1d

    iget v1, v4, LQigpcTxW;->be1UVu8:F

    invoke-virtual {v0, v1}, LUI_swEDpL89Om;->VjuiSz15(F)V

    return-void

    :cond_1d
    const-string v0, "textBorderSizeSlider"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_1e
    const-string v0, "textBorderPosSegment"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_1f
    const-string v0, "textBorderBody"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_20
    const-string v0, "textBorderHeader"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :goto_9
    monitor-exit v0

    throw v1

    :cond_21
    const-string v0, "textShadowPosYSlider"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_22
    const-string v0, "textShadowPosXSlider"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_23
    const-string v0, "textShadowAlphaSlider"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_24
    const-string v0, "textShadowSizeSlider"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_25
    const-string v0, "textShadowBody"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :cond_26
    const-string v0, "textShadowHeader"

    invoke-static {v0}, LSpeIa36AK;->wMfnL4Ss(Ljava/lang/String;)V

    throw v7

    :goto_a
    monitor-exit v3

    throw v0
.end method

.method public final VjuiSz15(Landroid/widget/LinearLayout;Landroid/view/View;I)V
    .locals 3

    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    if-lez p3, :cond_0

    int-to-float p3, p3

    iget-object v1, p0, LUI_F1y8PiV;->GNJJJSAf:Landroid/util/DisplayMetrics;

    invoke-static {v1, p3}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->UHRdfFZU(Landroid/util/DisplayMetrics;F)I

    move-result p3

    iput p3, v0, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    :cond_0
    invoke-virtual {p1, p2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method
