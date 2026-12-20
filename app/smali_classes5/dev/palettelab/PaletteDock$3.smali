.class Ldev/palettelab/PaletteDock$3;
.super Ljava/lang/Object;
.source "PaletteDock.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteDock;->show(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$dlg:Landroid/app/Dialog;

.field final synthetic val$expanded:[Z

.field final synthetic val$screenH:I

.field final synthetic val$size:Landroid/widget/TextView;


# direct methods
.method constructor <init>([ZLandroid/widget/TextView;Landroid/app/Dialog;I)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 76
    iput-object p1, p0, Ldev/palettelab/PaletteDock$3;->val$expanded:[Z

    iput-object p2, p0, Ldev/palettelab/PaletteDock$3;->val$size:Landroid/widget/TextView;

    iput-object p3, p0, Ldev/palettelab/PaletteDock$3;->val$dlg:Landroid/app/Dialog;

    iput p4, p0, Ldev/palettelab/PaletteDock$3;->val$screenH:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 7

    .prologue
    const/4 v1, 0x0

    .line 78
    iget-object v2, p0, Ldev/palettelab/PaletteDock$3;->val$expanded:[Z

    iget-object v0, p0, Ldev/palettelab/PaletteDock$3;->val$expanded:[Z

    aget-boolean v0, v0, v1

    if-nez v0, :cond_34

    const/4 v0, 0x1

    :goto_a
    aput-boolean v0, v2, v1

    .line 79
    iget-object v2, p0, Ldev/palettelab/PaletteDock$3;->val$size:Landroid/widget/TextView;

    iget-object v0, p0, Ldev/palettelab/PaletteDock$3;->val$expanded:[Z

    aget-boolean v0, v0, v1

    if-eqz v0, :cond_36

    const-string v0, "\u25bc"

    :goto_16
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 80
    iget-object v0, p0, Ldev/palettelab/PaletteDock$3;->val$dlg:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v2

    .line 81
    if-eqz v2, :cond_33

    const/4 v3, -0x1

    iget v0, p0, Ldev/palettelab/PaletteDock$3;->val$screenH:I

    int-to-float v4, v0

    iget-object v0, p0, Ldev/palettelab/PaletteDock$3;->val$expanded:[Z

    aget-boolean v0, v0, v1

    if-eqz v0, :cond_39

    const v0, 0x3f6b851f    # 0.92f

    :goto_2e
    mul-float/2addr v0, v4

    float-to-int v0, v0

    invoke-virtual {v2, v3, v0}, Landroid/view/Window;->setLayout(II)V

    .line 82
    :cond_33
    return-void

    :cond_34
    move v0, v1

    .line 78
    goto :goto_a

    .line 79
    :cond_36
    const-string v0, "\u25b2"

    goto :goto_16

    .line 81
    :cond_39
    const/high16 v0, 0x3f000000    # 0.5f

    goto :goto_2e
.end method
