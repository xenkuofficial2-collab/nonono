.class Ldev/palettelab/PaletteLabPanel$26;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Landroid/widget/AdapterView$OnItemLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->buildSaved()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteLabPanel;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel;)V
    .registers 2

    .prologue
    .line 398
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$26;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .registers 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView",
            "<*>;",
            "Landroid/view/View;",
            "IJ)Z"
        }
    .end annotation

    .prologue
    const/4 v4, 0x1

    .line 400
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$26;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$2900(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/ListView;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/ListView;->getHeaderViewsCount()I

    move-result v0

    sub-int v0, p3, v0

    .line 401
    if-ltz v0, :cond_1b

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$26;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$3000(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-lt v0, v1, :cond_1c

    .line 407
    :cond_1b
    :goto_1b
    return v4

    .line 402
    :cond_1c
    new-instance v1, Landroid/app/AlertDialog$Builder;

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel$26;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {v1, v2}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v2, "Delete this palette?"

    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    const-string v2, "Cancel"

    const/4 v3, 0x0

    .line 403
    invoke-virtual {v1, v2, v3}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    const-string v2, "Delete"

    new-instance v3, Ldev/palettelab/PaletteLabPanel$26$1;

    invoke-direct {v3, p0, v0}, Ldev/palettelab/PaletteLabPanel$26$1;-><init>(Ldev/palettelab/PaletteLabPanel$26;I)V

    .line 404
    invoke-virtual {v1, v2, v3}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 406
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    goto :goto_1b
.end method
